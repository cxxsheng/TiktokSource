package com.ss.ugc.android.editor.track.frame;

import X.C0LVM;
import X.C0LVN;
import X.C0LVO;
import X.C0LVP;
import X.C0LVS;
import X.C0LVT;
import X.C548150LVa;
import X.InterfaceC548160LVb;
import android.graphics.Bitmap;
import android.util.Size;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes6.dex */
public final class VideoFrameCache implements CoroutineScope, InterfaceC548160LVb {
    public final Size a;
    public final Function1<Boolean, Unit> b;
    public final CoroutineContext c;
    public final C0LVN d;
    public final List<C0LVP> e;
    public final LinkedList<C0LVT> f;
    public int g;
    public final LinkedList<List<C0LVS>> h;
    public int i;
    public final Channel<C0LVM> j;
    public final Channel<Object> k;
    public Function2<? super String, ? super Map<String, String>, Unit> l;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.c;
    }

    public final void LIZJ() {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new VideoFrameCache$cancel$1(this, null), 2, null);
    }

    public final void LIZLLL() {
        synchronized (this.f) {
            this.f.clear();
        }
        synchronized (this.h) {
            this.h.clear();
        }
    }

    public final void LIZIZ(C0LVP request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new VideoFrameCache$addRequest$1(this, request, null), 2, null);
    }

    public final void LJIIIIZZ(C0LVP request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new VideoFrameCache$removeRequest$1(this, request, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.ugc.android.editor.track.frame.VideoFrameCache$1", f = "VideoFrameCache.kt", i = {0}, l = {61}, m = "invokeSuspend", n = {"lastOp"}, s = {"L$0"})
    /* renamed from: com.ss.ugc.android.editor.track.frame.VideoFrameCache$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public Object L$1;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoFrameCache.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0044 -> B:6:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                r6 = 0
                r3 = 1
                if (r0 == 0) goto L54
                if (r0 != r3) goto L64
                java.lang.Object r5 = r7.L$1
                kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
                java.lang.Object r2 = r7.L$0
                kotlin.ResultKt.throwOnFailure(r8)
            L15:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r0 = r8.booleanValue()
                if (r0 == 0) goto L61
                java.lang.Object r1 = r5.next()
                X.0LVM r1 = (X.C0LVM) r1
                boolean r0 = r1 instanceof X.C0LVR
                if (r0 != 0) goto L48
                boolean r0 = r1 instanceof X.C0LVL
                if (r0 != 0) goto L48
                boolean r0 = r1 instanceof X.C0LVQ
                if (r0 == 0) goto L46
                X.0LVQ r1 = (X.C0LVQ) r1
                kotlinx.coroutines.CompletableDeferred<X.0LVM> r0 = r1.LIZ
                r0.complete(r2)
                r1 = r6
            L37:
                r7.L$0 = r1
                r7.L$1 = r5
                r7.label = r3
                java.lang.Object r8 = r5.hasNext(r7)
                if (r8 != r4) goto L44
                return r4
            L44:
                r2 = r1
                goto L15
            L46:
                r1 = r2
                goto L37
            L48:
                com.ss.ugc.android.editor.track.frame.VideoFrameCache r0 = com.ss.ugc.android.editor.track.frame.VideoFrameCache.this
                kotlinx.coroutines.channels.Channel<java.lang.Object> r0 = r0.k
                java.lang.Object r0 = r0.mo3514trySendJP2dKIU(r1)
                kotlinx.coroutines.channels.ChannelResult.m3534isSuccessimpl(r0)
                goto L37
            L54:
                kotlin.ResultKt.throwOnFailure(r8)
                com.ss.ugc.android.editor.track.frame.VideoFrameCache r0 = com.ss.ugc.android.editor.track.frame.VideoFrameCache.this
                kotlinx.coroutines.channels.Channel<X.0LVM> r0 = r0.j
                kotlinx.coroutines.channels.ChannelIterator r5 = r0.iterator()
                r1 = r6
                goto L37
            L61:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L64:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.frame.VideoFrameCache.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.ss.ugc.android.editor.track.frame.VideoFrameCache$2", f = "VideoFrameCache.kt", i = {1}, l = {77, 81, 82, 86}, m = "invokeSuspend", n = {"response"}, s = {"L$0"})
    /* renamed from: com.ss.ugc.android.editor.track.frame.VideoFrameCache$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoFrameCache.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0058 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008d A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:23:0x0064, B:26:0x007c, B:29:0x0087, B:31:0x008d, B:34:0x00a9, B:36:0x00ad), top: B:45:0x0064 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00a9 A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:23:0x0064, B:26:0x007c, B:29:0x0087, B:31:0x008d, B:34:0x00a9, B:36:0x00ad), top: B:45:0x0064 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0056 -> B:21:0x005c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r12.label
                r5 = 4
                r4 = 3
                r3 = 2
                r2 = 0
                r1 = 1
                if (r0 == 0) goto L2d
                if (r0 == r1) goto L59
                if (r0 == r3) goto L25
                if (r0 == r4) goto L21
                if (r0 != r5) goto L19
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L31
                goto L46
            L19:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L21:
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L31
                goto L87
            L25:
                java.lang.Object r8 = r12.L$0
                kotlinx.coroutines.Deferred r8 = (kotlinx.coroutines.Deferred) r8
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L31
                goto L7c
            L2d:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L46
            L31:
                r10 = move-exception
            L32:
                java.lang.String r9 = "java/lang/Throwable"
                java.lang.String r8 = "1"
                java.lang.String r7 = "c.s.u.a.ed.tr.fra2.VideoFrameCache$2"
                java.lang.String r0 = "invokeSuspend"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r7, r0, r9, r8)
                java.lang.String r7 = "VideoFrameCache"
                java.lang.String r0 = r10.toString()
                X.C721270SAw.LIZLLL(r7, r0)
            L46:
                com.ss.ugc.android.editor.track.frame.VideoFrameCache r0 = com.ss.ugc.android.editor.track.frame.VideoFrameCache.this
                kotlinx.coroutines.channels.Channel<java.lang.Object> r0 = r0.k
                kotlinx.coroutines.channels.ChannelIterator r0 = r0.iterator()
                r12.L$0 = r2
                r12.label = r1
                java.lang.Object r13 = r0.hasNext(r12)
                if (r13 != r6) goto L5c
                return r6
            L59:
                kotlin.ResultKt.throwOnFailure(r13)
            L5c:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r0 = r13.booleanValue()
                if (r0 == 0) goto Lbb
                kotlinx.coroutines.CompletableDeferred r8 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(r2, r1, r2)     // Catch: java.lang.Throwable -> Lb5
                com.ss.ugc.android.editor.track.frame.VideoFrameCache r0 = com.ss.ugc.android.editor.track.frame.VideoFrameCache.this     // Catch: java.lang.Throwable -> Lb5
                kotlinx.coroutines.channels.Channel<X.0LVM> r7 = r0.j     // Catch: java.lang.Throwable -> Lb5
                X.0LVQ r0 = new X.0LVQ     // Catch: java.lang.Throwable -> Lb5
                r0.<init>(r8)     // Catch: java.lang.Throwable -> Lb5
                r12.L$0 = r8     // Catch: java.lang.Throwable -> Lb5
                r12.label = r3     // Catch: java.lang.Throwable -> Lb5
                java.lang.Object r0 = r7.send(r0, r12)     // Catch: java.lang.Throwable -> Lb5
                if (r0 != r6) goto L7c
                goto Lb8
            L7c:
                r12.L$0 = r2     // Catch: java.lang.Throwable -> Lb5
                r12.label = r4     // Catch: java.lang.Throwable -> Lb5
                java.lang.Object r13 = r8.await(r12)     // Catch: java.lang.Throwable -> Lb5
                if (r13 != r6) goto L87
                goto Lb9
            L87:
                X.0LVM r13 = (X.C0LVM) r13     // Catch: java.lang.Throwable -> Lb5
                boolean r0 = r13 instanceof X.C0LVR     // Catch: java.lang.Throwable -> Lb5
                if (r0 == 0) goto La9
                r0 = 0
                X.C548350LVu.LIZIZ = r0     // Catch: java.lang.Throwable -> Lb5
                com.ss.ugc.android.editor.track.frame.VideoFrameCache r7 = com.ss.ugc.android.editor.track.frame.VideoFrameCache.this     // Catch: java.lang.Throwable -> Lb5
                r0 = r13
                X.0LVR r0 = (X.C0LVR) r0     // Catch: java.lang.Throwable -> Lb5
                long r8 = r0.LIZ     // Catch: java.lang.Throwable -> Lb5
                r0 = r13
                X.0LVR r0 = (X.C0LVR) r0     // Catch: java.lang.Throwable -> Lb5
                com.ss.ugc.android.editor.track.frame.RefreshFrom r10 = r0.LIZIZ     // Catch: java.lang.Throwable -> Lb5
                X.0LVR r13 = (X.C0LVR) r13     // Catch: java.lang.Throwable -> Lb5
                boolean r11 = r13.LIZJ     // Catch: java.lang.Throwable -> Lb5
                r12.label = r5     // Catch: java.lang.Throwable -> Lb5
                java.lang.Object r0 = r7.LJ(r8, r10, r11, r12)     // Catch: java.lang.Throwable -> Lb5
                if (r0 != r6) goto L46
                goto Lba
            La9:
                boolean r0 = r13 instanceof X.C0LVL     // Catch: java.lang.Throwable -> Lb5
                if (r0 == 0) goto L46
                X.C548350LVu.LIZIZ = r1     // Catch: java.lang.Throwable -> Lb5
                com.ss.ugc.android.editor.track.frame.VideoFrameCache r0 = com.ss.ugc.android.editor.track.frame.VideoFrameCache.this     // Catch: java.lang.Throwable -> Lb5
                r0.LIZLLL()     // Catch: java.lang.Throwable -> Lb5
                goto L46
            Lb5:
                r10 = move-exception
                goto L32
            Lb8:
                return r6
            Lb9:
                return r6
            Lba:
                return r6
            Lbb:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.frame.VideoFrameCache.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // X.InterfaceC548160LVb
    public final void LIZ(C548150LVa key, Bitmap b) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(b, "b");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new VideoFrameCache$onCompleted$1(this, key, b, null), 2, null);
    }

    public final void LJI(boolean z, RefreshFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new VideoFrameCache$refresh$1(this, from, z, null), 2, null);
    }

    public VideoFrameCache(CoroutineContext context, Size frameCacheSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(frameCacheSize, "frameCacheSize");
        this.a = frameCacheSize;
        this.b = null;
        this.c = context;
        this.d = new C0LVN();
        this.e = new ArrayList();
        this.f = new LinkedList<>();
        this.h = new LinkedList<>();
        this.j = ChannelKt.Channel$default(4, null, null, 6, null);
        this.k = ChannelKt.Channel$default(1, null, null, 6, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new AnonymousClass1(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new AnonymousClass2(null), 3, null);
    }

    public final Bitmap LJFF(int i, long j, String path) {
        Bitmap bitmap;
        Object obj;
        Intrinsics.checkNotNullParameter(path, "path");
        C548150LVa c548150LVa = new C548150LVa(path, i, j);
        C0LVN c0lvn = this.d;
        c0lvn.getClass();
        C0LVO c0lvo = (C0LVO) ((LinkedHashMap) c0lvn.LIZ).get(c548150LVa);
        if (c0lvo != null) {
            bitmap = c0lvo.LIZIZ;
        } else {
            bitmap = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path:");
        sb.append(path);
        sb.append(" timestamp ");
        sb.append(i);
        sb.append(' ');
        if (bitmap == null) {
            obj = "null ";
        } else {
            obj = bitmap;
        }
        sb.append(obj);
        StringBuilderCache.release(sb);
        return bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(long r27, com.ss.ugc.android.editor.track.frame.RefreshFrom r29, boolean r30, kotlin.coroutines.Continuation<? super kotlin.Unit> r31) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.frame.VideoFrameCache.LJ(long, com.ss.ugc.android.editor.track.frame.RefreshFrom, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
