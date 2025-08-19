package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_inline_sdk_payload_limit")
/* loaded from: classes.dex */
public final class IMPicInlineSdkPayload {

    @Group(isDefault = true, value = "默认")
    public static final int DEFAULT = 6144;
    public static final IMPicInlineSdkPayload INSTANCE = new IMPicInlineSdkPayload();
    public static final Lazy limit$delegate = LazyKt__LazyJVMKt.lazy((IMPicInlineSdkPayload$limit$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload$limit$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_inline_sdk_payload_limit", 31744, IMPicInlineSdkPayload.DEFAULT));
        }
    });

    public final int getLimit() {
        return ((Number) limit$delegate.getValue()).intValue();
    }
}
