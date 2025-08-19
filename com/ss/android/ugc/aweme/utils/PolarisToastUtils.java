package com.ss.android.ugc.aweme.utils;

import X.C779860Ubl;
import X.C817760Vvn;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.utils.PolarisToastUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes19.dex */
public final class PolarisToastUtils {
    public static void LJ(final Context context, final String str) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LIZIZ(context, str, 0, R.color.__res_0x7f060d3c, 12.0f, 1, 1);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PolarisToastUtils_showLongToast");
        transmitHandler.post(new Runnable() { // from class: X.0fdl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PolarisToastUtils.LIZIZ(context, str, 0, R.color.__res_0x7f060d3c, 12.0f, 1, 1);
            }
        });
    }

    public static void LIZJ(int i, Context context, String str) {
        LIZLLL(R.drawable.__res_0x7f0823a0, str, R.color.__res_0x7f060d3c, context, i);
    }

    public static void LIZLLL(final int i, final String str, final int i2, final Context context, final int i3) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            if (i == R.drawable.__res_0x7f0823a0) {
                LIZIZ(context, str, i, i2, 12.0f, i3, 3);
                return;
            } else {
                LIZIZ(context, str, i, i2, 2.0f, i3, 2);
                return;
            }
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PolarisToastUtils_showIconToast");
        transmitHandler.post(new Runnable() { // from class: X.0fdm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i;
                if (i4 == R.drawable.__res_0x7f0823a0) {
                    PolarisToastUtils.LIZIZ(context, str, i4, i2, 12.0f, i3, 3);
                } else {
                    PolarisToastUtils.LIZIZ(context, str, i4, i2, 2.0f, i3, 2);
                }
            }
        });
    }

    public static View LIZ(Context context, String str, int i, int i2, float f, int i3) {
        int i4;
        View viewInflate;
        int i5;
        int i6;
        int iLIZIZ = C817760Vvn.LIZIZ(i2);
        float fDip2Px = UIUtils.dip2Px(context, f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iLIZIZ);
        gradientDrawable.setCornerRadius(fDip2Px);
        String[] strArrSplit = null;
        if (i3 != 2) {
            if (i3 != 3) {
                IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
                if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.largeFontEnable()) {
                    i6 = R.layout.__res_0x7f0d14dd;
                } else {
                    i6 = R.layout.__res_0x7f0d14dc;
                }
                viewInflate = LayoutInflater.from(context).inflate(i6, (ViewGroup) null);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b);
                if (textView != null) {
                    textView.setText(str);
                }
            } else {
                IUgLargeFontService iUgLargeFontServiceLIZ2 = UgLargeFontServiceDefaultImpl.LIZ();
                if (iUgLargeFontServiceLIZ2 != null && iUgLargeFontServiceLIZ2.largeFontEnable()) {
                    i5 = R.layout.__res_0x7f0d1498;
                } else {
                    i5 = R.layout.__res_0x7f0d1497;
                }
                viewInflate = LayoutInflater.from(context).inflate(i5, (ViewGroup) null);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j47);
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j48);
                if (str != null) {
                    strArrSplit = str.split("\n", 2);
                }
                if (strArrSplit == null) {
                    textView2.setVisibility(8);
                    textView3.setVisibility(8);
                } else if (strArrSplit.length == 2) {
                    int i7 = -1;
                    int length = str.length() - 1;
                    while (true) {
                        if (length < 0) {
                            break;
                        }
                        if ('\n' == str.charAt(length)) {
                            i7 = length;
                            break;
                        }
                        length--;
                    }
                    String strSubstring = str.substring(0, i7);
                    String strSubstring2 = str.substring(i7 + 1);
                    if (!strSubstring2.matches("已赚[0-9]+金币") && !strSubstring2.matches("金币\\+[0-9]+") && !strSubstring2.matches("成功获得[0-9]+金币")) {
                        textView3.setText(str);
                        textView2.setVisibility(8);
                        textView3.setVisibility(0);
                    } else {
                        String strReplaceAll = strSubstring2.replaceAll("[^0-9]", "");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("+");
                        sb.append(strReplaceAll);
                        textView2.setText(StringBuilderCache.release(sb));
                        textView3.setText(strSubstring);
                        textView2.setVisibility(0);
                        textView3.setVisibility(0);
                    }
                } else if (str.matches("恭喜获得[0-9]+金币")) {
                    String strReplaceAll2 = str.replaceAll("[^0-9]", "");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("+");
                    sb2.append(strReplaceAll2);
                    textView2.setText(StringBuilderCache.release(sb2));
                    textView3.setText("恭喜获得金币");
                    textView2.setVisibility(0);
                    textView3.setVisibility(0);
                } else {
                    textView3.setText(str);
                    textView2.setVisibility(8);
                    textView3.setVisibility(0);
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r__res_0x7f0aae51);
                if (imageView != null) {
                    imageView.setImageResource(i);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r7_res_0x7f0aae49);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                    return viewInflate;
                }
            }
        } else {
            IUgLargeFontService iUgLargeFontServiceLIZ3 = UgLargeFontServiceDefaultImpl.LIZ();
            if (iUgLargeFontServiceLIZ3 != null && iUgLargeFontServiceLIZ3.largeFontEnable()) {
                i4 = R.layout.__res_0x7f0d1496;
            } else {
                i4 = R.layout.__res_0x7f0d1495;
            }
            viewInflate = LayoutInflater.from(context).inflate(i4, (ViewGroup) null);
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b);
            if (textView4 != null) {
                textView4.setText(str);
            }
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r__res_0x7f0aae51);
            if (imageView2 != null) {
                imageView2.setImageResource(i);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sc_res_0x7f0aae5b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(gradientDrawable);
                return viewInflate;
            }
        }
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Context context, String str, int i, int i2, float f, int i3, int i4) {
        Context currentActivity;
        if (context instanceof Activity) {
            currentActivity = (Activity) context;
        } else {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (currentActivity == 0) {
            C779860Ubl.LIZJ("PolarisToastUtils", "showToast failed, activity=null");
            return;
        }
        try {
            final PopupToast popupToast = new PopupToast(currentActivity, LIZ(currentActivity, str, i, i2, f, i4));
            int i5 = 3000;
            if (i3 != 0 && i3 == 1) {
                i5 = 3500;
            }
            popupToast.showToast(0, 0, 17, i5);
            if (currentActivity instanceof LifecycleOwner) {
                ((LifecycleOwner) currentActivity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0fdk
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public void onDestroy() {
                        C779860Ubl.LIZJ("PolarisToastUtils", "popupToast dismiss due to activity destroy, $popupToast");
                        popupToast.hidePopupToast();
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.pol9", "s", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showToast failed, e");
            sb.append(th.getMessage());
            C779860Ubl.LIZIZ("PolarisToastUtils", StringBuilderCache.release(sb));
        }
    }
}
