package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_innerpush_migrate_promote_chat_block_list")
/* loaded from: classes44.dex */
public final class IMPlatformInnerPushPromoteChatSetting {

    @Group(isDefault = true)
    public static final String[] LIZ = {"launch_remind", "notify_online_friends", "birthday_wish"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(214));

    public static boolean LIZ(String businessType) {
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        for (String str : (String[]) LIZIZ.getValue()) {
            if (Intrinsics.areEqual(str, businessType)) {
                return false;
            }
        }
        return true;
    }
}
