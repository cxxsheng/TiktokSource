package com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui;

import X.C1368140lb7;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class InfiniTemplateLoadingScene extends UIScene<C1368140lb7, Object> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1004));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1005));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1003));

    public final View LLJJIJIIJIL() {
        return (View) this.c.getValue();
    }

    public final ProgressBar LLJJIJIL() {
        return (ProgressBar) this.b.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1368140lb7) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 927), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1368140lb7) obj).LIZIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 928), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1368140lb7) obj).LIZJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 929), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1368140lb7) obj).LIZLLL;
            }
        }, null, new ALambdaS913S0100000_29(this, 930), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1d38, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
