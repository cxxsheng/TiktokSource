package com.ss.android.ugc.aweme.feed.danmaku;

import X.C1743760vMx;
import X.C848190X9a;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1", f = "DanmakuActivityLayerPresenter.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C848190X9a $eggContext;
    public final /* synthetic */ Function2<C848190X9a, Continuation<? super C1743760vMx>, Object> $loader;
    public int label;
    public final /* synthetic */ DanmakuActivityLayerPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1(DanmakuActivityLayerPresenter danmakuActivityLayerPresenter, Function2<? super C848190X9a, ? super Continuation<? super C1743760vMx>, ? extends Object> function2, C848190X9a c848190X9a, Continuation<? super DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1> continuation) {
        super(2, continuation);
        this.this$0 = danmakuActivityLayerPresenter;
        this.$loader = function2;
        this.$eggContext = c848190X9a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1(this.this$0, this.$loader, this.$eggContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1$1", f = "DanmakuActivityLayerPresenter.kt", i = {1}, l = {197, 203, 208}, m = "invokeSuspend", n = {"config"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C848190X9a $eggContext;
        public final /* synthetic */ Function2<C848190X9a, Continuation<? super C1743760vMx>, Object> $loader;
        public Object L$0;
        public int label;
        public final /* synthetic */ DanmakuActivityLayerPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(DanmakuActivityLayerPresenter danmakuActivityLayerPresenter, Function2<? super C848190X9a, ? super Continuation<? super C1743760vMx>, ? extends Object> function2, C848190X9a c848190X9a, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = danmakuActivityLayerPresenter;
            this.$loader = function2;
            this.$eggContext = c848190X9a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$loader, this.$eggContext, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1$1$2", f = "DanmakuActivityLayerPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ AlphaVideoView $alphaVideoView;
            public final /* synthetic */ DataSource $dataSource;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AlphaVideoView alphaVideoView, DataSource dataSource, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$alphaVideoView = alphaVideoView;
                this.$dataSource = dataSource;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$alphaVideoView, this.$dataSource, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$alphaVideoView.LIZLLL(this.$dataSource);
                    ViewExtensionsKt.LJIIIIZZ(this.$alphaVideoView);
                    ActivityDanmakuUtils activityDanmakuUtils = ActivityDanmakuUtils.LIZ;
                    ActivityDanmakuUtils.LIZJ("", true);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 251
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$tryPlayAlphaVideo$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$loader, this.$eggContext, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
