package com.ss.android.ugc.aweme.player.sdk.api;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public interface INorPrepareEventTimeListener {

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static JSONObject $default$getFirstFrameTimePeriod(INorPrepareEventTimeListener iNorPrepareEventTimeListener, String str) {
            return null;
        }

        public static HashMap $default$getVideoAudioNotSyncInfo(INorPrepareEventTimeListener iNorPrepareEventTimeListener, String str) {
            return null;
        }

        public static void $default$onSplitFirstFrameTimeCallback(INorPrepareEventTimeListener iNorPrepareEventTimeListener, String str, JSONObject jSONObject) {
        }

        public static void $default$onVideoAudioNotSyncCallback(INorPrepareEventTimeListener iNorPrepareEventTimeListener, String str, Map map) {
        }
    }

    void LIZ(long j);

    void LIZIZ(long j);

    void LIZJ(String str, Map map);

    void LIZLLL(String str, JSONObject jSONObject);
}
