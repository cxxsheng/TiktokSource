package com.ss.android.ugc.aweme.bizlogic.longpress;

import X.C0G0B;
import X.C1092390eQM;
import X.InterfaceC945000aad;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NotInterestingFriendAction extends OptionAction {
    public final ActionsManager h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotInterestingFriendAction(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        InterfaceC945000aad interfaceC945000aad;
        Context context;
        String uid;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(v, "v");
        ActionsManager actionsManager = this.h;
        if (actionsManager.b != null && (interfaceC945000aad = actionsManager.a) != null && (context = interfaceC945000aad.getContext()) != null) {
            ActionsManager actionsManager2 = this.h;
            String str = actionsManager2.c;
            Aweme aweme = actionsManager2.b;
            String id = null;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            String str2 = "";
            if (uid == null) {
                uid = "";
            }
            Aweme aweme2 = this.h.b;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            C1092390eQM.LIZIZ(this.h.b, str, uid, aid);
            Aweme aweme3 = this.h.b;
            if (aweme3 != null) {
                FeedDislikeApi.LIZ.getClass();
                FeedDislikeApi feedDislikeApiLIZIZ = FeedDislikeApi.Companion.LIZIZ();
                String aid2 = aweme3.getAid();
                if (aid2 != null) {
                    str2 = aid2;
                }
                String authorUid = aweme3.getAuthorUid();
                AnchorInfo anchorInfo = aweme3.getAnchorInfo();
                if (anchorInfo != null) {
                    id = anchorInfo.getId();
                }
                C0G0B.LIZ(feedDislikeApiLIZIZ.disLikeAweme(str2, authorUid, id, 0, null, null, null)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(context, this, 7), 19), new AConsumerS125S0100000_38((Function1) new ALambdaS893S0100000_9(context, 106), 19));
            }
        }
    }
}
