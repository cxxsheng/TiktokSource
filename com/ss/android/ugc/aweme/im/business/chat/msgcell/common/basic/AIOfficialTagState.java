package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIOfficialTagState extends C05I4 {
    public final boolean show;
    public final String text;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show), this.text};
    }

    public final AIOfficialTagState copy(boolean z, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new AIOfficialTagState(z, text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AIOfficialTagState) {
            return CheckNpe.checkEqual(((AIOfficialTagState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AIOfficialTagState:%s,%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getText() {
        return this.text;
    }

    public AIOfficialTagState() {
        this(false, "");
    }

    public AIOfficialTagState(boolean z, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.show = z;
        this.text = text;
    }
}
