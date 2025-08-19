package com.bytedance.android.livesdk.room.util;

import X.C1708206fl;
import X.C468020IGv;
import android.os.Bundle;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ConvertorKt {
    public static final ImageModel LIZIZ(Room room, boolean z) {
        EpisodeExtraInfo episodeExtraInfo;
        List<VSToolbarConfigData> list;
        IImageModel icon;
        if (room != null && (episodeExtraInfo = room.episodeExtra) != null && (list = episodeExtraInfo.pannelToolbarList) != null) {
            for (VSToolbarConfigData vSToolbarConfigData : list) {
                if (vSToolbarConfigData.getToolbarType() == 4) {
                    if (z) {
                        icon = vSToolbarConfigData.getVerticalIcon();
                    } else {
                        icon = vSToolbarConfigData.getIcon();
                    }
                    return (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, icon);
                }
            }
        }
        return null;
    }

    public static final ImageModel LIZJ(Episode episode, boolean z) {
        List<IVSToolbarConfigData> pannelToolbarList;
        IImageModel icon;
        if (episode != null && (pannelToolbarList = episode.getPannelToolbarList()) != null) {
            for (IVSToolbarConfigData iVSToolbarConfigData : pannelToolbarList) {
                Intrinsics.checkNotNullExpressionValue(iVSToolbarConfigData, "next(...)");
                IVSToolbarConfigData iVSToolbarConfigData2 = iVSToolbarConfigData;
                if (iVSToolbarConfigData2.getToolbarType() == 4) {
                    if (z) {
                        icon = iVSToolbarConfigData2.getVerticalIcon();
                    } else {
                        icon = iVSToolbarConfigData2.getIcon();
                    }
                    return (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, icon);
                }
            }
        }
        return null;
    }

    public static final RoomState LIZ(boolean z, Bundle extra, Episode episode, Map eventParams, Map enterRoomParams, Function0 panelHeight) {
        String secUid;
        boolean z2;
        String nickName;
        long followerCount;
        String city;
        IFollowInfo followInfo;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
        Intrinsics.checkNotNullParameter(panelHeight, "panelHeight");
        IBaseUser owner = episode.getOwner();
        String strLIZ = C1708206fl.LIZ(episode);
        String str = "";
        if (owner == null || (secUid = owner.getSecUid()) == null) {
            secUid = "";
        }
        if (owner != null && owner.isFollowing()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strValueOf = String.valueOf(episode.attachRoomId);
        Boolean boolLIZ = LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolean zBooleanValue = boolLIZ.booleanValue();
        AFLambdaS298S0000000_2 aFLambdaS298S0000000_2 = AFLambdaS298S0000000_2.get$arr$(94);
        AFLambdaS299S0000000_3 aFLambdaS299S0000000_3 = AFLambdaS299S0000000_3.get$arr$(330);
        int i = C468020IGv.LIZ;
        AFLambdaS299S0000000_3 aFLambdaS299S0000000_32 = AFLambdaS299S0000000_3.get$arr$(331);
        AFLambdaS299S0000000_3 aFLambdaS299S0000000_33 = AFLambdaS299S0000000_3.get$arr$(332);
        ImageModel imageModelLIZJ = LIZJ(episode, true);
        ImageModel imageModelLIZJ2 = LIZJ(episode, false);
        String requestId = episode.getRequestId();
        String logPb = episode.getLogPb();
        if (owner == null || (nickName = owner.getNickName()) == null) {
            nickName = "";
        }
        String str2 = episode.title;
        ImageModel imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, episode.cover());
        if (imageModel == null) {
            imageModel = new ImageModel();
        }
        if (owner != null && (followInfo = owner.getFollowInfo()) != null) {
            followerCount = followInfo.getFollowerCount();
        } else {
            followerCount = 0;
        }
        String strValueOf2 = String.valueOf(followerCount);
        if (owner != null && (city = owner.getCity()) != null) {
            str = city;
        }
        RoomState roomState = new RoomState(3, false, z, strValueOf, strLIZ, secUid, z2, zBooleanValue, aFLambdaS298S0000000_2, aFLambdaS299S0000000_3, 3, eventParams, extra, i, enterRoomParams, aFLambdaS299S0000000_32, aFLambdaS299S0000000_33, panelHeight, imageModelLIZJ, imageModelLIZJ2, requestId, logPb, nickName, str2, imageModel, null, "", strValueOf2, null, str, false, MapsKt__MapsKt.emptyMap());
        episode.getId();
        return roomState;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054 A[PHI: r23
      0x0054: PHI (r23v3 java.lang.String) = (r23v0 java.lang.String), (r23v4 java.lang.String) binds: [B:10:0x0052, B:8:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0137 A[PHI: r23
      0x0137: PHI (r23v1 java.lang.String) = (r23v0 java.lang.String), (r23v3 java.lang.String) binds: [B:10:0x0052, B:12:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livesdkapi.room.state.RoomState LIZLLL(boolean r49, boolean r50, android.os.Bundle r51, com.bytedance.android.livesdkapi.depend.model.live.Room r52, java.util.Map<java.lang.String, java.lang.String> r53, java.util.Map<java.lang.String, java.lang.String> r54, java.util.Map<java.lang.String, java.lang.String> r55, boolean r56) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.room.util.ConvertorKt.LIZLLL(boolean, boolean, android.os.Bundle, com.bytedance.android.livesdkapi.depend.model.live.Room, java.util.Map, java.util.Map, java.util.Map, boolean):com.bytedance.android.livesdkapi.room.state.RoomState");
    }
}
