package com.ss.android.ugc.aweme.teen.creation.edit;

import X.AbstractC2274651Dts;
import X.C0QRH;
import X.C0S5Y;
import X.C1029170cmO;
import X.C2274291DtI;
import X.C732490ShY;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC722100SEb;
import X.InterfaceC722110SEc;
import X.InterfaceC722120SEd;
import X.InterfaceC722130SEe;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS54S0100000_17;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationPublishABTest;
import com.ss.android.vesdk.VERecordData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditRootScene extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final VERecordData b;
    public final AVMusic c;
    public final Integer d;
    public final String e;
    public final ExtractFramesModel f;
    public final String g;
    public C732490ShY h;
    public ViewGroup i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f12944m;
    public FrameLayout n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12945t;
    public final Lazy u;
    public final Lazy v;
    public boolean w;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(this);
        Intrinsics.checkNotNull(objectContainerLJIIIIZZ);
        return objectContainerLJIIIIZZ;
    }

    public final InterfaceC716520Rwt LLJJIJIIJIL() {
        return (InterfaceC716520Rwt) this.s.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        getLifecycle().removeObserver((PublishPresenter) this.o.getValue());
    }

    public final void LLJJIJIL(boolean z) {
        View view = this.k;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layBottom");
            view = null;
        }
        UiExtKt.LJJIFFI(view, z);
        View view3 = this.j;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBack");
        } else {
            view2 = view3;
        }
        UiExtKt.LJJIFFI(view2, z);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C2274291DtI.LIZIZ(this, false, new ALambdaS900S0100000_16(this, 926), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS900S0100000_16(this, 927));
        LLJJIJIIJIL().ve0().observe(this, new C1029170cmO(new ALambdaS901S0100000_17(this, 253)));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.hhl);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.i = (ViewGroup) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.hf7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.h = C0S5Y.LIZ(context, (ViewGroup) viewRequireViewById2);
        View viewRequireViewById3 = requireViewById(R.id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.j = viewRequireViewById3;
        View view2 = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById3, new ACListenerS40S0100000_2(this, 4122));
        View viewRequireViewById4 = requireViewById(R.id.n_c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.k = viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.cne);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.l = viewRequireViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById5, new ACListenerS54S0100000_17(this, 58));
        View viewRequireViewById6 = requireViewById(R.id.cmd);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.f12944m = viewRequireViewById6;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById6, new ACListenerS42S0100000_4(this, 549));
        if (TeenCreationPublishABTest.INSTANCE.isPublishValid()) {
            View view3 = this.f12944m;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPublish");
            } else {
                view2 = view3;
            }
            UiExtKt.LJJIFFI(view2, true);
        } else {
            View view4 = this.l;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSave");
            } else {
                view2 = view4;
            }
            view2.setBackgroundResource(R.drawable.__res_0x7f085d4a);
        }
        View viewRequireViewById7 = requireViewById(R.id.j9b);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.n = (FrameLayout) viewRequireViewById7;
        getLifecycle().addObserver((PublishPresenter) this.o.getValue());
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d35fe, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public EditRootScene(ObjectContainer activityIOCContainer, VERecordData vERecordData, AVMusic aVMusic, Integer num, String str, ExtractFramesModel extractFramesModel, String str2) {
        Intrinsics.checkNotNullParameter(activityIOCContainer, "activityIOCContainer");
        this.a = activityIOCContainer;
        this.b = vERecordData;
        this.c = aVMusic;
        this.d = num;
        this.e = str;
        this.f = extractFramesModel;
        this.g = str2;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 331));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 332));
        this.q = GamoraAlsExtKt.LIZIZ(this, InterfaceC722110SEc.class);
        this.r = GamoraAlsExtKt.LIZIZ(this, C0QRH.class);
        this.s = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.f12945t = GamoraAlsExtKt.LIZ(this, InterfaceC722120SEd.class);
        this.u = GamoraAlsExtKt.LIZIZ(this, InterfaceC722130SEe.class);
        this.v = GamoraAlsExtKt.LIZIZ(this, InterfaceC722100SEb.class);
    }
}
