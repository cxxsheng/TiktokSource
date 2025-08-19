package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("detail_feed_comment_input_jump_blink_opt")
/* loaded from: classes.dex */
public final class CommentInputJumpBlinkOptimizeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommentInputJumpBlinkOptimizeExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.comment.experiment.CommentInputJumpBlinkOptimizeExp$enable$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "detail_feed_comment_input_jump_blink_opt", 31744, 1) != 1) {
                    z = false;
                }
                callResult.value = Boolean.valueOf(z);
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
}
