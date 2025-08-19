package com.ss.android.ugc.aweme.task.utils;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ToastUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String rewardContent, String rewardDesc, Function0 function0) {
        Intrinsics.checkNotNullParameter(rewardContent, "rewardContent");
        Intrinsics.checkNotNullParameter(rewardDesc, "rewardDesc");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            ALog.w("ToastUtils", "showAwardToast failed, activity=null");
            return;
        }
        View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d0354, (ViewGroup) null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r__res_0x7f0aae51);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r8_res_0x7f0aae4a);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r__res_0x7f0aae4f);
        if (i == 1) {
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f0852c8);
            }
        } else if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f0852c7);
        }
        if (textView != null) {
            textView.setText(rewardContent);
        }
        if (textView2 != null) {
            textView2.setText(rewardDesc);
        }
        ThreadUtilsKt.runOnMainThread(new ALambdaS287S0300000_13(currentActivity, (Activity) viewInflate, (View) function0, (Function0<Unit>) 16));
    }
}
