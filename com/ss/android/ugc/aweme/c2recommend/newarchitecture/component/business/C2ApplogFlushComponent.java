package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B8J;
import X.C1BN0;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import android.view.View;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2ApplogFlushExp;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.C2ApplogFlushComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class C2ApplogFlushComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(176));
    public final String c = "last_enter_flush";
    public final String d = "last_exit_flush";

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0lwg
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                        if (C2ApplogFlushExp.LIZ().getEnable() && C2ApplogFlushExp.LIZ().getEnableExit()) {
                            C2ApplogFlushComponent c2ApplogFlushComponent = this.a;
                            long j = ((Keva) c2ApplogFlushComponent.b.getValue()).getLong(c2ApplogFlushComponent.d, 0L);
                            float f = 60;
                            if (System.currentTimeMillis() - j > C2ApplogFlushExp.LIZ().getExitFreqLimit() * 1000 * f * f) {
                                C19841512dO.LIZ();
                                C2ApplogFlushComponent c2ApplogFlushComponent2 = this.a;
                                ((Keva) c2ApplogFlushComponent2.b.getValue()).storeLong(c2ApplogFlushComponent2.d, System.currentTimeMillis());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot") || !C2ApplogFlushExp.LIZ().getEnable() || !C2ApplogFlushExp.LIZ().getEnableEnter()) {
                        return;
                    }
                    C2ApplogFlushComponent c2ApplogFlushComponent3 = this.a;
                    long j2 = ((Keva) c2ApplogFlushComponent3.b.getValue()).getLong(c2ApplogFlushComponent3.c, 0L);
                    float f2 = 60;
                    if (System.currentTimeMillis() - j2 <= C2ApplogFlushExp.LIZ().getEnterFreqLimit() * 1000 * f2 * f2) {
                        return;
                    }
                    C19841512dO.LIZ();
                    C2ApplogFlushComponent c2ApplogFlushComponent4 = this.a;
                    ((Keva) c2ApplogFlushComponent4.b.getValue()).storeLong(c2ApplogFlushComponent4.c, System.currentTimeMillis());
                }
            }, "homepage_hot_container");
        }
    }
}
