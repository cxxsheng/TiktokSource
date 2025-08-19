package com.ss.android.ugc.aweme.bizlogic.longpress;

import X.C03CW;
import X.C0G0B;
import X.C1092390eQM;
import X.C19426010sZ;
import X.InterfaceC1093480eS7;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.DislikeEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LPPDislikeFriendActionServiceImpl implements ILPPBizActionService {
    public static volatile LPPDislikeFriendActionServiceImpl LIZ;

    public static LPPDislikeFriendActionServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LPPDislikeFriendActionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LPPDislikeFriendActionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService
    public final void LIZ(InterfaceC1093480eS7 provider) {
        String uid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(provider, "provider");
        C19426010sZ c19426010sZ = new C19426010sZ(provider.LIZIZ(), provider.LIZ(), provider.LIZLLL());
        Aweme aweme2 = c19426010sZ.LIZIZ;
        if (aweme2 != null) {
            Activity activity = c19426010sZ.LIZ;
            String str = c19426010sZ.LIZJ;
            User author = aweme2.getAuthor();
            String id = null;
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            String str2 = "";
            if (uid == null) {
                uid = "";
            }
            C1092390eQM.LIZIZ(c19426010sZ.LIZIZ, str, uid, c19426010sZ.LIZIZ.getAid());
            if (Intrinsics.areEqual(c19426010sZ.LIZJ, "homepage_familiar") && !RelationService.INSTANCE.isAwemeFamiliar(c19426010sZ.LIZIZ) && c19426010sZ.LIZIZ.getAuthor() != null && (aweme = c19426010sZ.LIZIZ) != null) {
                DislikeEvent dislikeEvent = new DislikeEvent();
                dislikeEvent.LIZJ = c19426010sZ.LIZJ;
                dislikeEvent.LJJIIJZLJL = aweme.getAid();
                dislikeEvent.LJJL = aweme.isForwardAweme() ? 1 : 0;
                dislikeEvent.LJJLI = aweme.getRepostFromGroupId();
                dislikeEvent.LJJLIIIIJ = aweme.getRepostFromUserId();
                dislikeEvent.LJJJJZ = aweme.getAuthorUid();
                dislikeEvent.LJJJLIIL = aweme.getRequestId();
                dislikeEvent.LJJJJZI = "long_press";
                dislikeEvent.LJJJJIZL(aweme);
                dislikeEvent.LIZ(new C03CW(c19426010sZ.LIZIZ));
                dislikeEvent.post();
            }
            Aweme aweme3 = c19426010sZ.LIZIZ;
            FeedDislikeApi.LIZ.getClass();
            FeedDislikeApi feedDislikeApiLIZIZ = FeedDislikeApi.Companion.LIZIZ();
            String aid = aweme3.getAid();
            if (aid != null) {
                str2 = aid;
            }
            String authorUid = aweme3.getAuthorUid();
            AnchorInfo anchorInfo = aweme3.getAnchorInfo();
            if (anchorInfo != null) {
                id = anchorInfo.getId();
            }
            C0G0B.LIZ(feedDislikeApiLIZIZ.disLikeAweme(str2, authorUid, id, 0, null, null, null)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(activity, c19426010sZ, 6), 20), new AConsumerS125S0100000_38((Function1) new ALambdaS893S0100000_9(activity, 105), 20));
        }
    }
}
