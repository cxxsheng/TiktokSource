package com.ss.android.ugc.aweme.feed.experiment;

import X.C19MK;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("aweme_others_profile_ad_video")
/* loaded from: classes40.dex */
public final class FeedDetailAdSetting {

    @Group(isDefault = true, value = "默认")
    public static final C19MK LIZ = new C19MK();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS342S0000000_44.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));

    public static C19MK LIZ() {
        return (C19MK) LIZIZ.getValue();
    }
}
