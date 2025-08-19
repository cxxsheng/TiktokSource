package com.ss.android.ugc.aweme.playlet.pocket.module;

import X.C05Z8;
import X.C14HE;
import X.C920003bv;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletRightBottomMoreSeriesModule extends DetailFeedQUIModule<FeedParam> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlayletRightBottomMoreSeriesModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C05Z8();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletRightBottomMoreSeriesModule(IDetailFeedContext detailFeedContext) {
        super(R.id.to6, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            r6 = this;
            java.lang.String r2 = "PlayletRightBottomMoreSeriesModule"
            java.lang.String r0 = "start visibility judge"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            r5 = 8
            if (r7 != 0) goto Lc
            return r5
        Lc:
            boolean r0 = com.ss.android.ugc.aweme.playlet.exp.PlayletInnerMoreSeriesEntryExp.LIZ()
            if (r0 != 0) goto L18
            java.lang.String r0 = "PlayletInnerMoreSeriesEntryExp is false"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r5
        L18:
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel
            r4 = 0
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<PARAM extends com.ss.android.ugc.aweme.feed.param.FeedParam> r0 = r6.a
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = X.C2002107m4.al1(r0)
            r1 = 1
            if (r3 == 0) goto L60
            com.ss.ugc.aweme.SeriesStructV2 r0 = r3.seriesInfo
            if (r0 == 0) goto L4a
            boolean r0 = X.C1694940u6D.LJIIJJI(r0)
            if (r0 != r1) goto L4a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.playlet.experiment.PlayletRightBottomVipSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L48
            java.lang.String r0 = "isSeriesVipHasPaid is true"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r5
        L48:
            if (r3 == 0) goto L60
        L4a:
            com.ss.ugc.aweme.SeriesStructV2 r0 = r3.seriesInfo
            if (r0 == 0) goto L60
            com.ss.ugc.aweme.SeriesInteractive r0 = r0.seriesInteractive
            if (r0 == 0) goto L60
            com.ss.ugc.aweme.InteractiveConfig r0 = r0.interactiveConfig
            if (r0 == 0) goto L60
            boolean r0 = r0.hideMoreSeriesBottomBtn
            if (r0 != r1) goto L60
            java.lang.String r0 = "hideMoreSeriesBottomBtn is true"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r5
        L60:
            java.lang.String r0 = "visibility judge VISIBLE"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.module.PlayletRightBottomMoreSeriesModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d283f, viewGroup, false);
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        if (C14HE.LJIIJ(context) < 51) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams.height = UnitExtKt.LIZIZ(36);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
