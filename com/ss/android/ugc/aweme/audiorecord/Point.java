package com.ss.android.ugc.aweme.audiorecord;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Point implements Serializable {

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("time")
    public long f8612t;

    @SerializedName("x")
    public int x;

    @SerializedName("y")
    public int y;

    public final long getT() {
        return this.f8612t;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final void setT(long j) {
        this.f8612t = j;
    }

    public final void setX(int i) {
        this.x = i;
    }

    public final void setY(int i) {
        this.y = i;
    }

    public final boolean isEqual(Point p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (this.x == p.x && this.y == p.y && this.f8612t == p.f8612t) {
            return true;
        }
        return false;
    }

    public Point(int i, int i2, long j) {
        this.x = i;
        this.y = i2;
        this.f8612t = j;
    }
}
