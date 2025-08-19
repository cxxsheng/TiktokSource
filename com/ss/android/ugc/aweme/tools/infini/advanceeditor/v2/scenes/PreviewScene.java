package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes;

import X.C0R66;
import X.C0SPS;
import X.C0SU2;
import X.C1G59;
import X.C718060RzN;
import X.C730180Sdp;
import X.C730230Sdu;
import X.C730240Sdv;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes10.dex */
public final class PreviewScene extends UIScene<C730240Sdv, C0SPS> {
    public C730180Sdp a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 409));

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C730230Sdu c730230Sdu = new C730230Sdu();
        NLEEditor nleEditor = (NLEEditor) getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.PreviewScene$initPreviewPanel$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C730240Sdv) obj).LIZ;
            }
        }).getValue();
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        c730230Sdu.LJ = nleEditor;
        c730230Sdu.LIZIZ = false;
        ViewModelStoreOwner viewModeStoreOwner = (ViewModelStoreOwner) getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.PreviewScene$initPreviewPanel$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C730240Sdv) obj).LIZJ;
            }
        }).getValue();
        Intrinsics.checkNotNullParameter(viewModeStoreOwner, "viewModeStoreOwner");
        c730230Sdu.LJFF = viewModeStoreOwner;
        LifecycleOwner lifecycleOwner = C0R66.LJIIIZ(this, SceneExtensionsKt.LJ(this));
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        c730230Sdu.LJIILIIL = lifecycleOwner;
        C0SU2 c0su2 = new C0SU2();
        c0su2.LJIIIZ = ((Boolean) getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.PreviewScene$initPreviewPanel$3$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C730240Sdv) obj).LIZIZ);
            }
        }).getValue()).booleanValue();
        c730230Sdu.LIZIZ("video_material", c0su2);
        FragmentActivity activity = SceneExtensionsKt.LJ(this);
        Intrinsics.checkNotNullParameter(activity, "activity");
        c730230Sdu.LIZJ = activity;
        if (getUiStates().getState().LJ) {
            GestureScene scene = GestureScene.ADV;
            Intrinsics.checkNotNullParameter(scene, "scene");
            c730230Sdu.LJI = scene;
        }
        float f = getUiStates().getState().LJFF;
        float f2 = getUiStates().getState().LJI;
        c730230Sdu.LJII = f;
        c730230Sdu.LJIIIIZZ = f2;
        boolean z = getUiStates().getState().LJII;
        getUiStates().getState();
        int i = getUiStates().getState().LJIIIZ;
        int i2 = getUiStates().getState().LJIIJ;
        c730230Sdu.LJIIIZ = z;
        c730230Sdu.LJIIJ = Integer.valueOf(i);
        c730230Sdu.LJIIJJI = Integer.valueOf(i2);
        C730180Sdp c730180SdpLIZ = c730230Sdu.LIZ();
        this.a = c730180SdpLIZ;
        c730180SdpLIZ.LJ((ViewGroup) this.b.getValue());
        C730180Sdp c730180Sdp = this.a;
        C730180Sdp c730180Sdp2 = null;
        if (c730180Sdp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPanel");
            c730180Sdp = null;
        }
        CommonGestureLayout commonGestureLayout = c730180Sdp.LJIIJJI;
        if (commonGestureLayout != null) {
            commonGestureLayout.setEnableTouchEvent(getUiStates().getState().LIZLLL);
        }
        Function2<FrameLayout, C730180Sdp, Unit> function2 = getUiActions().LIZ;
        Object value = this.b.getValue();
        C730180Sdp c730180Sdp3 = this.a;
        if (c730180Sdp3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewPanel");
        } else {
            c730180Sdp2 = c730180Sdp3;
        }
        function2.invoke(value, c730180Sdp2);
        getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.PreviewScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C730240Sdv) obj).LIZLLL);
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS901S0100000_17(this, 309));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onViewCreated(view, bundle);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ed8, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
