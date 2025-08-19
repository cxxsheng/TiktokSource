package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_feed_live_spring_setting")
/* loaded from: classes29.dex */
public final class FeedLiveSpringSetting {
    public static final FeedLiveSpringSetting INSTANCE = new FeedLiveSpringSetting();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(697));

    public final boolean isMobEnable() {
        if ((((Number) LIZ.getValue()).intValue() & 2) > 0) {
            return true;
        }
        return false;
    }
}
