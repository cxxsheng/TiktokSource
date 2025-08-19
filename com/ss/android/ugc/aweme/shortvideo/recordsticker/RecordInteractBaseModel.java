package com.ss.android.ugc.aweme.shortvideo.recordsticker;

import java.io.Serializable;
import kotlin.Deprecated;

/* loaded from: classes5.dex */
public class RecordInteractBaseModel implements Serializable {
    public float centerX;
    public float centerY;
    public boolean deleted;
    public int endTime;
    public float rotate;
    public int startTime;
    public float scale = 1.0f;
    public float x = -1.0f;
    public float y = -1.0f;

    @Deprecated(message = "use centerX instead")
    public static /* synthetic */ void getX$annotations() {
    }

    @Deprecated(message = "use centerY instead")
    public static /* synthetic */ void getY$annotations() {
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final boolean hasTimeData() {
        if (this.endTime != 0) {
            return true;
        }
        return false;
    }

    public final boolean hasPositionData() {
        if (this.x != -1.0f && this.y != -1.0f) {
            return true;
        }
        return false;
    }

    public final void setCenterX(float f) {
        this.centerX = f;
    }

    public final void setCenterY(float f) {
        this.centerY = f;
    }

    public final void setDeleted(boolean z) {
        this.deleted = z;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setRotate(float f) {
        this.rotate = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final boolean isVisibleWhen(long j) {
        if (hasTimeData()) {
            int i = this.startTime;
            if (j > this.endTime || i > j) {
                return false;
            }
        }
        return true;
    }
}
