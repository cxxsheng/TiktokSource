package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes;

import X.C058V;
import X.C724960SPb;
import X.C725070SPm;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes10.dex */
public final class BottomBarSceneV2 extends UIScene<C725070SPm, C724960SPb> {
    public static final Lazy<Integer> k = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(255));
    public static final Lazy<Integer> l = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(256));
    public View a;
    public ImageView b;
    public RecyclerView c;
    public C058V d;
    public int e;
    public int h;
    public int f = (int) DuxUnitExtensionKt.dp2px(4.0f);
    public int g = (int) DuxUnitExtensionKt.dp2px(4.0f);
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 408));
    public final Lazy j = LazyKt__LazyJVMKt.lazy((BottomBarSceneV2$isPad$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarSceneV2$isPad$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(IPadUIService.LIZ.getInstance().isPad());
        }
    });

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarSceneV2.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C725070SPm) obj).LIZIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 306), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.BottomBarSceneV2.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C725070SPm) obj).LIZLLL);
            }
        }, null, new ALambdaS901S0100000_17(this, 307), 2, null);
        getUiActions().LIZ.invoke();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ed2, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.av__res_0x7f0a0a11);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b47);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setItemAnimator(null);
        Context sceneContext = getSceneContext();
        if (sceneContext != null) {
            this.d = new C058V(sceneContext);
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            C058V c058v = this.d;
            if (c058v == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                c058v = null;
            }
            recyclerView3.setAdapter(c058v);
            RecyclerView recyclerView4 = this.c;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView2 = recyclerView4;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(sceneContext, 0, false));
        }
        return viewGroup;
    }
}
