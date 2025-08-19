package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_format_msg_post_v2")
/* loaded from: classes.dex */
public final class IMFormatHistoryPublishV2Exp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMFormatHistoryPublishV2Exp$isOpen$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.IMFormatHistoryPublishV2Exp$isOpen$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "im_format_msg_post_v2", 31744, 0) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
