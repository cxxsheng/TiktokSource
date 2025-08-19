package com.ss.android.ugc.aweme.interaction.mention.feed.ext;

import X.C032S;
import X.C03B7;
import X.C1994307ko;
import X.C562730LvQ;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MentionFeedMobExtension extends C032S {
    public static volatile MentionFeedMobExtension LIZ;

    public static MentionFeedMobExtension LJ() {
        if (LIZ == null) {
            synchronized (MentionFeedMobExtension.class) {
                if (LIZ == null) {
                    LIZ = new MentionFeedMobExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "enter_personal_detail");
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (Intrinsics.areEqual(eventName, "enter_personal_detail")) {
            Context context = feedViewHolder.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1994307ko.b.getClass();
            if (C562730LvQ.LIZ(context).getIsInMentionFeed()) {
                String mentionPlayMethod = C562730LvQ.LIZ(context).getMentionPlayMethod();
                Object accountType = C562730LvQ.LIZ(context).getAccountType();
                if (!TextUtils.isEmpty(mentionPlayMethod)) {
                    params.LIZJ(mentionPlayMethod, "mention_play_method", false, "default");
                }
                params.LIZJ(accountType, "account_type", false, "default");
            }
        }
    }
}
