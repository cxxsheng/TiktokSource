package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIDoubleTagState extends C05I4 {
    public final boolean show;
    public final String text;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show), this.text};
    }

    public final AIDoubleTagState copy(boolean z, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new AIDoubleTagState(z, text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AIDoubleTagState) {
            return CheckNpe.checkEqual(((AIDoubleTagState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AIDoubleTagState:%s,%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getText() {
        return this.text;
    }

    public AIDoubleTagState() {
        this(false, "");
    }

    public AIDoubleTagState(boolean z, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.show = z;
        this.text = text;
    }
}
