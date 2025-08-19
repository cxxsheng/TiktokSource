package com.bytedance.android.uicomponent.toast;

import X.C19841912dS;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.LiveLoggerUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UIToastUtil {
    public static final UIToastUtil LIZ = new UIToastUtil();
    public static String LIZIZ;
    public static long LIZJ;
    public static String LIZLLL;
    public static long LJ;

    public static void LIZJ(Context context, Drawable img, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(img, "img");
        if (context != null) {
            LIZ.getClass();
            LIZ(0, context, img, msg, false);
        }
    }

    public static void LIZLLL(UIToastUtil uIToastUtil, Context context, int i, int i2) throws Resources.NotFoundException {
        uIToastUtil.getClass();
        if (context != null) {
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            UIToastUtil uIToastUtil2 = LIZ;
            Drawable drawable = context.getResources().getDrawable(i2);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            uIToastUtil2.getClass();
            LIZ(0, context, drawable, string, false);
        }
    }

    public static void LIZ(int i, Context context, Drawable drawable, String str, boolean z) {
        ContextWrapper contextWrapper;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!Intrinsics.areEqual(str, LIZLLL) || System.currentTimeMillis() - LJ >= 2500) {
            LIZLLL = str;
            LJ = System.currentTimeMillis();
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d43fe, (ViewGroup) null);
            if (viewInflate != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sa_res_0x7f0aae58);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(str);
                ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageDrawable(drawable);
                LIZ.getClass();
                if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                    Toast toast = new Toast(context);
                    toast.setGravity(17, 0, 0);
                    toast.setView(viewInflate);
                    toast.setDuration(i);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                    LiveLoggerUtil.LIZ.getClass();
                    LiveLoggerUtil.LIZ(str);
                    return;
                }
                if (!z) {
                    return;
                }
                while (context != null) {
                    if (context instanceof Activity) {
                        C19841912dS c19841912dS = new C19841912dS(context, viewInflate);
                        c19841912dS.LIZ.postDelayed(c19841912dS.LIZLLL, c19841912dS.LIZIZ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c19841912dS.LIZJ);
                        LiveLoggerUtil.LIZ.getClass();
                        LiveLoggerUtil.LIZ(str);
                        return;
                    }
                    if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null) {
                        return;
                    } else {
                        context = contextWrapper.getBaseContext();
                    }
                }
            }
        }
    }

    public static void LIZIZ(Context context, boolean z, boolean z2, String str, int i) {
        int i2;
        ContextWrapper contextWrapper;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!Intrinsics.areEqual(str, LIZIZ) || System.currentTimeMillis() - LIZJ >= 2500) {
            LIZIZ = str;
            LIZJ = System.currentTimeMillis();
            if (z2) {
                i2 = R.style.__res_0x7f120cc7;
            } else {
                i2 = R.style.__res_0x7f120cc6;
            }
            TextView textView = new TextView(new ContextThemeWrapper(context, i2));
            textView.setBackground(context.getResources().getDrawable(R.drawable.__res_0x7f08739c));
            textView.setText(str);
            LIZ.getClass();
            if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                Toast toast = new Toast(context);
                toast.setGravity(17, 0, 0);
                toast.setView(textView);
                toast.setDuration(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                LiveLoggerUtil.LIZ.getClass();
                LiveLoggerUtil.LIZ(str);
                return;
            }
            if (!z) {
                return;
            }
            while (context != null) {
                if (context instanceof Activity) {
                    C19841912dS c19841912dS = new C19841912dS(context, textView);
                    c19841912dS.LIZ.postDelayed(c19841912dS.LIZLLL, c19841912dS.LIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c19841912dS.LIZJ);
                    LiveLoggerUtil.LIZ.getClass();
                    LiveLoggerUtil.LIZ(str);
                    return;
                }
                if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null) {
                    return;
                } else {
                    context = contextWrapper.getBaseContext();
                }
            }
        }
    }

    public static void showTextToast$default(UIToastUtil uIToastUtil, Context context, String msg, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        uIToastUtil.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (context != null) {
            LIZ.getClass();
            LIZIZ(context, z, z2, msg, i);
        }
    }

    public static void showTextToast$default(UIToastUtil uIToastUtil, Context context, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        uIToastUtil.getClass();
        if (context != null) {
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZ.getClass();
            LIZIZ(context, z, z2, string, i2);
        }
    }
}
