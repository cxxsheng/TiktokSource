package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuPlaybackAdapter$onInit$2", f = "DanmakuPlaybackAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuPlaybackAdapter$onInit$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ DanmakuPlaybackAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuPlaybackAdapter$onInit$2(DanmakuPlaybackAdapter danmakuPlaybackAdapter, Continuation<? super DanmakuPlaybackAdapter$onInit$2> continuation) {
        super(2, continuation);
        this.this$0 = danmakuPlaybackAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuPlaybackAdapter$onInit$2 danmakuPlaybackAdapter$onInit$2 = new DanmakuPlaybackAdapter$onInit$2(this.this$0, continuation);
        danmakuPlaybackAdapter$onInit$2.Z$0 = ((Boolean) obj).booleanValue();
        return danmakuPlaybackAdapter$onInit$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final boolean z = this.Z$0;
            final DanmakuPlaybackAdapter danmakuPlaybackAdapter = this.this$0;
            danmakuPlaybackAdapter.LJIILJJIL = new Runnable() { // from class: X.0EfL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IDanmakuALog infoALog;
                    boolean z2 = z;
                    DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
                    if (danmakuLogInstanceHolder.getLevel() <= 4 && (infoALog = danmakuLogInstanceHolder.getInfoALog()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("switch mask: ");
                        sb.append(z2);
                        IDanmakuALog.DefaultImpls.log$default(infoALog, "lhx", StringBuilderCache.release(sb), null, 4, null);
                    }
                    ISimPlayer iSimPlayer = danmakuPlaybackAdapter.LIZIZ;
                    if (iSimPlayer != null) {
                        iSimPlayer.execCommand(new C1282240jMZ(z));
                    }
                    DanmakuPlaybackAdapter danmakuPlaybackAdapter2 = danmakuPlaybackAdapter;
                    danmakuPlaybackAdapter2.LJIIJJI = 0;
                    danmakuPlaybackAdapter2.LJIIL = 0;
                    danmakuPlaybackAdapter2.LJIILIIL = 0.0f;
                }
            };
            danmakuPlaybackAdapter.LJ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
