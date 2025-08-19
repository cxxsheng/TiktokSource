package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import android.os.Trace;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onActiveChanged$1", f = "DanmakuPlaybackAdapter.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuPlaybackAdapter$onActiveChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ DanmakuPlaybackAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuPlaybackAdapter$onActiveChanged$1(DanmakuPlaybackAdapter danmakuPlaybackAdapter, Continuation<? super DanmakuPlaybackAdapter$onActiveChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = danmakuPlaybackAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuPlaybackAdapter$onActiveChanged$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onActiveChanged$1$1", f = "DanmakuPlaybackAdapter.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onActiveChanged$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IDanmakuPlayer>, Object> {
        public int label;
        public final /* synthetic */ DanmakuPlaybackAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DanmakuPlaybackAdapter danmakuPlaybackAdapter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = danmakuPlaybackAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IDanmakuPlayer> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                Function1<Continuation<? super IDanmakuPlayer>, Object> function1 = this.this$0.LIZJ;
                this.label = 1;
                obj = function1.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DanmakuPlaybackAdapter danmakuPlaybackAdapter;
        ISimPlayer iSimPlayer;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                danmakuPlaybackAdapter = (DanmakuPlaybackAdapter) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            danmakuPlaybackAdapter = this.this$0;
            ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
            Intrinsics.checkNotNullExpressionValue(defaultExecutor, "getDefaultExecutor(...)");
            ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom = ExecutorsKt.from(defaultExecutor);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.L$0 = danmakuPlaybackAdapter;
            this.label = 1;
            obj = BuildersKt.withContext(executorCoroutineDispatcherFrom, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        danmakuPlaybackAdapter.LJIIIIZZ = (IDanmakuPlayer) obj;
        DanmakuPlaybackAdapter danmakuPlaybackAdapter2 = this.this$0;
        DanmakuPlaybackAdapter.PlaybackState playbackState = danmakuPlaybackAdapter2.LJI;
        if ((playbackState == DanmakuPlaybackAdapter.PlaybackState.Resumed || playbackState == DanmakuPlaybackAdapter.PlaybackState.Paused) && (iSimPlayer = danmakuPlaybackAdapter2.LIZIZ) != null) {
            Trace.beginSection("DDanmaku start init");
            Trace.endSection();
            IDanmakuPlayer iDanmakuPlayer = danmakuPlaybackAdapter2.LJIIIIZZ;
            if (iDanmakuPlayer != null) {
                iDanmakuPlayer.playback(new DanmakuPlaybackAdapter$rePlaybackEvent$1$1(iSimPlayer, danmakuPlaybackAdapter2, null));
            }
        }
        return Unit.INSTANCE;
    }
}
