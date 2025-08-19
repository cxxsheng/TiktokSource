package com.ss.android.ugc.aweme.im.feedguide;

import X.C1854690yFs;
import X.C1855070yGU;
import X.C1855640yHP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FastShareTarget {
    public final IMContact LIZ;
    public final ChatRelation LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public /* synthetic */ FastShareTarget() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FastShareTarget)) {
            return false;
        }
        FastShareTarget fastShareTarget = (FastShareTarget) obj;
        return Intrinsics.areEqual(this.LIZ, fastShareTarget.LIZ) && Intrinsics.areEqual(this.LIZIZ, fastShareTarget.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ChatRelation chatRelation = this.LIZIZ;
        return iHashCode + (chatRelation == null ? 0 : chatRelation.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FastShareTarget(imContact=");
        sb.append(this.LIZ);
        sb.append(", incentiveRelation=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZJ() {
        ChatRelation chatRelation;
        Boolean boolLIZIZ = LIZIZ();
        if (boolLIZIZ == null || !boolLIZIZ.booleanValue() || (chatRelation = this.LIZIZ) == null) {
            return null;
        }
        return Boolean.valueOf(C1855640yHP.LJFF(chatRelation));
    }

    public final AppImageUri LIZ() {
        C1854690yFs uIConfig;
        String strLJIILJJIL;
        C1854690yFs uIConfig2;
        String strLIZLLL;
        if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            if ((this.LIZIZ == null && !C1855070yGU.LIZIZ.LIZJ().LJIIJ(this.LIZ)) || (uIConfig2 = C1855070yGU.LIZIZ.LJI().getUIConfig()) == null || (strLIZLLL = uIConfig2.LIZLLL()) == null) {
                return null;
            }
            return AppImageUri.parse(strLIZLLL);
        }
        if (this.LIZIZ == null || (uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig()) == null || (strLJIILJJIL = uIConfig.LJIILJJIL()) == null) {
            return null;
        }
        return AppImageUri.parse(strLJIILJJIL);
    }

    public final Boolean LIZIZ() {
        if (((Boolean) this.LIZJ.getValue()).booleanValue()) {
            boolean zLIZLLL = false;
            if (((Boolean) this.LIZLLL.getValue()).booleanValue()) {
                ChatRelation chatRelation = this.LIZIZ;
                if ((chatRelation != null && C1855640yHP.LIZLLL(chatRelation)) || C1855070yGU.LIZIZ.LIZJ().LJIIJ(this.LIZ)) {
                    zLIZLLL = true;
                }
            } else {
                ChatRelation chatRelation2 = this.LIZIZ;
                if (chatRelation2 != null) {
                    zLIZLLL = C1855640yHP.LIZLLL(chatRelation2);
                }
            }
            return Boolean.valueOf(zLIZLLL);
        }
        return null;
    }

    public FastShareTarget(IMContact imContact, ChatRelation chatRelation) {
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        this.LIZ = imContact;
        this.LIZIZ = chatRelation;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(342));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 301));
    }
}
