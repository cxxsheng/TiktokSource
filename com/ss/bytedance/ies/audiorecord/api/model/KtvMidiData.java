package com.ss.bytedance.ies.audiorecord.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class KtvMidiData {
    public final int durationMs;
    public final int pitch;
    public final int startMs;
    public final int velocity;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.pitch), Integer.valueOf(this.startMs), Integer.valueOf(this.durationMs), Integer.valueOf(this.velocity)};
    }

    public final KtvMidiData copy(int i, int i2, int i3, int i4) {
        return new KtvMidiData(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KtvMidiData) {
            return CheckNpe.checkEqual(((KtvMidiData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("KtvMidiData:%s,%s,%s,%s", getObjects());
    }

    public final int getDurationMs() {
        return this.durationMs;
    }

    public final int getPitch() {
        return this.pitch;
    }

    public final int getStartMs() {
        return this.startMs;
    }

    public final int getVelocity() {
        return this.velocity;
    }

    public KtvMidiData(int i, int i2, int i3, int i4) {
        this.pitch = i;
        this.startMs = i2;
        this.durationMs = i3;
        this.velocity = i4;
    }
}
