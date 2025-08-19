package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("feed_ad_clean_mode_opt")
/* loaded from: classes40.dex */
public final class FeedAdCleanModeSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));

    public static boolean LIZ(Aweme aweme) {
        if (CommonAdDataBaseUtils.LJJJLZIJ(aweme)) {
            return true;
        }
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
