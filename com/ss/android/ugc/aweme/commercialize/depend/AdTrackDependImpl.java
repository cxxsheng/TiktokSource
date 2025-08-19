package com.ss.android.ugc.aweme.commercialize.depend;

import X.C01Z8;
import X.C1295390jhm;
import X.C14YV;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.commercialize.log.RawURLGetter;
import com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.global.config.settings.SettingsManagerProxy;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AdTrackDependImpl implements IAdTrackDepend {
    public static volatile AdTrackDependImpl LIZ;

    public static AdTrackDependImpl LJFF() {
        if (LIZ == null) {
            synchronized (AdTrackDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdTrackDependImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final String getBaseUrl() {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        return API_URL_PREFIX_SI;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final ExecutorService LIZ() {
        ExecutorService executorService = MobClickHelper.getExecutorService();
        Intrinsics.checkNotNullExpressionValue(executorService, "getExecutorService(...)");
        return executorService;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final String LIZJ() {
        String adTrackerConfig = C01Z8.LIZIZ.LIZ.getAdTrackerConfig();
        Intrinsics.checkNotNullExpressionValue(adTrackerConfig, "getAdTrackerConfig(...)");
        return adTrackerConfig;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final SharedPreferences LJ() {
        SharedPreferences sharePref = SharePrefCache.inst().getSharePref();
        Intrinsics.checkNotNullExpressionValue(sharePref, "getSharePref(...)");
        return sharePref;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final String getUserAgent() {
        int i;
        String string;
        if (ABManager.getInstance().getBooleanValue(true, "commerce_use_webview_ua_douyin", 31744, false)) {
            string = RawURLGetter.LIZ();
        } else {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            StringBuilder sb = new StringBuilder();
            sb.append(applicationContext.getPackageName());
            sb.append('/');
            synchronized (C1295390jhm.LIZ) {
                if (C1295390jhm.LIZIZ == 0) {
                    try {
                        C1295390jhm.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(applicationContext.getPackageManager(), applicationContext.getPackageName(), 0).versionCode;
                    } catch (PackageManager.NameNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.use95", "versionFromContext", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                        throw new IllegalStateException("Cannot determine package version");
                    }
                }
                i = C1295390jhm.LIZIZ;
            }
            sb.append(i);
            sb.append(" (Linux; U; Android ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("; ");
            sb.append(Locale.getDefault().toString());
            String str = Build.MODEL;
            if (str.length() > 0) {
                sb.append("; ");
                sb.append(str);
            }
            String str2 = Build.ID;
            if (str2.length() > 0) {
                sb.append("; Build/");
                sb.append(str2);
            }
            sb.append("; Cronet/TTNetVersion:0936b3ee 2025-07-23 QuicVersion:40cc763c 2025-07-01)");
            string = sb.toString();
        }
        Intrinsics.checkNotNullExpressionValue(string, "getUserAgent(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final int LIZIZ(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof CronetIOException) {
            return ((CronetIOException) e).getStatusCode();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.track.IAdTrackDepend
    public final void LIZLLL(final Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        SettingsManagerProxy.inst().registerSettingsWatcher(new C14YV() { // from class: X.0jhl
            @Override // X.C14YV
            public final void change(IESSettingsProxy it) {
                Intrinsics.checkNotNullParameter(it, "it");
                callback.invoke();
            }
        }, false);
    }
}
