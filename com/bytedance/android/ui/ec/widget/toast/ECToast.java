package com.bytedance.android.ui.ec.widget.toast;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.android.ui.ec.widget.tools.UnitExtensionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECToast {
    public static final ECToast INSTANCE = new ECToast();

    public final Toast showToast(Context context, CharSequence charSequence, Boolean bool) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZ(context, 0, charSequence, 0, null, bool);
    }

    public static void LIZIZ(ECToast eCToast, Context context, CharSequence charSequence, Drawable drawable) {
        eCToast.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(context, 0, charSequence, 0, drawable, null);
    }

    public static void showToast$default(ECToast eCToast, Context context, int i, Boolean bool, int i2, Object obj) {
        Boolean bool2 = bool;
        if ((i2 & 4) != 0) {
            bool2 = null;
        }
        eCToast.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(context, i, null, 0, null, bool2);
    }

    public static Toast LIZ(Context context, int i, CharSequence charSequence, int i2, Drawable drawable, Boolean bool) {
        BackgroundDrawable backgroundDrawable;
        try {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0d9f, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r7_res_0x7f0aae49);
            imageView.setVisibility(8);
            linearLayout.setMinimumHeight(0);
            linearLayout.setMinimumWidth(0);
            linearLayout.setPadding(UnitExtensionKt.dp2px(16), UnitExtensionKt.dp2px(10), UnitExtensionKt.dp2px(16), UnitExtensionKt.dp2px(10));
            Drawable background = linearLayout.getBackground();
            if (background instanceof BackgroundDrawable) {
                backgroundDrawable = (BackgroundDrawable) background;
            } else {
                backgroundDrawable = null;
            }
            if (backgroundDrawable != null) {
                backgroundDrawable.setCornerRadius(UnitExtensionKt.dp2px(20));
                backgroundDrawable.invalidate();
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
            if (i != 0) {
                textView.setText(i);
            } else {
                textView.setText(charSequence);
            }
            if (i2 != 0) {
                textView.setCompoundDrawablesWithIntrinsicBounds(i2, 0, 0, 0);
            } else {
                textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            Toast toast = new Toast(context.getApplicationContext());
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                toast.setDuration(0);
            } else {
                toast.setDuration(1);
            }
            toast.setGravity(17, 0, 0);
            toast.setView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
            return toast;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.toa.ect10", "ssystoa", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void showToast$default(ECToast eCToast, Context context, CharSequence charSequence, int i, Boolean bool, int i2, Object obj) {
        Boolean bool2 = bool;
        if ((i2 & 8) != 0) {
            bool2 = null;
        }
        eCToast.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(context, 0, charSequence, i, null, bool2);
    }
}
