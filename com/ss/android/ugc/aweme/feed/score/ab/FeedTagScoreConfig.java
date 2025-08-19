package com.ss.android.ugc.aweme.feed.score.ab;

import X.C8215032s;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ttm.player.MediaPlayer;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("feed_tag_score_config")
/* loaded from: classes12.dex */
public final class FeedTagScoreConfig {

    @Group(isDefault = true)
    public static final C8215032s LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public static C8215032s LIZ() {
        return (C8215032s) LIZIZ.getValue();
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("video_play", 0);
        LIZ = new C8215032s(0, 0.5f, 0.99f, linkedHashMap);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(506));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(507));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(509));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(508));
    }
}
