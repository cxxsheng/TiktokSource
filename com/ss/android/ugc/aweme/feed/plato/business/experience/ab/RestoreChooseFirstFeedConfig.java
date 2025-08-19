package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C1240610iHQ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("restore_choose_first_feed_config")
/* loaded from: classes12.dex */
public final class RestoreChooseFirstFeedConfig {

    @Group(isDefault = true)
    public static final C1240610iHQ LIZ = new C1240610iHQ(0, "homepage_hot", 50, -1, "choose_first_feed", "unconsumed", new Integer[0], -1, -1, 50, new Integer[]{0, 4, 2, 68});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(410));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(411));

    public static C1240610iHQ LIZ() {
        return (C1240610iHQ) LIZIZ.getValue();
    }
}
