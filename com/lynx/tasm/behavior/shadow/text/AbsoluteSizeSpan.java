package com.lynx.tasm.behavior.shadow.text;

/* loaded from: classes46.dex */
public class AbsoluteSizeSpan extends android.text.style.AbsoluteSizeSpan {
    public int hashCode() {
        return ((getDip() ? 1 : 0) * 31) + getSize();
    }

    public AbsoluteSizeSpan(int i) {
        super(i);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbsoluteSizeSpan)) {
            return false;
        }
        android.text.style.AbsoluteSizeSpan absoluteSizeSpan = (android.text.style.AbsoluteSizeSpan) obj;
        if (absoluteSizeSpan.getDip() != getDip() || absoluteSizeSpan.getSize() != getSize()) {
            return false;
        }
        return true;
    }

    public AbsoluteSizeSpan(int i, boolean z) {
        super(i, z);
    }
}
