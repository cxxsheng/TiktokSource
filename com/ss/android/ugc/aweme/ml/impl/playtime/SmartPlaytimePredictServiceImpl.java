package com.ss.android.ugc.aweme.ml.impl.playtime;

import X.C03W1;
import X.C131R;
import X.C131T;
import X.C136G;
import X.C136I;
import X.C19947612uV;
import X.C19948512ue;
import X.C19951012v3;
import X.C19953412vR;
import X.C199875132g;
import X.InterfaceC19936012sd;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictConfig;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictRealConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartPlaytimePredictConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartPlaytimePredictExperiment;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartPlaytimePredictServiceImpl extends SmartPlaytimePredictService implements InterfaceC19936012sd {
    public static volatile SmartPlaytimePredictServiceImpl f;
    public final Map<String, C136G> a = new ConcurrentHashMap();
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    public static SmartPlaytimePredictServiceImpl LIZ() {
        if (f == null) {
            synchronized (SmartPlaytimePredictServiceImpl.class) {
                if (f == null) {
                    f = new SmartPlaytimePredictServiceImpl();
                }
            }
        }
        return f;
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService, com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public final void checkAndInit() {
        JsonObject services;
        Object objFromJson;
        if (this.b) {
            return;
        }
        this.b = true;
        SmartPlaytimePredictConfig playtimePredictServiceConfig = SmartPlaytimePredictExperiment.INSTANCE.getPlaytimePredictServiceConfig();
        if (playtimePredictServiceConfig != null && !playtimePredictServiceConfig.getDisable() && (services = playtimePredictServiceConfig.getServices()) != null) {
            Iterator<String> it = services.keySet().iterator();
            while (it.hasNext()) {
                JsonElement jsonElement = services.get(it.next());
                if ((jsonElement instanceof JsonObject) && jsonElement != null) {
                    Gson gson = C19953412vR.LIZ;
                    Gson gson2 = C19953412vR.LIZ;
                    synchronized (gson2) {
                        objFromJson = gson2.fromJson(jsonElement, (Class<Object>) OnePlaytimePredictConfig.class);
                    }
                    configOneNewService((OnePlaytimePredictConfig) objFromJson);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService, com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public final boolean enable(String str) {
        C136G c136g;
        if (str == null || str.length() == 0 || (c136g = (C136G) ((ConcurrentHashMap) this.a).get(str)) == null) {
            return false;
        }
        return c136g.LIZIZ.enable();
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService, com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public final void ensureEnvAvailable(String str) {
        C136G c136g;
        if (str != null && str.length() != 0 && (c136g = (C136G) ((ConcurrentHashMap) this.a).get(str)) != null) {
            c136g.LIZIZ.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService
    public final boolean isEnvReady(String str) {
        C136G c136g;
        if (str == null || str.length() == 0 || (c136g = (C136G) ((ConcurrentHashMap) this.a).get(str)) == null) {
            return false;
        }
        return c136g.LIZIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService
    public final SmartOutputData lastResult(String str) {
        boolean z;
        C136G c136g;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c136g = (C136G) ((ConcurrentHashMap) this.a).get(str)) == null) {
            return null;
        }
        return c136g.LIZIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService, com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public final void configOneNewService(OnePlaytimePredictConfig onePlaytimePredictConfig) {
        SmartSceneConfig sceneConfig;
        String scene;
        C131T c131tLIZ;
        if (onePlaytimePredictConfig == null || (sceneConfig = onePlaytimePredictConfig.getSceneConfig()) == null || (scene = sceneConfig.getScene()) == null || ((ConcurrentHashMap) this.a).containsKey(scene)) {
            return;
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ != null) {
            smartServiceLIZIZ.LJFF(SmartSceneConfig.toSmartServiceConfig$default(sceneConfig, null, 1, null));
            ((ConcurrentHashMap) this.a).put(scene, new C136G(scene, smartServiceLIZIZ, onePlaytimePredictConfig));
        }
        if (!this.c && onePlaytimePredictConfig.getTrigger() == 2) {
            this.c = true;
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("play_call_playtime", this);
        } else if (!this.d && onePlaytimePredictConfig.getTrigger() == 1) {
            this.d = true;
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("play_first_frame", this);
        } else if (!this.e && onePlaytimePredictConfig.getTrigger() == 3) {
            this.e = true;
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("play_stop", this);
        }
        OnePlaytimePredictRealConfig realConfig = onePlaytimePredictConfig.getRealConfig();
        if (realConfig != null && (c131tLIZ = C19951012v3.LIZ(scene)) != null) {
            c131tLIZ.LJIIIIZZ(sceneConfig, new C131R(realConfig, sceneConfig));
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Aweme awemeLIZ;
        String strLJIIIZ;
        Aweme awemeLIZ2;
        String strLJIIIZ2;
        Aweme awemeLIZ3;
        String strLJIIIZ3;
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != -1877535187) {
            if (iHashCode != -1704536429) {
                if (iHashCode == 1168529143 && type.equals("play_call_playtime")) {
                    for (Map.Entry entry : ((ConcurrentHashMap) this.a).entrySet()) {
                        if (((C136G) entry.getValue()).LIZJ.getTrigger() == 2) {
                            if (c19948512ue != null) {
                                awemeLIZ3 = C19947612uV.LIZ(c19948512ue);
                                strLJIIIZ3 = c19948512ue.LJIIIZ("enterType");
                            } else {
                                awemeLIZ3 = null;
                                strLJIIIZ3 = null;
                            }
                            predict((String) entry.getKey(), C199875132g.LJFF(awemeLIZ3, strLJIIIZ3), null);
                        }
                    }
                    return;
                }
                return;
            }
            if (type.equals("play_first_frame")) {
                for (Map.Entry entry2 : ((ConcurrentHashMap) this.a).entrySet()) {
                    if (((C136G) entry2.getValue()).LIZJ.getTrigger() == 1) {
                        if (c19948512ue != null) {
                            awemeLIZ2 = C19947612uV.LIZ(c19948512ue);
                            strLJIIIZ2 = c19948512ue.LJIIIZ("enterType");
                        } else {
                            awemeLIZ2 = null;
                            strLJIIIZ2 = null;
                        }
                        predict((String) entry2.getKey(), C199875132g.LJFF(awemeLIZ2, strLJIIIZ2), null);
                    }
                }
                return;
            }
            return;
        }
        if (type.equals("play_stop")) {
            for (Map.Entry entry3 : ((ConcurrentHashMap) this.a).entrySet()) {
                if (((C136G) entry3.getValue()).LIZJ.getTrigger() == 3) {
                    if (c19948512ue != null) {
                        awemeLIZ = C19947612uV.LIZ(c19948512ue);
                        strLJIIIZ = c19948512ue.LJIIIZ("enterType");
                    } else {
                        awemeLIZ = null;
                        strLJIIIZ = null;
                    }
                    predict((String) entry3.getKey(), C199875132g.LJFF(awemeLIZ, strLJIIIZ), null);
                }
            }
        }
    }

    public final void LIZIZ(String str, SmartInputData smartInputData, C136I c136i) {
        boolean zSuccess;
        int errorCode;
        SmartOutputData smartOutputDataLastResult = lastResult(str);
        if (c136i != null) {
            if (smartOutputDataLastResult != null) {
                zSuccess = smartOutputDataLastResult.success();
                errorCode = smartOutputDataLastResult.getErrorCode();
            } else {
                zSuccess = false;
                errorCode = -4;
            }
            c136i.LIZ(zSuccess, errorCode, smartOutputDataLastResult);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService, com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService
    public final void predict(String str, final SmartInputData smartInputData, final C136I c136i) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (c136i != null) {
                c136i.LIZ(false, -1, null);
                return;
            }
            return;
        }
        C136G c136g = (C136G) ((ConcurrentHashMap) this.a).get(str);
        if (c136g == null) {
            if (c136i != null) {
                c136i.LIZ(false, -1, null);
                return;
            }
            return;
        }
        if (AppMonitor.INSTANCE.isAppBackground()) {
            LIZIZ(str, smartInputData, c136i);
            return;
        }
        if (c136g.LIZJ.getSkipCount() > 0 && c136g.LIZLLL < c136g.LIZJ.getSkipCount()) {
            c136g.LIZLLL++;
            LIZIZ(str, smartInputData, c136i);
            return;
        }
        if (c136g.LIZJ.getRunTimeGap() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - c136g.LJ < c136g.LIZJ.getRunTimeGap()) {
                LIZIZ(str, smartInputData, c136i);
                return;
            }
            c136g.LJ = jCurrentTimeMillis;
        }
        if (c136g.LIZJ.getRunFeedGap() > 0) {
            if (c136g.LJFF < c136g.LIZJ.getRunFeedGap()) {
                c136g.LJFF++;
                LIZIZ(str, smartInputData, c136i);
                return;
            }
            c136g.LJFF = 0;
        }
        c136g.LJI++;
        c136g.LIZIZ.LJIIJJI(c136g.LIZJ.getRunDelay(), smartInputData, new SmartService.Callback(smartInputData, c136i) { // from class: X.136H
            public final /* synthetic */ C136I LIZ;

            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
            public final void onSmartResult(SmartOutputData smartOutputData) {
                boolean zSuccess;
                int errorCode;
                C136I c136i2 = this.LIZ;
                if (c136i2 != null) {
                    if (smartOutputData != null) {
                        zSuccess = smartOutputData.success();
                        errorCode = smartOutputData.getErrorCode();
                    } else {
                        zSuccess = false;
                        errorCode = -4;
                    }
                    c136i2.LIZ(zSuccess, errorCode, smartOutputData);
                }
            }

            {
                this.LIZ = c136i;
            }
        });
    }
}
