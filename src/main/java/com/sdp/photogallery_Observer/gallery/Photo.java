package com.sdp.photogallery_Observer.gallery;

import java.util.Objects;

public final class Photo {
    private final String title;
    private final String path;

    public Photo(String title, String path) {
        this.title = title;
        this.path = path;
    }

    public String getTitle() {
        return title;
    }

    public String getPath() {
        return path;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Photo photo = (Photo) o;
        return Objects.equals(title, photo.title) && Objects.equals(path, photo.path);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, path);
    }

    @Override
    public String toString() {
        return title + " (" + path + ")";
    }
}
