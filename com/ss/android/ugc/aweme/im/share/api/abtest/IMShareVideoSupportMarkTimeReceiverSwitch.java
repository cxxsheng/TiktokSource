package com.ss.android.ugc.aweme.im.share.api.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("im_share_video_support_mark_time_receiver_enable")
/* loaded from: classes12.dex */
public final class IMShareVideoSupportMarkTimeReceiverSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(623));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
