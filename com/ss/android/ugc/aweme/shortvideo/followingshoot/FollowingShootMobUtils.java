package com.ss.android.ugc.aweme.shortvideo.followingshoot;

import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS6S2300000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FollowingShootMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, Long l, ShortVideoContext shortVideoContext) {
        Map<String, String> coreTrackParams;
        Creation creation;
        BizData bizData;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (bizData = creation.getBizData()) != null) {
            coreTrackParams = bizData.getCoreTrackParams();
        } else {
            coreTrackParams = null;
        }
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS482S0200000_9(l, (Long) coreTrackParams, (Map<String, String>) 99));
    }

    public static void LIZIZ(Integer num, Long l, String str, String str2, int i) {
        String str3 = str2;
        String str4 = str;
        Long l2 = l;
        Integer num2 = num;
        if ((i & 1) != 0) {
            num2 = null;
        }
        if ((i & 2) != 0) {
            l2 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        CreativeMonitorExperiment.LJII("template_video_resource_download", new ALambdaS6S2300000_9(num2, l2, (Integer) null, str4, str3, 2));
    }
}
