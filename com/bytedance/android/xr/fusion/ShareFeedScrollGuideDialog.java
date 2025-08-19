package com.bytedance.android.xr.fusion;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS613S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class ShareFeedScrollGuideDialog extends BottomSheetDialog {
    public final Activity activity;
    public ImageView bottomScreen;
    public Runnable dismissRunnable;
    public final Function0<Unit> listener;
    public View rootView;

    public final ImageView getBottomScreen() {
        return this.bottomScreen;
    }

    public final Runnable getDismissRunnable() {
        return this.dismissRunnable;
    }

    public final Function0<Unit> getListener() {
        return this.listener;
    }

    public final View getRootView() {
        return this.rootView;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity activity = this.activity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (!activity.isFinishing() && isShowing()) {
                super.dismiss();
            }
        }
    }

    public final void setBottomScreen(ImageView imageView) {
        this.bottomScreen = imageView;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void setDismissRunnable(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.dismissRunnable = runnable;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d456e);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.rootView = findViewById(R.id.whl);
        this.bottomScreen = (ImageView) findViewById(R.id.b_r);
        View view = this.rootView;
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS613S0100000_2(this, 1));
        }
        ImageView imageView = this.bottomScreen;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 995));
        }
        View view2 = this.rootView;
        if (view2 != null) {
            TimonTransmit.android_view_View_postDelayed(view2, this.dismissRunnable, 5000L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareFeedScrollGuideDialog(Activity activity, Function0<Unit> listener) {
        super(activity, R.style.__res_0x7f120cf4);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.activity = activity;
        this.listener = listener;
        this.dismissRunnable = new Runnable() { // from class: X.04oe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        };
    }
}
