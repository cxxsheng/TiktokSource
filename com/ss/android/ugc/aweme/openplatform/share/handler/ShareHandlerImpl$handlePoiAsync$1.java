package com.ss.android.ugc.aweme.openplatform.share.handler;

import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handlePoiAsync$1", f = "ShareHandlerImpl.kt", i = {0, 0, 0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME}, m = "invokeSuspend", n = {"poiId", "poiRequestService", "startTime"}, s = {"L$1", "L$2", "J$0"})
/* loaded from: classes5.dex */
public final class ShareHandlerImpl$handlePoiAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ShareDataWrapService $wrap;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareHandlerImpl$handlePoiAsync$1(ShareDataWrapService shareDataWrapService, Continuation<? super ShareHandlerImpl$handlePoiAsync$1> continuation) {
        super(2, continuation);
        this.$wrap = shareDataWrapService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareHandlerImpl$handlePoiAsync$1(this.$wrap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085 A[Catch: Exception -> 0x0097, TryCatch #1 {Exception -> 0x0097, blocks: (B:23:0x006d, B:24:0x0070, B:26:0x0074, B:28:0x0078, B:30:0x007c, B:34:0x0085, B:35:0x0092), top: B:44:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092 A[Catch: Exception -> 0x0097, TRY_LEAVE, TryCatch #1 {Exception -> 0x0097, blocks: (B:23:0x006d, B:24:0x0070, B:26:0x0074, B:28:0x0078, B:30:0x007c, B:34:0x0085, B:35:0x0092), top: B:44:0x006d }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r6 = 0
            r9 = 0
            r1 = 1
            if (r0 == 0) goto L1c
            if (r0 != r1) goto L14
            long r3 = r10.J$0
            java.lang.Object r8 = r10.L$0
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r8 = (com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService) r8
            goto L6d
        L14:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L1c:
            kotlin.ResultKt.throwOnFailure(r11)
            long r3 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r0 = r10.$wrap
            X.0LFF r0 = r0.LIZIZ
            java.lang.String r5 = r0.LJJIIJZLJL
            if (r5 == 0) goto La5
            int r0 = r5.length()
            if (r0 <= 0) goto L3a
            r0 = 1
        L32:
            if (r0 != 0) goto L35
            r5 = r6
        L35:
            if (r5 == 0) goto La5
            com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r8 = r10.$wrap
            goto L3c
        L3a:
            r0 = 0
            goto L32
        L3c:
            com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService r2 = com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl.LJIIL()     // Catch: java.lang.Exception -> L99
            r10.L$0 = r8     // Catch: java.lang.Exception -> L99
            r10.L$1 = r5     // Catch: java.lang.Exception -> L99
            r10.L$2 = r2     // Catch: java.lang.Exception -> L99
            r10.L$3 = r10     // Catch: java.lang.Exception -> L99
            r10.J$0 = r3     // Catch: java.lang.Exception -> L99
            r10.label = r1     // Catch: java.lang.Exception -> L99
            kotlin.coroutines.SafeContinuation r1 = new kotlin.coroutines.SafeContinuation     // Catch: java.lang.Exception -> L99
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r10)     // Catch: java.lang.Exception -> L99
            r1.<init>(r0)     // Catch: java.lang.Exception -> L99
            X.0LE2 r0 = new X.0LE2     // Catch: java.lang.Exception -> L99
            r0.<init>()     // Catch: java.lang.Exception -> L99
            r2.LJIIJ(r5, r0)     // Catch: java.lang.Exception -> L99
            java.lang.Object r11 = r1.getOrThrow()     // Catch: java.lang.Exception -> L99
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Exception -> L99
            if (r11 != r0) goto L6a
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r10)     // Catch: java.lang.Exception -> L99
        L6a:
            if (r11 != r7) goto L70
            return r7
        L6d:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L97
        L70:
            com.ss.android.ugc.aweme.poi.model.PoiDetail r11 = (com.ss.android.ugc.aweme.poi.model.PoiDetail) r11     // Catch: java.lang.Exception -> L97
            if (r11 == 0) goto L7a
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r11.poiStruct     // Catch: java.lang.Exception -> L97
            if (r0 == 0) goto L7a
            java.lang.String r6 = r0.poiId     // Catch: java.lang.Exception -> L97
        L7a:
            if (r6 == 0) goto L82
            int r0 = r6.length()     // Catch: java.lang.Exception -> L97
            if (r0 != 0) goto L83
        L82:
            r9 = 1
        L83:
            if (r9 == 0) goto L92
            X.0LFF r0 = r8.LIZIZ     // Catch: java.lang.Exception -> L97
            androidx.fragment.app.FragmentActivity r1 = r0.LIZ     // Catch: java.lang.Exception -> L97
            X.07hR r0 = new X.07hR     // Catch: java.lang.Exception -> L97
            r0.<init>()     // Catch: java.lang.Exception -> L97
            t.TimonTransmit.android_app_Activity_runOnUiThread(r1, r0)     // Catch: java.lang.Exception -> L97
            goto La5
        L92:
            X.0LFF r0 = r8.LIZIZ     // Catch: java.lang.Exception -> L97
            r0.LJJIIZ = r11     // Catch: java.lang.Exception -> L97
            goto La5
        L97:
            r6 = move-exception
            goto L9a
        L99:
            r6 = move-exception
        L9a:
            java.lang.String r5 = "c.s.a.u.aw.o.sha.ha.ShareHandlerImpl$handlePoiAsync$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
        La5:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "handlePoiAsync time="
            r2.<init>(r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r3
            r2.append(r0)
            java.lang.String r1 = r2.toString()
            java.lang.String r0 = "SHARE_ShareHandlerImpl"
            X.C535900KtF.LIZ(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl$handlePoiAsync$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
