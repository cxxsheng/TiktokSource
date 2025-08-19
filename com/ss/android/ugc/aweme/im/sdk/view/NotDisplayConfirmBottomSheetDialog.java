package com.ss.android.ugc.aweme.im.sdk.view;

import X.C06S0;
import X.C1754270vdu;
import X.C1859740yO1;
import X.InterfaceC2247141Cqb;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.NotDisplayDoubleCheckSetting;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NotDisplayConfirmBottomSheetDialog extends BaseBottomShareDialog implements InterfaceC2247141Cqb {
    public static final C1859740yO1 Companion = new C1859740yO1();
    public C06S0 clickListener;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1732;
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
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterBackGround() {
        super.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C1754270vdu.LIZ().getProxy().unregisterAppStateCallback(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        TextView textView = (TextView) findViewById(R.id.vz6);
        Lazy lazy = NotDisplayDoubleCheckSetting.LIZIZ;
        String str = (String) ((Map) lazy.getValue()).get("sheet_title");
        if (str != null && textView != null) {
            textView.setText(str);
        }
        TextView textView2 = (TextView) findViewById(R.id.edp);
        String str2 = (String) ((Map) lazy.getValue()).get("confirm_title");
        if (str2 != null) {
            if (textView2 != null) {
                textView2.setText(str2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS41S0100000_3(this, 356));
            }
        } else if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS41S0100000_3(this, 356));
        }
        View viewFindViewById = findViewById(R.id.bz6);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS41S0100000_3(this, 357));
        }
    }

    public final void setClickListener(C06S0 clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.clickListener = clickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotDisplayConfirmBottomSheetDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        C1754270vdu.LIZ().getProxy().registerAppStateCallback(this);
    }
}
