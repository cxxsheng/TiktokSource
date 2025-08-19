package com.ss.android.ugc.aweme.feed.multi_device_resume.ab;

import X.C1088640eKJ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

@ABKey("pc_resume_long_press_panel_entrance_config")
/* loaded from: classes18.dex */
public final class PCResumeLongPressPanelEntranceExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(433));

    public static boolean LIZ(Aweme aweme, String str) {
        ArrayList<String> tabList;
        if (((C1088640eKJ) LIZ.getValue()).LIZ() == 1) {
            if ((Intrinsics.areEqual(str, "homepage_hot") || ((tabList = MultiDeviceNewEntranceExperiment.INSTANCE.getTabList()) != null && CollectionsKt___CollectionsKt.contains(tabList, str))) && MultiDeviceResumeUtils.LIZ(aweme) && AccountProxyService.userService().isLogin()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
