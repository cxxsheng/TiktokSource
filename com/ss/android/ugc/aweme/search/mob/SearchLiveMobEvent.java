package com.ss.android.ugc.aweme.search.mob;

import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class SearchLiveMobEvent<T extends BaseSearchMobEvent<T>> extends BaseSearchMobEvent<T> {
    public final void LJLJL() {
        LJJI("account_type", "click");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLiveMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJLJLJ(String str) {
        LJJI("enter_from_merge", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
    }

    public final void LJLJLLL(String str) {
        LJJI("room_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
    }

    public final void LJLLI(int i) {
        LJJI("vr_type", String.valueOf(i));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
    }

    public final void LJLL(Room room) {
        boolean z;
        String str;
        String str2;
        if (room == null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
            return;
        }
        LiveCoreSDKData.Extension extension = room.getExtension();
        if (extension != null && extension.layout == 1) {
            z = true;
            str = ProfileManager.VERSION;
        } else {
            z = false;
            str = "0";
        }
        LJJI("is_live_streaming", str);
        if (z) {
            LiveCoreSDKData.Extension extension2 = room.getExtension();
            if (extension2 != null && extension2.displayMode == 0) {
                str2 = "live_streaming_priority";
            } else {
                str2 = "live_streaming_personal_priority";
            }
            LJJI("streaming_layout", str2);
            CommentaryRoomInfo commentaryRoomInfo = room.commentaryRoomInfo;
            if (commentaryRoomInfo != null) {
                LJJI("to_anchor_id", commentaryRoomInfo.getUserIdStr());
                LJJI("to_room_id", String.valueOf(commentaryRoomInfo.roomId));
                LJJI("to_room_name", commentaryRoomInfo.title);
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
    }
}
