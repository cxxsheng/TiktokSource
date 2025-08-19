package com.ss.android.ugc.aweme.shortvideo.zoom;

import X.C1373670lk2;
import X.C2276541Dwv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C695360R9f;
import X.C706770RhA;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC685800QoR;
import Y.AObjectS280S0100000_4;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordZoomScene extends Scene implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public static final int o;
    public static final int p;
    public static final int q;
    public static final int r;
    public final C689040Qtf<Float> a;
    public final C689040Qtf<Float> b;
    public final Function0<Unit> c;
    public final ObjectContainer d;
    public final C680150QfK e;
    public final C680160QfL f;
    public DuxTextView g;
    public final int h;
    public final int i;
    public final int j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f12652m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    public final int LLJJIJIIJIL() {
        int iC8;
        int i = this.l + o + r;
        int i2 = this.f12652m + p;
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) this.f.getValue(this, n[1]);
        if (interfaceC685800QoR != null) {
            iC8 = interfaceC685800QoR.C8();
        } else {
            iC8 = 0;
        }
        return Math.max(i, Math.max(i2, iC8 + q));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordZoomScene.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordZoomScene.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        o = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        p = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        q = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void LLJJJ(boolean z) {
        RecordRatioApiComponent recordRatioApiComponent;
        C695360R9f c695360R9fRK0;
        this.k = z;
        if (this.g == null) {
            return;
        }
        DuxTextView duxTextView = null;
        if (z && (recordRatioApiComponent = (RecordRatioApiComponent) ObjectContainerExtensionsKt.LIZ(this.d, RecordRatioApiComponent.class)) != null && (c695360R9fRK0 = recordRatioApiComponent.RK0()) != null) {
            LLJJIJIL(recordRatioApiComponent, c695360R9fRK0.LIZ, c695360R9fRK0.LIZIZ);
        }
        DuxTextView duxTextView2 = this.g;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordZoomButton");
        } else {
            duxTextView = duxTextView2;
        }
        ViewExtentionKt.LIZIZ(duxTextView, z);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id._24p_res_0x7f0abce1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.g = (DuxTextView) viewRequireViewById;
        this.a.observe(this, new AObjectS280S0100000_4(this, 1));
        this.b.observe(this, new AObjectS280S0100000_4(this, 2));
        DuxTextView duxTextView = null;
        Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(RecordRatioApiComponent.class, new ALambdaS900S0100000_16(this, 766));
        ((InterfaceC684500QmL) this.e.getValue(this, n[0])).rw().observe(this, new AObjectS280S0100000_4(this, 3));
        DuxTextView duxTextView2 = this.g;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordZoomButton");
        } else {
            duxTextView = duxTextView2;
        }
        C1373670lk2.LIZLLL(duxTextView, new ALambdaS847S0100000_16(this, 758));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e96, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJJIJIL(RecordRatioApiComponent recordRatioApiComponent, int i, int i2) {
        if (getActivity() != null && !SceneExtensionsKt.LIZIZ(this)) {
            if (Intrinsics.areEqual(recordRatioApiComponent.Kc1(), AwemeCaptureSessionKey.TAKE_PHOTO.toString()) || Intrinsics.areEqual(recordRatioApiComponent.Kc1(), AwemeCaptureSessionKey.TAKE_PHOTO_M.toString()) || Intrinsics.areEqual(recordRatioApiComponent.Kc1(), AwemeCaptureSessionKey.QUICK_SHOOT.toString())) {
                DuxTextView duxTextView = this.g;
                if (duxTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recordZoomButton");
                    duxTextView = null;
                }
                ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    this.f12652m = (C706770RhA.LIZJ(UGFileUtilsKt.getContext()) - (i + i2)) - AVScreenAdaptPresenter.LIZ.LJIIIIZZ();
                    marginLayoutParams.bottomMargin = LLJJIJIIJIL();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
    }

    public RecordZoomScene(C692300Qyv currentZoomLiveState, DistinctMutableLiveState translationY, Function0 onClickZoom, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(currentZoomLiveState, "currentZoomLiveState");
        Intrinsics.checkNotNullParameter(translationY, "translationY");
        Intrinsics.checkNotNullParameter(onClickZoom, "onClickZoom");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = currentZoomLiveState;
        this.b = translationY;
        this.c = onClickZoom;
        this.d = diContainer;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.h = C2276541Dwv.LIZIZ();
        int iLIZJ = C2276541Dwv.LIZJ();
        this.i = iLIZJ;
        this.j = C2276541Dwv.LIZ();
        this.l = iLIZJ;
    }
}
