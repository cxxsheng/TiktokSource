package com.ss.android.ugc.aweme.ml.feature.portrait.infra;

import X.C01BH;
import X.C106Z;
import X.C19908812oF;
import X.C19929112rW;
import X.C19929712rc;
import X.C19929812rd;
import X.C19930612rl;
import X.C19932612s5;
import X.C19932912s8;
import X.C19933012s9;
import X.C19933112sA;
import X.C19934112sK;
import X.InterfaceC19929512ra;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.portrait.api.IAppPortraitInitialize;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.config.EventWithPortraitsConfig;
import com.ss.android.portrait.api.config.PortraitCenterConfig;
import com.ss.android.portrait.api.config.UploadPortraitConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.feature.portrait.control.PortraitsCenterMonitorConfig;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AppPortraitInitializeImpl implements IAppPortraitInitialize {
    public static volatile AppPortraitInitializeImpl LIZ;

    public static AppPortraitInitializeImpl LIZ() {
        if (LIZ == null) {
            synchronized (AppPortraitInitializeImpl.class) {
                if (LIZ == null) {
                    LIZ = new AppPortraitInitializeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.portrait.api.IAppPortraitInitialize
    public final void tryInit() {
        if (!C106Z.LIZ) {
            synchronized (C106Z.class) {
                if (C106Z.LIZ) {
                    return;
                }
                C19908812oF.LIZ = false;
                C19932912s8.LIZ = new InterfaceC19929512ra() { // from class: X.12sE
                    @Override // X.InterfaceC19929512ra
                    public final void LIZJ(C19928812rT resultCallback) {
                        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
                    }

                    @Override // X.InterfaceC19929512ra
                    public final void LIZLLL(String key, String strategyName) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
                    }

                    @Override // X.InterfaceC19929512ra
                    public final void LJFF() {
                    }

                    @Override // X.InterfaceC19929512ra
                    public final ArrayList<AbstractC19909312oK> LIZ() {
                        return CollectionsKt__CollectionsKt.arrayListOf(C19933712sG.LIZ, C19932312s2.LIZ, C19908712oE.LIZ);
                    }

                    @Override // X.InterfaceC19929512ra
                    public final EventWithPortraitsConfig LIZIZ() {
                        EventWithPortraitsConfig eventWithPortraitsConfig = (EventWithPortraitsConfig) ABManager.getInstance().getValueSafely(true, "event_with_portrait_config", 31744, EventWithPortraitsConfig.class, null);
                        if (eventWithPortraitsConfig == null) {
                            return null;
                        }
                        return eventWithPortraitsConfig;
                    }

                    @Override // X.InterfaceC19929512ra
                    public final UploadPortraitConfig LJ() {
                        UploadPortraitConfig uploadPortraitConfig = (UploadPortraitConfig) ABManager.getInstance().getValueSafely(true, "cl_ptr_rpt_config", 31744, UploadPortraitConfig.class, null);
                        if (uploadPortraitConfig == null) {
                            return null;
                        }
                        return uploadPortraitConfig;
                    }

                    @Override // X.InterfaceC19929512ra
                    public final PortraitCenterConfig LJI() {
                        PortraitCenterConfig portraitCenterConfig = new PortraitCenterConfig();
                        portraitCenterConfig.setEnable(C01BH.LIZ());
                        if (!C19933612sF.LIZJ) {
                            ABManager aBManager = ABManager.getInstance();
                            PortraitsCenterMonitorConfig portraitsCenterMonitorConfig = C19933612sF.LIZ;
                            PortraitsCenterMonitorConfig portraitsCenterMonitorConfig2 = (PortraitsCenterMonitorConfig) aBManager.getValueSafely(true, "client_portrait_center_monitor", 31744, PortraitsCenterMonitorConfig.class, portraitsCenterMonitorConfig);
                            if (portraitsCenterMonitorConfig2 != null) {
                                portraitsCenterMonitorConfig = portraitsCenterMonitorConfig2;
                            }
                            C19933612sF.LIZIZ = portraitsCenterMonitorConfig;
                            C19933612sF.LIZJ = true;
                        }
                        PortraitsCenterMonitorConfig portraitsCenterMonitorConfig3 = C19933612sF.LIZIZ;
                        portraitCenterConfig.setRuleConfigEnable(portraitsCenterMonitorConfig3.getRuleConfigEnable());
                        portraitCenterConfig.setReportEnable(portraitsCenterMonitorConfig3.getReportEnable());
                        portraitCenterConfig.setReportUserRate(portraitsCenterMonitorConfig3.getReportUserRate());
                        portraitCenterConfig.setInitDelayMS(portraitsCenterMonitorConfig3.getInitDelayMS());
                        portraitCenterConfig.setRequestDelayMS(portraitsCenterMonitorConfig3.getRequestDelayMS());
                        portraitCenterConfig.setReportDelayMS(portraitsCenterMonitorConfig3.getReportDelayMS());
                        return portraitCenterConfig;
                    }

                    @Override // X.InterfaceC19929512ra
                    public final void reportEvent(String eventName, JSONObject params) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, params, "com.ss.android.ugc.aweme.ml.feature.portrait.infra.AppPortraitInterfaceImpl", "com.ss.android.ugc.aweme.ml.feature.portrait.infra.AppPortraitInterfaceImpl", "reportEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                    }
                };
                if (C01BH.LIZ()) {
                    C19929812rd c19929812rd = C19929712rc.LJFF;
                    C19934112sK c19934112sK = new C19929712rc() { // from class: X.12sK
                        /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
                        /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
                        @Override // X.C19929712rc
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.String LIZJ(java.lang.String r15, java.lang.String r16, org.json.JSONObject r17, java.util.HashMap r18) throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 316
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C19934112sK.LIZJ(java.lang.String, java.lang.String, org.json.JSONObject, java.util.HashMap):java.lang.String");
                        }
                    };
                    c19929812rd.getClass();
                    C19929712rc.LJ = c19934112sK;
                    C19930612rl.e = C19933112sA.LIZ;
                    C19932612s5.LIZ = C19933012s9.LIZ;
                    PortraitCenterService.LJIIJ.getClass();
                    PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    portraitCenterServiceLIZ.getClass();
                    if (!portraitCenterServiceLIZ.LIZIZ) {
                        portraitCenterServiceLIZ.LIZIZ = true;
                        if (applicationContext != null) {
                            applicationContext.getApplicationContext();
                        }
                    }
                }
                C106Z.LIZ = true;
            }
        }
    }
}
