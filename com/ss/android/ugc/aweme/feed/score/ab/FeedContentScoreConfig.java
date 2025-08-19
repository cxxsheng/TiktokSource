package com.ss.android.ugc.aweme.feed.score.ab;

import X.C806702yk;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("feed_content_score_config")
/* loaded from: classes12.dex */
public final class FeedContentScoreConfig {

    @Group(isDefault = true)
    public static final C806702yk LIZ = new C806702yk(0, new LinkedHashMap(), new LinkedHashMap());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(LivePhotoEditExperiments.DEFAULT));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(501));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(502));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(503));

    public static C806702yk LIZ() {
        return (C806702yk) LIZIZ.getValue();
    }
}
