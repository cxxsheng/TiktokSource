package com.ixigua.create.publish.video.coverpick.other.entity;

import android.net.Uri;

/* loaded from: classes30.dex */
public class AlbumInfoSet$VideoInfo extends AlbumInfoSet$MediaInfo {
    public static final long serialVersionUID = 545412099904598687L;
    public int bitrate;
    public long duration;
    public int fps;
    public int height;
    public String resolution;
    public long size;
    public Uri videoPath;
    public int width;

    @Override // com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo
    public int getMediaType() {
        return 2;
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getFps() {
        return this.fps;
    }

    public int getHeight() {
        return this.height;
    }

    public String getResolution() {
        return this.resolution;
    }

    public long getSize() {
        return this.size;
    }

    public Uri getVideoPath() {
        return this.videoPath;
    }

    public int getWidth() {
        return this.width;
    }

    @Override // com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo
    public long getMediaSize() {
        return getSize();
    }

    @Override // com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo
    public Uri getShowImagePath() {
        return getVideoPath();
    }

    public boolean isLandscape() {
        if (this.width >= this.height) {
            return true;
        }
        return false;
    }

    public void setBitrate(int i) {
        this.bitrate = i;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setFps(int i) {
        this.fps = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    @Override // com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo
    public void setMediaSize(long j) {
        setSize(j);
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public void setVideoPath(Uri uri) {
        this.videoPath = uri;
    }

    public void setWidth(int i) {
        this.width = i;
    }
}
