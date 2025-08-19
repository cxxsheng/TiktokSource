package com.ss.android.ugc.aweme.feed.exp;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("familiar_unread_cache_auto_load_more_settings")
/* loaded from: classes17.dex */
public final class FamiliarUnreadCacheAutoLoadMoreSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(503));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
