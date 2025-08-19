package com.ss.android.ugc.aweme.feed.danmaku;

import X.AbstractC2310311FOo;
import X.InterfaceC21406918jI;
import android.view.View;
import android.view.ViewStub;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter$ensureAlphaPlayer$2", f = "DanmakuActivityLayerPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuActivityLayerPresenter$ensureAlphaPlayer$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DanmakuActivityLayerPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuActivityLayerPresenter$ensureAlphaPlayer$2(DanmakuActivityLayerPresenter danmakuActivityLayerPresenter, Continuation<? super DanmakuActivityLayerPresenter$ensureAlphaPlayer$2> continuation) {
        super(2, continuation);
        this.this$0 = danmakuActivityLayerPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuActivityLayerPresenter$ensureAlphaPlayer$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View viewInflate;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.d == null) {
                DanmakuActivityLayerPresenter danmakuActivityLayerPresenter = this.this$0;
                ViewStub viewStub = (ViewStub) danmakuActivityLayerPresenter.getQuery().find(R.id.fmp).viewNullable();
                AlphaVideoView alphaVideoView = null;
                if (viewStub != null) {
                    viewInflate = viewStub.inflate();
                } else {
                    viewInflate = null;
                }
                if (viewInflate instanceof AlphaVideoView) {
                    alphaVideoView = (AlphaVideoView) viewInflate;
                }
                danmakuActivityLayerPresenter.d = alphaVideoView;
            }
            DanmakuActivityLayerPresenter danmakuActivityLayerPresenter2 = this.this$0;
            if (danmakuActivityLayerPresenter2.e) {
                return Unit.INSTANCE;
            }
            danmakuActivityLayerPresenter2.e = true;
            AlphaVideoView alphaVideoView2 = danmakuActivityLayerPresenter2.d;
            if (alphaVideoView2 != null) {
                final DanmakuActivityLayerPresenter danmakuActivityLayerPresenter3 = this.this$0;
                alphaVideoView2.setAlphaListener(new AbstractC2310311FOo() { // from class: X.0XAV
                    @Override // X.AbstractC2310311FOo, X.InterfaceC21407118jK
                    public final void LIZ() {
                        final DanmakuActivityLayerPresenter danmakuActivityLayerPresenter4 = danmakuActivityLayerPresenter3;
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0XAU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AlphaVideoView alphaVideoView3 = danmakuActivityLayerPresenter4.d;
                                if (alphaVideoView3 != null) {
                                    ViewExtensionsKt.makeGone(alphaVideoView3);
                                }
                            }
                        });
                    }
                });
            }
            AlphaVideoView alphaVideoView3 = this.this$0.d;
            if (alphaVideoView3 != null) {
                alphaVideoView3.setMonitor(new InterfaceC21406918jI() { // from class: X.0XAW
                    @Override // X.InterfaceC21406918jI
                    public final /* synthetic */ void LIZJ(Map map) {
                    }

                    @Override // X.InterfaceC21406918jI
                    public final void LIZIZ(Exception exc, String str) {
                        IDanmakuALog infoALog;
                        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
                        if (danmakuLogInstanceHolder.getLevel() <= 4 && (infoALog = danmakuLogInstanceHolder.getInfoALog()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("alpha Player init, player=");
                            sb.append(str);
                            infoALog.log("danmaku_activity", StringBuilderCache.release(sb), exc);
                        }
                    }

                    @Override // X.InterfaceC21406918jI
                    public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                        IDanmakuALog warnALog;
                        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
                        if (danmakuLogInstanceHolder.getLevel() <= 5 && (warnALog = danmakuLogInstanceHolder.getWarnALog()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("alpha player monitor, state=");
                            sb.append(z);
                            sb.append(", playType=");
                            sb.append(str);
                            sb.append(", what=");
                            sb.append(i);
                            sb.append(", extra=");
                            sb.append(i2);
                            sb.append(", error=");
                            sb.append(str2);
                            IDanmakuALog.DefaultImpls.log$default(warnALog, "danmaku_activity", StringBuilderCache.release(sb), null, 4, null);
                        }
                    }
                });
            }
            AlphaVideoView alphaVideoView4 = this.this$0.d;
            if (alphaVideoView4 != null) {
                alphaVideoView4.LIZIZ(this.this$0.getQContext().context(), this.this$0.getQContext().lifecycleOwner());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
