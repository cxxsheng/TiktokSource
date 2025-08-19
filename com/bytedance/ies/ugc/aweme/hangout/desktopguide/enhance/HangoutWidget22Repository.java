package com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance;

import X.C374740Eft;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetAction;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HangoutWidget22Repository extends BaseHangoutWidgetRepository<C374740Eft> {
    @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository
    public final int LJIIJ() {
        return 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangoutWidget22Repository(BaseHangoutWidgetAction<C374740Eft> action) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    @Override // com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r8, kotlin.coroutines.Continuation<? super X.C374740Eft> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$convertContentData$1
            if (r0 == 0) goto L49
            r6 = r9
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$convertContentData$1 r6 = (com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$convertContentData$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L49
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L2d
            if (r0 != r2) goto L55
            java.lang.Object r1 = r6.L$0
            X.0Efu[] r1 = (X.C374750Efu[]) r1
            kotlin.ResultKt.throwOnFailure(r5)
        L27:
            r0 = 0
            r1 = r1[r0]
            if (r1 != 0) goto L4f
            return r3
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            int r0 = r8.size()
            if (r0 >= r2) goto L37
            return r3
        L37:
            X.0Efu[] r1 = new X.C374750Efu[r2]
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$convertContentData$2 r0 = new com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$convertContentData$2
            r0.<init>(r1, r8, r7, r3)
            r6.L$0 = r1
            r6.label = r2
            java.lang.Object r0 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            if (r0 != r4) goto L27
            return r4
        L49:
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$convertContentData$1 r6 = new com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$convertContentData$1
            r6.<init>(r7, r9)
            goto L12
        L4f:
            X.0Eft r0 = new X.0Eft
            r0.<init>(r1)
            return r0
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository.LIZJ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r9, kotlin.coroutines.Continuation<? super X.C374750Efu> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$getContentData$1
            if (r0 == 0) goto Lbe
            r5 = r10
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$getContentData$1 r5 = (com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$getContentData$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbe
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            r7 = 0
            if (r0 == 0) goto L9b
            if (r0 != r2) goto Lc6
            java.lang.Object r3 = r5.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r9 = r5.L$1
            com.ss.android.ugc.aweme.feed.model.Aweme r9 = (com.ss.android.ugc.aweme.feed.model.Aweme) r9
            java.lang.Object r6 = r5.L$0
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository r6 = (com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository) r6
            kotlin.ResultKt.throwOnFailure(r4)
        L2f:
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            r6.getClass()
            X.0Eu8 r0 = X.C383570Eu8.LIZLLL
            java.lang.Object r0 = r0.LJ()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            if (r1 == r2) goto L4b
            r0 = 2
            if (r1 == r0) goto L57
            boolean r0 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetDeviceUtils.LIZ()
            if (r0 == 0) goto L57
        L4b:
            if (r4 == 0) goto Lc5
            java.lang.String r1 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetRepository.LJIIIIZZ(r9)
            X.0Efu r0 = new X.0Efu
            r0.<init>(r4, r3, r1)
            return r0
        L57:
            X.0Eu4 r2 = X.C383530Eu4.LIZLLL
            com.example.ug.explore.api.widget.AppWidgetKey r0 = r6.LJII()
            boolean r0 = r2.LJII(r0)
            if (r0 == 0) goto L85
            r0 = 2131166740(0x7f070614, float:1.7947734E38)
            int r5 = X.C817760Vvn.LIZJ(r0)
            float r1 = (float) r5
            com.example.ug.explore.api.widget.AppWidgetKey r0 = r6.LJII()
            float r0 = r2.LJFF(r0)
            float r1 = r1 / r0
            int r2 = (int) r1
            r0 = 2131165250(0x7f070042, float:1.7944712E38)
            int r1 = X.C817760Vvn.LIZJ(r0)
        L7c:
            if (r4 == 0) goto Lc5
            kotlin.Lazy r0 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils.LIZ
            android.graphics.Bitmap r4 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils.LIZIZ(r5, r4, r2, r1)
            goto L4b
        L85:
            r0 = 2131165314(0x7f070082, float:1.7944842E38)
            int r5 = X.C817760Vvn.LIZJ(r0)
            r0 = 2131165309(0x7f07007d, float:1.7944831E38)
            int r2 = X.C817760Vvn.LIZJ(r0)
            r0 = 2131165311(0x7f07007f, float:1.7944836E38)
            int r1 = X.C817760Vvn.LIZJ(r0)
            goto L7c
        L9b:
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.String r3 = r9.getAid()
            if (r3 == 0) goto Lce
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 != 0) goto Lce
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper r0 = com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper.LIZ
            r5.L$0 = r8
            r5.L$1 = r9
            r5.L$2 = r3
            r5.label = r2
            java.lang.Object r4 = r0.LIZIZ(r8, r9, r5)
            if (r4 != r1) goto Lbb
            return r1
        Lbb:
            r6 = r8
            goto L2f
        Lbe:
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$getContentData$1 r5 = new com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository$getContentData$1
            r5.<init>(r8, r10)
            goto L12
        Lc5:
            return r7
        Lc6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lce:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance.HangoutWidget22Repository.LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
