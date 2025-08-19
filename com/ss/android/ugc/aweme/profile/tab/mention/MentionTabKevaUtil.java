package com.ss.android.ugc.aweme.profile.tab.mention;

import X.C0W0E;
import X.C855730Xaq;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class MentionTabKevaUtil implements C0W0E {
    public static final MentionTabKevaUtil LIZ = new MentionTabKevaUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(588));

    @Override // X.C0W0E
    public final boolean LIZIZ() {
        if (C855730Xaq.LIZJ.LIZ(0, "mentioned_list_show") != 1) {
            return false;
        }
        return true;
    }

    @Override // X.C0W0E
    public final int LIZJ() {
        return C855730Xaq.LIZJ.LIZ(0, "mentioned_list_show");
    }

    @Override // X.C0W0E
    public final void LIZ(int i) {
        C855730Xaq.LIZJ.LIZLLL(i, "mentioned_list_show");
    }
}
