package com.sdp.photogallery_Observer.observer;


import com.sdp.photogallery_Observer.gallery.Photo;

public final class MobileClient implements Observer {
    private final String username;

    public MobileClient(String username) {
        this.username = username;
    }

    @Override
    public void update(Photo photo) {
        System.out.println("Mobile notification for " + username + ": new photo added: " + photo.getTitle());
    }
}


