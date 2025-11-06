package com.sdp.photogallery_Observer;

import com.sdp.photogallery_Observer.gallery.Photo;
import com.sdp.photogallery_Observer.gallery.PhotoGallery;
import com.sdp.photogallery_Observer.observer.BackupService;
import com.sdp.photogallery_Observer.observer.MobileClient;
import com.sdp.photogallery_Observer.observer.WebClient;

import java.util.List;

public final class Main {
    public static void main(String[] args) {
        PhotoGallery gallery = new PhotoGallery();

        gallery.addObserver(new MobileClient("Erassyl"));
        gallery.addObserver(new WebClient("session-42"));
        gallery.addObserver(new BackupService("GoogleDrive"));

        gallery.addPhoto(new Photo("Mountains", "/img/m1.png"));
        gallery.addPhoto(new Photo("Ocean", "/img/o1.png"));
        gallery.addPhoto(new Photo("City", "/img/c1.png"));

        List<Photo> stored = gallery.getPhotos();
        System.out.println("Stored photos count: " + stored.size() + " (last added: " + stored.get(stored.size() - 1).getTitle() + ")");
    }
}
