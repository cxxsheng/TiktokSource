package com.bytedance.locallife.tempo2.node;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Transform {
    public final String rotate;
    public final String rotateX;
    public final String rotateY;
    public final String scaleX;
    public final String scaleY;
    public final String translateX;
    public final String translateY;

    public final Transform copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new Transform(str, str2, str3, str4, str5, str6, str7);
    }

    public int hashCode() {
        String str = this.rotate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rotateX;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rotateY;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scaleX;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.scaleY;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.translateX;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.translateY;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Transform(rotate=");
        sb.append(this.rotate);
        sb.append(", rotateX=");
        sb.append(this.rotateX);
        sb.append(", rotateY=");
        sb.append(this.rotateY);
        sb.append(", scaleX=");
        sb.append(this.scaleX);
        sb.append(", scaleY=");
        sb.append(this.scaleY);
        sb.append(", translateX=");
        sb.append(this.translateX);
        sb.append(", translateY=");
        sb.append(this.translateY);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRotate() {
        return this.rotate;
    }

    public final String getRotateX() {
        return this.rotateX;
    }

    public final String getRotateY() {
        return this.rotateY;
    }

    public final String getScaleX() {
        return this.scaleX;
    }

    public final String getScaleY() {
        return this.scaleY;
    }

    public final String getTranslateX() {
        return this.translateX;
    }

    public final String getTranslateY() {
        return this.translateY;
    }

    public Transform() {
        this(null, null, null, null, null, null, null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Transform)) {
            return false;
        }
        Transform transform = (Transform) obj;
        if (!Intrinsics.areEqual(transform.rotate, this.rotate) || !Intrinsics.areEqual(transform.rotateX, this.rotateX) || !Intrinsics.areEqual(transform.rotateY, this.rotateY) || !Intrinsics.areEqual(transform.scaleX, this.scaleX) || !Intrinsics.areEqual(transform.scaleY, this.scaleY) || !Intrinsics.areEqual(transform.translateX, this.translateX) || !Intrinsics.areEqual(transform.translateY, this.translateY)) {
            return false;
        }
        return true;
    }

    public Transform(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.rotate = str;
        this.rotateX = str2;
        this.rotateY = str3;
        this.scaleX = str4;
        this.scaleY = str5;
        this.translateX = str6;
        this.translateY = str7;
    }
}
