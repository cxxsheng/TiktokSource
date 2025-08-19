package com.ss.android.ugc.aweme.familiar.notice.exp;

import X.C119W;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("immerse_friends_request_notice_bottom_android")
/* loaded from: classes33.dex */
public final class ImmerseFriendsRequestNoticeBottomSettings {

    @Group(isDefault = true, value = "线上")
    public static final C119W LIZ = new C119W(24, 8, 8, 6, 8, 14, 12, "#E64D4D4D");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS336S0000000_38.get$arr$(234));

    public static C119W LIZ() {
        return (C119W) LIZIZ.getValue();
    }
}
