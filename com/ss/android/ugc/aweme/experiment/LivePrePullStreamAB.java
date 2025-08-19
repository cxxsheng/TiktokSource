package com.ss.android.ugc.aweme.experiment;

import X.C904830ZUw;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.pullstream.LivePreviewPrePullStrategy;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_pre_pull_stream_boot")
/* loaded from: classes16.dex */
public final class LivePrePullStreamAB {
    public static final Set<String> LIZ = new LinkedHashSet();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(752));

    public static void LIZ(String str, Function0 function0) {
        Aweme aweme;
        IRoom liveRoom;
        Room room;
        if (C904830ZUw.LIZ.LIZ() && LIZ.add(str) && (aweme = (Aweme) function0.invoke()) != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            LiveOuterService.LLLLLLIL().LLLL(room, LivePreviewPrePullStrategy.PREVIEW_COLD_PRE_PULL);
        }
    }
}
