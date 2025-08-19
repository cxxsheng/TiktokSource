package com.ss.android.vesdk;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public class VETouchPointer {
    public TouchEvent event;
    public float force;
    public float majorRadius;
    public int pointerId;
    public float x;
    public float y;

    public enum TouchEvent {
        BEGAN,
        MOVED,
        STATIONARY,
        ENDED,
        CANCELED
    }

    public VETouchPointer() {
    }

    public TouchEvent getEvent() {
        return this.event;
    }

    public float getForce() {
        return this.force;
    }

    public float getMajorRadius() {
        return this.majorRadius;
    }

    public int getPointerId() {
        return this.pointerId;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pointerId: ");
        sb.append(this.pointerId);
        sb.append(", TouchEvent: ");
        sb.append(this.event);
        sb.append(", x: ");
        sb.append(this.x);
        sb.append(", y: ");
        sb.append(this.y);
        sb.append(", force: ");
        sb.append(this.force);
        sb.append(", majorRadius: ");
        sb.append(this.majorRadius);
        return StringBuilderCache.release(sb);
    }

    public void setEvent(TouchEvent touchEvent) {
        this.event = touchEvent;
    }

    public void setForce(float f) {
        this.force = f;
    }

    public void setMajorRadius(float f) {
        this.majorRadius = f;
    }

    public void setPointerId(int i) {
        this.pointerId = i;
    }

    public void setX(float f) {
        this.x = f;
    }

    public void setY(float f) {
        this.y = f;
    }

    public VETouchPointer(int i, TouchEvent touchEvent, float f, float f2, float f3, float f4) {
        this.pointerId = i;
        this.event = touchEvent;
        this.x = f;
        this.y = f2;
        this.force = f3;
        this.majorRadius = f4;
    }
}
