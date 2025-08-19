package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("im_group_invite_page_state_setting")
/* loaded from: classes54.dex */
public final class ImGroupInviteStateSetting {

    @Group(isDefault = true, value = "默认")
    public static final StateConfig LIZ = new StateConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(203));

    public static StateConfig LIZ() {
        return (StateConfig) LIZIZ.getValue();
    }
}
