package com.bytedance.user.engagement.widget.view;

import X.C0WH4;
import X.C463070Hz4;
import Y.ACListenerS23S0200000_10;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class OriginOsSysPermissionDialog extends BaseSysPermissionDialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OriginOsSysPermissionDialog(C0WH4 config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.bytedance.user.engagement.widget.view.BaseSysPermissionDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        setContentView(R.layout.__res_0x7f0d44fa);
        super.onCreate(bundle);
        Resources resources = getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cuk);
        C0WH4 config = getConfig();
        C463070Hz4[] c463070Hz4Arr = config.LJFF;
        int length = c463070Hz4Arr.length;
        int i = 0;
        while (i < length) {
            C463070Hz4 c463070Hz4 = c463070Hz4Arr[i];
            i++;
            Button button = new Button(config.LIZ);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            layoutParams.bottomMargin = resources.getDimensionPixelSize(R.dimen.__res_0x7f070eb5);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070eb6);
            button.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize);
            button.setText(c463070Hz4.LIZ);
            button.setTextSize(0, resources.getDimensionPixelSize(R.dimen.__res_0x7f070eb4));
            button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(config.LIZ, R.color.__res_0x7f0624c9));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS23S0200000_10(this, c463070Hz4, 3));
            button.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(config.LIZ, R.color.transparent));
            viewGroup.addView(button);
        }
    }

    /* renamed from: onCreate$lambda-1$lambda-0, reason: not valid java name */
    public static final void m661onCreate$lambda1$lambda0(OriginOsSysPermissionDialog this$0, C463070Hz4 button, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(button, "$button");
        this$0.setActiveDismissed(true);
        this$0.dismiss();
        button.LIZJ.onClick(view);
    }
}
