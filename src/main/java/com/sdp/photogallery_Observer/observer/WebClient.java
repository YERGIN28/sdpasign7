package com.sdp.photogallery_Observer.observer;

import com.sdp.photogallery_Observer.gallery.Photo;

public final class WebClient implements Observer {
    private final String sessionId;

    public WebClient(String sessionId) {
        this.sessionId = sessionId;
    }

    @Override
    public void update(Photo photo) {
        System.out.println("Web UI refreshed for session " + sessionId + ": " + photo.getTitle());
    }
}
