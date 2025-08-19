package com.ss.android.ugc.aweme.shortvideo.model;

import X.C2268221DjV;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* loaded from: classes9.dex */
public class SimpleAVChallenge {
    public static final Gson GSON = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
    public String challengeName;
    public String cid;
    public String stickerId;
    public int type;
    public int userCount;
    public long viewCount = -1;

    public static SimpleAVChallenge LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (SimpleAVChallenge) GSON.fromJson(str, SimpleAVChallenge.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mo.sim26", "des2fj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZIZ(SimpleAVChallenge simpleAVChallenge) {
        try {
            return GSON.toJson(simpleAVChallenge);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mo.sim26", "ser6tstr2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
