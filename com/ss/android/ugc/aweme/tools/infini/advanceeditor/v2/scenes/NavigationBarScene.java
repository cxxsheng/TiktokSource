package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes;

import X.C1373670lk2;
import X.C1G59;
import X.C675660QVl;
import X.C675670QVm;
import X.C718060RzN;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes9.dex */
public final class NavigationBarScene extends UIScene<C675660QVl, C675670QVm> {
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onDestroyView();
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onPause();
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onResume();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStart();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStop();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id._8t_res_0x7f0a05c4);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        C1373670lk2.LIZLLL(viewRequireViewById, new ALambdaS847S0100000_16(this, 983));
        View viewRequireViewById2 = requireViewById(R.id._8u_res_0x7f0a05c5);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        C1373670lk2.LIZLLL(viewRequireViewById2, new ALambdaS847S0100000_16(this, 984));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.NavigationBarScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C675660QVl) obj).LIZ);
            }
        }, null, new ALambdaS900S0100000_16(this, 994), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.NavigationBarScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C675660QVl) obj).LIZIZ);
            }
        }, null, new ALambdaS900S0100000_16(this, 995), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.NavigationBarScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C675660QVl) obj).LIZJ);
            }
        }, null, new ALambdaS886S0100000_2(this, 392), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.NavigationBarScene.onActivityCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C675660QVl) obj).LJ);
            }
        }, null, new ALambdaS886S0100000_2(this, 393), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.NavigationBarScene.onActivityCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C675660QVl) obj).LIZLLL);
            }
        }, null, new ALambdaS900S0100000_16(this, 993), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ed7, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
