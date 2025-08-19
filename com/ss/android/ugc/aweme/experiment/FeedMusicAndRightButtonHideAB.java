package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("feed_music_and_right_button_hide")
/* loaded from: classes21.dex */
public final class FeedMusicAndRightButtonHideAB {
    public static final Keva LIZ = Keva.getRepo("ab_repo_cold_boot");

    @Group(isDefault = true, value = "feed_music_hide_value")
    public static final FeedMusicHide LIZIZ = new FeedMusicHide(false, false, false);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(663));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(662));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(661));
}
