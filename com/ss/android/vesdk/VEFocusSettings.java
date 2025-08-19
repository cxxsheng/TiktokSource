package com.ss.android.vesdk;

import X.InterfaceC1763690vt6;
import X.InterfaceC1764830vuw;
import X.InterfaceC1764840vux;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFocusSettings;

/* loaded from: classes30.dex */
public class VEFocusSettings {
    public InterfaceC1763690vt6 mCameraFaceFocusPoint;
    public InterfaceC1764830vuw mCameraFocusArea;
    public InterfaceC1764840vux mCameraMeteringArea;
    public float mDisplayDensity;
    public IVEFocusCallback mFocusCallback;
    public int mHeight;
    public boolean mIsLock;
    public int mWidth;
    public int mX;
    public int mY;
    public boolean mNeedFocus = true;
    public boolean mNeedMetering = true;
    public boolean mFromUser = true;
    public TEFocusSettings.CoordinatesMode mCoordinatesMode = TEFocusSettings.CoordinatesMode.VIEW;

    public interface IVEFocusCallback {
        void LIZ(int i, int i2);
    }

    public InterfaceC1763690vt6 getCameraFaceFocusPoint() {
        return null;
    }

    public InterfaceC1764830vuw getCameraFocusArea() {
        return null;
    }

    public InterfaceC1764840vux getCameraMeteringArea() {
        return null;
    }

    public static final class Builder {
        public final VEFocusSettings mFocusSettings;

        public VEFocusSettings build() {
            return this.mFocusSettings;
        }

        public Builder setFocusCallback(IVEFocusCallback iVEFocusCallback) {
            this.mFocusSettings.mFocusCallback = iVEFocusCallback;
            return this;
        }

        public Builder(int i, int i2, int i3, int i4, float f) {
            this.mFocusSettings = new VEFocusSettings(i, i2, i3, i4, f);
        }
    }

    public TEFocusSettings.CoordinatesMode getCoordinatesMode() {
        return this.mCoordinatesMode;
    }

    public float getDisplayDensity() {
        return this.mDisplayDensity;
    }

    public IVEFocusCallback getFocusCallback() {
        return this.mFocusCallback;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getX() {
        return this.mX;
    }

    public int getY() {
        return this.mY;
    }

    public boolean isFromUser() {
        return this.mFromUser;
    }

    public boolean isLock() {
        return this.mIsLock;
    }

    public boolean isNeedFocus() {
        return this.mNeedFocus;
    }

    public boolean isNeedMetering() {
        return this.mNeedMetering;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.mX);
        sb.append(", ");
        sb.append(this.mY);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public void setCoordinatesMode(TEFocusSettings.CoordinatesMode coordinatesMode) {
        this.mCoordinatesMode = coordinatesMode;
    }

    public void setDisplayDensity(float f) {
        this.mDisplayDensity = f;
    }

    public void setFromUser(boolean z) {
        this.mFromUser = z;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setLock(boolean z) {
        this.mIsLock = z;
    }

    public void setNeedFocus(boolean z) {
        this.mNeedFocus = z;
    }

    public void setNeedMetering(boolean z) {
        this.mNeedMetering = z;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public void setX(int i) {
        this.mX = i;
    }

    public void setY(int i) {
        this.mY = i;
    }

    public VEFocusSettings(int i, int i2, int i3, int i4, float f) {
        this.mWidth = i3;
        this.mHeight = i4;
        this.mX = i;
        this.mY = i2;
        this.mDisplayDensity = f;
    }

    public VEFocusSettings(int i, int i2, int i3, int i4, float f, IVEFocusCallback iVEFocusCallback) {
        this.mWidth = i3;
        this.mHeight = i4;
        this.mX = i;
        this.mY = i2;
        this.mDisplayDensity = f;
        this.mFocusCallback = iVEFocusCallback;
    }
}
