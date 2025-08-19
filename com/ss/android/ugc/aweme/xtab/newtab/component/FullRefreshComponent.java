package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.AbstractC933230aHe;
import X.C1178004cR;
import X.C374220Ef3;
import X.C933160aHX;
import X.C933440aHz;
import X.InterfaceC202449143g;
import X.InterfaceC931920aFX;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes16.dex */
public final class FullRefreshComponent extends AbstractC933230aHe {
    public final String c;
    public DoubleBallSwipeRefreshLayout d;
    public InterfaceC202449143g e;

    @Override // X.AbstractC933230aHe
    public final void LJFF(boolean z) {
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILL(InterfaceC202449143g interfaceC202449143g) {
        this.e = interfaceC202449143g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullRefreshComponent(InterfaceC931920aFX liveTabChannelContext) {
        super(liveTabChannelContext);
        Intrinsics.checkNotNullParameter(liveTabChannelContext, "liveTabChannelContext");
        this.c = "FullRefreshComponent";
    }

    @Override // X.AbstractC933230aHe
    public final boolean LJIIZILJ(boolean z) {
        RefreshMethod refreshMethod;
        C933440aHz c933440aHzLIZJ = LIZJ();
        if (c933440aHzLIZJ != null) {
            if (z) {
                refreshMethod = RefreshMethod.REFRESH_NAV;
            } else {
                refreshMethod = RefreshMethod.MANUAL;
            }
            c933440aHzLIZJ.dl1(refreshMethod);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC933230aHe
    public final void LJIILJJIL(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e1x);
        this.d = doubleBallSwipeRefreshLayout;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setOnSwipeChangeListener(this.e);
            doubleBallSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0aHW
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    C933440aHz c933440aHzLIZJ = this.a.LIZJ();
                    if (c933440aHzLIZJ != null) {
                        c933440aHzLIZJ.dl1(RefreshMethod.MANUAL);
                    }
                }
            });
            C933440aHz c933440aHzLIZJ = LIZJ();
            if (c933440aHzLIZJ != null) {
                C374220Ef3.LIZ(c933440aHzLIZJ, LJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.FullRefreshComponent$onViewCreated$1$2
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return Boolean.valueOf(((C933160aHX) obj).LIZ);
                    }
                }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.xtab.newtab.component.FullRefreshComponent$onViewCreated$1$3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C933160aHX) obj).LJIIJ;
                    }
                }, new FullRefreshComponent$onViewCreated$1$4(this, null));
            }
        }
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.k) != null) {
            mutableLiveData.observe(LJ(), new C1178004cR(new ALambdaS906S0100000_22(this, 686)));
        }
    }
}
