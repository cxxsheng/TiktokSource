package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil$openFileByThirdApp$1$shareFile$1", f = "FileManageUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class FileManageUtil$openFileByThirdApp$1$shareFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    public final /* synthetic */ FileContent $fileContent;
    public final /* synthetic */ String $filePath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileManageUtil$openFileByThirdApp$1$shareFile$1(String str, FileContent fileContent, Continuation<? super FileManageUtil$openFileByThirdApp$1$shareFile$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$fileContent = fileContent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileManageUtil$openFileByThirdApp$1$shareFile$1(this.$filePath, this.$fileContent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:5:0x001e, B:7:0x002e, B:14:0x003b, B:16:0x0049, B:17:0x004c, B:19:0x0052, B:25:0x005d, B:27:0x006b, B:30:0x0081, B:29:0x0077), top: B:48:0x001e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:5:0x001e, B:7:0x002e, B:14:0x003b, B:16:0x0049, B:17:0x004c, B:19:0x0052, B:25:0x005d, B:27:0x006b, B:30:0x0081, B:29:0x0077), top: B:48:0x001e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:5:0x001e, B:7:0x002e, B:14:0x003b, B:16:0x0049, B:17:0x004c, B:19:0x0052, B:25:0x005d, B:27:0x006b, B:30:0x0081, B:29:0x0077), top: B:48:0x001e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096 A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:33:0x0090, B:35:0x0096, B:36:0x00b3, B:39:0x00ba, B:32:0x0086, B:5:0x001e, B:7:0x002e, B:14:0x003b, B:16:0x0049, B:17:0x004c, B:19:0x0052, B:25:0x005d, B:27:0x006b, B:30:0x0081, B:29:0x0077), top: B:48:0x001e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r1 = r19
            int r0 = r1.label
            if (r0 != 0) goto Ld3
            kotlin.ResultKt.throwOnFailure(r20)
            com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil r0 = com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil.LIZ
            java.lang.String r9 = r1.$filePath
            com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent r8 = r1.$fileContent
            r0.getClass()
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "gshfi"
            java.lang.String r2 = "c.s.a.u.aw.i.bu.filepreviewpage.biz.fil11"
            r12 = 0
            java.io.File r13 = new java.io.File     // Catch: java.lang.Throwable -> L85
            r13.<init>(r9)     // Catch: java.lang.Throwable -> L85
            java.io.File r10 = com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil.LJFF()     // Catch: java.lang.Throwable -> L85
            java.lang.String r1 = r8.getOriginMD5()     // Catch: java.lang.Throwable -> L85
            r7 = 1
            if (r1 == 0) goto L3a
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L85
            if (r0 <= 0) goto L36
            r0 = 1
            goto L37
        L36:
            r0 = 0
        L37:
            if (r0 == 0) goto L3a
            goto L3b
        L3a:
            r1 = r12
        L3b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L85
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L85
            r6.<init>(r10, r1)     // Catch: java.lang.Throwable -> L85
            boolean r0 = r6.exists()     // Catch: java.lang.Throwable -> L85
            if (r0 != 0) goto L4c
            r6.mkdirs()     // Catch: java.lang.Throwable -> L85
        L4c:
            java.lang.String r1 = r8.getName()     // Catch: java.lang.Throwable -> L85
            if (r1 == 0) goto L5c
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L85
            if (r0 > 0) goto L59
            r7 = 0
        L59:
            if (r7 == 0) goto L5c
            goto L5d
        L5c:
            r1 = r12
        L5d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L85
            java.io.File r14 = new java.io.File     // Catch: java.lang.Throwable -> L85
            r14.<init>(r6, r1)     // Catch: java.lang.Throwable -> L85
            boolean r0 = r14.exists()     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L77
            long r10 = r13.length()     // Catch: java.lang.Throwable -> L85
            long r6 = r13.length()     // Catch: java.lang.Throwable -> L85
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 == 0) goto L81
        L77:
            r15 = 1
            r16 = 0
            r17 = 4
            r18 = 0
            kotlin.io.FilesKt.copyTo$default(r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L85
        L81:
            kotlin.Result.m1866constructorimpl(r14)     // Catch: java.lang.Throwable -> L85
            goto L90
        L85:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r14 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> Lc0
            kotlin.Result.m1866constructorimpl(r14)     // Catch: java.lang.Throwable -> Lc0
        L90:
            java.lang.Throwable r7 = kotlin.Result.m1869exceptionOrNullimpl(r14)     // Catch: java.lang.Throwable -> Lc0
            if (r7 == 0) goto Lb3
            java.lang.String r6 = "FileManageUtil"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = "crateShareFile failed "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc0
            r1.append(r9)     // Catch: java.lang.Throwable -> Lc0
            r0 = 32
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc0
            r1.append(r8)     // Catch: java.lang.Throwable -> Lc0
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc0
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZLLL(r6, r0, r7)     // Catch: java.lang.Throwable -> Lc0
        Lb3:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r14)     // Catch: java.lang.Throwable -> Lc0
            if (r0 == 0) goto Lba
            r14 = r12
        Lba:
            java.io.File r14 = (java.io.File) r14     // Catch: java.lang.Throwable -> Lc0
            kotlin.Result.m1866constructorimpl(r14)     // Catch: java.lang.Throwable -> Lc0
            goto Lcb
        Lc0:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            java.lang.Object r14 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r14)
        Lcb:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r14)
            if (r0 != 0) goto Ld2
            return r14
        Ld2:
            return r12
        Ld3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil$openFileByThirdApp$1$shareFile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
