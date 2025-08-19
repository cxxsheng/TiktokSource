package com.ss.android.ugc.aweme.playlet.uimodule;

import X.C1695920u7n;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playlet.exp.PlayletInnerMoreSeriesEntryExp;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletRightBottomVipSetting;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletRightBottomMoreSeriesModule;
import com.ss.android.ugc.aweme.playlet.pocket.module.PlayletRightBottomVIPModule;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletInnerStickyBottomPresenter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletInnerStickyBottomModule extends DetailFeedQUIModule<FeedParam> {
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlayletInnerStickyBottomModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new PlayletInnerStickyBottomPresenter(this.a);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        if (!((Boolean) this.d.getValue()).booleanValue() && ((Boolean) PlayletInnerRightBottomRecommendSetting.LIZ.getValue()).booleanValue()) {
            arrayList.add(new PlayletInnerRightBottomRecommendModule(this.a));
        }
        arrayList.add(new PlayletInnerRightBottomSkipAdModule(this.a));
        if (((Boolean) PlayletRightBottomVipSetting.LIZ.getValue()).booleanValue()) {
            arrayList.add(new PlayletRightBottomVIPModule(this.a));
        }
        if (PlayletInnerMoreSeriesEntryExp.LIZ()) {
            arrayList.add(new PlayletRightBottomMoreSeriesModule(this.a));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInnerStickyBottomModule(IDetailFeedContext detailFeedContext) {
        super(R.id.tq_, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.d = LazyKt__LazyJVMKt.lazy((PlayletInnerStickyBottomModule$isJXStyle$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.playlet.uimodule.PlayletInnerStickyBottomModule$isJXStyle$2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                return (Boolean) callScope.getCallResult().value;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (PlayletPerfExp.LIZ().LIZJ()) {
            View viewLIZ = C1695920u7n.LIZ(this.a.getActivity(), R.layout.__res_0x7f0d2845, "R.layout.playlet_sticky_bottom_layout");
            if (viewLIZ == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2845, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            return viewLIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2845, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
