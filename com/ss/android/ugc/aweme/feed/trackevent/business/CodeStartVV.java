package com.ss.android.ugc.aweme.feed.trackevent.business;

import X.C032S;
import X.C03B7;
import X.C03PK;
import X.C1068800doJ;
import X.C19948612uf;
import X.C3180015b;
import X.C595102Dq;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class CodeStartVV extends C032S {
    public static volatile CodeStartVV LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play_finish", "like", "share_video", "share_video_success", "post_comment", "follow", "follow_card", "follow_cancel", "enter_personal_detail", "dislike", "favourite_video"});

    public static CodeStartVV LJ() {
        if (LIZIZ == null) {
            synchronized (CodeStartVV.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CodeStartVV();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) throws JSONException {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (C3180015b.LIZ()) {
            objLJFF = C03PK.LIZ(aweme);
        } else {
            C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("feed_aweme");
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("awemeId", aweme.getAid());
            jSONObject.putOpt("type", "cloud");
            jSONObject.putOpt("awemeObj", aweme);
            if (c19948612ufLJIIL != null) {
                objLJFF = c19948612ufLJIIL.LJFF("r_44", jSONObject);
            } else {
                return;
            }
        }
        if (objLJFF != null) {
            try {
                String strValueOf = String.valueOf(Float.parseFloat(objLJFF.toString()));
                if (strValueOf != null) {
                    C1068800doJ.LIZ(params, "vv_level", strValueOf, InterfaceC1992507kW.LIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.tra9.bu.CodeStartVV", "gvvlev", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
