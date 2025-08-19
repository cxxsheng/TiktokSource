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
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FeedEcologyTrackExtension extends C032S {
    public static volatile FeedEcologyTrackExtension LIZ;

    public static FeedEcologyTrackExtension LJ() {
        if (LIZ == null) {
            synchronized (FeedEcologyTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new FeedEcologyTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (Intrinsics.areEqual(eventName, "video_play") || Intrinsics.areEqual(eventName, "play_time")) {
            Lazy lazy = FeedEcologyExp.LIZ;
            if (((Boolean) FeedEcologyExp.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) throws JSONException {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        ExtraInfoModel extraInfoModel = aweme.getExtraInfoModel();
        if (extraInfoModel != null) {
            C1068800doJ.LIZ(params, "static_com_level", String.valueOf(extraInfoModel.getStatic_com_level()), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "static_origin_com_level", String.valueOf(extraInfoModel.getStatic_origin_com_level()), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "static_commerce_survey_group_is_com", String.valueOf(extraInfoModel.getStatic_commerce_survey_group_is_com()), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "static_commerce_survey_group_strong", String.valueOf(extraInfoModel.getStatic_commerce_survey_group_strong()), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "static_commerce_survey_is_com", String.valueOf(extraInfoModel.getStatic_commerce_survey_is_com()), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "static_commerce_survey_strong", String.valueOf(extraInfoModel.getStatic_commerce_survey_strong()), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "static_satisfaction_survey_like", String.valueOf(extraInfoModel.getStatic_satisfaction_survey_like()), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "static_satisfaction_survey_dislike", String.valueOf(extraInfoModel.getStatic_satisfaction_survey_dislike()), InterfaceC1992507kW.LIZ);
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.tra9.bu.fee172", "gvvlev", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }
}
