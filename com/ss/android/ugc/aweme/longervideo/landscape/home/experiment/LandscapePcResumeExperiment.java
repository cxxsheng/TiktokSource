package com.ss.android.ugc.aweme.longervideo.landscape.home.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("landscape_enable_pc_resume")
/* loaded from: classes45.dex */
public final class LandscapePcResumeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(683));

    public static boolean LIZ(LandscapeFeedItem landscapeFeedItem) {
        Aweme aweme;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && ((Boolean) LIZ.getValue()).booleanValue() && MultiDeviceResumeUtils.LIZ(aweme)) {
            return true;
        }
        return false;
    }
}
