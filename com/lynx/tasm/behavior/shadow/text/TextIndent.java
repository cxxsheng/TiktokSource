package com.lynx.tasm.behavior.shadow.text;

import com.lynx.react.bridge.ReadableArray;

/* loaded from: classes46.dex */
public class TextIndent {
    public final int mType;
    public final float mValue;

    public int hashCode() {
        return (this.mType * 31) + Float.floatToIntBits(this.mValue);
    }

    public float getValue(float f) {
        if (this.mType == 0) {
            return this.mValue;
        }
        return f * this.mValue;
    }

    public TextIndent(ReadableArray readableArray) {
        this.mValue = (float) readableArray.getDouble(0);
        this.mType = readableArray.getInt(1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TextIndent textIndent = (TextIndent) obj;
        if (this.mValue == textIndent.mValue && this.mType == textIndent.mType) {
            return true;
        }
        return false;
    }
}
