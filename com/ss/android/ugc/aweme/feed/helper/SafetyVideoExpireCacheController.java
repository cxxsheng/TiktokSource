package com.ss.android.ugc.aweme.feed.helper;

import X.C20200913uG;
import android.os.SystemClock;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.VideoPlaySafeCheckCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SafetyVideoExpireCacheController {
    public final VideoPlaySafeCheckCache.VideoPlySafeCheckConfig LIZ;
    public final Lazy LIZIZ;

    public SafetyVideoExpireCacheController() {
        VideoPlaySafeCheckCache.VideoPlySafeCheckConfig videoPlySafeCheckConfig = VideoPlaySafeCheckCache.LIZ;
        this.LIZ = (VideoPlaySafeCheckCache.VideoPlySafeCheckConfig) VideoPlaySafeCheckCache.LIZIZ.getValue();
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 109));
    }

    public final boolean LIZIZ(String str) {
        Long l = (Long) ((RenamedLruCache) this.LIZIZ.getValue()).get(str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (l != null && l.longValue() >= jElapsedRealtime) {
            return false;
        }
        return true;
    }

    public static void LIZ(C20200913uG mobParam) {
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", mobParam.LIZ);
            jSONObject.put("page_type", mobParam.LIZIZ);
            jSONObject.put("video_safety_type", mobParam.LIZJ);
            jSONObject.put("dyq_live", mobParam.LJFF);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, mobParam.LJI);
            jSONObject.put("aid", mobParam.LJII);
            jSONObject.put("current_is_Not_feed_current", mobParam.LIZLLL);
            jSONObject.put("check_item_count", mobParam.LJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_safety_check", jSONObject, "com.ss.android.ugc.aweme.feed.helper.SafetyVideoExpireCacheController", "com.ss.android.ugc.aweme.feed.helper.SafetyVideoExpireCacheController", "mobVideoSafetyCheck$common_feed_release", "(Lcom/ss/android/ugc/aweme/feed/helper/VideoSafetyMobParam;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.h.saf14", "mobVideoSafetyCheck$common_feed_release", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere("mobVideoSafetyCheck");
        }
    }
}
