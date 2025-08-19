package com.bytedance.crash.dumper;

import X.C0HKA;
import X.C0HKD;
import X.C1264990iuk;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.Serializable;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LocaleInfo implements Serializable {
    public static final long serialVersionUID = 1;
    public final String mNetworkAccessType = getNetworkAccessType();
    public final int mTimeZone = getTimeZone();

    public static int getTimeZone() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        int i = -12;
        if (rawOffset >= -12) {
            i = 12;
            if (rawOffset <= 12) {
                return rawOffset;
            }
        }
        return i;
    }

    public static String getNetworkAccessType() {
        char c;
        Context contextLJ;
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            contextLJ = C1264990iuk.LJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.uti.Net", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (contextLJ != null && (connectivityManager = (ConnectivityManager) contextLJ.getSystemService("connectivity")) != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
            int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
            c = 1;
            if (1 != type) {
                if (type == 0) {
                    switch (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType((TelephonyManager) contextLJ.getSystemService("phone"))) {
                        case 2:
                            c = 3;
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            c = 4;
                            break;
                        case 4:
                        case 7:
                        case 11:
                        case 16:
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        case 18:
                        case 19:
                        default:
                            c = 2;
                            break;
                        case 13:
                            c = 5;
                            break;
                        case 20:
                            c = 6;
                            break;
                    }
                } else {
                    c = 2;
                }
            }
        } else {
            c = 0;
        }
        String str = C0HKD.LIZ[c];
        if (TextUtils.isEmpty(str)) {
            return "unknown";
        }
        return str;
    }

    public static void putTo(JSONObject jSONObject) {
        putTo(jSONObject, null);
    }

    public static void dump(File file) {
        C0HKA.LIZIZ(new File(file, "locale.inf"), new LocaleInfo());
    }

    public static LocaleInfo load(File file) {
        return (LocaleInfo) C0HKA.LIZ(new File(file, "locale.inf"));
    }

    public static void putTo(JSONObject jSONObject, File file) {
        LocaleInfo localeInfo;
        if (file != null) {
            localeInfo = load(file);
            if (localeInfo == null) {
                return;
            }
        } else {
            localeInfo = new LocaleInfo();
        }
        try {
            jSONObject.put("access", localeInfo.mNetworkAccessType);
            jSONObject.put("timezone", localeInfo.mTimeZone);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.dumper.LocaleInfo", "putTo", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
