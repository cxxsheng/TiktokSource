package com.ss.android.ugc.aweme.power.degrade;

import X.C13LH;
import X.C13LJ;
import X.C13LM;
import X.C13LN;
import X.C13LR;
import X.C13LT;
import X.C13LV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DegradeManager {
    public static volatile DegradeManager LIZJ;
    public final HashMap<String, Integer> LIZ = new HashMap<String, Integer>() { // from class: com.ss.android.ugc.aweme.power.degrade.DegradeManager.1
        {
            put("dou_yi_dou_sensor", 0);
            put("power_applog", 1);
            put("screen_brightness", 2);
            put("mini_app_preload", 3);
            put("alog_level", 4);
            put("terminal_ai", 5);
            put("danmaku_off", 6);
            put("night_mode", 7);
            put("alien_card", 8);
            put("anchor", 9);
            put("boost", 10);
            put("location", 11);
            put("pause_music_cover", 12);
            put("pause_music_title", 13);
            put("pitaya", 14);
            put("danmu_density", 15);
        }
    };
    public final HashMap<Integer, C13LJ> LIZIZ = new HashMap<Integer, C13LJ>() { // from class: com.ss.android.ugc.aweme.power.degrade.DegradeManager.2
        {
            put(0, new C13LR() { // from class: X.13LQ
                {
                    this.b = "dou_yi_dou_sensor";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 1, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 6, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    RelationService.INSTANCE.f2fService().LIZ(z);
                }
            });
            put(1, new C13LR() { // from class: X.13LS
                {
                    this.a = 1;
                    this.b = "power_applog";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 1, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    C20038013Lr c20038013Lr = C13LU.LIZ().LIZ;
                    if (c20038013Lr != null && z != c20038013Lr.LJIIL) {
                        c20038013Lr.LJIIL = z;
                        HandlerC20155613mx handlerC20155613mx = c20038013Lr.LJIIIZ;
                        if (handlerC20155613mx != null) {
                            handlerC20155613mx.sendEmptyMessage(0);
                        }
                    }
                }
            });
            put(2, new C13LM() { // from class: X.13LL
                {
                    this.a = 2;
                    this.b = "screen_brightness";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LM, X.C13LJ
                public final boolean LJIIIIZZ(Object obj) {
                    Object objLJIIIZ = C13LM.LJIIIZ(obj);
                    if ((objLJIIIZ instanceof Double) && Double.compare(((Double) objLJIIIZ).doubleValue(), 0.0d) < 0) {
                        return true;
                    }
                    return false;
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    float fFloatValue;
                    this.h = obj;
                    Object objLJIIIZ = C13LM.LJIIIZ(obj);
                    if (z) {
                        fFloatValue = ((Double) objLJIIIZ).floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    VideoBrightHelper.getInstance().LJIILIIL(fFloatValue + 1.0f, AppMonitor.INSTANCE.getCurrentActivity());
                }
            });
            put(3, new C13LR() { // from class: X.13Kt
                {
                    this.a = 3;
                    this.b = "mini_app_preload";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    C501450Jem.LIZ = z;
                }
            });
            put(4, new C13LN() { // from class: X.13LI
                {
                    this.a = 4;
                    this.b = "alog_level";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LN, X.C13LJ
                public final boolean LJIIIIZZ(Object obj) {
                    if (obj instanceof Integer) {
                        Integer num = (Integer) obj;
                        if (num.intValue() >= 2 && num.intValue() <= 7) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.C13LN, X.C13LJ
                public final int LIZLLL(Object obj, Object obj2) {
                    try {
                        return Integer.compare(((Integer) obj2).intValue(), ((Integer) obj).intValue());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg5", "com13", "java/lang/Exception", ProfileManager.VERSION);
                        return 0;
                    }
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    if (z) {
                        int iIntValue = ((Integer) obj).intValue();
                        try {
                            CrashlyticsWrapper.log(5, "POWER_ALogDegrade", "Degrade alog level to " + iIntValue);
                            ALog.changeLevel(iIntValue);
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.alo5", "deg", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.catchException(e);
                            return;
                        }
                    }
                    if (C1279150jHa.LIZ == -1) {
                        C1279150jHa.LIZ = 3;
                    }
                    try {
                        ALog.changeLevel(C1279150jHa.LIZ);
                        CrashlyticsWrapper.log(5, "POWER_ALogDegrade", "Resume alog level to " + C1279150jHa.LIZ);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pow.deg.alo5", "res3", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.catchException(e2);
                    }
                }
            });
            put(5, new C13LN() { // from class: X.13LG
                {
                    this.a = 5;
                    this.b = "terminal_ai";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 6, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJI(Integer num) {
                    this.g = num;
                    if (this.h != null) {
                        MLCommonService.instance().onHotDowngradeSwitchChanged(true, this.g.intValue(), ((Integer) this.h).intValue());
                    }
                }

                @Override // X.C13LN, X.C13LJ
                public final boolean LJIIIIZZ(Object obj) {
                    if (obj instanceof Integer) {
                        Integer num = (Integer) obj;
                        if (num.intValue() >= 0 && num.intValue() <= 2) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.C13LN, X.C13LJ
                public final int LIZLLL(Object obj, Object obj2) {
                    try {
                        return Integer.compare(((Integer) obj2).intValue(), ((Integer) obj).intValue());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg9", "com13", "java/lang/Exception", ProfileManager.VERSION);
                        return 0;
                    }
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    if (z) {
                        MLCommonService.instance().onHotDowngradeSwitchChanged(true, this.g.intValue(), ((Integer) obj).intValue());
                    } else {
                        MLCommonService.instance().onHotDowngradeSwitchChanged(false, this.g.intValue(), 0);
                    }
                }
            });
            put(6, new C13LV());
            put(7, new C13LR() { // from class: X.13Ks
                {
                    TiktokSkinHelper.currentSetting();
                    this.a = 7;
                    this.b = "night_mode";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    int i;
                    this.h = obj;
                    if (z) {
                        if (TiktokSkinHelper.isNightMode()) {
                            return;
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 1;
                    }
                    Keva.getRepo("setting").storeInt("appSkin", i);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("save dark mode:");
                    sb.append(i);
                    sb.append(",degrade:");
                    sb.append(z);
                    CrashlyticsWrapper.log(4, "POWER_Degrade", StringBuilderCache.release(sb));
                }
            });
            put(8, new C13LT());
            put(9, new C13LR() { // from class: X.13Kr
                public boolean j;
                public final HashMap<String, C1918970zvY> k = new HashMap<>();

                {
                    this.a = 9;
                    this.b = "anchor";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
                @Override // X.C13LJ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LJII(java.lang.Object r8) {
                    /*
                        r7 = this;
                        java.lang.Object r0 = r7.h
                        r6 = 0
                        if (r0 == 0) goto L4e
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L4e
                        boolean r0 = r7.j
                        if (r0 == 0) goto L4c
                        java.util.HashMap<java.lang.String, X.0zvY> r0 = r7.k
                        java.lang.Object r5 = r0.get(r8)
                        X.0zvY r5 = (X.C1918970zvY) r5
                        if (r5 == 0) goto L4a
                        X.02Dn r2 = X.C595102Dq.LIZ()
                        java.lang.String r1 = r5.LIZ
                        r0 = 0
                        java.lang.Object r0 = r2.LJFF(r1, r0)
                        if (r0 == 0) goto L4e
                        java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L3c
                        double r3 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.Exception -> L3c
                        java.lang.Double r0 = r5.LIZIZ     // Catch: java.lang.Exception -> L3c
                        double r1 = r0.doubleValue()     // Catch: java.lang.Exception -> L3c
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 > 0) goto L50
                        r0 = 0
                        goto L51
                    L3c:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.pow.deg.deg1"
                        java.lang.String r2 = "hadeg"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        r0 = -4
                        goto L51
                    L4a:
                        r0 = -3
                        goto L51
                    L4c:
                        r0 = -2
                        goto L51
                    L4e:
                        r0 = -1
                        goto L51
                    L50:
                        r0 = -5
                    L51:
                        java.util.Objects.toString(r8)
                        if (r0 != 0) goto L57
                        r6 = 1
                    L57:
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20035413Kr.LJII(java.lang.Object):boolean");
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    Iterator<String> itKeys;
                    Double d;
                    this.h = obj;
                    if (!this.j) {
                        synchronized (this.k) {
                            if (this.j) {
                                return;
                            }
                            JsonElement jsonElement = (JsonElement) ABManager.getInstance().getValueSafely(true, "power_degrade_anchor_config", 31744, JsonElement.class, null);
                            if (jsonElement == null) {
                                this.j = true;
                                return;
                            }
                            try {
                                try {
                                    JSONObject jSONObjectLIZIZ = FastJSONObject.LIZIZ(jsonElement);
                                    if (jSONObjectLIZIZ != null && (itKeys = jSONObjectLIZIZ.keys()) != null) {
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            JSONObject jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject(next);
                                            if (jSONObjectOptJSONObject != null) {
                                                C1918970zvY c1918970zvY = new C1918970zvY();
                                                c1918970zvY.LIZ = jSONObjectOptJSONObject.optString("fac_portrait");
                                                c1918970zvY.LIZIZ = Double.valueOf(jSONObjectOptJSONObject.optDouble("val_portrait"));
                                                String str = c1918970zvY.LIZ;
                                                if (str != null && !str.isEmpty() && (d = c1918970zvY.LIZIZ) != null && d.doubleValue() != Double.NaN) {
                                                    this.k.put(next, c1918970zvY);
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg1", "ucon", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            } finally {
                                this.j = true;
                            }
                        }
                    }
                }
            });
            put(10, new C13LM() { // from class: X.13LK
                {
                    this.a = 10;
                    this.b = "boost";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    Object objLJIIIZ = C13LM.LJIIIZ(obj);
                    try {
                        if (z) {
                            PerfLockBooster.setsGlobalBoostControlLevel(((Double) objLJIIIZ).floatValue());
                        } else {
                            PerfLockBooster.setsGlobalBoostControlLevel(1.0f);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg4", "degimp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            put(11, new C13LR() { // from class: X.13LE
                {
                    this.a = 11;
                    this.b = "location";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    SimpleLocationHelper.Companion.getINSTANCE().switchLocationMode(z);
                }
            });
            put(12, new C13LR() { // from class: X.13LO
                {
                    this.a = 12;
                    this.b = "pause_music_cover";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    C20037113Li.LIZIZ().LJIIIIZZ = z;
                }
            });
            put(13, new C13LR() { // from class: X.13LP
                {
                    this.a = 13;
                    this.b = "pause_music_title";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    C20037113Li.LIZIZ().LJIIIZ = z;
                }
            });
            put(14, new C13LH());
            put(15, new C13LN() { // from class: X.13LF
                {
                    this.a = 15;
                    this.b = "danmu_density";
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
                }

                @Override // X.C13LJ
                public final void LJ(Object obj, boolean z) {
                    this.h = obj;
                    if (z) {
                        C0XA7.LIZ = ((Integer) obj).intValue();
                    } else {
                        C0XA7.LIZ = -1;
                    }
                }
            });
        }
    };

    public static DegradeManager LIZLLL() {
        if (LIZJ == null) {
            synchronized (DegradeManager.class) {
                if (LIZJ == null) {
                    LIZJ = new DegradeManager();
                }
            }
        }
        return LIZJ;
    }

    public final HashMap<String, List<Integer>> LIZJ() {
        ArrayList arrayList;
        HashMap<String, List<Integer>> map = new HashMap<>();
        for (C13LJ c13lj : this.LIZIZ.values()) {
            if (c13lj != null && c13lj.LJII(null)) {
                String str = c13lj.b;
                synchronized (c13lj) {
                    arrayList = new ArrayList();
                    arrayList.addAll(c13lj.f.keySet());
                }
                map.put(str, arrayList);
            }
        }
        return map;
    }

    public final void LIZIZ(int i, int i2, boolean z) {
        LIZ(i, i2, Boolean.valueOf(z), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0102 A[Catch: all -> 0x016f, TryCatch #0 {, blocks: (B:12:0x001c, B:16:0x004f, B:17:0x0053, B:19:0x0064, B:23:0x0076, B:24:0x007f, B:28:0x0085, B:30:0x008d, B:31:0x008f, B:33:0x0094, B:39:0x00a4, B:69:0x011e, B:70:0x0129, B:73:0x0131, B:35:0x009c, B:37:0x00a0, B:65:0x0111, B:67:0x0117, B:42:0x00a9, B:43:0x00b7, B:45:0x00bd, B:48:0x00d1, B:50:0x00d7, B:60:0x0102, B:54:0x00ec, B:63:0x0109, B:22:0x006c), top: B:82:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r11, int r12, java.lang.Object r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.power.degrade.DegradeManager.LIZ(int, int, java.lang.Object, boolean):void");
    }
}
