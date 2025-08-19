package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import X.InterfaceC1340780ksz;
import Y.ACListenerS4S0300000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS204S1100000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class BaseCollectView implements InterfaceC1340780ksz {
    public final Function1<Function0<Unit>, Unit> clickProxy;
    public final Function1<Function0<Unit>, Unit> runOnUI;

    @Override // X.InterfaceC1340780ksz
    public void onBind() {
    }

    public void onRootViewClicked() {
    }

    @Override // X.InterfaceC1340780ksz
    public void onUnBind() {
    }

    public abstract TextView textView();

    public final Function1<Function0<Unit>, Unit> getRunOnUI() {
        return this.runOnUI;
    }

    @Override // X.InterfaceC1340780ksz
    public void performClick() {
        this.runOnUI.invoke(new ALambdaS859S0100000_28(this, 537));
    }

    @Override // X.InterfaceC1340780ksz
    public void setAccessibilityMsg(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.runOnUI.invoke(new ALambdaS204S1100000_28(this, msg, 10));
    }

    @Override // X.InterfaceC1340780ksz
    public void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.runOnUI.invoke(new ALambdaS204S1100000_28(this, text, 11));
    }

    @Override // X.InterfaceC1340780ksz
    public void setClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Function1<Function0<Unit>, Unit> function1 = this.clickProxy;
        if (function1 != null) {
            function1.invoke(new ALambdaS859S0100000_28(listener, (Function0<Unit>) 538));
        } else {
            View viewRootView = rootView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRootView, new ACListenerS4S0300000_2(viewRootView, listener, this, 133));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseCollectView(Function1<? super Function0<Unit>, Unit> function1, Function1<? super Function0<Unit>, Unit> runOnUI) {
        Intrinsics.checkNotNullParameter(runOnUI, "runOnUI");
        this.clickProxy = function1;
        this.runOnUI = runOnUI;
    }
}
