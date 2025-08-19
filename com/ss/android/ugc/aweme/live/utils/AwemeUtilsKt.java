package com.ss.android.ugc.aweme.live.utils;

import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AwemeUtilsKt {
    public static final Room LIZ(Aweme aweme) {
        FlexModel flexOriginInstance;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null) {
            flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(liveRoom);
        } else {
            flexOriginInstance = null;
        }
        if (!(flexOriginInstance instanceof Room)) {
            return null;
        }
        return (Room) flexOriginInstance;
    }

    public static final Room toRoom(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iRoom);
        if (flexOriginInstance instanceof Room) {
            return (Room) flexOriginInstance;
        }
        return null;
    }
}
