package com.bytedance.ies.ugc.aweme.photos.detail.flow.utils;

import X.C08MU;
import X.C1072130dtg;
import X.C1075030dyM;
import X.C2274108oq;
import Y.ACListenerS18S0200000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class SingleClickChecker {
    public ChainLifecycleOwner LIZIZ;
    public C08MU LIZJ;
    public OwnerViewModelLazy LIZLLL;
    public final HashSet<View> LIZ = new HashSet<>();
    public final HashMap<View, Runnable> LJ = new HashMap<>();

    public final void LIZIZ() {
        for (Map.Entry<View, Runnable> entry : this.LJ.entrySet()) {
            TimonTransmit.android_view_View_removeCallbacks(entry.getKey(), entry.getValue());
        }
        this.LJ.clear();
    }

    public final void LIZJ(C08MU subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.LIZIZ = subscriber.getOwner();
        this.LIZJ = subscriber;
        this.LIZLLL = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1075030dyM.class), new ALambdaS835S0100000_4(this, 84), AFLambdaS300S0000000_4.get$arr$(119));
    }

    public final void LIZ(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            this.LIZ.add(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(view, this, 59));
        }
        OwnerViewModelLazy ownerViewModelLazy = this.LIZLLL;
        ChainLifecycleOwner chainLifecycleOwner = null;
        if (ownerViewModelLazy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardPhotosVMLazy");
            ownerViewModelLazy = null;
        }
        C1072130dtg<Object> c1072130dtg = ((C1075030dyM) ownerViewModelLazy.getValue()).n;
        ChainLifecycleOwner chainLifecycleOwner2 = this.LIZIZ;
        if (chainLifecycleOwner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
        } else {
            chainLifecycleOwner = chainLifecycleOwner2;
        }
        c1072130dtg.LJFF(chainLifecycleOwner, new C2274108oq(new ALambdaS888S0100000_4(this, 99)));
    }
}
