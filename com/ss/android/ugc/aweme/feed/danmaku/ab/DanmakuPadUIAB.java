package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("danmaku_pad_ui_ab")
/* loaded from: classes.dex */
public final class DanmakuPadUIAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DanmakuPadUIAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPadUIAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 1;
            int intValue = ABManager.getInstance().getIntValue(true, "danmaku_pad_ui_ab", 31744, -1);
            if (intValue == -1) {
                if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                } else {
                    i = 0;
                }
            } else {
                i = intValue;
            }
            return Integer.valueOf(i);
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1 && IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return true;
        }
        return false;
    }
}
