package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes;

import X.C0R66;
import X.C1G59;
import X.C718060RzN;
import X.C723160SId;
import X.C723200SIh;
import X.C723210SIi;
import X.C723220SIj;
import X.C723230SIk;
import X.InterfaceC724620SNt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.bottom.DefaultBottomPanel;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes10.dex */
public final class BottomBarScene extends UIScene<C723200SIh, C723160SId> {
    public DefaultBottomPanel a;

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
    public final void onDestroyView() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onDestroyView();
        Lifecycle lifecycle = getLifecycle();
        DefaultBottomPanel defaultBottomPanel = this.a;
        if (defaultBottomPanel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomPanel");
            defaultBottomPanel = null;
        }
        lifecycle.removeObserver(defaultBottomPanel);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onActivityCreated(bundle);
        DefaultBottomPanel defaultBottomPanel = new DefaultBottomPanel(SceneExtensionsKt.LJ(this), C0R66.LJIIIZ(this, SceneExtensionsKt.LJ(this)), new ALambdaS901S0100000_17(this, 300));
        C723230SIk c723230SIk = new C723230SIk();
        c723230SIk.LIZIZ = true;
        InterfaceC724620SNt functionBarConfig = (InterfaceC724620SNt) getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarScene$createBottomBar$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C723200SIh) obj).LIZ;
            }
        }).getValue();
        Intrinsics.checkNotNullParameter(functionBarConfig, "functionBarConfig");
        c723230SIk.LIZ = functionBarConfig;
        defaultBottomPanel.LJFF(new C723220SIj(c723230SIk));
        getLifecycle().addObserver(defaultBottomPanel);
        defaultBottomPanel.LJI();
        this.a = defaultBottomPanel;
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        C723210SIi.LIZ().LIZ().getClass();
        Function1<DefaultBottomPanel, Unit> function1 = getUiActions().LIZ;
        DefaultBottomPanel defaultBottomPanel2 = this.a;
        if (defaultBottomPanel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomPanel");
            defaultBottomPanel2 = null;
        }
        function1.invoke(defaultBottomPanel2);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C723200SIh) obj).LIZIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 302), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C723200SIh) obj).LIZJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 303), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C723200SIh) obj).LIZLLL;
            }
        }, null, new ALambdaS901S0100000_17(this, 304), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarScene.onActivityCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C723200SIh) obj).LJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 305), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarScene.onActivityCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C723200SIh) obj).LJFF;
            }
        }, null, new ALambdaS901S0100000_17(this, 301), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ed0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
