package com.ss.android.ad.splash.core.model;

import X.C1147780frh;
import X.C21329618Sl;
import X.C21329718Sm;
import com.ss.android.ad.splash.api.SplashLiveEnum;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdLiveParam {
    public static final /* synthetic */ int LIZLLL = 0;
    public final List<SplashAdPeriod> LIZ;
    public final String LIZIZ;
    public SplashLiveEnum LIZJ;

    public final String LIZ() {
        boolean z;
        if (this.LIZIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        int i = C21329718Sm.LIZ[this.LIZJ.ordinal()];
        if (i != 1) {
            if (i == 2 || !Companion.LIZIZ(this)) {
                return null;
            }
            return this.LIZIZ;
        }
        return this.LIZIZ;
    }

    public static final class Companion {
        public static SplashAdLiveParam LIZ(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            List listLIZIZ = C1147780frh.LIZIZ(jSONObject, "live_time_period", AFLambdaS403S0000000_44.get$arr$(17));
            String liveButtonText = jSONObject.optString("live_button_text");
            Intrinsics.checkNotNullExpressionValue(liveButtonText, "liveButtonText");
            return new SplashAdLiveParam(listLIZIZ, liveButtonText);
        }

        public static boolean LIZIZ(SplashAdLiveParam splashAdLiveParam) {
            if (splashAdLiveParam == null) {
                return false;
            }
            int i = C21329618Sl.LIZ[splashAdLiveParam.LIZJ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    List<SplashAdPeriod> list = splashAdLiveParam.LIZ;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        for (SplashAdPeriod splashAdPeriod : list) {
                            if (jCurrentTimeMillis >= splashAdPeriod.a && jCurrentTimeMillis <= splashAdPeriod.b) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
            return true;
        }
    }

    public SplashAdLiveParam(List<SplashAdPeriod> liveTimePeriod, String liveButtonText) {
        Intrinsics.checkNotNullParameter(liveTimePeriod, "liveTimePeriod");
        Intrinsics.checkNotNullParameter(liveButtonText, "liveButtonText");
        this.LIZ = liveTimePeriod;
        this.LIZIZ = liveButtonText;
        this.LIZJ = SplashLiveEnum.LIVE_STATUS_DEFAULT;
    }
}
