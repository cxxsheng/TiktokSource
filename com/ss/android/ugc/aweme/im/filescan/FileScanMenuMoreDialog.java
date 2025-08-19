package com.ss.android.ugc.aweme.im.filescan;

import X.C1726580uvF;
import X.C1754270vdu;
import X.InterfaceC2247141Cqb;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.exview.ExTextView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FileScanMenuMoreDialog extends BaseBottomShareDialog implements InterfaceC2247141Cqb {
    public static final C1726580uvF Companion = new Object() { // from class: X.0uvF
    };
    public ExTextView cancel;
    public DialogInterface.OnClickListener listener;
    public ExTextView menu1;
    public ExTextView menu2;
    public View space;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1785;
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterForeground() {
    }

    @Override // X.InterfaceC2247141Cqb
    public void onMainActivityResumed() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterBackGround() {
        dismiss();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (PlatformAbility.LIZIZ.getPerfOpt().LJJIL()) {
            C1754270vdu.LIZ().getProxy().unregisterAppStateCallback(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        this.menu1 = (ExTextView) findViewById(R.id.qra);
        this.menu2 = (ExTextView) findViewById(R.id.qrb);
        this.space = findViewById(R.id.space);
        this.cancel = (ExTextView) findViewById(R.id.b5b);
        ExTextView exTextView = this.menu1;
        if (exTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exTextView, new ACListenerS40S0100000_2(this, 2558));
        }
        ExTextView exTextView2 = this.menu2;
        if (exTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exTextView2, new ACListenerS40S0100000_2(this, 2559));
        }
        ExTextView exTextView3 = this.cancel;
        if (exTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exTextView3, new ACListenerS40S0100000_2(this, 2560));
        }
    }

    public final void setClickListener(DialogInterface.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileScanMenuMoreDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        C1754270vdu.LIZ().getProxy().registerAppStateCallback(this);
    }
}
