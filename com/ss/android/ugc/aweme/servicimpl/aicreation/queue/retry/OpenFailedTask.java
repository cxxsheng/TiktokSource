package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import X.C0GH2;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes2.dex */
public final class OpenFailedTask {
    public final Context LIZ;
    public final AICreationTaskInfo LIZIZ;
    public final AwemeDraft LIZJ;
    public final C0GH2 LIZLLL;

    public static boolean LIZ(AwemeDraft awemeDraft) {
        if (awemeDraft == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isDraftAvailable: ");
        sb.append(awemeDraft.LIZIZ());
        sb.append(" publishStage=");
        sb.append(awemeDraft.LJLJLLL());
        sb.append(' ');
        sb.append(awemeDraft.LJIIIZ);
        StringBuilderCache.release(sb);
        if (awemeDraft.LJLJLLL() == 41 || awemeDraft.LJIIIZ == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJ(String str, ContinuationImpl continuationImpl) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new OpenFailedTask$showToastOnMain$2(this, str, null), continuationImpl);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask$showTaskInvalidToast$1
            if (r0 == 0) goto L4e
            r4 = r8
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask$showTaskInvalidToast$1 r4 = (com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask$showTaskInvalidToast$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L30
            if (r0 != r2) goto L54
            java.lang.Object r7 = r4.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r4.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            com.ss.android.ugc.aweme.aigc.mob.FailedTaskMob.LIZLLL(r6, r7)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r1)
            android.content.Context r1 = r5.LIZ
            r0 = 2131855319(0x7f1187d7, float:1.9344338E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.L$0 = r6
            r4.L$1 = r7
            r4.label = r2
            java.lang.Object r0 = r5.LJ(r1, r4)
            if (r0 != r3) goto L2a
            return r3
        L4e:
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask$showTaskInvalidToast$1 r4 = new com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask$showTaskInvalidToast$1
            r4.<init>(r5, r8)
            goto L12
        L54:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask.LIZLLL(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0596 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05ad A[PHI: r19
      0x05ad: PHI (r19v3 java.lang.String) = (r19v1 java.lang.String), (r19v4 java.lang.String) binds: [B:190:0x050b, B:188:0x0507] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0629 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b0 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v87, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r33, X.C416920GGh r34, kotlin.coroutines.Continuation<? super kotlin.Unit> r35) {
        /*
            Method dump skipped, instructions count: 1668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.OpenFailedTask.LIZJ(com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo, X.0GGh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public OpenFailedTask(Context context, AICreationTaskInfo originTaskInfo, C0GH2 c0gh2, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originTaskInfo, "originTaskInfo");
        this.LIZ = context;
        this.LIZIZ = originTaskInfo;
        this.LIZJ = awemeDraft;
        this.LIZLLL = c0gh2;
    }
}
