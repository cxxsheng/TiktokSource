package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import X.C19305510Xy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PostDraftFlavorAdapterDefault implements IPostDraftFlavorAdapter {
    public static volatile PostDraftFlavorAdapterDefault LIZ;

    public static PostDraftFlavorAdapterDefault LIZIZ() {
        if (LIZ == null) {
            synchronized (PostDraftFlavorAdapterDefault.class) {
                if (LIZ == null) {
                    LIZ = new PostDraftFlavorAdapterDefault();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.IPostDraftFlavorAdapter
    public final void LIZ(Function0 action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PostDraftComponent <showDraftBox> needMob = ");
            sb.append(z);
            sb.append(", douyin");
            C19305510Xy.LIZ(StringBuilderCache.release(sb));
            action.invoke();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
