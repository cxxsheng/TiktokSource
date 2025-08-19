package com.bytedance.ug.sdk.luckydog.api.settings;

import X.C204940151b;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.news.common.settings.LazyConfig;
import com.bytedance.news.common.settings.SettingsConfig;
import com.bytedance.news.common.settings.api.RequestService;
import com.bytedance.news.common.settings.api.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes37.dex */
public class LuckyDogSettingsManager {
    public static final IndividualManager LIZ = IndividualManager.obtainManager("luckydog_settings");
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static String LIZJ = null;
    public static volatile boolean LIZLLL = false;

    public static LuckyDogLocalSettings getLocalSettings() {
        try {
            return (LuckyDogLocalSettings) LIZ.obtain(LuckyDogLocalSettings.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.set1.luc28", "glocset1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            LuckyDogLogger.e("LuckyDogSettingsManager", "getLocalSettings meet error, " + th);
            return null;
        }
    }

    public static synchronized void LIZ(final Context context) {
        LuckyDogLogger.i("LuckyDogSettingsManager", "init is called");
        AtomicBoolean atomicBoolean = LIZIZ;
        if (atomicBoolean.get()) {
            return;
        }
        LIZ.init(new LazyConfig() { // from class: X.0qMR
            @Override // com.bytedance.news.common.settings.LazyConfig
            public final SettingsConfig create() {
                Context context2 = context;
                IndividualManager individualManager = LuckyDogSettingsManager.LIZ;
                SettingsConfig.Builder builder = new SettingsConfig.Builder();
                builder.context(context2);
                builder.requestService(new RequestService() { // from class: X.0qMS
                    @Override // com.bytedance.news.common.settings.api.RequestService
                    public final Response request() {
                        IndividualManager individualManager2 = LuckyDogSettingsManager.LIZ;
                        return null;
                    }
                });
                return builder.build();
            }
        });
        atomicBoolean.compareAndSet(false, true);
    }

    public static String LIZIZ(StringBuilder sb) {
        String host;
        ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
        String str = null;
        if (iLuckyDogCommonSettingsService != null) {
            sb.append(" settingsNonNull");
            C204940151b c204940151b = (C204940151b) iLuckyDogCommonSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.domain", C204940151b.class);
            if (c204940151b != null) {
                sb.append(" domainNonNull");
                String strLIZ = c204940151b.LIZ();
                if (!TextUtils.isEmpty(strLIZ)) {
                    sb.append(" dogSettingsDomainNotEmpty");
                    String str2 = strLIZ + "/";
                    try {
                        host = Uri.parse(str2).getHost();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.set1.luc28", "par5sev", "java/lang/Exception", ProfileManager.VERSION);
                        host = null;
                    }
                    if (host != null) {
                        str = str2;
                    }
                    sb.append(" authority=");
                    sb.append(host);
                }
            }
        }
        return str;
    }
}
