package com.ss.android.ugc.aweme.challenge.ui.select.recommend;

import Y.AFunctionS461S0100000_28;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.challenge.api.ChallengeApi;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.LiveChallengeRecommendResponse;
import io.reactivex.Observable;
import java.util.UUID;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeRecommendGetter {
    public static String LIZ;

    public static Observable LIZ(ChallengeSelectParams challengeSelectParams) {
        Observable map = Observable.just(0).map(new AFunctionS461S0100000_28(new ALambdaS912S0100000_28(challengeSelectParams, 26), 1)).map(new AFunctionS461S0100000_28(AFLambdaS362S0000000_9.get$arr$(76), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static LiveChallengeRecommendResponse LIZIZ(ChallengeSelectParams challengeSelectParams) {
        String strLJII;
        Boolean bool;
        String strLJIIIIZZ;
        String strLJIIIIZZ2;
        String strLJIIIIZZ3;
        String strLJIIIIZZ4;
        String strLJ = null;
        if (challengeSelectParams != null) {
            strLJII = challengeSelectParams.LJII();
        } else {
            strLJII = null;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            bool = (Boolean) liveService.getLiveSettingValue("live_broadcast_select_tag", Boolean.TRUE);
        } else {
            bool = null;
        }
        if (challengeSelectParams != null) {
            strLJ = challengeSelectParams.LJ();
        }
        String str = "";
        if (Intrinsics.areEqual("live_take", strLJ)) {
            LIZ = UUID.randomUUID().toString();
            if (bool != null && bool.booleanValue()) {
                if (challengeSelectParams == null || (strLJIIIIZZ4 = challengeSelectParams.LJIIIIZZ()) == null) {
                    strLJIIIIZZ4 = "";
                }
                String str2 = LIZ;
                if (str2 != null) {
                    str = str2;
                }
                return ChallengeApi.LJI.getRecommendLiveChallenge_v2(strLJIIIIZZ4, str, strLJII).get();
            }
            if (challengeSelectParams == null || (strLJIIIIZZ3 = challengeSelectParams.LJIIIIZZ()) == null) {
                strLJIIIIZZ3 = "";
            }
            String str3 = LIZ;
            if (str3 != null) {
                str = str3;
            }
            return ChallengeApi.LJI.getRecommendLiveChallenge(strLJIIIIZZ3, str).get();
        }
        LIZ = UUID.randomUUID().toString();
        if (bool != null && bool.booleanValue()) {
            if (challengeSelectParams == null || (strLJIIIIZZ2 = challengeSelectParams.LJIIIIZZ()) == null) {
                strLJIIIIZZ2 = "";
            }
            String str4 = LIZ;
            if (str4 != null) {
                str = str4;
            }
            return ChallengeApi.LJI.getRecommendLiveChallenge_v2(strLJIIIIZZ2, str, strLJII).get();
        }
        if (challengeSelectParams == null || (strLJIIIIZZ = challengeSelectParams.LJIIIIZZ()) == null) {
            strLJIIIIZZ = "";
        }
        String str5 = LIZ;
        if (str5 != null) {
            str = str5;
        }
        return ChallengeApi.LJI.getRecommendLiveChallenge(strLJIIIIZZ, str).get();
    }
}
