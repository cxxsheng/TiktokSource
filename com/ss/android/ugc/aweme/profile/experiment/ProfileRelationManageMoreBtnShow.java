package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("profile_relation_manage_more_btn_show")
/* loaded from: classes33.dex */
public final class ProfileRelationManageMoreBtnShow {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(554));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && ProfileMoreItemsSettings.LIZ() && AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }
}
