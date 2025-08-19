package com.ss.android.ugc.aweme.draft.ext;

import X.C2268221DjV;
import X.C425890GgC;
import X.InterfaceC1760420vnp;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* loaded from: classes11.dex */
public final class DraftCoverExtKt {
    public static final Semaphore LIZ = SemaphoreKt.Semaphore$default(3, 0, 2, null);

    public static final String LJ(String str) {
        if (StringExtKt.isNotNullOrEmpty(str) && FileUtils.LIZJ(str)) {
            return str;
        }
        return null;
    }

    public static final String LIZLLL(C425890GgC c425890GgC) {
        Intrinsics.checkNotNullParameter(c425890GgC, "<this>");
        String strLIZIZ = c425890GgC.LIZIZ();
        if (strLIZIZ == null) {
            return null;
        }
        File file = new File(new File(C2268221DjV.LIZ().LJJIJL().LIZIZ(strLIZIZ, DraftResourceType.ROOT)), "cover.png");
        if (!file.exists()) {
            return null;
        }
        return file.getAbsolutePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.AbstractC425740Gfx LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r11) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt.LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft):X.0Gfx");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r8, kotlin.coroutines.Continuation<? super X.AbstractC425740Gfx> r9) {
        /*
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt$cover$1
            if (r0 == 0) goto L24
            r6 = r9
            com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt$cover$1 r6 = (com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt$cover$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r0 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r5 = 1
            if (r1 == 0) goto L32
            if (r1 != r5) goto L2a
            java.lang.Object r4 = r6.L$0
            java.lang.String r4 = (java.lang.String) r4
            goto L95
        L24:
            com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt$cover$1 r6 = new com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt$cover$1
            r6.<init>(r9)
            goto L12
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r0)
            X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Throwable -> Lb0
            X.0Sdf r2 = r0.LJJIJL()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r1 = r8.LJJIII()     // Catch: java.lang.Throwable -> Lb0
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r0 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.ROOT     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r0 = r2.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> Lb0
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> Lb0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Lb0
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r0 = "cover.png"
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r4 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> Lb0
            X.0Gfx r0 = LIZIZ(r8)     // Catch: java.lang.Throwable -> Lb0
            boolean r1 = r0 instanceof X.C425770Gg0     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto Laf
            java.lang.String r1 = r0.LIZ     // Catch: java.lang.Throwable -> Lb0
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto L80
            java.lang.String r0 = LJ(r4)     // Catch: java.lang.Throwable -> Lb0
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto L7a
            X.0Gfy r0 = new X.0Gfy     // Catch: java.lang.Throwable -> Lb0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Throwable -> Lb0
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lb0
            return r0
        L7a:
            X.0Gg0 r0 = new X.0Gg0     // Catch: java.lang.Throwable -> Lb0
            r0.<init>()     // Catch: java.lang.Throwable -> Lb0
            return r0
        L80:
            kotlinx.coroutines.CoroutineDispatcher r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> Lb0
            com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt$cover$extractResult$1 r2 = new com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt$cover$extractResult$1     // Catch: java.lang.Throwable -> Lb0
            r1 = 0
            r2.<init>(r0, r4, r1)     // Catch: java.lang.Throwable -> Lb0
            r6.L$0 = r4     // Catch: java.lang.Throwable -> Lb0
            r6.label = r5     // Catch: java.lang.Throwable -> Lb0
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r6)     // Catch: java.lang.Throwable -> Lb0
            if (r0 != r7) goto L98
            return r7
        L95:
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> Lb0
        L98:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> Lb0
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Lb0
            if (r0 == 0) goto La9
            X.0Gfy r0 = new X.0Gfy     // Catch: java.lang.Throwable -> Lb0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Throwable -> Lb0
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Lb0
            return r0
        La9:
            X.0Gg0 r0 = new X.0Gg0     // Catch: java.lang.Throwable -> Lb0
            r0.<init>()     // Catch: java.lang.Throwable -> Lb0
            return r0
        Laf:
            return r0
        Lb0:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.dr.ext2.dra17"
            java.lang.String r2 = "cov"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0Gg0 r0 = new X.0Gg0
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt.LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object LIZJ(String str, final String str2, Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (VEUtils.getVideoFrames2(str, new int[]{0}, 256, -1, false, new InterfaceC1760420vnp() { // from class: X.0GkZ
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer frame, int i, int i2, int i3) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(frame, "frame");
                String str3 = str2;
                try {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(frame.position(0));
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str3));
                    Throwable th = null;
                    try {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
                        bufferedOutputStream.flush();
                        CloseableKt.closeFinally(bufferedOutputStream, null);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        try {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dr.ext2.DraftCoverExtKt$extractFrame$2$result$1", "processFrame", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th2;
                                CloseableKt.closeFinally(bufferedOutputStream, th);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.dr.ext2.DraftCoverExtKt$extractFrame$2$result$1", "processFrame", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th5);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    Boolean bool = Boolean.TRUE;
                    Result.m1866constructorimpl(bool);
                    cancellableContinuation.resumeWith(bool);
                }
                CancellableContinuation<Boolean> cancellableContinuation2 = cancellableContinuationImpl;
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    Boolean bool2 = Boolean.FALSE;
                    Result.m1866constructorimpl(bool2);
                    cancellableContinuation2.resumeWith(bool2);
                    return true;
                }
                return true;
            }
        }) != 0) {
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            Result.m1866constructorimpl(boolBoxBoolean);
            cancellableContinuationImpl.resumeWith(boolBoxBoolean);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
