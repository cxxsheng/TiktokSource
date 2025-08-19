package com.ss.android.ugc.aweme.story.newinteract;

import X.C2276541Dwv;
import X.C689040Qtf;
import X.C693100R0n;
import X.C817760Vvn;
import X.InterfaceC680210QfQ;
import Y.AObjectS350S0200000_16;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class RecordHandsFreeScene extends UIScene<RecordHandsFreeState, C693100R0n> implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C689040Qtf<Pair<Boolean, Boolean>> b;
    public final int c;
    public final int d;
    public final int e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public RecordHandsFreeScene(ObjectContainer diContainer, C689040Qtf<Pair<Boolean, Boolean>> relayoutEvent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(relayoutEvent, "relayoutEvent");
        this.a = diContainer;
        this.b = relayoutEvent;
        this.c = C2276541Dwv.LIZIZ();
        this.d = C2276541Dwv.LIZJ();
        this.e = C2276541Dwv.LIZ();
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final View viewRequireViewById = requireViewById(R.id.khl);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        View viewRequireViewById2 = requireViewById(R.id.khk);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        viewRequireViewById.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f113857));
        View viewRequireViewById3 = requireViewById(R.id._02__res_0x7f0ab012);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.b.observe(this, new AObjectS350S0200000_16(viewRequireViewById3, this, 55));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.story.newinteract.RecordHandsFreeScene.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((RecordHandsFreeState) obj).getTouchingArea());
            }
        }, null, new ALambdaS489S0200000_16(viewRequireViewById2, this, 305), 2, null);
        TimonTransmit.android_view_View_post(viewRequireViewById, new Runnable() { // from class: X.0R0m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.getUiActions().LIZ.invoke(viewRequireViewById);
            }
        });
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater p0, ViewGroup p1, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(p0, R.layout.__res_0x7f0d2e8c, p1, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
