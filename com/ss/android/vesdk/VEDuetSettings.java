package com.ss.android.vesdk;

/* loaded from: classes30.dex */
public final class VEDuetSettings {
    public boolean enableV2;
    public float mAlpha;
    public String mDuetAudioPath;
    public String mDuetVideoPath;
    public boolean mIsFitMode;
    public boolean mIsLoop;
    public float mXInPercent;
    public float mYInPercent;
    public kPlayMode mPlayMode = kPlayMode.ATTACH;
    public VEDuetLayout mDuetLayout = VEDuetLayout.VEDuetLayoutHorizontal;
    public int mImageDuration = -1;

    public enum kPlayMode {
        ATTACH,
        DETACH
    }

    public float getAlpha() {
        return this.mAlpha;
    }

    public String getDuetAudioPath() {
        return this.mDuetAudioPath;
    }

    public VEDuetLayout getDuetLayout() {
        return this.mDuetLayout;
    }

    public String getDuetVideoPath() {
        return this.mDuetVideoPath;
    }

    public boolean getEnableV2() {
        return this.enableV2;
    }

    public int getImageDuration() {
        return this.mImageDuration;
    }

    public boolean getIsFitMode() {
        return this.mIsFitMode;
    }

    public boolean getIsLoop() {
        return this.mIsLoop;
    }

    public kPlayMode getPlayMode() {
        return this.mPlayMode;
    }

    public float getXInPercent() {
        return this.mXInPercent;
    }

    public float getYInPercent() {
        return this.mYInPercent;
    }

    public String toString() {
        return "{\"mDuetVideoPath\":\"" + this.mDuetVideoPath + "\",\"mDuetAudioPath\":\"" + this.mDuetAudioPath + "\",\"mXInPercent\":" + this.mXInPercent + ",\"mYInPercent\":" + this.mYInPercent + ",\"mAlpha\":" + this.mAlpha + ",\"mIsFitMode\":" + this.mIsFitMode + ",\"enableV2\":" + this.enableV2 + ",\"DuetLayout\":" + this.mDuetLayout.ordinal() + '}';
    }

    public void setDuetLayout(VEDuetLayout vEDuetLayout) {
        this.mDuetLayout = vEDuetLayout;
    }

    public void setEnableV2(boolean z) {
        this.enableV2 = z;
    }

    public void setImageDuration(int i) {
        this.mImageDuration = i;
    }

    public void setLoop(boolean z) {
        this.mIsLoop = z;
    }

    public void setPlayMode(kPlayMode kplaymode) {
        this.mPlayMode = kplaymode;
    }

    public VEDuetSettings(String str, String str2, float f, float f2, float f3, boolean z) {
        this.mDuetVideoPath = str;
        this.mDuetAudioPath = str2;
        this.mXInPercent = f;
        this.mYInPercent = f2;
        this.mAlpha = f3;
        this.mIsFitMode = z;
    }
}
