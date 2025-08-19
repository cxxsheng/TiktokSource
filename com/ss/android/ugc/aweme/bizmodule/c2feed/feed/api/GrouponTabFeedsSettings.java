package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api;

import X.C975240bNP;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("groupon_tab_feeds_settings")
/* loaded from: classes17.dex */
public final class GrouponTabFeedsSettings {
    public static final GrouponTabFeedsSettings LIZ = new GrouponTabFeedsSettings();

    @Group(isDefault = true, value = "默认")
    public static final C975240bNP LIZIZ = new C975240bNP();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(315));

    public static C975240bNP LIZ() {
        return (C975240bNP) LIZJ.getValue();
    }
}
