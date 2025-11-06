package com.sdp.photogallery_Observer.observer;


import com.sdp.photogallery_Observer.gallery.Photo;

public final class BackupService implements Observer {
    private final String cloudName;

    public BackupService(String cloudName) {
        this.cloudName = cloudName;
    }

    @Override
    public void update(Photo photo) {
        System.out.println("Backup to " + cloudName + ": saved " + photo.getPath());
    }
}
