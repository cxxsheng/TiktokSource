package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import X.C0WZ0;
import X.C0X9Y;
import X.C0XAI;
import X.C565130LzI;
import X.C848010X8i;
import Y.AObserverS250S0100000_20;
import Y.AObserverS390S0200000_20;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.core.IUpdateDriver;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuParams;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuRefreshAbility;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskV2AB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSmartSwitchUIAB;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule$Presenter$onActiveInitBlock$6", f = "DanmakuModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuModule$Presenter$onActiveInitBlock$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
    public int label;
    public final /* synthetic */ DanmakuModule.Presenter this$0;
    public final /* synthetic */ DanmakuModule this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuModule$Presenter$onActiveInitBlock$6(DanmakuModule.Presenter presenter, IDanmakuPlayer iDanmakuPlayer, DanmakuModule danmakuModule, Continuation<? super DanmakuModule$Presenter$onActiveInitBlock$6> continuation) {
        super(2, continuation);
        this.this$0 = presenter;
        this.$danmakuPlayer = iDanmakuPlayer;
        this.this$1 = danmakuModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuModule$Presenter$onActiveInitBlock$6(this.this$0, this.$danmakuPlayer, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IDanmakuALog infoALog;
        C0XAI c0xai;
        IDanmakuALog infoALog2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0X9Y c0x9y = (C0X9Y) ViewModelProviders.of(this.this$0.T()).get(C0X9Y.class);
            c0x9y.a.observe(this.this$0.T(), new AObserverS250S0100000_20(this.this$0, 22));
            c0x9y.b.observe(this.this$0.T(), new AObserverS390S0200000_20(this.this$0, this.$danmakuPlayer, 5));
            DanmakuRefreshAbility.c.observe(this.this$0.getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this.this$0, 23), false);
            DanmakuModule.Presenter presenter = this.this$0;
            presenter.g = this.$danmakuPlayer;
            presenter.X();
            if (DanmakuSmartSwitchUIAB.LIZ() || DanmakuMaskV2AB.LIZ()) {
                DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
                if (danmakuLogInstanceHolder.getLevel() <= 4 && (infoALog = danmakuLogInstanceHolder.getInfoALog()) != null) {
                    IDanmakuALog.DefaultImpls.log$default(infoALog, "lhx", "observe smart switch", null, 4, null);
                }
                Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
                DanmakuParams params = this.this$1.a;
                Intrinsics.checkNotNullParameter(params, "params");
                C848010X8i.LIZIZ(params.LIZIZ).LIZLLL.observe(this.this$0.getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this.this$0, 24), false);
            }
            if (DanmakuMaskV2AB.LIZ() && (c0xai = this.this$0.q) != null && c0xai.modelType() == 0) {
                DanmakuMaskCompat danmakuMaskCompat = this.this$0.x;
                if (danmakuMaskCompat != null) {
                    IDanmakuView iDanmakuView = this.this$1.b;
                    Intrinsics.checkNotNull(iDanmakuView);
                    danmakuMaskCompat.LIZ(iDanmakuView, this.$danmakuPlayer);
                }
                DanmakuModule.Presenter presenter2 = this.this$0;
                DanmakuPlaybackAdapter danmakuPlaybackAdapter = presenter2.y;
                if (danmakuPlaybackAdapter != null) {
                    LifecycleCoroutineScope scope = C565130LzI.LIZ(presenter2.getQContext());
                    MutableStateFlow<Aweme> currentAwemeFlow = this.this$1.e;
                    StateFlow<IUpdateDriver.DriverState> driverStateFlow = this.$danmakuPlayer.getDriverStateFlow();
                    Intrinsics.checkNotNullParameter(scope, "scope");
                    Intrinsics.checkNotNullParameter(currentAwemeFlow, "currentAwemeFlow");
                    Intrinsics.checkNotNullParameter(driverStateFlow, "driverStateFlow");
                    FlowKt.launchIn(FlowKt.onEach(FlowKt.combine(currentAwemeFlow, driverStateFlow, danmakuPlaybackAdapter.LJIILL, new DanmakuPlaybackAdapter$onInit$1(null)), new DanmakuPlaybackAdapter$onInit$2(danmakuPlaybackAdapter, null)), scope);
                }
                DanmakuModule.Presenter presenter3 = this.this$0;
                DanmakuLogInstanceHolder danmakuLogInstanceHolder2 = DanmakuLogInstanceHolder.INSTANCE;
                if (danmakuLogInstanceHolder2.getLevel() <= 4 && (infoALog2 = danmakuLogInstanceHolder2.getInfoALog()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("smart switch change ");
                    sb.append(presenter3.f.LIZLLL.getValue());
                    sb.append(' ');
                    sb.append(presenter3.y);
                    sb.append(", ");
                    sb.append(presenter3.x);
                    IDanmakuALog.DefaultImpls.log$default(infoALog2, "lhx", StringBuilderCache.release(sb), null, 4, null);
                }
                DanmakuModule.Presenter presenter4 = this.this$0;
                DanmakuPlaybackAdapter danmakuPlaybackAdapter2 = presenter4.y;
                if (danmakuPlaybackAdapter2 != null) {
                    boolean zAreEqual = Intrinsics.areEqual(presenter4.f.LIZLLL.getValue(), Boxing.boxBoolean(true));
                    if (DanmakuMaskV2AB.LIZ()) {
                        danmakuPlaybackAdapter2.LJIILL.setValue(Boolean.valueOf(zAreEqual));
                    }
                }
                DanmakuModule.Presenter presenter5 = this.this$0;
                DanmakuMaskCompat danmakuMaskCompat2 = presenter5.x;
                if (danmakuMaskCompat2 != null) {
                    boolean zAreEqual2 = Intrinsics.areEqual(presenter5.f.LIZLLL.getValue(), Boxing.boxBoolean(true));
                    if (DanmakuMaskV2AB.LIZ()) {
                        danmakuMaskCompat2.LJII.setValue(Boolean.valueOf(zAreEqual2));
                    }
                }
            }
            C0WZ0.LIZ.observe(this.this$0.T(), new AObserverS390S0200000_20(this.this$0, this.$danmakuPlayer, 6));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
