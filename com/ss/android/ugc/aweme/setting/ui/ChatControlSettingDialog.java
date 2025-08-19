package com.ss.android.ugc.aweme.setting.ui;

import X.C1233104lK;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ChatControlSettingDialog extends BottomSheetDialog {
    public static final C1233104lK Companion = new Object() { // from class: X.04lK
    };
    public Activity activity;
    public final Function1<Integer, Unit> cacllBack;
    public final int currentValue;

    public final Activity getActivity() {
        return this.activity;
    }

    public final Function1<Integer, Unit> getCacllBack() {
        return this.cacllBack;
    }

    private final void resetCheckState() {
        ((ImageView) findViewById(R.id.hzn)).setImageResource(0);
        ((ImageView) findViewById(R.id.jl__res_0x7f0a41bd)).setImageResource(0);
        ((ImageView) findViewById(R.id.sgt)).setImageResource(0);
    }

    public final void initData() {
        int i = this.currentValue;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    setChecked((ImageView) findViewById(R.id.sgt));
                    return;
                }
                return;
            }
            setChecked((ImageView) findViewById(R.id.jl__res_0x7f0a41bd));
            return;
        }
        setChecked((ImageView) findViewById(R.id.hzn));
    }

    public final void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.activity = activity;
    }

    public final void setChecked(ImageView imageView) {
        resetCheckState();
        imageView.setImageResource(R.drawable.__res_0x7f0857f8);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3287);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.hzm), new ACListenerS40S0100000_2(this, 3772));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.jl__res_0x7f0a41ba), new ACListenerS40S0100000_2(this, 3773));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sgs), new ACListenerS40S0100000_2(this, 3774));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.xww), new ACListenerS40S0100000_2(this, 3775));
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
        }
        initData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChatControlSettingDialog(Activity activity, int i, Function1<? super Integer, Unit> cacllBack) {
        super(activity, R.style.__res_0x7f120abc);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cacllBack, "cacllBack");
        this.activity = activity;
        this.currentValue = i;
        this.cacllBack = cacllBack;
    }
}
