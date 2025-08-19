package com.ss.android.ugc.aweme.live.ui;

import X.InterfaceC1231604l5;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveRecordChannelDialog extends AppCompatDialog {
    public View anchorSelectIcon;
    public final InterfaceC1231604l5 callback;
    public int publishChannel;
    public View selfSelectIcon;

    public final InterfaceC1231604l5 getCallback() {
        return this.callback;
    }

    public final int getPublishChannel() {
        return this.publishChannel;
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.xq1);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3056));
        }
        View viewFindViewById2 = findViewById(R.id.al5);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3057));
        }
        View viewFindViewById3 = findViewById(R.id.close);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 3058));
        }
        this.selfSelectIcon = findViewById(R.id.xrg);
        this.anchorSelectIcon = findViewById(R.id.anf);
        refreshView(this.publishChannel, true);
    }

    public final void setPublishChannel(int i) {
        this.publishChannel = i;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        setCancelable(true);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        setContentView(R.layout.__res_0x7f0d21fb);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.__res_0x7f084279));
        }
        Window window3 = getWindow();
        if (window3 != null) {
            attributes = window3.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -2;
            }
        } else {
            attributes = null;
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setAttributes(attributes);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setGravity(80);
        }
        Window window6 = getWindow();
        if (window6 != null) {
            window6.setDimAmount(0.0f);
        }
        initView();
    }

    private final void refreshView(int i, boolean z) {
        if (!z) {
            this.publishChannel = i;
            InterfaceC1231604l5 interfaceC1231604l5 = this.callback;
            if (interfaceC1231604l5 != null) {
                interfaceC1231604l5.LIZ(i);
            }
        }
        int i2 = this.publishChannel;
        if (i2 != 1) {
            if (i2 == 2) {
                View view = this.selfSelectIcon;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = this.anchorSelectIcon;
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        View view3 = this.selfSelectIcon;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.anchorSelectIcon;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveRecordChannelDialog(Context context, int i, InterfaceC1231604l5 interfaceC1231604l5) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.publishChannel = i;
        this.callback = interfaceC1231604l5;
    }

    public static /* synthetic */ void refreshView$default(LiveRecordChannelDialog liveRecordChannelDialog, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        liveRecordChannelDialog.refreshView(i, z);
    }
}
