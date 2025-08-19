package com.ss.android.ugc.aweme.challenge.ui;

import X.InterfaceC1331040kdH;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.services.IExternalService;

/* loaded from: classes22.dex */
public final class ChallengeDetailFragment$performGotoRecord$result$9 implements InterfaceC1331040kdH {
    public final /* synthetic */ Challenge LIZ;
    public final /* synthetic */ ChallengeDetailFragment LIZIZ;
    public final /* synthetic */ IExternalService LIZJ;
    public final /* synthetic */ FragmentActivity LIZLLL;

    public ChallengeDetailFragment$performGotoRecord$result$9(Challenge challenge, ChallengeDetailFragment challengeDetailFragment, IExternalService iExternalService, FragmentActivity fragmentActivity) {
        this.LIZ = challenge;
        this.LIZIZ = challengeDetailFragment;
        this.LIZJ = iExternalService;
        this.LIZLLL = fragmentActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    @Override // X.InterfaceC1331040kdH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1331140kdR r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$9$tryAction$1
            if (r0 == 0) goto Ld4
            r4 = r10
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$9$tryAction$1 r4 = (com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$9$tryAction$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Ld4
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L4a
            if (r0 != r3) goto Ldb
            java.lang.Object r2 = r4.L$1
            com.ss.android.ugc.aweme.services.external.ui.RecordConfig$Builder r2 = (com.ss.android.ugc.aweme.services.external.ui.RecordConfig.Builder) r2
            java.lang.Object r6 = r4.L$0
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$9 r6 = (com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$9) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            com.ss.android.ugc.aweme.services.AsyncAVService r1 = (com.ss.android.ugc.aweme.services.AsyncAVService) r1
            if (r1 == 0) goto L45
            com.ss.android.ugc.aweme.services.external.IUIService r0 = r1.uiService()
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.services.external.ui.IRecordService r5 = r0.recordService()
            if (r5 == 0) goto L45
            androidx.fragment.app.FragmentActivity r4 = r6.LIZLLL
            com.ss.android.ugc.aweme.services.external.ui.RecordConfig r1 = r2.build()
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r6.LIZ
            r5.startRecord(r4, r1, r0)
        L45:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L4a:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r8.LIZ
            com.ss.android.ugc.aweme.discover.model.ChallengeExtraAttrStruct r0 = r0.extraAttrStruct
            r7 = 0
            if (r0 == 0) goto L75
            boolean r0 = r0.isImages()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L5c:
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 != 0) goto L77
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion r1 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.LIZ
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r8.LIZ
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.Companion.LJIIIIZZ(r0)
            if (r0 != 0) goto L77
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L75:
            r0 = r7
            goto L5c
        L77:
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment r6 = r8.LIZIZ
            com.ss.android.ugc.aweme.services.IExternalService r2 = r8.LIZJ
            com.ss.android.ugc.aweme.discover.model.Challenge r1 = r8.LIZ
            androidx.fragment.app.FragmentActivity r0 = r8.LIZLLL
            com.ss.android.ugc.aweme.services.external.ui.RecordConfig$Builder r2 = r6.CV(r2, r1, r0)
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r8.LIZ
            com.ss.android.ugc.aweme.discover.model.ChallengeExtraAttrStruct r0 = r0.extraAttrStruct
            if (r0 == 0) goto L91
            boolean r0 = r0.isImages()
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L91:
            boolean r0 = X.C0G0D.LIZLLL(r7)
            if (r0 == 0) goto Lb0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r2.onlyOpenAlbum(r0)
            java.lang.String r0 = "mutli_photo_challenge"
            r2.shootWay(r0)
            com.ss.android.ugc.aweme.album.AvAlbumConfig r1 = new com.ss.android.ugc.aweme.album.AvAlbumConfig
            r1.<init>()
            java.lang.String r0 = "3"
            r1.setTabFlag(r0)
            r2.avAlbumParams(r1)
        Lb0:
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion r1 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.LIZ
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r8.LIZ
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.Companion.LJIIIIZZ(r0)
            if (r0 == 0) goto Lc0
            r2.isDynamicRecord(r3)
        Lc0:
            com.ss.android.ugc.aweme.services.IExternalService r1 = r8.LIZJ
            r4.L$0 = r8
            r4.L$1 = r2
            r4.label = r3
            java.lang.String r0 = "ChallengeDetail"
            java.lang.Object r1 = com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt.LIZ(r1, r0, r4)
            if (r1 != r5) goto Ld1
            return r5
        Ld1:
            r6 = r8
            goto L2a
        Ld4:
            com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$9$tryAction$1 r4 = new com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$9$tryAction$1
            r4.<init>(r8, r10)
            goto L12
        Ldb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$9.LIZ(X.0kdR, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
