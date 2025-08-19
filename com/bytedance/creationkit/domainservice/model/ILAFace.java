package com.bytedance.creationkit.domainservice.model;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ILAFace {
    public final float age;
    public final float boyProb;
    public final float height;
    public final float proportion;
    public final RectF rectF;
    public final float score;
    public final long timestamp;
    public final float width;
    public final float x;
    public final float y;

    public final ILAFace copy(long j, RectF rectF, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return new ILAFace(j, rectF, f, f2, f3, f4, f5, f6, f7, f8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ILAFace)) {
            return false;
        }
        ILAFace iLAFace = (ILAFace) obj;
        return this.timestamp == iLAFace.timestamp && Intrinsics.areEqual(this.rectF, iLAFace.rectF) && Intrinsics.areEqual((Object) Float.valueOf(this.age), (Object) Float.valueOf(iLAFace.age)) && Intrinsics.areEqual((Object) Float.valueOf(this.score), (Object) Float.valueOf(iLAFace.score)) && Intrinsics.areEqual((Object) Float.valueOf(this.boyProb), (Object) Float.valueOf(iLAFace.boyProb)) && Intrinsics.areEqual((Object) Float.valueOf(this.x), (Object) Float.valueOf(iLAFace.x)) && Intrinsics.areEqual((Object) Float.valueOf(this.y), (Object) Float.valueOf(iLAFace.y)) && Intrinsics.areEqual((Object) Float.valueOf(this.width), (Object) Float.valueOf(iLAFace.width)) && Intrinsics.areEqual((Object) Float.valueOf(this.height), (Object) Float.valueOf(iLAFace.height)) && Intrinsics.areEqual((Object) Float.valueOf(this.proportion), (Object) Float.valueOf(iLAFace.proportion));
    }

    public int hashCode() {
        long j = this.timestamp;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        RectF rectF = this.rectF;
        return ((((((((((((((((i + (rectF == null ? 0 : rectF.hashCode())) * 31) + Float.floatToIntBits(this.age)) * 31) + Float.floatToIntBits(this.score)) * 31) + Float.floatToIntBits(this.boyProb)) * 31) + Float.floatToIntBits(this.x)) * 31) + Float.floatToIntBits(this.y)) * 31) + Float.floatToIntBits(this.width)) * 31) + Float.floatToIntBits(this.height)) * 31) + Float.floatToIntBits(this.proportion);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ILAFace(timestamp=");
        sb.append(this.timestamp);
        sb.append(", rectF=");
        sb.append(this.rectF);
        sb.append(", age=");
        sb.append(this.age);
        sb.append(", score=");
        sb.append(this.score);
        sb.append(", boyProb=");
        sb.append(this.boyProb);
        sb.append(", x=");
        sb.append(this.x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", proportion=");
        sb.append(this.proportion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float getAge() {
        return this.age;
    }

    public final float getBoyProb() {
        return this.boyProb;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getProportion() {
        return this.proportion;
    }

    public final RectF getRectF() {
        return this.rectF;
    }

    public final float getScore() {
        return this.score;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public ILAFace(long j, RectF rectF, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.timestamp = j;
        this.rectF = rectF;
        this.age = f;
        this.score = f2;
        this.boyProb = f3;
        this.x = f4;
        this.y = f5;
        this.width = f6;
        this.height = f7;
        this.proportion = f8;
    }
}
