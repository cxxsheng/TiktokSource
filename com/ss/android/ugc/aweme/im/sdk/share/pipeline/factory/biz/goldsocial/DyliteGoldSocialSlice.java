package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.goldsocial;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C1GPY;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DyliteGoldSocialSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile DyliteGoldSocialSlice LIZIZ;

    public static DyliteGoldSocialSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (DyliteGoldSocialSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DyliteGoldSocialSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        C1GPY.LIZIZ.sendMessageBundleMark(shareContext.LIZJ.getExtras(), shareContext.LIZ.LJJIFFI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
