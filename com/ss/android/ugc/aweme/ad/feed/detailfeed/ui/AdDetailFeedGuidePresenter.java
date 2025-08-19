package com.ss.android.ugc.aweme.ad.feed.detailfeed.ui;

import X.C1405230mYw;
import X.C20188813sJ;
import X.C507440JoR;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ab.RewardDrawGuidanceShowAb;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AdDetailFeedGuidePresenter extends DetailFeedQPresenter<AdDetailFeedParam> {
    public static final Lazy<Keva> c = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(118));
    public C20188813sJ a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C20188813sJ c20188813sJ = this.a;
        if (c20188813sJ != null) {
            c20188813sJ.LIZ();
        }
    }

    public final String T() {
        int rewardType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guide_show_count_key");
        AdDetailFeedRewardModel adDetailFeedRewardModel = getFeedParam().getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel != null) {
            rewardType = adDetailFeedRewardModel.getRewardType();
        } else {
            rewardType = 1;
        }
        sb.append(rewardType);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U() {
        /*
            r11 = this;
            X.13sJ r0 = r11.a
            if (r0 != 0) goto L3a
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r11.getDetailFeedContext()
            X.0tB6 r0 = r0.getFeedContext()
            com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext r0 = r0.feedViewPagerContext()
            com.ss.android.ugc.aweme.common.widget.VerticalViewPager r4 = r0.LJFF()
            X.13sJ r3 = new X.13sJ
            android.view.View r2 = r11.getView()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.widget.IFakeDragViewPager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r11.getQContext()
            android.content.Context r1 = r0.context()
            r0 = 2131821166(0x7f11026e, float:1.9275068E38)
            java.lang.String r0 = r1.getString(r0)
            r3.<init>(r2, r4, r0)
            r11.a = r3
        L3a:
            X.13sJ r4 = r11.a
            if (r4 == 0) goto Ld7
            com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedGuidePresenter$showAndHideGuide$1 r3 = new com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedGuidePresenter$showAndHideGuide$1
            r3.<init>()
            android.view.View r0 = r4.LIZLLL
            if (r0 != 0) goto Lc2
            android.view.ViewGroup r0 = r4.LIZ
            android.content.Context r0 = r0.getContext()
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r0)
            android.view.ViewGroup r2 = r4.LIZ
            r1 = 2131560910(0x7f0d09ce, float:1.8747206E38)
            r0 = 0
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r5, r1, r2, r0)
            r4.LIZLLL = r1
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.ug.guide.SwipeUpGuideStrengthenLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.ug.guide.SwipeUpGuideStrengthenLayout r1 = (com.ss.android.ugc.aweme.ug.guide.SwipeUpGuideStrengthenLayout) r1
            if (r1 == 0) goto L6b
            X.07g6 r0 = r4.LIZIZ
            r1.setViewPager(r0)
        L6b:
            android.view.View r1 = r4.LIZLLL
            r2 = 0
            if (r1 == 0) goto Le4
            r0 = 2131410593(0x7f0abea1, float:1.8442327E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
        L79:
            r4.LJ = r1
            if (r1 == 0) goto L82
            java.lang.String r0 = r4.LIZJ
            r1.setText(r0)
        L82:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r4.LJ
            if (r0 == 0) goto La4
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto La4
            int r1 = r0.length()
            r0 = 1
            if (r0 > r1) goto Lda
            r0 = 21
            if (r1 < r0) goto La4
            r0 = 41
            if (r1 >= r0) goto Lda
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r4.LJ
            if (r1 == 0) goto La4
            r0 = 1103626240(0x41c80000, float:25.0)
            r1.setTextSize(r0)
        La4:
            android.view.View r1 = r4.LIZLLL
            if (r1 == 0) goto Ld8
            r0 = 2131384327(0x7f0a5807, float:1.8389053E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.base.ui.AnimationImageView r0 = (com.ss.android.ugc.aweme.base.ui.AnimationImageView) r0
        Lb1:
            r4.LJFF = r0
            android.view.View r1 = r4.LIZLLL
            if (r1 == 0) goto Lc0
            r0 = 2131384330(0x7f0a580a, float:1.8389059E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.ss.android.ugc.aweme.ug.guide.GuideView r2 = (com.ss.android.ugc.aweme.ug.guide.GuideView) r2
        Lc0:
            r4.LJI = r2
        Lc2:
            com.ss.android.ugc.aweme.base.ui.AnimationImageView r5 = r4.LJFF
            if (r5 == 0) goto Ld7
            java.lang.String r6 = "aweme_lite_commerce_widget_resource"
            java.lang.String r7 = "commerce_draw_ad_guide/data.json"
            java.lang.String r8 = ""
            com.bytedance.android.ug.gecko.GeckoClient r9 = com.bytedance.android.ug.gecko.GeckoClient.DY
            kotlin.jvm.internal.ALambdaS513S0200000_40 r10 = new kotlin.jvm.internal.ALambdaS513S0200000_40
            r0 = 5
            r10.<init>(r4, r3, r0)
            com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt.LIZIZ(r5, r6, r7, r8, r9, r10)
        Ld7:
            return
        Ld8:
            r0 = r2
            goto Lb1
        Lda:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r4.LJ
            if (r1 == 0) goto La4
            r0 = 1101004800(0x41a00000, float:20.0)
            r1.setTextSize(r0)
            goto La4
        Le4:
            r1 = r2
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedGuidePresenter.U():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdDetailFeedGuidePresenter(IDetailFeedContext<AdDetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 100));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        Fragment fragmentP;
        AdDetailFeedRewardModel adDetailFeedRewardModel;
        MutableLiveData<Integer> mutableLiveData;
        super.onFirstBind(qModel);
        if (c.getValue().getInt(T(), 0) >= 3 || IPadCommonServiceDelegate.INSTANCE.isPad() || (fragmentP = getDetailFeedContext().getFeedContext().getFragmentP()) == null) {
            return;
        }
        try {
            C1405230mYw c1405230mYw = (C1405230mYw) this.b.getValue();
            if (c1405230mYw != null && (mutableLiveData = c1405230mYw.a) != null) {
                mutableLiveData.observe(fragmentP, new C507440JoR(new ALambdaS924S0100000_40(this, 24)));
            }
            if (RewardDrawGuidanceShowAb.INSTANCE.getValue() || ((adDetailFeedRewardModel = ((AdDetailFeedParam) getDetailFeedContext().LJJIL()).getAdDetailFeedRewardModel()) != null && adDetailFeedRewardModel.getRewardType() == 1)) {
                U();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.det2.ui.add20", "ofirbi", "java/lang/Throwable", ProfileManager.VERSION);
            AdALogHelper.LIZLLL("AdDetailFeedGuide", "AdDetailFeedViewModel error.", th);
        }
    }
}
