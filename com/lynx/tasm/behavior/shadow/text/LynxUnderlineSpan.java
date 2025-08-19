package com.lynx.tasm.behavior.shadow.text;

import android.text.style.UnderlineSpan;

/* loaded from: classes46.dex */
public class LynxUnderlineSpan extends UnderlineSpan {
    public int hashCode() {
        return getSpanTypeId() * 31;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && getSpanTypeId() == ((UnderlineSpan) obj).getSpanTypeId()) {
            return true;
        }
        return false;
    }
}
