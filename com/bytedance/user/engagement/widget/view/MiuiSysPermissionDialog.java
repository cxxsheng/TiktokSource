package com.bytedance.user.engagement.widget.view;

import X.C0WH4;
import X.C463070Hz4;
import X.C463080Hz5;
import Y.ACListenerS23S0200000_10;
import Y.ACListenerS47S0100000_10;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class MiuiSysPermissionDialog extends BaseSysPermissionDialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiuiSysPermissionDialog(C0WH4 config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.bytedance.user.engagement.widget.view.BaseSysPermissionDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        setContentView(R.layout.__res_0x7f0d44f8);
        super.onCreate(bundle);
        Resources resources = getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cuk);
        C0WH4 config = getConfig();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(81);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(-1);
        }
        if (config.LJI) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.f_s_res_0x7f0a2cf7), new ACListenerS47S0100000_10(this, 19));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.f_r_res_0x7f0a2cf6), new ACListenerS47S0100000_10(this, 20));
        }
        C463070Hz4[] c463070Hz4Arr = config.LJFF;
        int length = c463070Hz4Arr.length;
        int i = 0;
        while (i < length) {
            C463070Hz4 c463070Hz4 = c463070Hz4Arr[i];
            i++;
            Button button = new Button(config.LIZ);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMarginStart(resources.getDimensionPixelSize(R.dimen.__res_0x7f07083f));
            layoutParams.setMarginEnd(resources.getDimensionPixelSize(R.dimen.__res_0x7f07083f));
            layoutParams.topMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f070841);
            layoutParams.gravity = 17;
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070842);
            button.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
            button.setText(c463070Hz4.LIZ);
            button.setTextSize(0, resources.getDimensionPixelSize(R.dimen.__res_0x7f070840));
            if (c463070Hz4.LIZIZ) {
                button.setBackgroundResource(R.drawable.__res_0x7f0874ae);
                button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(config.LIZ, R.color.white));
            } else {
                button.setBackgroundResource(R.drawable.__res_0x7f0874ad);
                button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(config.LIZ, R.color.__res_0x7f0602e0));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS23S0200000_10(this, c463070Hz4, 2));
            viewGroup.addView(button);
        }
    }

    /* renamed from: onCreate$lambda-4$lambda-2, reason: not valid java name */
    public static final void m658onCreate$lambda4$lambda2(MiuiSysPermissionDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C463080Hz5.LIZ(this$0.getTAG(), "on dialog body click");
    }

    /* renamed from: onCreate$lambda-4$lambda-1, reason: not valid java name */
    public static final void m657onCreate$lambda4$lambda1(MiuiSysPermissionDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C463080Hz5.LIZ(this$0.getTAG(), "on dialog click,dismiss the dialog");
        this$0.dismiss();
    }

    /* renamed from: onCreate$lambda-4$lambda-3, reason: not valid java name */
    public static final void m659onCreate$lambda4$lambda3(MiuiSysPermissionDialog this$0, C463070Hz4 button, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(button, "$button");
        this$0.setActiveDismissed(true);
        this$0.dismiss();
        button.LIZJ.onClick(view);
    }
}
