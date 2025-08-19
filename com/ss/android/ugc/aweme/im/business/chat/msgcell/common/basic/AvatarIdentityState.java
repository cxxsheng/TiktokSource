package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class AvatarIdentityState extends C05I4 {
    public final boolean showAiIcon;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.showAiIcon)};
    }

    public final AvatarIdentityState copy(boolean z) {
        return new AvatarIdentityState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AvatarIdentityState) {
            return CheckNpe.checkEqual(((AvatarIdentityState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AvatarIdentityState:%s", getObjects());
    }

    public final boolean getShowAiIcon() {
        return this.showAiIcon;
    }

    public AvatarIdentityState() {
        this(false);
    }

    public AvatarIdentityState(boolean z) {
        this.showAiIcon = z;
    }
}
