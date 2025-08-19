package com.lynx.tasm.utils;

/* loaded from: classes32.dex */
public class SizeValue {
    public Type type;
    public float value;

    public enum Type {
        UNKNOWN,
        PERCENTAGE,
        DEVICE_PX
    }

    public SizeValue() {
        this.type = Type.UNKNOWN;
    }

    public float convertToDevicePx(float f) {
        Type type = this.type;
        if (type == Type.PERCENTAGE) {
            return this.value * f;
        }
        if (type == Type.DEVICE_PX) {
            return this.value;
        }
        return 0.0f;
    }

    public static SizeValue fromCSSString(String str) {
        int length;
        if (str != null && (length = str.length()) > 1) {
            if (str.endsWith("%")) {
                return new SizeValue(Type.PERCENTAGE, UnitUtils.toPx(str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            if (length > 2 && str.endsWith("px")) {
                return new SizeValue(Type.DEVICE_PX, UnitUtils.toPx(str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
            }
            return null;
        }
        return null;
    }

    public SizeValue(Type type, float f) {
        this.type = type;
        this.value = f;
    }
}
