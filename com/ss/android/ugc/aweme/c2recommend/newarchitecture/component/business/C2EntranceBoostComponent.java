package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B8J;
import X.C1BIY;
import X.C1BN0;
import X.C383050EtI;
import X.InterfaceC1234520i7b;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntranceBoostExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewBoostExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2EntranceBoostComponent extends C1B8J {
    public final String b = "C2EntranceBoostComponent";
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 287));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 286));

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C2OtherEntranceViewModel c2OtherEntranceViewModel;
        MutableLiveData<C1BIY> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        if (C2EntranceBoostExp.LIZ()) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.1BH5
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (Intrinsics.areEqual(tabId, "homepage_hot") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_square")) {
                            C2206971BJc.LIZ();
                        } else {
                            if (!Intrinsics.areEqual(tabId, "homepage_square") || !Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot")) {
                                return;
                            }
                            C2206971BJc.LIZ();
                        }
                    }
                }, "homepage_hot_container");
            }
            if (C2RecommendFeedNewEntryExp.LJII() && (c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.d.getValue()) != null && (mutableLiveData = c2OtherEntranceViewModel.a) != null) {
                mutableLiveData.observe(LJIILIIL().getFragment().getViewLifecycleOwner(), new C383050EtI(AFLambdaS405S0000000_46.get$arr$(102)));
            }
        }
        if (C2PreviewBoostExp.LIZ()) {
            LifecycleOwnerKt.getLifecycleScope(LJIILIIL().getFragment()).launchWhenCreated(new C2EntranceBoostComponent$onViewCreated$3(this, null));
        }
    }
}
