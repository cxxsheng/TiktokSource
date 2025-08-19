package com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.trim;

import X.C374560Efb;
import X.C730440SeF;
import X.InterfaceC728950Sbq;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.preview.gesture.CommonGestureLayout;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class UnifyEditorTrimGestureScene extends UIScene<C374560Efb, C730440SeF> implements InterfaceC728950Sbq {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 855));

    @Override // X.InterfaceC728950Sbq
    public final boolean LJJIIZ(float f, float f2, int i) {
        return false;
    }

    @Override // X.InterfaceC728950Sbq
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        return false;
    }

    @Override // X.InterfaceC728950Sbq
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    @Override // X.InterfaceC728950Sbq
    public final void onPointerDown() {
    }

    @Override // X.InterfaceC728950Sbq
    public final void onPointerUp() {
    }

    @Override // X.InterfaceC728950Sbq
    public final void onRotation(float f) {
    }

    @Override // X.InterfaceC728950Sbq
    public final void onScale(float f) {
    }

    @Override // X.InterfaceC728950Sbq
    public final void onDown(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC728950Sbq
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.InterfaceC728950Sbq
    public final void onUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC728950Sbq
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        getUiActions().LIZ.invoke();
        return true;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ((CommonGestureLayout) this.a.getValue()).setOnGestureListener(this);
        ((CommonGestureLayout) this.a.getValue()).setScene(GestureScene.TRIM_AND_CROP);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2139, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
