package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.AnonymousClass0332;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("im_game_invite_config")
/* loaded from: classes44.dex */
public final class ImGameInviteShareConfig {

    @Group
    public static final AnonymousClass0332 LIZ = new AnonymousClass0332(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new LinkedHashMap(), "", "", "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(256));

    public static AnonymousClass0332 LIZ() {
        return (AnonymousClass0332) LIZIZ.getValue();
    }
}
