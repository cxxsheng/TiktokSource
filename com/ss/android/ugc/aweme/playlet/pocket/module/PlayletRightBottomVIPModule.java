package com.ss.android.ugc.aweme.playlet.pocket.module;

import X.C14HE;
import X.C1690740tzR;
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
public final class PlayletRightBottomVIPModule extends DetailFeedQUIModule<FeedParam> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlayletRightBottomVIPModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1690740tzR();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletRightBottomVIPModule(IDetailFeedContext detailFeedContext) {
        super(R.id.to6, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r8) {
        /*
            r7 = this;
            java.lang.String r2 = "PlayletRightBottomVIPModule"
            java.lang.String r0 = "start visibility judge"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            r6 = 8
            if (r8 != 0) goto Lc
            return r6
        Lc:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.playlet.experiment.PlayletRightBottomVipSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L20
            java.lang.String r0 = "SeriesNextInsertRecommendSetting is false"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r6
        L20:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel
            if (r0 == 0) goto La3
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.playlet.experiment.SeriesNextInsertRecommendSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<PARAM extends com.ss.android.ugc.aweme.feed.param.FeedParam> r0 = r7.a
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
            if (r0 == 0) goto L3f
            java.lang.String r1 = r0.getPreviousPage()
        L3f:
            java.lang.String r0 = "gold_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto La3
        L47:
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<PARAM extends com.ss.android.ugc.aweme.feed.param.FeedParam> r0 = r7.a
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C2002107m4.al1(r0)
            if (r0 == 0) goto La3
            com.ss.ugc.aweme.SeriesStructV2 r4 = r0.seriesInfo
            r3 = 1
            r5 = 0
            if (r4 == 0) goto La3
            com.ss.ugc.aweme.EntVIPDataStruct r0 = r4.entVipData
            if (r0 == 0) goto L7e
            java.util.List<com.ss.ugc.aweme.EntVIPConfig> r0 = r0.entVipConfigs
            if (r0 == 0) goto L7e
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto L7e
            com.ss.ugc.aweme.EntVIPDataStruct r0 = r4.entVipData
            if (r0 == 0) goto L7e
            java.util.List<com.ss.ugc.aweme.EntVIPConfig> r1 = r0.entVipConfigs
            if (r1 == 0) goto L7e
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Lc3
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc3
        L7e:
            com.ss.ugc.aweme.EntVIPDataStruct r0 = r4.entVipData
            if (r0 == 0) goto La3
            java.util.List<com.ss.ugc.aweme.EntVIPConfig> r0 = r0.entVipConfigs
            if (r0 == 0) goto La3
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto La3
            com.ss.ugc.aweme.EntVIPDataStruct r0 = r4.entVipData
            if (r0 == 0) goto La3
            java.util.List<com.ss.ugc.aweme.EntVIPConfig> r1 = r0.entVipConfigs
            if (r1 == 0) goto La3
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto La9
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La9
        La3:
            java.lang.String r0 = "visibility judge GONE"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r6
        La9:
            java.util.Iterator r1 = r1.iterator()
        Lad:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.EntVIPConfig r0 = (com.ss.ugc.aweme.EntVIPConfig) r0
            boolean r0 = r0.hasPaid
            if (r0 == 0) goto Lad
            java.lang.String r0 = "visibility judge VISIBLE by seriesByParam"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r5
        Lc3:
            java.util.Iterator r1 = r1.iterator()
        Lc7:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.EntVIPConfig r0 = (com.ss.ugc.aweme.EntVIPConfig) r0
            boolean r0 = r0.hasPaid
            if (r0 == 0) goto Lc7
            java.lang.String r0 = "visibility judge VISIBLE by seriesByCallback"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.module.PlayletRightBottomVIPModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2842, viewGroup, false);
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
