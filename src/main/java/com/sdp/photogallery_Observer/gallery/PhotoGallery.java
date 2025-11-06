package com.sdp.photogallery_Observer.gallery;

import com.sdp.photogallery_Observer.observer.Observer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PhotoGallery {
    private final List<Photo> photos = new ArrayList<>();
    private final List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        if (observer == null) return;
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void addPhoto(Photo photo) {
        if (photo == null) return;
        photos.add(photo);
        notifyObservers(photo);
    }

    public List<Photo> getPhotos() {
        return Collections.unmodifiableList(photos);
    }

    private void notifyObservers(Photo photo) {
        for (Observer o : new ArrayList<>(observers)) {
            o.update(photo);
        }
    }
}

