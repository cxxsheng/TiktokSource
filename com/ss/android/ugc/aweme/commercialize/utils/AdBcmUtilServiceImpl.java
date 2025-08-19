package com.ss.android.ugc.aweme.commercialize.utils;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.IAdBcmUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.RoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdBcmUtilServiceImpl implements IAdBcmUtil {
    public static volatile AdBcmUtilServiceImpl LIZ;

    public static AdBcmUtilServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (AdBcmUtilServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdBcmUtilServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdBcmUtil LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdBcmUtil.class, false);
        if (serviceFromMap != null) {
            return (IAdBcmUtil) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAdBcmUtil
    public final BcmParams LIZ(Aweme aweme) {
        NewLiveRoomStruct newRoomStruct;
        RoomStruct room;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        BcmParams bcmParams = new BcmParams();
        if (aweme.isLive() && (room = aweme.getRoom()) != null) {
            bcmParams.put("room_id", room.roomId);
        }
        if (bcmParams.optLong("room_id", -1L) == -1 && (newRoomStruct = aweme.getNewRoomStruct()) != null) {
            bcmParams.put("room_id", newRoomStruct.id);
        }
        bcmParams.put("request_id", aweme.getRequestId());
        if (AwemeRawAdExtensions.LJIIZILJ(aweme.getAid())) {
            bcmParams.put("video_id", aweme.getAid());
            bcmParams.put("group_id", aweme.getAid());
        }
        bcmParams.put("author_id", aweme.getAuthorUid());
        bcmParams.put("aweme_type", aweme.getAwemeType());
        return bcmParams;
    }
}
