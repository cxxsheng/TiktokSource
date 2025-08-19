package com.ss.android.ugc.aweme.tools.infini.imageadjust;

import X.C05U6;
import X.C1431405cD;
import X.C1AOY;
import X.C2182831AOg;
import X.C2182931AOq;
import X.C2182961AOt;
import X.C679490QeG;
import X.C695920RBj;
import X.C762300ToX;
import X.InterfaceC2182861AOj;
import X.InterfaceC2271008oL;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS82S0100000_46;
import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.adjust.ui.ImageAdjustmentView;
import com.ss.android.ugc.aweme.adjust.ui.ImageCutRatioChooseAdapter;
import com.ss.android.ugc.aweme.editframe.InfiniRecordPreloadEditPageViews;
import com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniImageAdjustScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes42.dex */
public final class InfiniImageAdjustScene extends UIScene<C762300ToX, C2182831AOg> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 992));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 991));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1045));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 994));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 993));
    public final C1AOY f;
    public float g;
    public final ImageCutRatioChooseAdapter h;
    public int i;

    public final InfiniPinchImageView LLJJIJIIJIL() {
        return (InfiniPinchImageView) this.d.getValue();
    }

    public InfiniImageAdjustScene() {
        C1AOY c1aoy = new C1AOY();
        this.f = c1aoy;
        this.g = -1.0f;
        this.h = new ImageCutRatioChooseAdapter(new ALambdaS982S0100000_46(this, 140), c1aoy.LIZ);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // com.bytedance.scene.Scene
    public final void onVisibleChanged(boolean z) {
        super.onVisibleChanged(z);
        if (!z) {
            InfiniPinchImageView infiniPinchImageViewLLJJIJIIJIL = LLJJIJIIJIL();
            infiniPinchImageViewLLJJIJIIJIL.l.set(0.0f, 0.0f);
            C2182961AOt c2182961AOt = infiniPinchImageViewLLJJIJIIJIL.o;
            if (c2182961AOt != null) {
                c2182961AOt.cancel();
            }
            C2182931AOq c2182931AOq = infiniPinchImageViewLLJJIJIIJIL.p;
            if (c2182931AOq != null) {
                c2182931AOq.cancel();
            }
            infiniPinchImageViewLLJJIJIIJIL.i.set(new Matrix());
            infiniPinchImageViewLLJJIJIIJIL.b = null;
            infiniPinchImageViewLLJJIJIIJIL.setImageBitmap(null);
            infiniPinchImageViewLLJJIJIIJIL.k = true;
            infiniPinchImageViewLLJJIJIIJIL.invalidate();
            this.h.LJJIJIIJIL(0);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.b.getValue(), new ACListenerS53S0100000_16(this, 125));
        C05U6.LIZ((View) this.a.getValue());
        C05U6.LIZ((View) this.b.getValue());
        ((RecyclerView) this.c.getValue()).setAdapter(this.h);
        ((RecyclerView) this.c.getValue()).setLayoutManager(new LinearLayoutManager(requireSceneContext(), 0, false));
        ((RecyclerView) this.c.getValue()).addItemDecoration(new C1431405cD());
        LLJJIJIIJIL().setScaleListener(new InterfaceC2182861AOj() { // from class: X.1AOd
            @Override // X.InterfaceC2182861AOj
            public final void LIZ(boolean z) {
                String str;
                InfiniImageAdjustScene infiniImageAdjustScene = this.LIZ;
                int i = infiniImageAdjustScene.h.c;
                String strLJIIIIZZ = ImageAdjustMobClick.LJIIIIZZ(infiniImageAdjustScene.f.LIZ.get(i), i);
                if (z) {
                    str = "zoom_out";
                } else {
                    str = "zoom_in";
                }
                this.LIZ.getUiActions().LJFF.invoke(strLJIIIIZZ, str);
            }
        });
        ((ImageAdjustmentView) this.e.getValue()).setRatioChangeListener(new InterfaceC2271008oL() { // from class: X.1AOe
            @Override // X.InterfaceC2271008oL
            public final void LIZ(InterfaceC1370120leJ currentRatio, boolean z, boolean z2, boolean z3, Rect centerCutRect) {
                C2182821AOf c2182821AOf;
                Intrinsics.checkNotNullParameter(currentRatio, "currentRatio");
                Intrinsics.checkNotNullParameter(centerCutRect, "centerCutRect");
                Function1<C2182821AOf, Unit> function1 = this.LIZ.getUiActions().LIZJ;
                C2182821AOf c2182821AOf2 = this.LIZ.getUiStates().getState().LIZIZ;
                if (c2182821AOf2 != null) {
                    c2182821AOf = new C2182821AOf(c2182821AOf2.LIZ, centerCutRect, c2182821AOf2.LIZJ, c2182821AOf2.LIZLLL, false);
                } else {
                    c2182821AOf = null;
                }
                function1.invoke(c2182821AOf);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.a.getValue(), new ACListenerS82S0100000_46(this, 46));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniImageAdjustScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C762300ToX) obj).LIZIZ;
            }
        }), new ALambdaS930S0100000_46(this, 763));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Object reuseViewWithActvity$default;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (InfiniRecordPreloadEditPageViews.LIZ() && getActivity() != null && C679490QeG.LIZ(this)) {
            Nita nita = Nita.INSTANCE;
            String string = C695920RBj.class.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView(string);
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            reuseViewWithActvity$default = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d2e11, activity, false, 4, null);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e11, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            reuseViewWithActvity$default = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        Intrinsics.checkNotNull(reuseViewWithActvity$default, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) reuseViewWithActvity$default;
    }
}
