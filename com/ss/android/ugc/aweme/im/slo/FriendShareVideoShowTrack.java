package com.ss.android.ugc.aweme.im.slo;

import X.C032S;
import X.C03B7;
import X.C1723450uqC;
import X.C1847670y4Y;
import X.C1866710yZG;
import X.C205096157b;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestUnReadFeedExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.share.abtest.ImUnreadShareTagDisplaySuccessMonitorSetting;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FriendShareVideoShowTrack extends C032S {
    public static volatile FriendShareVideoShowTrack LIZ;

    public static FriendShareVideoShowTrack LJ() {
        if (LIZ == null) {
            synchronized (FriendShareVideoShowTrack.class) {
                if (LIZ == null) {
                    LIZ = new FriendShareVideoShowTrack();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "video_play");
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        IMShareStruct iMShareStruct;
        List<IMShareRecordStruct> list;
        IMShareRecordStruct iMShareRecordStruct;
        String strLJJLIIIJJIZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        Set<String> set = C1847670y4Y.LIZ;
        if (((Boolean) ImUnreadShareTagDisplaySuccessMonitorSetting.LIZ.getValue()).booleanValue()) {
            AbTestUnReadFeedExp abTestUnReadFeedExp = AbTestUnReadFeedExp.LIZ;
            if ((Intrinsics.areEqual(str, "homepage_hot") || Intrinsics.areEqual(str, "homepage_familiar")) && (iMShareStruct = aweme.imShare) != null && (list = iMShareStruct.shareRecords) != null && (iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
                c205096157b.LJJIIZ("enter_from", str);
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMShareRecordStruct.convId);
                if (conversationLJII != null) {
                    strLJJLIIIJJIZ = ConversationExtKt.LJJLIIIJJIZ(conversationLJII);
                } else {
                    strLJJLIIIJJIZ = null;
                }
                c205096157b.LJJIIZ("chat_type", strLJJLIIIJJIZ);
                c205096157b.LJJIIZ("conversation_id", iMShareRecordStruct.convId);
                c205096157b.LJJIIZ("group_id", aweme.getAid());
                c205096157b.LJJIIZ("from_user_id", String.valueOf(iMShareRecordStruct.fromUid));
                C1866710yZG.LJI("friend_share_video_show", c205096157b.LJJIIZI());
            }
        }
    }
}
