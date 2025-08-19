package com.ss.android.ugc.aweme.recuser.core.item.bean;

import X.C100K;
import X.C1918590zuw;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserUser extends User implements C100K {
    public static final C1918590zuw Companion = new C1918590zuw();
    public int imprOrder = -1;

    public final int getImprOrder() {
        return this.imprOrder;
    }

    @Override // X.C100K
    public String id() {
        String uid = getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public final void setImprOrder(int i) {
        this.imprOrder = i;
    }

    @Override // X.C100K
    public boolean areContentsTheSame(C100K other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof RecUserUser) && Intrinsics.areEqual(this, other)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C100K
    public boolean areItemTheSame(C100K other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof RecUserUser) && Intrinsics.areEqual(getUid(), ((User) other).getUid())) {
            return true;
        }
        return false;
    }
}
