package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.JvmStatic;

@ABKey("enable_voice_clone")
/* loaded from: classes.dex */
public final class EnableVoiceClone {

    @Group(isDefault = true, value = "关闭")
    public static final boolean FALSE = false;
    public static final EnableVoiceClone INSTANCE = new EnableVoiceClone();

    @Group("打开")
    public static final boolean TRUE = true;

    @JvmStatic
    public static final boolean enable() {
        String bindPhone;
        User curUser;
        if (ABManager.getInstance().getBooleanValue(true, "enable_voice_clone", 31744, false)) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
                bindPhone = curUser.getBindPhone();
            } else {
                bindPhone = null;
            }
            if (StringExtKt.isNotNullOrEmpty(bindPhone)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
