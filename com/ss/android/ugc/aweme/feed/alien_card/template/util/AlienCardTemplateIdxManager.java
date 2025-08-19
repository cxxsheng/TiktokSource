package com.ss.android.ugc.aweme.feed.alien_card.template.util;

import X.C899003Wn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class AlienCardTemplateIdxManager {
    public static final AlienCardTemplateIdxManager LIZ = new AlienCardTemplateIdxManager();
    public static final AlienCardTemplateIdxManager$alienCardTemplateIdxInfos$1 LIZIZ = new AlienCardTemplateIdxManager$alienCardTemplateIdxInfos$1();

    public static JSONObject LIZ(Aweme aweme) {
        String aid;
        Object objCreateFailure;
        String str;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        JSONObject jSONObject;
        Object obj = null;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return null;
        }
        C899003Wn c899003Wn = (C899003Wn) LIZIZ.get((Object) aid);
        if (c899003Wn == null || (jSONObject = c899003Wn.LIZJ) == null) {
            try {
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || (feedCardEventTrackInfo = feedCardTemplateInfo.eventTrack) == null || (str = feedCardEventTrackInfo.businessInfo) == null) {
                    str = "{}";
                }
                objCreateFailure = new JSONObject(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.tem.uti.ali6", "rebusijson", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (JSONObject) obj;
        }
        return jSONObject;
    }
}
