package com.ss.android.ugc.aweme.account.utils;

import Y.ACListenerS40S0100000_2;
import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RemindBindPhoneDialog extends AlertDialog implements ByteXGenericLifecycleObserver {
    public final DialogInterface.OnClickListener cancelClickListener;
    public final String confirmButton;
    public final DialogInterface.OnClickListener confirmClickListener;
    public final String content;
    public final Context mContext;
    public final String title;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (AccountProxyService.userService().getCurUser().isPhoneBinded()) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        Object obj = this.mContext;
        if (obj instanceof LifecycleOwner) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) obj).getLifecycle().removeObserver(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(R.color.transparent);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
            }
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            if (attributes2 != null) {
                attributes2.width = -1;
            }
            WindowManager.LayoutParams attributes3 = window.getAttributes();
            if (attributes3 != null) {
                attributes3.gravity = 80;
            }
        }
        setCanceledOnTouchOutside(false);
        setContentView(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d036e);
        ((TextView) findViewById(com.ss.android.ugc.aweme.R.id._1n0_res_0x7f0ab3f3)).setText(this.title);
        ((TextView) findViewById(com.ss.android.ugc.aweme.R.id._1nx_res_0x7f0ab3f0)).setText(this.content);
        TextView textView = (TextView) findViewById(com.ss.android.ugc.aweme.R.id.ce9);
        textView.setText(this.confirmButton);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 1353));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(com.ss.android.ugc.aweme.R.id.kw3), new ACListenerS40S0100000_2(this, 1354));
        Object obj = this.mContext;
        if (obj instanceof LifecycleOwner) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) obj).getLifecycle().addObserver(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemindBindPhoneDialog(Context mContext, String title, String content, String confirmButton, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(confirmButton, "confirmButton");
        this.mContext = mContext;
        this.title = title;
        this.content = content;
        this.confirmButton = confirmButton;
        this.confirmClickListener = onClickListener;
        this.cancelClickListener = onClickListener2;
    }
}
