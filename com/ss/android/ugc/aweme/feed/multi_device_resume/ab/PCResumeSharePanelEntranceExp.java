package com.ss.android.ugc.aweme.feed.multi_device_resume.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

@ABKey("pc_resume_share_panel_entrance")
/* loaded from: classes18.dex */
public final class PCResumeSharePanelEntranceExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(434));

    public static boolean LIZ(Aweme aweme, String str) {
        if (((Boolean) LIZ.getValue()).booleanValue() && Intrinsics.areEqual(str, "homepage_hot") && MultiDeviceResumeUtils.LIZ(aweme) && AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }
}
