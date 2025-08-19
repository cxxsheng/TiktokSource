package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import X.C1DRD;
import X.C2260271DSc;
import Y.ACListenerS537S0100000_8;
import Y.ACListenerS553S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DraftTransDialog {
    public static final void LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        DraftTransManager.LIZ().LIZ("low_version", "sender");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = context.getString(R.string.__res_0x7f112083);
        c1drd.LIZ.LIZ = context.getString(R.string.__res_0x7f112069);
        c1drd.LIZ(context.getString(R.string.__res_0x7f112081), new DialogInterface.OnClickListener() { // from class: X.0lyH
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DraftTransManager.LIZ().LJII("low_version", "sender", "left");
            }
        });
        CreativeStyleDialogFactory.LIZ(context, 1505, c1drd).show();
    }

    public static final void LJIIJJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        DraftTransManager.LIZ().LIZ("login_question", "receiver");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f112045);
        c1drd.LIZ.LIZ = activity.getString(R.string.__res_0x7f112043);
        c1drd.LIZ(activity.getString(R.string.__res_0x7f112010), new DialogInterface.OnClickListener() { // from class: X.0lxy
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DraftTransManager.LIZ().LJII("login_question", "receiver", "left");
            }
        });
        c1drd.LIZIZ(activity.getString(R.string.__res_0x7f112044), new ACListenerS553S0100000_29(activity, 10));
        CreativeStyleDialogFactory.LIZ(activity, 1507, c1drd).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(android.content.Context r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDraftMigratedDialog$1
            if (r0 == 0) goto L4f
            r10 = r12
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDraftMigratedDialog$1 r10 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDraftMigratedDialog$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r10.label = r2
        L12:
            java.lang.Object r5 = r10.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            java.lang.String r3 = "sender"
            java.lang.String r2 = "draft_transferred"
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L55
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            X.0lxz r1 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0 = 0
            r1.LJII(r2, r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            X.0lxz r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0.LIZ(r2, r3)
            r10.label = r1
            r6 = 2131828778(0x7f11202a, float:1.9290506E38)
            r7 = 2131828775(0x7f112027, float:1.92905E38)
            r8 = 2131828776(0x7f112028, float:1.9290502E38)
            r9 = 0
            r5 = r11
            java.lang.Object r0 = LJIIIIZZ(r5, r6, r7, r8, r9, r10)
            if (r0 != r4) goto L26
            return r4
        L4f:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDraftMigratedDialog$1 r10 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDraftMigratedDialog$1
            r10.<init>(r12)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog.LIZIZ(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(android.content.Context r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDuplicateDraftDialog$1
            if (r0 == 0) goto L4f
            r10 = r12
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDuplicateDraftDialog$1 r10 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDuplicateDraftDialog$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r10.label = r2
        L12:
            java.lang.Object r5 = r10.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            java.lang.String r3 = "receiver"
            java.lang.String r2 = "draft_repeated"
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L55
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            X.0lxz r1 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0 = 0
            r1.LJII(r2, r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            X.0lxz r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0.LIZ(r2, r3)
            r10.label = r1
            r6 = 2131828777(0x7f112029, float:1.9290504E38)
            r7 = 2131828774(0x7f112026, float:1.9290498E38)
            r8 = 2131828776(0x7f112028, float:1.9290502E38)
            r9 = 0
            r5 = r11
            java.lang.Object r0 = LJIIIIZZ(r5, r6, r7, r8, r9, r10)
            if (r0 != r4) goto L26
            return r4
        L4f:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDuplicateDraftDialog$1 r10 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showDuplicateDraftDialog$1
            r10.<init>(r12)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog.LIZJ(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJFF(android.content.Context r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showReceiverVersionMismatchDialog$1
            if (r0 == 0) goto L4f
            r10 = r12
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showReceiverVersionMismatchDialog$1 r10 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showReceiverVersionMismatchDialog$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r10.label = r2
        L12:
            java.lang.Object r5 = r10.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            java.lang.String r3 = "receiver"
            java.lang.String r2 = "low_version"
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L55
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            X.0lxz r1 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0 = 0
            r1.LJII(r2, r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            X.0lxz r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0.LIZ(r2, r3)
            r10.label = r1
            r6 = 2131828867(0x7f112083, float:1.9290687E38)
            r7 = 2131828841(0x7f112069, float:1.9290634E38)
            r8 = 2131828752(0x7f112010, float:1.9290454E38)
            r9 = 0
            r5 = r11
            java.lang.Object r0 = LJIIIIZZ(r5, r6, r7, r8, r9, r10)
            if (r0 != r4) goto L26
            return r4
        L4f:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showReceiverVersionMismatchDialog$1 r10 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showReceiverVersionMismatchDialog$1
            r10.<init>(r12)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog.LJFF(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(android.content.Context r10, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showConnectFailedDialog$1
            if (r0 == 0) goto L53
            r9 = r12
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showConnectFailedDialog$1 r9 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showConnectFailedDialog$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L53
            int r2 = r2 - r1
            r9.label = r2
        L12:
            java.lang.Object r4 = r9.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            java.lang.String r2 = "link_failure"
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L59
            java.lang.Object r11 = r9.L$0
            java.lang.String r11 = (java.lang.String) r11
            kotlin.ResultKt.throwOnFailure(r4)
        L28:
            X.0lxz r1 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0 = 0
            r1.LJII(r2, r11, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0lxz r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0.LIZ(r2, r11)
            r9.L$0 = r11
            r9.label = r1
            r5 = 2131828759(0x7f112017, float:1.9290468E38)
            r6 = 2131828810(0x7f11204a, float:1.9290571E38)
            r7 = 2131828863(0x7f11207f, float:1.9290679E38)
            r8 = 0
            r4 = r10
            java.lang.Object r0 = LJIIIIZZ(r4, r5, r6, r7, r8, r9)
            if (r0 != r3) goto L28
            return r3
        L53:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showConnectFailedDialog$1 r9 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showConnectFailedDialog$1
            r9.<init>(r12)
            goto L12
        L59:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog.LIZ(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJI(android.content.Context r10, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showRetryAgainLaterDialog$1
            if (r0 == 0) goto L53
            r9 = r12
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showRetryAgainLaterDialog$1 r9 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showRetryAgainLaterDialog$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L53
            int r2 = r2 - r1
            r9.label = r2
        L12:
            java.lang.Object r4 = r9.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            java.lang.String r2 = "transfer_interrupted"
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L59
            java.lang.Object r11 = r9.L$0
            java.lang.String r11 = (java.lang.String) r11
            kotlin.ResultKt.throwOnFailure(r4)
        L28:
            X.0lxz r1 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0 = 0
            r1.LJII(r2, r11, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0lxz r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0.LIZ(r2, r11)
            r9.L$0 = r11
            r9.label = r1
            r5 = 2131828773(0x7f112025, float:1.9290496E38)
            r6 = 2131828772(0x7f112024, float:1.9290494E38)
            r7 = 2131828863(0x7f11207f, float:1.9290679E38)
            r8 = 0
            r4 = r10
            java.lang.Object r0 = LJIIIIZZ(r4, r5, r6, r7, r8, r9)
            if (r0 != r3) goto L28
            return r3
        L53:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showRetryAgainLaterDialog$1 r9 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showRetryAgainLaterDialog$1
            r9.<init>(r12)
            goto L12
        L59:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog.LJI(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZLLL(android.content.Context r14, float r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showNotEnoughStorageSpaceDialog$1
            if (r0 == 0) goto L89
            r13 = r3
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showNotEnoughStorageSpaceDialog$1 r13 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showNotEnoughStorageSpaceDialog$1) r13
            int r2 = r13.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L89
            int r2 = r2 - r1
            r13.label = r2
        L14:
            java.lang.Object r1 = r13.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            java.lang.String r4 = "sender"
            java.lang.String r3 = "insufficient_storage"
            r6 = 1
            if (r0 == 0) goto L33
            if (r0 != r6) goto L8f
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            X.0lxz r1 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0 = 0
            r1.LJII(r3, r4, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0lxz r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0.LIZ(r3, r4)
            r8 = r14
            android.content.Context r1 = r8.getApplicationContext()
            r0 = 2131828796(0x7f11203c, float:1.9290543E38)
            java.lang.String r9 = r1.getString(r0)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)
            android.content.Context r1 = r8.getApplicationContext()
            r0 = 2131828851(0x7f112073, float:1.9290655E38)
            java.lang.String r7 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2)
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r12 = 0
            java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r15)
            r1[r12] = r0
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r6)
            java.lang.String r10 = java.lang.String.format(r7, r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
            android.content.Context r1 = r8.getApplicationContext()
            r0 = 2131828824(0x7f112058, float:1.92906E38)
            java.lang.String r11 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            r13.label = r6
            java.lang.Object r0 = LJIIIZ(r8, r9, r10, r11, r12, r13)
            if (r0 != r5) goto L28
            return r5
        L89:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showNotEnoughStorageSpaceDialog$1 r13 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showNotEnoughStorageSpaceDialog$1
            r13.<init>(r3)
            goto L14
        L8f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog.LIZLLL(android.content.Context, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LJ(android.content.Context r8, java.lang.String r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showQuitTransDialog$1
            if (r0 == 0) goto Lb3
            r4 = r10
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showQuitTransDialog$1 r4 = (com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showQuitTransDialog$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb3
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            java.lang.String r3 = "quit_transfer_draft"
            r1 = 1
            if (r0 == 0) goto L41
            if (r0 != r1) goto Lba
            java.lang.Object r9 = r4.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r2)
        L28:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            X.0lxz r1 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            if (r2 == 0) goto L3e
            java.lang.String r0 = "right"
        L36:
            r1.LJII(r3, r9, r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        L3e:
            java.lang.String r0 = "left"
            goto L36
        L41:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0lxz r0 = com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager.LIZ()
            r0.LIZ(r3, r9)
            r4.L$0 = r9
            r4.label = r1
            kotlin.coroutines.SafeContinuation r6 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r6.<init>(r0)
            X.1DRD r7 = new X.1DRD
            r7.<init>()
            r0 = 2131828850(0x7f112072, float:1.9290653E38)
            java.lang.String r1 = r8.getString(r0)
            X.1DSc r0 = r7.LIZ
            r0.LIZIZ = r1
            r0 = 2131828847(0x7f11206f, float:1.9290646E38)
            java.lang.String r1 = r8.getString(r0)
            X.1DSc r0 = r7.LIZ
            r0.LIZ = r1
            r0 = 2131828849(0x7f112071, float:1.929065E38)
            java.lang.String r2 = r8.getString(r0)
            Y.ACListenerS537S0100000_8 r1 = new Y.ACListenerS537S0100000_8
            r0 = 4
            r1.<init>(r6, r0)
            r7.LIZIZ(r2, r1)
            r0 = 2131828848(0x7f112070, float:1.9290648E38)
            java.lang.String r2 = r8.getString(r0)
            Y.ACListenerS537S0100000_8 r1 = new Y.ACListenerS537S0100000_8
            r0 = 5
            r1.<init>(r6, r0)
            r7.LIZ(r2, r1)
            X.1DSc r1 = r7.LIZ
            r0 = 0
            r1.LJIILL = r0
            r1.LJIILLIIL = r0
            r0 = 1506(0x5e2, float:2.11E-42)
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r8, r0, r7)
            r0.show()
            java.lang.Object r2 = r6.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto Lb0
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        Lb0:
            if (r2 != r5) goto L28
            return r5
        Lb3:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showQuitTransDialog$1 r4 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog$showQuitTransDialog$1
            r4.<init>(r10)
            goto L12
        Lba:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog.LJ(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object LJIIIIZZ(Context context, int i, int i2, int i3, boolean z, Continuation<? super Unit> continuation) {
        String string = context.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getApplicationContext().getString(i2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getApplicationContext().getString(i3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Object objLJIIIZ = LJIIIZ(context, string, string2, string3, z, continuation);
        if (objLJIIIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJIIIZ;
        }
        return Unit.INSTANCE;
    }

    public static final Object LJIIIZ(Context context, String str, String str2, String str3, boolean z, Continuation<? super Unit> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = str;
        c2260271DSc.LIZ = str2;
        c1drd.LIZIZ(str3, new ACListenerS537S0100000_8(safeContinuation, 3));
        C2260271DSc c2260271DSc2 = c1drd.LIZ;
        c2260271DSc2.LJIILL = z;
        c2260271DSc2.LJIILLIIL = z;
        CreativeStyleDialogFactory.LIZ(context, 1506, c1drd).show();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return orThrow;
        }
        return Unit.INSTANCE;
    }
}
