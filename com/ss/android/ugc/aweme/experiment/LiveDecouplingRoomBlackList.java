package com.ss.android.ugc.aweme.experiment;

import X.C20220813xT;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveType;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("live_business_sdk_optimize_room_black_list")
/* loaded from: classes36.dex */
public final class LiveDecouplingRoomBlackList {

    @Group(isDefault = true, value = "默认过滤")
    public static final C20220813xT LIZ = new C20220813xT();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(304));

    public static C20220813xT LIZ() {
        return (C20220813xT) LIZIZ.getValue();
    }

    public static LiveType LIZIZ(Aweme aweme) {
        Room roomLIZ;
        Room roomLIZ2;
        Room roomLIZ3;
        Room roomLIZ4;
        if (aweme == null) {
            return LiveType.INVALID;
        }
        List<String> listLIZ = LIZ().LIZ();
        LiveType liveType = LiveType.AUDIO_LIVE;
        if (listLIZ.contains(liveType.getTag()) && (roomLIZ4 = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ4.isLiveTypeAudio()) {
            return liveType;
        }
        List<String> listLIZ2 = LIZ().LIZ();
        LiveType liveType2 = LiveType.PAID_LIVE;
        if (listLIZ2.contains(liveType2.getTag()) && (roomLIZ3 = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ3.isPaidRoom()) {
            return liveType2;
        }
        List<String> listLIZ3 = LIZ().LIZ();
        LiveType liveType3 = LiveType.VS_LIVE;
        if (listLIZ3.contains(liveType3.getTag()) && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ2.isMergeVSRoom()) {
            return liveType3;
        }
        List<String> listLIZ4 = LIZ().LIZ();
        LiveType liveType4 = LiveType.MEDIA_LIVE;
        if (listLIZ4.contains(liveType4.getTag()) && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ.isMediaRoom()) {
            return liveType4;
        }
        List<String> listLIZ5 = LIZ().LIZ();
        LiveType liveType5 = LiveType.AD_LIVE;
        if (listLIZ5.contains(liveType5.getTag()) && aweme.isAd()) {
            return liveType5;
        }
        return null;
    }
}
