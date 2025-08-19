package com.lynx.tasm.behavior.ui;

import android.graphics.Color;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableArray;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class ShadowData {
    public float blurRadius;
    public float blurRenderRadiusExtent;
    public int color;
    public float offsetX;
    public float offsetY;
    public int option;
    public float spreadRadius;

    public ShadowData() {
    }

    public boolean isInset() {
        if (this.option == 1) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int iFloatToIntBits;
        int iFloatToIntBits2;
        int iFloatToIntBits3;
        int iFloatToIntBits4;
        int i = ((this.option * 31) + this.color) * 31;
        float f = this.offsetX;
        int iFloatToIntBits5 = 0;
        if (f != 0.0f) {
            iFloatToIntBits = Float.floatToIntBits(f);
        } else {
            iFloatToIntBits = 0;
        }
        int i2 = (i + iFloatToIntBits) * 31;
        float f2 = this.offsetY;
        if (f2 != 0.0f) {
            iFloatToIntBits2 = Float.floatToIntBits(f2);
        } else {
            iFloatToIntBits2 = 0;
        }
        int i3 = (i2 + iFloatToIntBits2) * 31;
        float f3 = this.blurRadius;
        if (f3 != 0.0f) {
            iFloatToIntBits3 = Float.floatToIntBits(f3);
        } else {
            iFloatToIntBits3 = 0;
        }
        int i4 = (i3 + iFloatToIntBits3) * 31;
        float f4 = this.spreadRadius;
        if (f4 != 0.0f) {
            iFloatToIntBits4 = Float.floatToIntBits(f4);
        } else {
            iFloatToIntBits4 = 0;
        }
        int i5 = (i4 + iFloatToIntBits4) * 31;
        float f5 = this.blurRenderRadiusExtent;
        if (f5 != 0.0f) {
            iFloatToIntBits5 = Float.floatToIntBits(f5);
        }
        return i5 + iFloatToIntBits5;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShadowData: Color: red ");
        sb.append(Color.red(this.color));
        sb.append(" green: ");
        sb.append(Color.green(this.color));
        sb.append(" blue: ");
        sb.append(Color.blue(Color.blue(this.color)));
        sb.append(" OffsetX: ");
        sb.append(this.offsetX);
        sb.append(" offsetY: ");
        sb.append(this.offsetY);
        sb.append(" blurRadius: ");
        sb.append(this.blurRadius);
        sb.append(" spreadRadius: ");
        sb.append(this.spreadRadius);
        sb.append("option: ");
        sb.append(this.option);
        return StringBuilderCache.release(sb);
    }

    public ShadowData(ShadowData shadowData) {
        this.color = shadowData.color;
        this.offsetX = shadowData.offsetX;
        this.offsetY = shadowData.offsetY;
        this.blurRadius = shadowData.blurRadius;
        this.spreadRadius = shadowData.spreadRadius;
        this.blurRenderRadiusExtent = shadowData.blurRenderRadiusExtent;
        this.option = shadowData.option;
    }

    public static boolean checkIsValidShadowData(ShadowData shadowData) {
        if ((shadowData.offsetX != 0.0f || shadowData.offsetY != 0.0f || shadowData.blurRadius != 0.0f || shadowData.spreadRadius != 0.0f) && Color.alpha(shadowData.color) != 0 && shadowData.blurRadius >= 0.0f) {
            return true;
        }
        return false;
    }

    public static List<ShadowData> parseShadow(ReadableArray readableArray) {
        if (readableArray != null && readableArray.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < readableArray.size(); i++) {
                ReadableArray array = readableArray.getArray(i);
                ShadowData shadowData = new ShadowData();
                shadowData.offsetX = (float) array.getDouble(0);
                shadowData.offsetY = (float) array.getDouble(1);
                float f = (float) array.getDouble(2);
                shadowData.blurRadius = f;
                shadowData.blurRenderRadiusExtent = f * 1.25f;
                shadowData.spreadRadius = (float) array.getDouble(3);
                shadowData.option = array.getInt(4);
                shadowData.color = (int) array.getLong(5);
                if (checkIsValidShadowData(shadowData)) {
                    arrayList.add(shadowData);
                }
            }
            return arrayList;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShadowData shadowData = (ShadowData) obj;
        if (this.color == shadowData.color && Float.compare(shadowData.offsetX, this.offsetX) == 0 && Float.compare(shadowData.offsetY, this.offsetY) == 0 && Float.compare(shadowData.blurRadius, this.blurRadius) == 0 && Float.compare(shadowData.spreadRadius, this.spreadRadius) == 0 && Float.compare(shadowData.blurRenderRadiusExtent, this.blurRenderRadiusExtent) == 0 && this.option == shadowData.option) {
            return true;
        }
        return false;
    }
}
