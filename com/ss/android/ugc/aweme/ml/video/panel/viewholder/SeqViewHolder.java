package com.ss.android.ugc.aweme.ml.video.panel.viewholder;

import X.C23613096y;
import X.C850490XHw;
import X.C850500XHx;
import X.InterfaceC1374405Jj;
import Y.ACListenerS6S0301000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.panel.viewmodel.SeqViewModel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public class SeqViewHolder extends EzLayoutViewHolder<EpisodeInfoStructNew> implements InterfaceC1374405Jj {
    public int b;
    public String c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public int i;
    public final AObjectS158S0100000_20 j;

    @Override // X.InterfaceC1374405Jj
    public final int LLLLLLL() {
        return this.i;
    }

    public final LottieAnimationView i2() {
        return (LottieAnimationView) this.f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String h2() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "player_anim/long_video_plus_playing_pink.json";
        }
        return (String) callScope.getCallResult().value;
    }

    public SeqViewHolder() {
        super(R.layout.__res_0x7f0d22d2);
        this.b = -1;
        this.c = "";
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 554));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 551));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 552));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 553));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 555));
        this.j = new AObjectS158S0100000_20(this, 69);
    }

    public void k2(boolean z) {
        if (z) {
            this.itemView.setBackgroundResource(R.drawable.__res_0x7f084409);
            View view = (View) this.h.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "<get-strokeBg>(...)");
            ViewExtensionsKt.LJIIIIZZ(view);
            return;
        }
        this.itemView.setBackgroundResource(R.drawable.__res_0x7f084411);
        View view2 = (View) this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-strokeBg>(...)");
        ViewExtensionsKt.makeGone(view2);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        IPadCommonServiceDelegate.INSTANCE.LJJIIJ(new ALambdaS279S0300000_4(intRef, context, intRef2, 35), new ALambdaS526S0200000_1(intRef, intRef2, 43));
        View viewCreateView = super.createView(context, layoutInflater, parent);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCreateView, new ViewGroup.LayoutParams(intRef.element, intRef2.element));
        return viewCreateView;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public final void onBind(EpisodeInfoStructNew item, int i, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        SeqViewModel seqViewModelLJI = C850490XHw.LJI(this);
        C850500XHx c850500XHxLJIIIIZZ = C850490XHw.LJIIIIZZ(this);
        this.i = item.rank;
        if (StringUtilsKt.isNonNullOrEmpty(item.awemeId) && Intrinsics.areEqual(item.awemeId, c850500XHxLJIIIIZZ.a)) {
            k2(true);
            LottieAnimationView lottieAnimationViewI2 = i2();
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewI2, "<get-lottieView>(...)");
            ViewExtensionsKt.LJIIIIZZ(lottieAnimationViewI2);
            View view = (View) this.g.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "<get-playingSeq>(...)");
            ViewExtensionsKt.LJIIIIZZ(view);
            View view2 = (View) this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "<get-seqContent>(...)");
            ViewExtensionsKt.makeGone(view2);
            ((TextView) this.g.getValue()).setText(String.valueOf(item.seq));
            i2().setImageAssetsFolder("player_anim");
            i2().setAnimation(h2());
            i2().playAnimation();
            seqViewModelLJI.h = i;
        } else {
            k2(false);
            LottieAnimationView lottieAnimationViewI22 = i2();
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewI22, "<get-lottieView>(...)");
            ViewExtensionsKt.makeGone(lottieAnimationViewI22);
            View view3 = (View) this.g.getValue();
            Intrinsics.checkNotNullExpressionValue(view3, "<get-playingSeq>(...)");
            ViewExtensionsKt.makeGone(view3);
            View view4 = (View) this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(view4, "<get-seqContent>(...)");
            ViewExtensionsKt.LJIIIIZZ(view4);
            ((TextView) this.d.getValue()).setText(String.valueOf(item.seq));
            i2().pauseAnimation();
        }
        C23613096y.LJ(item.cornerMarkV2, (DuxTextView) this.e.getValue());
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS6S0301000_20(itemView, this, item, i, 3));
    }
}
