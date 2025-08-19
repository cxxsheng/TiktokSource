package com.ss.android.ugc.aweme.miniluna;

import X.C14B2;
import X.C19813712Xk;
import X.C2194581Ao1;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class MusicPluginGlueService implements IMusicPluginGlueService {
    public static volatile MusicPluginGlueService LIZ;

    public static MusicPluginGlueService LJFF() {
        if (LIZ == null) {
            synchronized (MusicPluginGlueService.class) {
                if (LIZ == null) {
                    LIZ = new MusicPluginGlueService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.IMusicPluginGlueService
    public final void LIZLLL() {
    }

    public static IMusicPluginGlueService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicPluginGlueService.class, false);
        if (serviceFromMap != null) {
            return (IMusicPluginGlueService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.IMusicPluginGlueService
    public final boolean LIZ(C2194581Ao1 c2194581Ao1) {
        if (TTVideoEngine.getCacheInfo(C14B2.LIZ(c2194581Ao1)) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.IMusicPluginGlueService
    public final void LIZJ(String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C19813712Xk.LIZIZ.LIZJ(msg, null);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.IMusicPluginGlueService
    public final void LIZIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.ss.android.ugc.aweme.miniluna.MusicPluginGlueService", "com.ss.android.ugc.aweme.miniluna.MusicPluginGlueService", "mobByIMusicExternalService", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
