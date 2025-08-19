package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C1382540lyL;
import X.C1382560lyN;
import X.C421540GYb;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes24.dex */
public final class DraftReceiverTransDataHandler extends C1382560lyN {
    public final DraftTransViewModel LJFF;
    public volatile DraftTransStage LJI;
    public volatile boolean LJII;
    public volatile int LJIIIIZZ;

    public final void LJI() throws IOException {
        this.LIZIZ.close();
        this.LIZJ.close();
        this.LIZ.close();
    }

    public final void LJIIL() {
        BuildersKt__Builders_commonKt.launch$default(this.LJFF.a, null, null, new DraftReceiverTransDataHandler$readDataLoop$1(this, null), 3, null);
    }

    public final void LJIILIIL(List<C421540GYb> draftIdentities) {
        Intrinsics.checkNotNullParameter(draftIdentities, "draftIdentities");
        BuildersKt__Builders_commonKt.launch$default(this.LJFF.a, null, null, new DraftReceiverTransDataHandler$writeEnsureReceiveMsg$1(this, draftIdentities, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSendEndAction$1
            if (r0 == 0) goto L89
            r6 = r10
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSendEndAction$1 r6 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSendEndAction$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L89
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 1
            r7 = 2
            if (r0 == 0) goto L2d
            if (r0 == r3) goto L28
            if (r0 != r7) goto L8f
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r8 = r6.L$0
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler r8 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler) r8
            goto L5c
        L2d:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r1 = ""
            java.lang.String r0 = "send_end"
            X.C1382560lyN.LIZIZ(r0, r1)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage.END
            r9.LJI = r0
            X.0lzB r2 = r9.LIZJ     // Catch: java.lang.Exception -> L67
            r6.L$0 = r9     // Catch: java.lang.Exception -> L67
            r6.label = r3     // Catch: java.lang.Exception -> L67
            java.lang.String r1 = "receive_end"
            X.C1382570lyO.LIZ(r1)     // Catch: java.lang.Exception -> L67
            X.0lyc r0 = new X.0lyc     // Catch: java.lang.Exception -> L67
            r0.<init>(r1)     // Catch: java.lang.Exception -> L67
            java.lang.Object r1 = X.C1382580lyP.LIZJ(r2, r0, r6)     // Catch: java.lang.Exception -> L67
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Exception -> L67
            if (r1 == r0) goto L57
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L67
        L57:
            if (r1 != r5) goto L5a
            return r5
        L5a:
            r8 = r9
            goto L5f
        L5c:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L65
        L5f:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r8.LJFF     // Catch: java.lang.Exception -> L65
            r0.El1()     // Catch: java.lang.Exception -> L65
            goto L25
        L65:
            r4 = move-exception
            goto L69
        L67:
            r4 = move-exception
            r8 = r9
        L69:
            java.lang.String r3 = "c.s.a.u.aw.t.dra.dra2.ha.dra13"
            java.lang.String r2 = "hsenendact"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0lyb r0 = X.C765970TuS.LIZJ()
            r0.LIZ(r4)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage r1 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage.END
            r0 = 0
            r6.L$0 = r0
            r6.label = r7
            java.lang.Object r0 = r8.LJII(r1, r4, r6)
            if (r0 != r5) goto L25
            return r5
        L89:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSendEndAction$1 r6 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSendEndAction$1
            r6.<init>(r9, r10)
            goto L12
        L8f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler.LJIIIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00c6 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(com.ss.android.ugc.aweme.draft.model.AwemeDraft r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) throws org.json.JSONException {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$checkVideoLegal$1
            if (r0 == 0) goto Lc9
            r3 = r10
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$checkVideoLegal$1 r3 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$checkVideoLegal$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc9
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r7 = 0
            r2 = 1
            if (r0 == 0) goto L34
            if (r0 != r2) goto Ld0
            java.lang.Object r5 = r3.L$0
            java.util.Iterator r5 = (java.util.Iterator) r5
            kotlin.ResultKt.throwOnFailure(r1)
        L27:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 != 0) goto Lb0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            return r0
        L34:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r9 != 0) goto L3e
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        L3e:
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData r0 = r9.LJJLJLI()
            r6 = 10
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData r0 = r0.curMultiEditVideoRecordData
            if (r0 == 0) goto L6d
            java.util.List<com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData> r1 = r0.segmentDataList
            if (r1 == 0) goto L6d
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r6)
            r5.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L5b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData r0 = (com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData) r0
            java.lang.String r0 = r0.draftVideoPath
            r5.add(r0)
            goto L5b
        L6d:
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension.LJIIIZ(r9)
            if (r0 == 0) goto Le2
            java.util.List r1 = r0.getVideoList()
            if (r1 == 0) goto Le2
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r6)
            r5.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L86:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment r0 = (com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment) r0
            java.lang.String r0 = r0.getVideoPath()
            r5.add(r0)
            goto L86
        L9a:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Le2
            boolean r0 = r9.LLJJJ()
            if (r0 != 0) goto Ldd
            boolean r0 = r9.LLJJL()
            if (r0 != 0) goto Ldd
            java.util.Iterator r5 = r5.iterator()
        Lb0:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ld8
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransVideoLegalChecker r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransVideoLegalChecker.LIZ
            r3.L$0 = r5
            r3.label = r2
            java.lang.Object r1 = r0.LIZ(r1, r3)
            if (r1 != r4) goto L27
            return r4
        Lc9:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$checkVideoLegal$1 r3 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$checkVideoLegal$1
            r3.<init>(r8, r10)
            goto L12
        Ld0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Ld8:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        Ldd:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        Le2:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler.LJFF(com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(X.C403820Flh r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler.LJIIIIZZ(X.0Flh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(X.C1382410ly8 r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderInitSuccessAction$1
            if (r0 == 0) goto Lbf
            r7 = r12
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderInitSuccessAction$1 r7 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderInitSuccessAction$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbf
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r8 = 0
            r9 = 1
            r5 = 2
            if (r0 == 0) goto L31
            if (r0 == r9) goto L29
            if (r0 != r5) goto Lc6
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            java.lang.Object r9 = r7.L$0
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler r9 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler) r9
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> La6
            goto L26
        L31:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r1 = ""
            java.lang.String r0 = "sender_init_success"
            X.C1382560lyN.LIZIZ(r0, r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ
            java.io.File r1 = new java.io.File
            java.lang.String r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZLLL
            if (r0 != 0) goto L49
            java.lang.String r0 = "draftWorkspace"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r8
        L49:
            r1.<init>(r0)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt.LIZLLL(r1)
            java.io.File r1 = new java.io.File
            java.lang.String r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZJ
            if (r0 != 0) goto L5b
            java.lang.String r0 = "tempWorkspace"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r8
        L5b:
            r1.<init>(r0)
            kotlin.io.FilesKt.deleteRecursively(r1)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt.LIZLLL(r1)
            boolean r1 = r11.LIZLLL()
            r10.LIZLLL = r1
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r10.LJFF
            r0.c = r1
            r0.yl1(r11)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage.ENSURE     // Catch: java.lang.Exception -> La3
            r10.LJI = r0     // Catch: java.lang.Exception -> La3
            X.0lzB r4 = r10.LIZJ     // Catch: java.lang.Exception -> La3
            X.0ly8 r3 = new X.0ly8     // Catch: java.lang.Exception -> La3
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r0 = r10.LJFF     // Catch: java.lang.Exception -> La3
            java.lang.String r2 = r0.b     // Catch: java.lang.Exception -> La3
            int r1 = r11.LIZIZ()     // Catch: java.lang.Exception -> La3
            java.lang.String r0 = "android"
            r3.<init>(r2, r1, r0)     // Catch: java.lang.Exception -> La3
            r7.L$0 = r10     // Catch: java.lang.Exception -> La3
            r7.label = r9     // Catch: java.lang.Exception -> La3
            java.lang.String r1 = "receiver_init_success"
            X.C1382570lyO.LIZ(r1)     // Catch: java.lang.Exception -> La3
            X.0lyU r0 = new X.0lyU     // Catch: java.lang.Exception -> La3
            r0.<init>(r1, r3)     // Catch: java.lang.Exception -> La3
            java.lang.Object r1 = X.C1382580lyP.LIZJ(r4, r0, r7)     // Catch: java.lang.Exception -> La3
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Exception -> La3
            if (r1 == r0) goto La0
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> La3
        La0:
            if (r1 != r6) goto L26
            return r6
        La3:
            r4 = move-exception
            r9 = r10
            goto La7
        La6:
            r4 = move-exception
        La7:
            java.lang.String r3 = "c.s.a.u.aw.t.dra.dra2.ha.dra13"
            java.lang.String r2 = "hsen4insuact"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage.INIT
            r7.L$0 = r8
            r7.label = r5
            java.lang.Object r0 = r9.LJII(r0, r4, r7)
            if (r0 != r6) goto L26
            return r6
        Lbf:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderInitSuccessAction$1 r7 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderInitSuccessAction$1
            r7.<init>(r10, r12)
            goto L12
        Lc6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler.LJIIJ(X.0ly8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(X.C960860b0D r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderRetrySendAction$1
            if (r0 == 0) goto Lb2
            r7 = r11
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderRetrySendAction$1 r7 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderRetrySendAction$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb2
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r3 = 1
            r8 = 2
            if (r0 == 0) goto L31
            if (r0 == r3) goto L28
            if (r0 != r8) goto Lb9
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r10 = r7.L$1
            X.0b0D r10 = (X.C960860b0D) r10
            java.lang.Object r5 = r7.L$0
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler r5 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler) r5
            goto L62
        L31:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r1 = ""
            java.lang.String r0 = "sender_retry_send"
            X.C1382560lyN.LIZIZ(r0, r1)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage.RETRY
            r9.LJI = r0
            X.0lzB r2 = r9.LIZJ     // Catch: java.lang.Exception -> L8c
            r7.L$0 = r9     // Catch: java.lang.Exception -> L8c
            r7.L$1 = r10     // Catch: java.lang.Exception -> L8c
            r7.label = r3     // Catch: java.lang.Exception -> L8c
            java.lang.String r1 = "receiver_retry_receive"
            X.C1382570lyO.LIZ(r1)     // Catch: java.lang.Exception -> L8c
            X.0lyc r0 = new X.0lyc     // Catch: java.lang.Exception -> L8c
            r0.<init>(r1)     // Catch: java.lang.Exception -> L8c
            java.lang.Object r1 = X.C1382580lyP.LIZJ(r2, r0, r7)     // Catch: java.lang.Exception -> L8c
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Exception -> L8c
            if (r1 == r0) goto L5d
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L8c
        L5d:
            if (r1 != r6) goto L60
            return r6
        L60:
            r5 = r9
            goto L65
        L62:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L8f
        L65:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel r2 = r5.LJFF     // Catch: java.lang.Exception -> L8f
            r2.getClass()     // Catch: java.lang.Exception -> L8f
            java.lang.String r0 = "retryInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)     // Catch: java.lang.Exception -> L8f
            java.util.concurrent.atomic.AtomicInteger r0 = r2.k     // Catch: java.lang.Exception -> L8f
            r1 = 0
            r0.set(r1)     // Catch: java.lang.Exception -> L8f
            java.util.concurrent.atomic.AtomicInteger r0 = r2.l     // Catch: java.lang.Exception -> L8f
            r0.set(r1)     // Catch: java.lang.Exception -> L8f
            int r0 = r10.LIZ()     // Catch: java.lang.Exception -> L8f
            r2.i = r0     // Catch: java.lang.Exception -> L8f
            r0 = 229(0xe5, float:3.21E-43)
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r0 = kotlin.jvm.internal.AFLambdaS387S0000000_29.get$arr$(r0)     // Catch: java.lang.Exception -> L8f
            kotlin.jvm.internal.AFLambdaS387S0000000_29 r0 = (kotlin.jvm.internal.AFLambdaS387S0000000_29) r0     // Catch: java.lang.Exception -> L8f
            r2.setState(r0)     // Catch: java.lang.Exception -> L8f
            goto L25
        L8c:
            r4 = move-exception
            r5 = r9
            goto L90
        L8f:
            r4 = move-exception
        L90:
            java.lang.String r3 = "c.s.a.u.aw.t.dra.dra2.ha.dra13"
            java.lang.String r2 = "hsen4retsenact"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0lyb r0 = X.C765970TuS.LIZJ()
            r0.LIZ(r4)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage r1 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransStage.RETRY
            r0 = 0
            r7.L$0 = r0
            r7.L$1 = r0
            r7.label = r8
            java.lang.Object r0 = r5.LJII(r1, r4, r7)
            if (r0 != r6) goto L25
            return r6
        Lb2:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderRetrySendAction$1 r7 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSenderRetrySendAction$1
            r7.<init>(r9, r11)
            goto L12
        Lb9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler.LJIIJJI(X.0b0D, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4 A[ADDED_TO_REGION, REMOVE] */
    @Override // X.C1382560lyN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1382590lyQ r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler.LIZ(X.0lyQ, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJII(DraftTransStage draftTransStage, Throwable th, Continuation<? super Unit> continuation) {
        if (this.LJII) {
            return Unit.INSTANCE;
        }
        this.LJII = true;
        switch (C1382540lyL.LIZ[draftTransStage.ordinal()]) {
            case 1:
                Object objLl1 = this.LJFF.ll1(th, continuation);
                if (objLl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Object objNl1 = this.LJFF.nl1(th, continuation);
                if (objNl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                Object objFl1 = this.LJFF.fl1(th, continuation);
                if (objFl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                Object objDl1 = this.LJFF.Dl1(th, continuation);
                if (objDl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 5:
                Object objEl1 = this.LJFF.el1(th, continuation);
                if (objEl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 6:
                Object objVl1 = this.LJFF.vl1(th, continuation);
                if (objVl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftReceiverTransDataHandler(DraftTransViewModel viewModel, Socket socket, Cipher encryptCipher, Cipher decryptCipher, DraftTransStage stage) {
        super(socket, encryptCipher, decryptCipher);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(encryptCipher, "encryptCipher");
        Intrinsics.checkNotNullParameter(decryptCipher, "decryptCipher");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LJFF = viewModel;
        this.LJI = stage;
        this.LJIIIIZZ = -1;
    }
}
