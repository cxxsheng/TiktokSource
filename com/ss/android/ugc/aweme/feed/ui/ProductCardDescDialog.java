package com.ss.android.ugc.aweme.feed.ui;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ProductCardDescDialog extends AppCompatDialog {
    public final Function0<Unit> callback;
    public final Activity mContext;
    public CoordinatorLayout mRootView;

    public final Function0<Unit> getCallback() {
        return this.callback;
    }

    public final CoordinatorLayout getMRootView() {
        return this.mRootView;
    }

    public final void confirm() {
        this.callback.invoke();
        dismiss();
    }

    public final void setMRootView(CoordinatorLayout coordinatorLayout) {
        this.mRootView = coordinatorLayout;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d217a);
        this.mRootView = (CoordinatorLayout) findViewById(R.id.root_layout);
        View viewFindViewById = findViewById(R.id.d5y);
        Intrinsics.checkNotNull(viewFindViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2133));
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(17);
            Window window2 = getWindow();
            Intrinsics.checkNotNull(window2);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.gravity = 17;
            Window window3 = getWindow();
            Intrinsics.checkNotNull(window3);
            window3.setAttributes(attributes);
            setCanceledOnTouchOutside(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardDescDialog(Activity mContext, Function0<Unit> callback) {
        super(mContext, R.style.__res_0x7f12092d);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mContext = mContext;
        this.callback = callback;
        setOwnerActivity(mContext);
    }
}
