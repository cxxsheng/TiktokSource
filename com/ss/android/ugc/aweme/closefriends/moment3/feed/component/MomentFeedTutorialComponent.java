package com.ss.android.ugc.aweme.closefriends.moment3.feed.component;

import X.C1401140mSL;
import X.C1402880mV9;
import X.C852303Eo;
import X.C982903m4;
import X.InterfaceC1400690mRc;
import X.InterfaceC1401160mSN;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.MomentPageLoadMoreStatus;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFeedTutorialComponent extends MomentBaseFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MomentFeedTutorialComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedTutorialComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent
    public final void LJL(LifecycleOwner lifecycleOwner) {
        C982903m4<InterfaceC1400690mRc> c982903m4Ek0;
        C982903m4<MomentPageLoadMoreStatus> c982903m4Zh;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LJIILIIL().ds().observe(lifecycleOwner, new C852303Eo(new ALambdaS913S0100000_29(this, 152)));
        C1402880mV9 c1402880mV9LJJLI = LJJLI();
        if (c1402880mV9LJJLI != null && (c982903m4Zh = c1402880mV9LJJLI.Zh()) != null) {
            c982903m4Zh.observe(lifecycleOwner, new C852303Eo(new ALambdaS913S0100000_29(this, 153)));
        }
        C1402880mV9 c1402880mV9LJJLI2 = LJJLI();
        if (c1402880mV9LJJLI2 != null && (c982903m4Ek0 = c1402880mV9LJJLI2.Ek0()) != null) {
            c982903m4Ek0.observe(lifecycleOwner, new C852303Eo(new ALambdaS913S0100000_29(this, 154)));
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentBaseFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Lifecycle lifecycle;
        super.onViewCreated(view, bundle);
        LifecycleOwner lifecycleOwner = LIZLLL().lifecycleOwner();
        InterfaceC1401160mSN interfaceC1401160mSN = new InterfaceC1401160mSN() { // from class: X.0mVB
            @Override // X.InterfaceC1401160mSN
            public final String LIZIZ() {
                return this.LIZ.LJIIJ().getEnterFrom();
            }

            @Override // X.InterfaceC1401160mSN
            public final boolean LIZ() {
                MomentPageLoadMoreStatus value;
                C982903m4<MomentPageLoadMoreStatus> c982903m4Zh;
                C1402880mV9 c1402880mV9LJJLI = this.LIZ.LJJLI();
                if (c1402880mV9LJJLI != null && (c982903m4Zh = c1402880mV9LJJLI.Zh()) != null) {
                    value = c982903m4Zh.getValue();
                } else {
                    value = null;
                }
                if (value == MomentPageLoadMoreStatus.LOADING_FINISH) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1401160mSN
            public final int LIZJ() {
                if (this.LIZ.LJIILIIL().d41().getValue() != MomentPageFloorFloorType.FEED) {
                    return -1;
                }
                return this.LIZ.a.feedViewPagerContext().LJIIIIZZ();
            }
        };
        if (!C1401140mSL.LJFF) {
            C1401140mSL.LJFF = true;
            C1401140mSL.LIZJ = interfaceC1401160mSN;
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0mSM
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        if (C1401140mSL.LJFF) {
                            C1401140mSL.LJFF = false;
                            C1401140mSL.LIZJ = null;
                            ((LinkedHashMap) C1401140mSL.LIZIZ).clear();
                            C1401140mSL.LIZLLL = null;
                        }
                    }
                });
            }
        }
    }
}
