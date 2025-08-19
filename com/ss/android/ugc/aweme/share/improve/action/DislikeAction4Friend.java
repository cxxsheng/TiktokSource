package com.ss.android.ugc.aweme.share.improve.action;

import X.C0G0B;
import X.C1092390eQM;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DislikeAction4Friend extends DislikeAction {
    public final Aweme i;
    public final String j;

    @Override // com.ss.android.ugc.aweme.share.improve.action.DislikeAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String uid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = this.j;
        User author = this.i.getAuthor();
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
        C1092390eQM.LIZIZ(this.i, str, uid, this.i.getAid());
        FeedDislikeApi.LIZ.getClass();
        FeedDislikeApi feedDislikeApiLIZIZ = FeedDislikeApi.Companion.LIZIZ();
        String aid = this.i.getAid();
        if (aid != null) {
            str2 = aid;
        }
        String authorUid = this.i.getAuthorUid();
        AnchorInfo anchorInfo = this.i.getAnchorInfo();
        if (anchorInfo != null) {
            id = anchorInfo.getId();
        }
        C0G0B.LIZ(feedDislikeApiLIZIZ.disLikeAweme(str2, authorUid, id, 0, null, null, null)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(context, this, 146), 141), new AConsumerS125S0100000_38((Function1) new ALambdaS893S0100000_9(context, 475), 141));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DislikeAction4Friend(Aweme aweme, String eventType, String enterMethod) {
        super(aweme, eventType, enterMethod, 0, 120);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.i = aweme;
        this.j = eventType;
    }
}
