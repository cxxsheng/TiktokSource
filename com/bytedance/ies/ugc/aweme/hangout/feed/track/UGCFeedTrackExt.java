package com.bytedance.ies.ugc.aweme.hangout.feed.track;

import X.C032S;
import X.C03B7;
import X.C03HH;
import X.C03HI;
import X.C1068800doJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class UGCFeedTrackExt extends C032S {
    public static volatile UGCFeedTrackExt LIZIZ;
    public final C03HH LIZ;

    public static UGCFeedTrackExt LJ() {
        if (LIZIZ == null) {
            synchronized (UGCFeedTrackExt.class) {
                if (LIZIZ == null) {
                    LIZIZ = new UGCFeedTrackExt();
                }
            }
        }
        return LIZIZ;
    }

    public UGCFeedTrackExt() {
        C03HH c03hh = C03HI.LIZ;
        this.LIZ = C03HI.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        List<String> listLIZ = this.LIZ.LIZ();
        if (listLIZ != null) {
            return listLIZ.contains(eventName);
        }
        return false;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        JSONObject extraInfoJson;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        List<String> listLIZIZ = this.LIZ.LIZIZ();
        if (listLIZIZ == null || (extraInfoJson = aweme.getExtraInfoJson()) == null) {
            return;
        }
        try {
            for (String str2 : listLIZIZ) {
                C1068800doJ.LJ(params, str2, extraInfoJson.opt(str2));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.tr.ugc6", "apfeep", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
    }
}
