package com.ss.android.ugc.aweme.enterprise.util;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class EnterpriseInterceptProfileModifyDialogUtil {
    public static final EnterpriseInterceptProfileModifyDialogUtil LIZ = new EnterpriseInterceptProfileModifyDialogUtil();

    public static void LIZ(Context context, String str, final String str2, Function0 function0) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(str);
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.03n6
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context2, FrameLayout parent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                TextView textView = new TextView(context2);
                textView.setText(str2);
                textView.setGravity(17);
                parent.addView(textView, layoutParams);
            }
        });
        duxAlertDialogBuilder.verticalButton();
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f112bd7, new ALambdaS939S0100000_2(function0, (Function0<Unit>) 30));
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
    }
}
