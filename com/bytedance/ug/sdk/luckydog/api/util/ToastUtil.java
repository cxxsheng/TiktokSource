package com.bytedance.ug.sdk.luckydog.api.util;

import X.RunnableC1146490fpc;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes19.dex */
public class ToastUtil {
    public static void showToast(Context context, String str) {
        showToast(context, str, 0);
    }

    public static void LIZ(int i, Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        View viewInflate = LayoutInflater.from(applicationContext).inflate(R.layout.__res_0x7f0d235c, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3gb_res_0x7f0abf57)).setText(str);
        LIZIZ(applicationContext, i, viewInflate);
    }

    public static void showToast(Context context, String str, int i) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ToastUtil_innerShowToast");
        transmitHandler.post(new RunnableC1146490fpc(context, str, 0, i));
    }

    public static void LIZIZ(Context context, int i, View view) {
        Toast toast;
        try {
            if (Build.VERSION.SDK_INT == 25 && LifecycleSDK.getTopActivity() != null) {
                toast = new Toast(LifecycleSDK.getTopActivity());
            } else {
                toast = new Toast(context);
            }
            toast.setGravity(17, 0, 0);
            toast.setDuration(i);
            toast.setView(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.toa5", "showToastSafely", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("ToastUtil", "showToastSafely meet throwable");
        }
    }

    public static void showSymbolToast(Context context, String str, int i, int i2) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ToastUtil_innerShowToast");
        transmitHandler.post(new RunnableC1146490fpc(context, str, i, i2));
    }

    public static void showSymbolToast(final Context context, final ConcurrentHashMap<String, String> concurrentHashMap, final Bitmap bitmap, final int i) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ToastUtil_innerShowToast");
        transmitHandler.post(new Runnable() { // from class: X.0fpd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z = false;
                if (TextUtils.isEmpty((CharSequence) concurrentHashMap.get("subtitle")) && bitmap == null) {
                    LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                    Context context2 = context;
                    String str = (String) concurrentHashMap.get(MiPushMessage.KEY_TITLE);
                    int i2 = i;
                    luckyDogApiConfigManager.getClass();
                    ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
                    if (iLuckyDogAppConfig != null && iLuckyDogAppConfig.showToast(context2, str, 0, i2)) {
                        return;
                    }
                    ToastUtil.LIZ(i, context, (String) concurrentHashMap.get(MiPushMessage.KEY_TITLE));
                    return;
                }
                Context context3 = context;
                ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                Bitmap bitmap2 = bitmap;
                int i3 = i;
                if (context3 != null && concurrentHashMap2 != null) {
                    Context applicationContext = context3.getApplicationContext();
                    if (applicationContext == null) {
                        LuckyDogLogger.e("ToastUtils", "showImgToast context is empty");
                        return;
                    }
                    View viewInflate = LayoutInflater.from(applicationContext).inflate(R.layout.__res_0x7f0d235e, (ViewGroup) null);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sr_res_0x7f0aae6a);
                    if (TextUtils.isEmpty((String) concurrentHashMap2.get(MiPushMessage.KEY_TITLE))) {
                        LuckyDogLogger.e("ToastUtils", "showImgToast title is empty");
                        return;
                    }
                    textView.setText((CharSequence) concurrentHashMap2.get(MiPushMessage.KEY_TITLE));
                    if (!TextUtils.isEmpty((CharSequence) concurrentHashMap2.get("subtitle"))) {
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sp_res_0x7f0aae68);
                        textView2.setText((CharSequence) concurrentHashMap2.get("subtitle"));
                        textView2.setVisibility(0);
                    }
                    if (bitmap2 != null) {
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_icon);
                        imageView.setImageBitmap(bitmap2);
                        imageView.setVisibility(0);
                    }
                    ToastUtil.LIZIZ(applicationContext, i3, viewInflate);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showImgToast context == null is ");
                if (context3 == null) {
                    z = true;
                }
                sb.append(z);
                LuckyDogLogger.e("ToastUtils", StringBuilderCache.release(sb));
            }
        });
    }
}
