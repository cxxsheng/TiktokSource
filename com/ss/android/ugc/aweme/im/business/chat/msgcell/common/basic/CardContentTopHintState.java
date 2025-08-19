package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CardContentTopHintState extends C05I4 {
    public final boolean isSelf;
    public final boolean show;
    public final String text;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show), Boolean.valueOf(this.isSelf), this.text};
    }

    public final CardContentTopHintState copy(boolean z, boolean z2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new CardContentTopHintState(z, z2, text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CardContentTopHintState) {
            return CheckNpe.checkEqual(((CardContentTopHintState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CardContentTopHintState:%s,%s,%s", getObjects());
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isSelf() {
        return this.isSelf;
    }

    public CardContentTopHintState() {
        this(false, false, "");
    }

    public CardContentTopHintState(boolean z, boolean z2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.show = z;
        this.isSelf = z2;
        this.text = text;
    }
}
