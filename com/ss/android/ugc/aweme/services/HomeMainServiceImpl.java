package com.ss.android.ugc.aweme.services;

import X.C20223013xp;
import X.C21626519dc;
import X.C858760Xfj;
import X.InterfaceC1277160jEN;
import X.InterfaceC1296730jjw;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.commercialize.log.OpenAppBackLogParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.service.HomeMainService;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class HomeMainServiceImpl implements HomeMainService {
    public static volatile HomeMainServiceImpl singletonServiceImplInstanceOfSPI;

    public static HomeMainServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (HomeMainServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new HomeMainServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.service.HomeMainService
    public InterfaceC1277160jEN getOpenAppBackLogWatcher() {
        return new InterfaceC1277160jEN() { // from class: X.159o
            public static final C205162159p a = new Object() { // from class: X.159p
            };
            public static long b;
            public static String c;

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() throws JSONException {
                HashMap map;
                b = System.currentTimeMillis();
                a.getClass();
                if (TextUtils.isEmpty(c)) {
                    c = SharePrefCache.inst().getOpenAppBackLogParams().getCache();
                }
                if (TextUtils.isEmpty(c)) {
                    return;
                }
                Gson gson = new Gson();
                if (TextUtils.isEmpty(c)) {
                    c = SharePrefCache.inst().getOpenAppBackLogParams().getCache();
                }
                OpenAppBackLogParams openAppBackLogParams = (OpenAppBackLogParams) GsonProtectorUtils.fromJson(gson, c, OpenAppBackLogParams.class);
                if (openAppBackLogParams != null && !TextUtils.isEmpty(openAppBackLogParams.getTag()) && openAppBackLogParams.getAwemeRawAd() != null) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    String refer = openAppBackLogParams.getRefer();
                    if (refer != null) {
                        map = new HashMap();
                        map.put("refer", refer);
                    } else {
                        map = null;
                    }
                    JSONObject jSONObjectLJIIZILJ = AnonymousClass1980.LJIIZILJ(applicationContext, openAppBackLogParams.getAwemeRawAd(), false, map);
                    long startTime = b - openAppBackLogParams.getStartTime();
                    if (startTime <= TimeUnit.HOURS.toMillis(24L)) {
                        try {
                            jSONObjectLJIIZILJ.put("duration", startTime);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.ope130", "senl", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        String tag = openAppBackLogParams.getTag();
                        AwemeRawAd awemeRawAd = openAppBackLogParams.getAwemeRawAd();
                        Intrinsics.checkNotNull(awemeRawAd);
                        AnonymousClass1980.onV1AdEvent(applicationContext, tag, "open_appback", jSONObjectLJIIZILJ, awemeRawAd, (Aweme) null);
                    }
                }
                a.getClass();
                c = "";
                SharePrefCache.inst().getOpenAppBackLogParams().LIZLLL("", true);
            }
        };
    }

    public static HomeMainService createHomeMainServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(HomeMainService.class, z);
        if (serviceFromMap != null) {
            return (HomeMainService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.service.HomeMainService
    public void sendPageRefreshEvent(FragmentActivity activity, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C20223013xp.LIZ(activity).Zk1(num);
    }

    @Override // com.ss.android.ugc.aweme.service.HomeMainService
    public InterfaceC1296730jjw createScrollSwitchHelper(Context context, ScrollableViewPager viewPager, C858760Xfj adapter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return new C21626519dc(context, viewPager, adapter);
    }
}
