package com.ss.android.ugc.aweme.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

@ABKey("long_video_aweme_check_update")
/* loaded from: classes2.dex */
public final class LongVideoAwemeCheckUpdate {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(215));

    public static boolean LIZ(Aweme aweme, Aweme aweme2) {
        String str;
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        LVideoBriefStruct lVideoBriefStruct2;
        LVideoHighLight lVideoHighLight2;
        ContentChargeStruct contentChargeStruct;
        if (!((Boolean) LIZ.getValue()).booleanValue() || (aweme2 != null && (contentChargeStruct = aweme2.chargeInfo) != null && contentChargeStruct.hasPaid)) {
            return true;
        }
        String str2 = null;
        if (aweme != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (lVideoHighLight2 = lVideoBriefStruct2.highLightInfo) != null) {
            str = lVideoHighLight2.highlightEpisodeId;
        } else {
            str = null;
        }
        if (aweme2 != null && (lVideoBriefStruct = aweme2.lvideoBrief) != null && (lVideoHighLight = lVideoBriefStruct.highLightInfo) != null) {
            str2 = lVideoHighLight.highlightEpisodeId;
        }
        if (Intrinsics.areEqual(str, str2)) {
            return true;
        }
        return false;
    }
}
