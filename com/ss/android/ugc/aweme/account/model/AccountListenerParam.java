package com.ss.android.ugc.aweme.account.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountListenerParam {
    public final AccountListenerWorkType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountListenerParam:%s", this.LIZ);
    }

    public AccountListenerParam(AccountListenerWorkType workType) {
        Intrinsics.checkNotNullParameter(workType, "workType");
        this.LIZ = workType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountListenerParam)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((AccountListenerParam) obj).LIZ}, new Object[]{this.LIZ});
    }
}
