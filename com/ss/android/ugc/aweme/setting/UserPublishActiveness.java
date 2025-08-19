package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("user_publish_activeness")
/* loaded from: classes.dex */
public final class UserPublishActiveness {
    public static final UserPublishActiveness INSTANCE = new UserPublishActiveness();

    @Group(isDefault = true, value = "无效值")
    public static final int INVALID_VALUE = Integer.MAX_VALUE;

    @Group("1:低活跃度")
    public static final int VALUE_1 = 1;

    @Group("2:中低活跃度")
    public static final int VALUE_2 = 2;

    @Group("3:中高活跃度")
    public static final int VALUE_3 = 3;

    @Group("4:高活跃度")
    public static final int VALUE_4 = 4;

    @Group("-1:近30天无投稿但有开拍")
    public static final int VALUE_N_1 = -1;

    @Group("-2:近30天无投稿且无开拍")
    public static final int VALUE_N_2 = -2;

    @Group("-3:近30天新注册用户")
    public static final int VALUE_N_3 = -3;

    @JvmStatic
    public static final boolean isLowPublishActiveness() {
        UserPublishActiveness userPublishActiveness = INSTANCE;
        if (userPublishActiveness.getValue() != -1 && userPublishActiveness.getValue() != -2 && userPublishActiveness.getValue() != -3) {
            return false;
        }
        return true;
    }

    public final int getValue() {
        return ABManager.getInstance().getIntValue(true, "user_publish_activeness", 31744, INVALID_VALUE);
    }
}
