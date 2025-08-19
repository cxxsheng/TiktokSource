package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0X99;
import X.C0XAI;
import X.C0XAQ;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.feed.danmaku.model.BaseDanmakuResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DeleteDanmakuUserType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeDeleteCommand$1", f = "ClickDanmakuCompat.kt", i = {0, 0, 1}, l = {591, 212, 215}, m = "invokeSuspend", n = {"danmakuId", "$this$withPermit$iv", "tr"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes14.dex */
public final class ClickDanmakuCompat$executeDeleteCommand$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0XAQ $danmaku;
    public final /* synthetic */ C0XAI $model;
    public final /* synthetic */ DeleteDanmakuUserType $userType;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ ClickDanmakuCompat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickDanmakuCompat$executeDeleteCommand$1(C0XAQ c0xaq, DeleteDanmakuUserType deleteDanmakuUserType, ClickDanmakuCompat clickDanmakuCompat, C0XAI c0xai, Continuation<? super ClickDanmakuCompat$executeDeleteCommand$1> continuation) {
        super(2, continuation);
        this.$danmaku = c0xaq;
        this.$userType = deleteDanmakuUserType;
        this.this$0 = clickDanmakuCompat;
        this.$model = c0xai;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClickDanmakuCompat$executeDeleteCommand$1(this.$danmaku, this.$userType, this.this$0, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeDeleteCommand$1$2", f = "ClickDanmakuCompat.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeDeleteCommand$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0XAI $model;
        public final /* synthetic */ BaseDanmakuResp $resp;
        public final /* synthetic */ Ref.ObjectRef<Throwable> $tr;
        public int label;
        public final /* synthetic */ ClickDanmakuCompat this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BaseDanmakuResp baseDanmakuResp, ClickDanmakuCompat clickDanmakuCompat, C0XAI c0xai, Ref.ObjectRef<Throwable> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$resp = baseDanmakuResp;
            this.this$0 = clickDanmakuCompat;
            this.$model = c0xai;
            this.$tr = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$resp, this.this$0, this.$model, this.$tr, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BaseDanmakuResp baseDanmakuResp = this.$resp;
                if (baseDanmakuResp != null && baseDanmakuResp.status_code == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    DuxToast.showText(this.this$0.b, "弹幕已删除");
                    TerminalMonitor.monitorStatusRate("danmu_delete_success", 0, C0X99.LIZ(this.$model, this.$resp, this.$tr.element));
                } else {
                    TerminalMonitor.monitorStatusRate("danmu_delete_success", 1, C0X99.LIZ(this.$model, baseDanmakuResp, this.$tr.element));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            r8 = r14
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r4 = 3
            r6 = 2
            r7 = 1
            r12 = 0
            if (r0 == 0) goto L29
            if (r0 == r7) goto L19
            if (r0 == r6) goto L7a
            if (r0 != r4) goto L9b
            kotlin.ResultKt.throwOnFailure(r8)
        L16:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L19:
            java.lang.Object r2 = r13.L$2
            X.0XAQ r2 = (X.C0XAQ) r2
            java.lang.Object r1 = r13.L$1
            kotlinx.coroutines.sync.Semaphore r1 = (kotlinx.coroutines.sync.Semaphore) r1
            java.lang.Object r5 = r13.L$0
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L52
        L29:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            X.0XAQ r0 = r13.$danmaku
            java.lang.String r0 = r0.LIZ()
            r5.element = r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L5b
            X.0XAQ r2 = r13.$danmaku
            kotlinx.coroutines.sync.Semaphore r1 = r2.LJIIIZ
            r13.L$0 = r5
            r13.L$1 = r1
            r13.L$2 = r2
            r13.label = r7
            java.lang.Object r0 = r1.acquire(r13)
            if (r0 != r3) goto L52
            return r3
        L52:
            java.lang.String r0 = r2.LIZ()     // Catch: java.lang.Throwable -> La3
            r5.element = r0     // Catch: java.lang.Throwable -> La3
            r1.release()
        L5b:
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeDeleteCommand$1$resp$1 r1 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeDeleteCommand$1$resp$1
            com.ss.android.ugc.aweme.feed.danmaku.model.DeleteDanmakuUserType r0 = r13.$userType
            r1.<init>(r5, r0, r11, r12)
            r13.L$0 = r11
            r13.L$1 = r12
            r13.L$2 = r12
            r13.label = r6
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r13)
            if (r8 != r3) goto L81
            return r3
        L7a:
            java.lang.Object r11 = r13.L$0
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref.ObjectRef) r11
            kotlin.ResultKt.throwOnFailure(r8)
        L81:
            com.ss.android.ugc.aweme.feed.danmaku.model.BaseDanmakuResp r8 = (com.ss.android.ugc.aweme.feed.danmaku.model.BaseDanmakuResp) r8
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeDeleteCommand$1$2 r7 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeDeleteCommand$1$2
            com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat r9 = r13.this$0
            X.0XAI r10 = r13.$model
            r7.<init>(r8, r9, r10, r11, r12)
            r13.L$0 = r12
            r13.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r7, r13)
            if (r0 != r3) goto L16
            return r3
        L9b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La3:
            r0 = move-exception
            r1.release()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeDeleteCommand$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
