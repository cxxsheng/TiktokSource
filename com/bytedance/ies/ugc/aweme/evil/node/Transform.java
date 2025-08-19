package com.bytedance.ies.ugc.aweme.evil.node;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class Transform {
    public final String rotate;
    public final String rotateX;
    public final String rotateY;
    public final String scaleX;
    public final String scaleY;
    public final String translateX;
    public final String translateY;

    private Object[] getObjects() {
        return new Object[]{this.rotate, this.rotateX, this.rotateY, this.scaleX, this.scaleY, this.translateX, this.translateY};
    }

    public final Transform copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new Transform(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Transform) {
            return CheckNpe.checkEqual(((Transform) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Transform:%s,%s,%s,%s,%s,%s,%s", getObjects());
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
