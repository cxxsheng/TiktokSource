package com.bytedance.android.livesdkapi.util;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AwemeUtilsKt {
    public static final EpisodeExtraInfo LIZ(IEpisodeExtraInfo iEpisodeExtraInfo) {
        Intrinsics.checkNotNullParameter(iEpisodeExtraInfo, "<this>");
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iEpisodeExtraInfo);
        if (flexOriginInstance instanceof EpisodeExtraInfo) {
            return (EpisodeExtraInfo) flexOriginInstance;
        }
        return null;
    }

    public static final Room toRoom(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iRoom);
        if (flexOriginInstance instanceof Room) {
            return (Room) flexOriginInstance;
        }
        return null;
    }

    public static final User toUser(IBaseUser iBaseUser) {
        Intrinsics.checkNotNullParameter(iBaseUser, "<this>");
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iBaseUser);
        if (flexOriginInstance instanceof User) {
            return (User) flexOriginInstance;
        }
        return null;
    }
}
