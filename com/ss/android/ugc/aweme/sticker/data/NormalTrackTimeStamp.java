package com.ss.android.ugc.aweme.sticker.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes10.dex */
public class NormalTrackTimeStamp extends BaseTrackTimeStamp {

    @SerializedName("checked_position")
    public boolean checkedPosition;

    @SerializedName("end_time")
    public float endTime;

    @SerializedName("global_h")
    public float globalH;

    @SerializedName("global_height")
    public float globalHeight;

    @SerializedName("global_w")
    public float globalW;

    @SerializedName("global_width")
    public float globalWidth;

    @SerializedName("global_x")
    public float globalX;

    @SerializedName("global_y")
    public float globalY;

    @SerializedName("h")
    public float height;

    @SerializedName("r")
    public float rotation;

    @SerializedName("s")
    public Float scaleForIos;

    @SerializedName("start_time")
    public float startTime;

    @SerializedName("w")
    public float width;
    public float x;
    public float y;

    public float getEndTime() {
        return this.endTime;
    }

    public float getGlobalH() {
        return this.globalH;
    }

    public float getGlobalHeight() {
        return this.globalHeight;
    }

    public float getGlobalW() {
        return this.globalW;
    }

    public float getGlobalWidth() {
        return this.globalWidth;
    }

    public float getGlobalX() {
        return this.globalX;
    }

    public float getGlobalY() {
        return this.globalY;
    }

    public float getHeight() {
        return this.height;
    }

    public float getRotation() {
        return this.rotation;
    }

    public Float getScaleForIos() {
        return this.scaleForIos;
    }

    public float getStartTime() {
        return this.startTime;
    }

    public float getWidth() {
        return this.width;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public boolean isCheckedPosition() {
        return this.checkedPosition;
    }

    public boolean isWholeDuration() {
        return !timeIsValid();
    }

    public Float getScale() {
        Float f = this.scaleForIos;
        if (f != null) {
            return f;
        }
        return Float.valueOf(1.0f);
    }

    public boolean timeIsValid() {
        float f = this.startTime;
        if (f >= 0.0f) {
            float f2 = this.endTime;
            if (f2 > 0.0f && f <= f2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public NormalTrackTimeStamp() {
        this.scaleForIos = Float.valueOf(1.0f);
        this.startTime = -1.0f;
        this.endTime = -1.0f;
        this.checkedPosition = false;
        this.globalWidth = 0.0f;
        this.globalHeight = 0.0f;
        this.globalX = 0.0f;
        this.globalY = 0.0f;
        this.globalW = 0.0f;
        this.globalH = 0.0f;
    }

    public void setCheckedPosition(boolean z) {
        this.checkedPosition = z;
    }

    public void setEndTime(float f) {
        this.endTime = f;
    }

    public void setGlobalH(float f) {
        this.globalH = f;
    }

    public void setGlobalHeight(float f) {
        this.globalHeight = f;
    }

    public void setGlobalW(float f) {
        this.globalW = f;
    }

    public void setGlobalWidth(float f) {
        this.globalWidth = f;
    }

    public void setGlobalX(float f) {
        this.globalX = f;
    }

    public void setGlobalY(float f) {
        this.globalY = f;
    }

    public void setHeight(float f) {
        this.height = f;
    }

    public void setRotation(float f) {
        this.rotation = f;
    }

    public void setScale(Float f) {
        this.scaleForIos = f;
    }

    public void setScaleForIos(Float f) {
        this.scaleForIos = f;
    }

    public void setStartTime(float f) {
        this.startTime = f;
    }

    public void setWidth(float f) {
        this.width = f;
    }

    public void setX(float f) {
        this.x = f;
    }

    public void setY(float f) {
        this.y = f;
    }

    public NormalTrackTimeStamp(int i) {
        super(i);
        this.scaleForIos = Float.valueOf(1.0f);
        this.startTime = -1.0f;
        this.endTime = -1.0f;
        this.checkedPosition = false;
        this.globalWidth = 0.0f;
        this.globalHeight = 0.0f;
        this.globalX = 0.0f;
        this.globalY = 0.0f;
        this.globalW = 0.0f;
        this.globalH = 0.0f;
    }
}
