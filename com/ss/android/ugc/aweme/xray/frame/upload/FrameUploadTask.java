package com.ss.android.ugc.aweme.xray.frame.upload;

import X.C2268221DjV;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes24.dex */
public final class FrameUploadTask {
    public volatile UploadAuthKeyConfig LIZ;
    public final Keva LIZIZ = Keva.getRepo("RECOMMEND_FRAME_UPLOAD_KEVA");

    public static String LIZ(UploadAuthKeyConfig uploadAuthKeyConfig) {
        new UploadSettingConfig();
        String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), uploadAuthKeyConfig);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void LIZJ(UploadAuthKeyConfig uploadAuthKeyConfig) {
        String uid;
        this.LIZ = uploadAuthKeyConfig;
        String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), uploadAuthKeyConfig);
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        Keva keva = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RECOMMEND_FRAME_UPLOAD_AUTH_KEY_CONFIG");
        sb.append(uid);
        keva.storeString(StringBuilderCache.release(sb), json);
    }

    public static void LIZIZ(CancellableContinuation cancellableContinuation, Object obj) {
        if (cancellableContinuation.isActive()) {
            Result.m1866constructorimpl(obj);
            cancellableContinuation.resumeWith(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.util.List<java.lang.String> r12, long r13, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit> r15, kotlin.coroutines.Continuation<? super java.lang.String> r16) {
        /*
            r11 = this;
            r3 = r16
            r7 = r15
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$uploadFrames$1
            r6 = r11
            if (r0 == 0) goto L2d
            r4 = r3
            com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$uploadFrames$1 r4 = (com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$uploadFrames$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2d
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            r10 = 0
            if (r0 == 0) goto L41
            if (r0 != r1) goto L39
            java.lang.Object r9 = r4.L$1
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            java.lang.Object r7 = r4.L$0
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            goto L33
        L2d:
            com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$uploadFrames$1 r4 = new com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$uploadFrames$1
            r4.<init>(r6, r3)
            goto L16
        L33:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L37
            goto L79
        L37:
            r4 = move-exception
            goto L69
        L39:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L41:
            kotlin.ResultKt.throwOnFailure(r3)
            r8 = r12
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L51
            java.lang.String r0 = "filesIsEmpty"
            r7.invoke(r0, r10)
            return r10
        L51:
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$uploadFrames$2 r5 = new com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask$uploadFrames$2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r4.L$0 = r7     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r4.L$1 = r9     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            r4.label = r1     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            java.lang.Object r0 = kotlinx.coroutines.TimeoutKt.withTimeout(r13, r5, r4)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L68
            if (r0 != r2) goto L79
            return r2
        L68:
            r4 = move-exception
        L69:
            java.lang.String r3 = "c.s.a.u.aw.xra.fra2.up.fra13"
            java.lang.String r2 = "uploadFrames"
            java.lang.String r1 = "kotlinx/coroutines/TimeoutCancellationException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "Timeout"
            r7.invoke(r0, r10)
        L79:
            T r0 = r9.element
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xray.frame.upload.FrameUploadTask.LIZLLL(java.util.List, long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
