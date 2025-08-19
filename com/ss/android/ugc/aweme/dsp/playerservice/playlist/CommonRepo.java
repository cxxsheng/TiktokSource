package com.ss.android.ugc.aweme.dsp.playerservice.playlist;

import X.C102S;
import X.C19883912kE;
import X.C2189241AfP;
import X.C2190801Ahv;
import X.C2191441Aix;
import X.C2198141Atl;
import Y.AFunctionS477S0100000_46;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MDBaseResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.miniluna.api.ILunaDailyMixApi;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedMode;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CommonRepo {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(231));

    public static Observable LIZ(Integer num, DspScene scene, C2189241AfP playlistType, String str, String str2, Integer num2, boolean z) {
        Observable<MDBaseResponse> musicFeedList;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(playlistType, "playlistType");
        int serverValue = scene.getServerValue();
        C2190801Ahv.LIZ("推荐歌曲拉取", z);
        if (z) {
            String value = NetFeedMode.TRACK.getValue();
            Lazy lazy = MusicKVUtils.LIZ;
            Long l = (Long) MusicKVUtils.LIZLLL("mini_luna_did_first_use_time", Long.valueOf(C102S.LIZIZ()));
            C2191441Aix.LIZ.getClass();
            musicFeedList = C2198141Atl.LIZ.getFeedResponse(new ILunaDailyMixApi.FeedParams(null, false, false, value, false, null, l, C2191441Aix.LIZ())).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(125), 9));
            Intrinsics.checkNotNull(musicFeedList);
        } else {
            musicFeedList = C19883912kE.LIZ.getMusicFeedList(num, serverValue, "", str, str2);
        }
        Observable<R> map = musicFeedList.map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(playlistType, num2, 56), 9));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
