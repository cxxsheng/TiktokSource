package com.ss.android.ugc.aweme.collection;

import X.C192240102p;
import X.C2062107vk;
import X.C814680Vqp;
import X.C817430VvG;
import X.InterfaceC1348660l5h;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.InteractionIconOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes22.dex */
public class FeedCollectView extends BaseLottieCollectView {
    public final Aweme aweme;
    public final Function1<Function0<Unit>, Unit> clickProxy;
    public String currentAnimConfig;
    public final InterfaceC1348660l5h iconLottie;
    public final AsyncQuery query;

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView
    public boolean isSyncLottieComponent() {
        return false;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final Function1<Function0<Unit>, Unit> getClickProxy() {
        return this.clickProxy;
    }

    public final InterfaceC1348660l5h getIconLottie() {
        return this.iconLottie;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView
    public void onRootViewClicked() {
        FeedCollectPresenterV2.G = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView
    public LottieAnimationView collectAnimView() {
        return (LottieAnimationView) this.query.LJIIJ(R.id.d5n).LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView
    public TextView textView() {
        return (TextView) this.query.LJIIJ(R.id.d5x).LJJIJL();
    }

    @Override // X.InterfaceC1340780ksz
    public Context context() {
        View viewLJJIJL = this.query.LJJIJL();
        Intrinsics.checkNotNull(viewLJJIJL);
        Context context = viewLJJIJL.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView, com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView, X.InterfaceC1340780ksz
    public void onBind() {
        LottieAnimationView lottieAnimationViewCollectAnimView;
        super.onBind();
        if (this.currentAnimConfig != null && (lottieAnimationViewCollectAnimView = collectAnimView()) != null) {
            setAnimationConfig(lottieAnimationViewCollectAnimView);
        }
    }

    @Override // X.InterfaceC1340780ksz
    public View rootView() {
        View viewLJJIJL = this.query.LJIIJ(R.id.d68).LJJIJL();
        Intrinsics.checkNotNull(viewLJJIJL);
        return viewLJJIJL;
    }

    public final void setShadow(boolean z) {
        this.query.LJIIJ(R.id.d5x).LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView
    public void setAnimationConfig(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Pair<String, String> lottieConfig = getLottieConfig(this.aweme);
        setLottie(lottieAnimationView, lottieConfig.getFirst(), lottieConfig.getSecond());
    }

    public final void setIconAndTextAlpha(float f) {
        this.query.LJIIJ(R.id.d5n).LIZJ(f);
        this.query.LJIIJ(R.id.d5x).LIZJ(f);
    }

    public final void setTextSize(float f) {
        this.query.LJIIJ(R.id.d5x).LJJIJ(C817430VvG.LIZIZ(Float.valueOf(f)), 1);
    }

    private final Pair<String, String> getLottieConfig(Aweme aweme) {
        boolean zBooleanValue;
        String str;
        InterfaceC1348660l5h interfaceC1348660l5h = this.iconLottie;
        if (interfaceC1348660l5h != null) {
            return TuplesKt.to(interfaceC1348660l5h.LIZ(), this.iconLottie.LIZIZ());
        }
        if (!C814680Vqp.LIZ(aweme)) {
            return TuplesKt.to("common_feed_interact_light_collect", "common_feed_interact_light_collect_anim_shadow.json");
        }
        InteractionIconOptExperiment.LIZ.getClass();
        Boolean boolLIZ = ((C2062107vk) InteractionIconOptExperiment.LIZJ.getValue()).LIZ();
        if (boolLIZ != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        String str2 = "common_feed_collect_anim.json";
        if (zBooleanValue) {
            if (C192240102p.LIZ(aweme)) {
                str = "common_feed_collect_anim_img_opt_mask";
            } else {
                str = "common_feed_collect_anim_img_opt";
            }
            return TuplesKt.to(str, "common_feed_collect_anim.json");
        }
        if (C192240102p.LIZ(aweme)) {
            str2 = "common_feed_collect_anim_v2.json";
        }
        return TuplesKt.to(null, str2);
    }

    private final void setLottie(LottieAnimationView lottieAnimationView, String str, String str2) {
        if (!Intrinsics.areEqual(this.currentAnimConfig, str2) && str2 != null) {
            lottieAnimationView.setAnimation(str2);
            this.currentAnimConfig = str2;
            if (str != null) {
                lottieAnimationView.setImageAssetsFolder(str);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FeedCollectView(AsyncQuery query, Aweme aweme, Function1<? super Function0<Unit>, Unit> function1, InterfaceC1348660l5h interfaceC1348660l5h) {
        super("common_feed_collect_anim_img_star/", "common_feed_collect_anim.json", new IntRange(0, 40), new IntRange(40, 64), new ALambdaS903S0100000_19(query, 432), function1);
        Intrinsics.checkNotNullParameter(query, "query");
        this.query = query;
        this.aweme = aweme;
        this.clickProxy = function1;
        this.iconLottie = interfaceC1348660l5h;
    }
}
