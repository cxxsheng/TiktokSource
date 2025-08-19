package com.ss.android.ugc.aweme.notice.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("notice_count_hide_check")
/* loaded from: classes37.dex */
public final class NoticeCountHideCheckAb {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
