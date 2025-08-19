package com.bytedance.android.push.permission.boot.view;

import X.C0WH5;
import X.C453150Hj4;
import Y.ACListenerS18S0200000_4;
import Y.AComparatorS64S0000000_10;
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
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class OpSysPermissionDialog extends BaseSysPermissionDialog {
    public OpSysPermissionDialog(C0WH5 c0wh5) {
        super(c0wh5);
    }

    @Override // com.bytedance.android.push.permission.boot.view.BaseSysPermissionDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        WindowManager.LayoutParams attributes;
        setContentView(R.layout.__res_0x7f0d2756);
        super.onCreate(bundle);
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cuk);
        C0WH5 config = getConfig();
        for (C453150Hj4 c453150Hj4 : ArraysKt___ArraysKt.sortedWith(config.LIZLLL, new AComparatorS64S0000000_10(1))) {
            Button button = new Button(config.LIZ);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            layoutParams.bottomMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f070eb5);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070eb6);
            button.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
            button.setText(c453150Hj4.LIZ);
            button.setTextSize(0, resources.getDimensionPixelSize(R.dimen.__res_0x7f0708c1));
            if (c453150Hj4.LIZIZ) {
                button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(config.LIZ, R.color.__res_0x7f061529));
            } else {
                button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(config.LIZ, R.color.__res_0x7f061524));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS18S0200000_4(c453150Hj4, this, 32));
            button.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(config.LIZ, R.color.transparent));
            viewGroup.addView(button);
        }
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.gravity = 17;
        }
    }
}
