package com.xiaomi.livephoto;

/* loaded from: classes41.dex */
public class MiLivePhotoInfo {
    public boolean isMotionPhotoVersion = false;
    public int type;
    public int version;
    public int videoOffset;
    public long videoPresentationTimestampUs;

    public int getType() {
        return this.type;
    }

    public int getVersion() {
        return this.version;
    }

    public int getVideoOffset() {
        return this.videoOffset;
    }

    public long getVideoPresentationTimestampUs() {
        return this.videoPresentationTimestampUs;
    }

    public boolean isMotionPhotoVersion() {
        return this.isMotionPhotoVersion;
    }

    public void setMotionPhotoVersion(boolean z) {
        this.isMotionPhotoVersion = z;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public void setVideoOffset(int i) {
        this.videoOffset = i;
    }

    public void setVideoPresentationTimestampUs(long j) {
        this.videoPresentationTimestampUs = j;
    }

    public String toString() {
        return "LivePhotoInfo{type=" + this.type + ", version=" + this.version + ", videoOffset=" + this.videoOffset + ", videoPresentationTimestampUs=" + this.videoPresentationTimestampUs + '}';
    }

    public MiLivePhotoInfo() {
    }

    public MiLivePhotoInfo(int i, int i2, int i3, long j) {
        this.type = i;
        this.version = i2;
        this.videoOffset = i3;
        this.videoPresentationTimestampUs = j;
    }
}
