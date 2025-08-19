package com.huawei.hms.push;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public class f {
    public static int a(Context context) {
        int i = context.getApplicationInfo().icon;
        if (i == 0) {
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "btn_star_big_on", "drawable", "android");
            HMSLog.d("PushSelfShowLog", "icon is btn_star_big_on ");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0) {
                HMSLog.d("PushSelfShowLog", "icon is sym_def_app_icon ");
                return R.drawable.sym_def_app_icon;
            }
            return iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        }
        return i;
    }

    public static int b(Context context, m mVar) {
        int iA;
        if (context != null && mVar != null) {
            if (!TextUtils.isEmpty(mVar.m())) {
                String[] strArrSplit = mVar.m().split("/");
                if (strArrSplit.length == 3 && (iA = q.a(context, strArrSplit[1], strArrSplit[2])) != 0) {
                    return iA;
                }
            }
            int iA2 = q.a(context, "com.huawei.messaging.default_notification_icon");
            if (iA2 == 0) {
                return a(context);
            }
            return iA2;
        }
        HMSLog.i("PushSelfShowLog", "enter getSmallIconId, context or msg is null");
        return 0;
    }

    public static Bitmap a(Context context, m mVar) {
        if (context != null && mVar != null) {
            try {
                if (HwBuildEx.VERSION.EMUI_SDK_INT >= 11) {
                    HMSLog.i("PushSelfShowLog", "huawei phone, and emui5.0, need not show large icon.");
                    return null;
                }
                if (!"com.huawei.android.pushagent".equals(mVar.k())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get left bitmap from ");
                    sb.append(mVar.k());
                    HMSLog.i("PushSelfShowLog", StringBuilderCache.release(sb));
                    return ((BitmapDrawable) context.getPackageManager().getApplicationIcon(mVar.k())).getBitmap();
                }
            } catch (PackageManager.NameNotFoundException unused) {
                HMSLog.e("PushSelfShowLog", "build left icon occur NameNotFoundException.");
            } catch (Exception unused2) {
                HMSLog.e("PushSelfShowLog", "build left icon occur Exception.");
                return null;
            }
        }
        return null;
    }

    public static void a(Context context, Notification.Builder builder, m mVar) {
        if (context != null && builder != null && mVar != null) {
            builder.setSmallIcon(b(context, mVar));
        } else {
            HMSLog.e("PushSelfShowLog", "msg is null");
        }
    }
}
