package com.ss.android.ugc.aweme.closefriends.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("close_friends_moment_configs")
/* loaded from: classes19.dex */
public final class CloseFriendsSettings {

    @Group(isDefault = true)
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(177));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(176));

    public static CloseFriendsSettingsModel LIZ() {
        CloseFriendsSettingsModel closeFriendsSettingsModel = (CloseFriendsSettingsModel) LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(closeFriendsSettingsModel, "<get-model>(...)");
        return closeFriendsSettingsModel;
    }
}
