package com.ss.android.ugc.aweme.feedback.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_enter_im_feedback")
/* loaded from: classes.dex */
public final class IMFeedbackEnterExpr {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMFeedbackEnterExpr$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feedback.settings.IMFeedbackEnterExpr$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_enter_im_feedback", 31744, false));
        }
    });
}
