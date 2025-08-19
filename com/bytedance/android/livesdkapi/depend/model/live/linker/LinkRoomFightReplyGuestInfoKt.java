package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkRoomFightReplyGuestInfoKt {
    public static final String getUserIdString(LinkRoomFightReplyGuestInfo linkRoomFightReplyGuestInfo) {
        Intrinsics.checkNotNullParameter(linkRoomFightReplyGuestInfo, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(linkRoomFightReplyGuestInfo.getUserId()), linkRoomFightReplyGuestInfo.getOpenId());
    }
}
