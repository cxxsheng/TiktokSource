package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1735540v9h;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_auto_search_giphy_config")
/* loaded from: classes29.dex */
public final class ABAutoEmojiCacheSetting {

    @Group("默认值")
    public static final C1735540v9h LIZ = new C1735540v9h();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(482));
    public static final long LIZJ = LIZ().LJIIJ() * 1000;
    public static final int LIZLLL = 86400;
    public static final int LJ = 86400;

    public static C1735540v9h LIZ() {
        return (C1735540v9h) LIZIZ.getValue();
    }
}
