package com.ss.android.ugc.aweme.feed.viewholder;

import X.C0ZUS;
import X.C0ZVG;
import X.C0ZVH;
import X.C0ZVK;
import X.C1627510sLS;
import X.C1EWD;
import X.C21629419e5;
import X.C903010ZNw;
import X.C904290ZSu;
import X.C904310ZSw;
import X.C908720Ze7;
import X.C909390ZfC;
import X.C916330ZqO;
import X.C916630Zqs;
import X.C920120ZwV;
import X.C922030Zza;
import X.InterfaceC1162204Zt;
import X.InterfaceC2238708j8;
import Y.AConsumerS109S0100000_22;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.PreviewViewHolderType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget;
import com.ss.android.ugc.aweme.feed.widget.LiveRevenueWidget;
import com.ss.android.ugc.aweme.feed.widget.LiveSeiProcessorWidget;
import com.ss.android.ugc.aweme.feed.widget.LiveVSPreviewWidgetV2;
import com.ss.android.ugc.aweme.feed.widget.LiveVoipPreviewLandScapeWidget;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedVoipShareLiveViewHolder extends BaseCommonLiveViewHolder {
    public Disposable u;
    public final Lazy v;

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final boolean LJIIJJI() {
        boolean z = false;
        long j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("xr_feed_share_live", 0).getLong("invite_panel_time", 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isStopByXrFeedInvitePanel. time=");
        sb.append(j);
        sb.append(", cur=");
        sb.append(System.currentTimeMillis());
        C1EWD.LIZJ(4, "FeedVoipShareLiveViewHolder_stopPreview", StringBuilderCache.release(sb));
        if (j != 0 && System.currentTimeMillis() - j < PageSessionHandleDelay.DEFAULT) {
            z = true;
        }
        C1EWD.LIZJ(4, "FeedVoipShareLiveViewHolder_interceptPreview", String.valueOf(z));
        return z;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIILLIIL(Function1<? super Class<? extends C1627510sLS>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
        registerFun.invoke(C0ZVG.class);
        registerFun.invoke(C0ZVH.class);
        registerFun.invoke(C904290ZSu.class);
        registerFun.invoke(C0ZVK.class);
        registerFun.invoke(C916330ZqO.class);
        registerFun.invoke(C909390ZfC.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Observable<Boolean> observableOnValueChanged;
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null && (interfaceC1162204ZtQl1 = c920120ZwV.ql1()) != null && (observableOnValueChanged = interfaceC1162204ZtQl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 373), 144));
        } else {
            disposableSubscribe = null;
        }
        this.u = disposableSubscribe;
        super.bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIJI(Function1<? super Class<? extends VHWidget>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
        registerFun.invoke(C0ZUS.class);
        registerFun.invoke(LiveSeiProcessorWidget.class);
        registerFun.invoke(LiveRevenueWidget.class);
        if (((Boolean) this.v.getValue()).booleanValue()) {
            registerFun.invoke(C904310ZSw.class);
        }
        registerFun.invoke(C908720Ze7.class);
        registerFun.invoke(LivePreviewCheckAliveWidget.class);
        registerFun.invoke(C903010ZNw.class);
        registerFun.invoke(C922030Zza.class);
        registerFun.invoke(LiveVSPreviewWidgetV2.class);
        registerFun.invoke(C916630Zqs.class);
        if (FlsExpServiceImpl.LJIIJ().LJFF()) {
            registerFun.invoke(LiveVoipPreviewLandScapeWidget.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public FeedVoipShareLiveViewHolder(View view, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, String eventType, Fragment fragment) {
        super(view, fragment, interfaceC2238708j8);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(833));
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null) {
            c920120ZwV.z = this.b;
            c920120ZwV.j = eventType;
            c920120ZwV.L1 = this.c;
            c920120ZwV.V1 = this.o;
            c920120ZwV.T1 = this.n;
            c920120ZwV.b2 = this.a;
            PreviewViewHolderType previewViewHolderType = PreviewViewHolderType.FeedVoipShareLiveViewHolder;
            Intrinsics.checkNotNullParameter(previewViewHolderType, "<set-?>");
            c920120ZwV.x1 = previewViewHolderType;
        }
        LJIIJJI();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
