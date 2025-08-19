package com.ss.android.ugc.aweme.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class StringExt_androidKt {
    public static final JSONObject toJSONObjectOrNull(String str) {
        try {
            if (StringExtKt.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.StringExt_androidKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
