package com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary;

import X.C374770Efw;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HangoutWidget42Repository extends BaseHangoutWidgetRepository<C374770Efw> {
    @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository
    public final int LJIIJ() {
        return 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutWidget42Repository(BaseHangoutWidgetAction<C374770Efw> action) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r8, kotlin.coroutines.Continuation<? super X.C374770Efw> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$convertContentData$1
            if (r0 == 0) goto L4a
            r6 = r9
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$convertContentData$1 r6 = (com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$convertContentData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4a
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L2d
            if (r0 != r4) goto L5b
            java.lang.Object r1 = r6.L$0
            X.0Efv[] r1 = (X.C374760Efv[]) r1
            kotlin.ResultKt.throwOnFailure(r5)
        L27:
            r0 = 0
            r2 = r1[r0]
            if (r2 != 0) goto L50
            return r3
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            int r1 = r8.size()
            r0 = 2
            if (r1 >= r0) goto L38
            return r3
        L38:
            X.0Efv[] r1 = new X.C374760Efv[r0]
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$convertContentData$2 r0 = new com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$convertContentData$2
            r0.<init>(r1, r8, r7, r3)
            r6.L$0 = r1
            r6.label = r4
            java.lang.Object r0 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            if (r0 != r2) goto L27
            return r2
        L4a:
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$convertContentData$1 r6 = new com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$convertContentData$1
            r6.<init>(r7, r9)
            goto L12
        L50:
            r1 = r1[r4]
            if (r1 != 0) goto L55
            return r3
        L55:
            X.0Efw r0 = new X.0Efw
            r0.<init>(r2, r1)
            return r0
        L5b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository.LIZJ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r8, kotlin.coroutines.Continuation<? super X.C374760Efv> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$getContentData$1
            if (r0 == 0) goto L54
            r6 = r9
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$getContentData$1 r6 = (com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$getContentData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L54
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 0
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 != r1) goto L67
            java.lang.Object r2 = r6.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r8 = r6.L$1
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = (com.ss.android.ugc.aweme.feed.model.Aweme) r8
            java.lang.Object r0 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L2d:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            if (r5 != 0) goto L5a
            return r3
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.String r2 = r8.getAid()
            if (r2 == 0) goto L6f
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)
            if (r0 != 0) goto L6f
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper r0 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper.LIZ
            r6.L$0 = r7
            r6.L$1 = r8
            r6.L$2 = r2
            r6.label = r1
            java.lang.Object r5 = r0.LIZIZ(r7, r8, r6)
            if (r5 != r4) goto L52
            return r4
        L52:
            r0 = r7
            goto L2d
        L54:
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$getContentData$1 r6 = new com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository$getContentData$1
            r6.<init>(r7, r9)
            goto L12
        L5a:
            r0.getClass()
            java.lang.String r1 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository.LJIIIIZZ(r8)
            X.0Efv r0 = new X.0Efv
            r0.<init>(r5, r2, r1)
            return r0
        L67:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L6f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.desktopguide.summary.HangoutWidget42Repository.LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
