package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C0ME3;
import X.C1229730hzs;
import X.C1B8J;
import X.InterfaceC551120Lch;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.feed.viewmodel.InitFetchAction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class C2FirstFetchDelayToOnEnterComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 288));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 290));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 289));
    public boolean e;

    public final void LJJIIJZLJL(boolean z) {
        C2ComposerImpl c2ComposerImpl;
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJI;
        if (!this.e) {
            this.e = true;
            ((C2FeedComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).LJJIIJZLJL();
            if (z) {
                C0ME3 c0me3LJIILIIL = LJIILIIL();
                InitFetchAction initFetchAction = null;
                if ((c0me3LJIILIIL instanceof C2ComposerImpl) && (c2ComposerImpl = (C2ComposerImpl) c0me3LJIILIIL) != null && (c2FeedAbsFlowLJI = c2ComposerImpl.LJI()) != null) {
                    initFetchAction = c2FeedAbsFlowLJI.z;
                }
                if (initFetchAction == InitFetchAction.RefreshByCacheReq) {
                    ((C2FeedComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).v = false;
                }
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        InitFetchAction initFetchAction;
        C2ComposerImpl c2ComposerImpl;
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJI;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!Intrinsics.areEqual(((MobComponent) this.c.getValue()).f.LIZIZ, EnterMethod.IDLE_PRE_CREATE.getMethod())) {
            LJJIIJZLJL(false);
            return;
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        if ((c0me3LJIILIIL instanceof C2ComposerImpl) && (c2ComposerImpl = (C2ComposerImpl) c0me3LJIILIIL) != null && (c2FeedAbsFlowLJI = c2ComposerImpl.LJI()) != null) {
            initFetchAction = c2FeedAbsFlowLJI.z;
        } else {
            initFetchAction = null;
        }
        if (initFetchAction == InitFetchAction.RefreshByCacheReq) {
            ((C2FeedComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).v = true;
        }
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 155));
        LifecycleOwnerKt.getLifecycleScope(LJIILIIL().getFragment()).launchWhenCreated(new C2FirstFetchDelayToOnEnterComponent$onViewCreated$2(this, null));
    }
}
