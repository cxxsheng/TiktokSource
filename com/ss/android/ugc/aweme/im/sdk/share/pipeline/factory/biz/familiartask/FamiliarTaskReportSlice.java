package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.familiartask;

import X.AbstractC1845060y0L;
import X.C1847130y3g;
import X.C579520MhP;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FamiliarTaskReportSlice extends AbstractC1845060y0L<BaseContent> {
    public static volatile FamiliarTaskReportSlice LIZIZ;

    public static FamiliarTaskReportSlice LJI() {
        if (LIZIZ == null) {
            synchronized (FamiliarTaskReportSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarTaskReportSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC1845060y0L
    public final String LJFF() {
        return "familiar_task";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return PlatformAbility.LIZIZ.getFamiliar().LIZLLL(shareContext.LJ);
    }

    @Override // X.AbstractC1845060y0L
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFamiliar().LIZIZ(platformAbility.getAccount().getCurUserId());
    }
}
