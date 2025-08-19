package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_cold_launch_int")
/* loaded from: classes21.dex */
public final class IMColdLaunchExperiment {

    @Group(english = "disable", isDefault = true, value = "不开启任何优化")
    public static final int DISABLE = 0;
    public static final IMColdLaunchExperiment INSTANCE = new IMColdLaunchExperiment();
    public static final String KEY_AB_KEVA = "im_cold_launch_ab_int";
    public static final String KEY_GROUP_INNER_PUSH = "im_group_inner_push_default";
    public static final String KEY_INNER_PUSH = "im_inner_push_default";
    public static final String KEY_PRIVATE_INNER_PUSH = "im_private_inner_push_default";

    @Group("开启上述所有优化")
    public static final int OPEN_ALL_OPT = 15;

    @Group("IM Task 前置")
    public static final int OPT_IM_TASK = 1;

    @Group("站内 PUSH 默认值优化")
    public static final int OPT_INNER_PUSH_DEFAULT_VALUE = 4;

    @Group("冷启 PUSH 优化")
    public static final int OPT_PUSH_ENTER = 2;

    @Group("优化 SDK 初始化逻辑")
    public static final int OPT_SDK_LOGIC_INIT = 8;
    public static volatile boolean inLandingPage;
    public static final Keva repo;
    public static final int value;

    public final boolean getInLandingPage() {
        return inLandingPage;
    }

    public final boolean optInnerPush() {
        return isOpenOpt(4);
    }

    public final boolean optPushEnter() {
        return isOpenOpt(2);
    }

    public final boolean optSDKLogic() {
        return isOpenOpt(8);
    }

    public final boolean getGroupInnerPushDefaultValue() {
        return repo.getBoolean(KEY_GROUP_INNER_PUSH, true);
    }

    public final boolean getPrivateInnerPushDefaultValue() {
        return repo.getBoolean(KEY_PRIVATE_INNER_PUSH, true);
    }

    public final boolean optImTask() {
        if (inLandingPage || isOpenOpt(1)) {
            return true;
        }
        return false;
    }

    static {
        Keva repo2 = Keva.getRepo("ab_repo_cold_boot");
        repo = repo2;
        value = repo2.getInt(KEY_AB_KEVA, 0);
    }

    public final boolean getInnerPushDefaultValue() {
        if (!optInnerPush()) {
            return false;
        }
        return repo.getBoolean(KEY_INNER_PUSH, true);
    }

    public final void setInLandingPage(boolean z) {
        inLandingPage = z;
    }

    public final void saveGroupInnerPushValue(boolean z) {
        repo.storeBoolean(KEY_GROUP_INNER_PUSH, z);
    }

    public final void saveInnerPushValue(boolean z) {
        repo.storeBoolean(KEY_INNER_PUSH, z);
    }

    public final void savePrivateInnerPushValue(boolean z) {
        repo.storeBoolean(KEY_PRIVATE_INNER_PUSH, z);
    }

    private final boolean isOpenOpt(int i) {
        if ((value & i) == i) {
            return true;
        }
        return false;
    }

    public final void updateKeva(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeInt(KEY_AB_KEVA, ABManager.getInstance().getIntValue(true, "im_cold_launch_int", 31744, 0));
    }
}
