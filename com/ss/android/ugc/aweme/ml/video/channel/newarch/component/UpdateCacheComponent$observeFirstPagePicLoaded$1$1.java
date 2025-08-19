package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1230110i0U;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.UpdateCacheComponent$observeFirstPagePicLoaded$1$1", f = "UpdateCacheComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class UpdateCacheComponent$observeFirstPagePicLoaded$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1230110i0U $event;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateCacheComponent$observeFirstPagePicLoaded$1$1(C1230110i0U c1230110i0U, Continuation<? super UpdateCacheComponent$observeFirstPagePicLoaded$1$1> continuation) {
        super(2, continuation);
        this.$event = c1230110i0U;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UpdateCacheComponent$observeFirstPagePicLoaded$1$1 updateCacheComponent$observeFirstPagePicLoaded$1$1 = new UpdateCacheComponent$observeFirstPagePicLoaded$1$1(this.$event, continuation);
        updateCacheComponent$observeFirstPagePicLoaded$1$1.L$0 = obj;
        return updateCacheComponent$observeFirstPagePicLoaded$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084 A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:5:0x000e, B:7:0x0017, B:8:0x001d, B:10:0x002b, B:12:0x0031, B:14:0x003f, B:16:0x0045, B:19:0x004f, B:21:0x0057, B:23:0x005a, B:25:0x0064, B:27:0x0068, B:28:0x006a, B:30:0x0084, B:31:0x00a6, B:32:0x00ac, B:34:0x00b0, B:36:0x00b5, B:38:0x00b8), top: B:46:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.String r5 = "1"
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto Lcf
            kotlin.ResultKt.throwOnFailure(r9)
            X.0i0U r0 = r8.$event
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LIZJ     // Catch: java.lang.Throwable -> Lbb
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Throwable -> Lbb
            com.bytedance.lighten.core.ImageInfo r7 = r0.LIZLLL     // Catch: java.lang.Throwable -> Lbb
            if (r7 != 0) goto L1d
            com.bytedance.lighten.core.ImageInfo r7 = new com.bytedance.lighten.core.ImageInfo     // Catch: java.lang.Throwable -> Lbb
            r0 = -1
            r7.<init>(r0, r0)     // Catch: java.lang.Throwable -> Lbb
        L1d:
            int r1 = r7.getWidth()     // Catch: java.lang.Throwable -> Lbb
            X.1B4l r0 = com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt.LIZ()     // Catch: java.lang.Throwable -> Lbb
            int r0 = r0.LJIILL()     // Catch: java.lang.Throwable -> Lbb
            if (r1 > r0) goto Lb8
            int r0 = r7.getWidth()     // Catch: java.lang.Throwable -> Lbb
            if (r0 <= 0) goto Lb8
            int r1 = r7.getHeight()     // Catch: java.lang.Throwable -> Lbb
            X.1B4l r0 = com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt.LIZ()     // Catch: java.lang.Throwable -> Lbb
            int r0 = r0.LJIILJJIL()     // Catch: java.lang.Throwable -> Lbb
            if (r1 > r0) goto Lb5
            int r0 = r7.getHeight()     // Catch: java.lang.Throwable -> Lbb
            if (r0 <= 0) goto Lb5
            java.util.Set<java.lang.String> r0 = X.C1B0L.LIZ     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r1 = r2.getAid()     // Catch: java.lang.Throwable -> Lbb
            if (r1 != 0) goto L4f
            java.lang.String r1 = ""
        L4f:
            java.util.Set<java.lang.String> r0 = X.C1B0L.LIZLLL     // Catch: java.lang.Throwable -> Lbb
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> Lbb
            if (r0 != 0) goto L5a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbb
            return r0
        L5a:
            java.lang.String r0 = X.C1702050uHg.LIZIZ(r2)     // Catch: java.lang.Throwable -> Lbb
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto Lac
            com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r2.chanFeedVideo     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.bigCardUrl     // Catch: java.lang.Throwable -> Lbb
        L6a:
            X.08hE r0 = X.C2227308hI.LIZ(r0)     // Catch: java.lang.Throwable -> Lbb
            java.util.List<java.lang.String> r1 = r0.LIZIZ     // Catch: java.lang.Throwable -> Lbb
            r0 = 0
            java.lang.Object r6 = r1.get(r0)     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> Lbb
            com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil.LIZ     // Catch: java.lang.Throwable -> Lbb
            r0.getClass()     // Catch: java.lang.Throwable -> Lbb
            java.util.HashSet<java.lang.String> r1 = com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil.LJIIIIZZ     // Catch: java.lang.Throwable -> Lbb
            boolean r0 = r1.contains(r6)     // Catch: java.lang.Throwable -> Lbb
            if (r0 != 0) goto La6
            r1.add(r6)     // Catch: java.lang.Throwable -> Lbb
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lbb
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: java.lang.Throwable -> Lbb
            int r0 = r7.getWidth()     // Catch: java.lang.Throwable -> Lbb
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Throwable -> Lbb
            int r0 = r7.getHeight()     // Catch: java.lang.Throwable -> Lbb
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Throwable -> Lbb
            com.ss.android.ugc.aweme.ml.video.channel.newarch.component.UpdateCacheComponent$observeFirstPagePicLoaded$1$1$1$1$1 r0 = new com.ss.android.ugc.aweme.ml.video.channel.newarch.component.UpdateCacheComponent$observeFirstPagePicLoaded$1$1$1$1$1     // Catch: java.lang.Throwable -> Lbb
            r0.<init>()     // Catch: java.lang.Throwable -> Lbb
            com.ss.android.ugc.aweme.ml.video.channel.utils.CoverUtil.LIZJ(r6, r4, r1, r0)     // Catch: java.lang.Throwable -> Lbb
        La6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbb
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lbb
            goto Lcc
        Lac:
            com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r2.chanFeedVideo     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.smallCardUrl     // Catch: java.lang.Throwable -> Lbb
            goto L6a
        Lb3:
            r0 = 0
            goto L6a
        Lb5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbb
            return r0
        Lb8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbb
            return r0
        Lbb:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.ml.vi.cha1.new9.com3.UpdateCacheComponent$observeFirstPagePicLoaded$1$1"
            java.lang.String r0 = "invokeSuspend"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
        Lcc:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lcf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.component.UpdateCacheComponent$observeFirstPagePicLoaded$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
