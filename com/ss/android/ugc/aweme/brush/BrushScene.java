package com.ss.android.ugc.aweme.brush;

import X.C0R66;
import X.C1396130mKG;
import X.C1396230mKQ;
import X.C1396270mKU;
import X.C730180Sdp;
import X.C730230Sdu;
import X.InterfaceC1396250mKS;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class BrushScene extends UIScene<C1396230mKQ, C1396130mKG> {
    public final Function0<NLEEditor> a;
    public C730180Sdp b;
    public InterfaceC1396250mKS c;
    public FrameLayout d;
    public final Lazy e;
    public final C1396270mKU f;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacksAndMessages2((Handler) this.e.getValue(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BrushScene(Function0<? extends NLEEditor> editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.a = editor;
        this.e = LazyKt__LazyJVMKt.lazy((BrushScene$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BrushScene$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.f = new C1396270mKU();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C730230Sdu c730230Sdu = new C730230Sdu();
        NLEEditor nLEEditorInvoke = this.a.invoke();
        if (nLEEditorInvoke == null) {
            nLEEditorInvoke = new NLEEditor();
        }
        c730230Sdu.LJ = nLEEditorInvoke;
        c730230Sdu.LIZIZ = false;
        c730230Sdu.LIZIZ("material_brush", this.f);
        FragmentActivity activity = SceneExtensionsKt.LJ(this);
        Intrinsics.checkNotNullParameter(activity, "activity");
        c730230Sdu.LIZJ = activity;
        GestureScene scene = GestureScene.BRUSH;
        Intrinsics.checkNotNullParameter(scene, "scene");
        c730230Sdu.LJI = scene;
        ViewModelStoreOwner viewModeStoreOwner = C0R66.LJIIJ(SceneExtensionsKt.LJ(this), this);
        Intrinsics.checkNotNullParameter(viewModeStoreOwner, "viewModeStoreOwner");
        c730230Sdu.LJFF = viewModeStoreOwner;
        LifecycleOwner lifecycleOwner = C0R66.LJIIIZ(this, SceneExtensionsKt.LJ(this));
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        c730230Sdu.LJIILIIL = lifecycleOwner;
        C730180Sdp c730180SdpLIZ = c730230Sdu.LIZ();
        this.b = c730180SdpLIZ;
        FrameLayout frameLayout = this.d;
        InterfaceC1396250mKS interfaceC1396250mKS = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewLayout");
            frameLayout = null;
        }
        c730180SdpLIZ.LJ(frameLayout);
        C730180Sdp c730180Sdp = this.b;
        if (c730180Sdp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPanel");
            c730180Sdp = null;
        }
        c730180Sdp.LIZIZ("material_brush");
        InterfaceC1396250mKS interfaceC1396250mKS2 = this.c;
        if (interfaceC1396250mKS2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("brushPanel");
        } else {
            interfaceC1396250mKS = interfaceC1396250mKS2;
        }
        interfaceC1396250mKS.LLZZZIL(getUiActions());
        this.f.LJIJ = getUiActions().LJII;
        this.f.LJIIZILJ = getUiActions().LJIIIZ;
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1396230mKQ) obj).LJFF);
            }
        }, null, new ALambdaS913S0100000_29(this, 101), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C1396230mKQ) obj).LJIIIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 102), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396230mKQ) obj).LIZLLL;
            }
        }, null, new ALambdaS913S0100000_29(this, 103), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396230mKQ) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 104), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1396230mKQ) obj).LJII);
            }
        }, null, new ALambdaS913S0100000_29(this, 92), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396230mKQ) obj).LIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 93), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396230mKQ) obj).LIZJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 94), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1396230mKQ) obj).LJI);
            }
        }, null, new ALambdaS913S0100000_29(this, 95), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396230mKQ) obj).LIZIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 28), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396230mKQ) obj).LJIIJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 96), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396230mKQ) obj).LJIIJJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 97), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1396230mKQ) obj).LJIIIIZZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 98), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396230mKQ) obj).LJIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 99), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.brush.BrushScene$initView$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1396230mKQ) obj).LJIILIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 100), 2, null);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (InterfaceC1396250mKS) requireViewById(R.id.cbp);
        View viewRequireViewById = requireViewById(R.id.cbq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.d = (FrameLayout) viewRequireViewById;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02d0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
