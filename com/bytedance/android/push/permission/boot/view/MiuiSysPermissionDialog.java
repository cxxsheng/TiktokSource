package com.bytedance.android.push.permission.boot.view;

import X.C0WH5;
import X.C453150Hj4;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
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
    public MiuiSysPermissionDialog(C0WH5 c0wh5) {
        super(c0wh5);
    }

    @Override // com.bytedance.android.push.permission.boot.view.BaseSysPermissionDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        setContentView(R.layout.__res_0x7f0d25b2);
        super.onCreate(bundle);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cuk);
        C0WH5 config = getConfig();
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
        for (C453150Hj4 c453150Hj4 : config.LIZLLL) {
            Button button = new Button(config.LIZ);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMarginStart(resources.getDimensionPixelSize(R.dimen.__res_0x7f07083f));
            layoutParams.setMarginEnd(resources.getDimensionPixelSize(R.dimen.__res_0x7f07083f));
            layoutParams.topMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f070841);
            layoutParams.gravity = 17;
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070842);
            button.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
            button.setText(c453150Hj4.LIZ);
            button.setTextSize(0, resources.getDimensionPixelSize(R.dimen.__res_0x7f070840));
            button.setStateListAnimator(null);
            if (c453150Hj4.LIZIZ) {
                button.setBackgroundResource(R.drawable.__res_0x7f0874e8);
                button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(config.LIZ, R.color.__res_0x7f062519));
            } else {
                button.setBackgroundResource(R.drawable.__res_0x7f0874e7);
                button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(config.LIZ, R.color.__res_0x7f062517));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS18S0200000_4(c453150Hj4, this, 31));
            viewGroup.addView(button);
        }
    }
}
