package com.ss.android.ugc.aweme.sticker;

import X.C1332490kfc;
import X.C460360Huh;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFriendsFeedCardCommonExperiment;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.DisableFamiliarFrequencyControlStrategy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes22.dex */
public final class StickerServiceImpl implements IStickerService {
    public static volatile StickerServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(601));

    public static StickerServiceImpl LJI() {
        if (LIZIZ == null) {
            synchronized (StickerServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new StickerServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerService
    public final boolean LIZ() {
        return C1332490kfc.LJ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerService
    public final boolean LIZIZ() {
        return CreationFriendsFeedCardCommonExperiment.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerService
    public final boolean LIZJ() {
        return DisableFamiliarFrequencyControlStrategy.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerService
    public final boolean LIZLLL() {
        return C460360Huh.LIZ();
    }

    public static IStickerService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStickerService.class, false);
        if (serviceFromMap != null) {
            return (IStickerService) serviceFromMap;
        }
        return LJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058 A[PHI: r4
      0x0058: PHI (r4v1 java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>) = 
      (r4v0 java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>)
      (r4v3 java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>)
     binds: [B:7:0x0036, B:9:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.sticker.IStickerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Triple LJ(long r14, java.lang.String r16) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.IFreeFlowMemberService r0 = com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl.LJIJI()
            int r10 = r0.LJIILLIIL()
            java.lang.String r11 = X.C535370KsO.LIZIZ()
            r4 = 0
            kotlin.Lazy r0 = r13.LIZ     // Catch: java.lang.Exception -> L27
            java.lang.Object r5 = r0.getValue()     // Catch: java.lang.Exception -> L27
            com.ss.android.ugc.aweme.sticker.prop.api.StickerPropApi r5 = (com.ss.android.ugc.aweme.sticker.prop.api.StickerPropApi) r5     // Catch: java.lang.Exception -> L27
            r9 = 20
            java.lang.String r12 = ""
            r6 = r16
            r7 = r14
            com.google.common.util.concurrent.ListenableFuture r0 = r5.queryStickerAwemeList(r6, r7, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L27
            java.lang.Object r5 = r0.get()     // Catch: java.lang.Exception -> L27
            com.ss.android.ugc.aweme.sticker.prop.model.StickerPropAwemeList r5 = (com.ss.android.ugc.aweme.sticker.prop.model.StickerPropAwemeList) r5     // Catch: java.lang.Exception -> L27
            goto L34
        L27:
            r5 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.st.sti39"
            java.lang.String r2 = "qstiawli"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            r5 = r4
        L34:
            kotlin.Triple r3 = new kotlin.Triple
            if (r5 == 0) goto L58
            java.util.List r4 = r5.getItems()
            int r1 = r5.getHasMore()
            r0 = 1
            if (r1 != r0) goto L58
        L43:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            if (r5 == 0) goto L55
            long r0 = r5.getCursor()
        L4d:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.<init>(r4, r2, r0)
            return r3
        L55:
            r0 = 0
            goto L4d
        L58:
            r0 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.StickerServiceImpl.LJ(long, java.lang.String):kotlin.Triple");
    }
}
