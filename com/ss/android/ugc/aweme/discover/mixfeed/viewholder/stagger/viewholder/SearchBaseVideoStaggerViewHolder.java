package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder;

import X.C09CR;
import X.C0Y11;
import X.C0Z8X;
import X.C862590Xlu;
import X.C863750Xnm;
import X.C865800Xr5;
import X.C866170Xrg;
import X.C867130XtE;
import X.C867320XtX;
import X.C867380Xtd;
import X.C867390Xte;
import X.C867490Xto;
import X.C867740XuD;
import X.C872770Y5o;
import X.C877220YMr;
import X.C887790YlS;
import X.C901003Xh;
import X.C938603ev;
import X.InterfaceC1971307h6;
import X.InterfaceC867500Xtp;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import X.InterfaceC886080Yih;
import X.RunnableC867080Xt9;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchVideoItemDelegate;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardRecommendForUnQuickCardModule;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.StaggerVideoItemActionHelper;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.discover.viewmodel.InterceptTouchEventViewModel;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnCoverStyleExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class SearchBaseVideoStaggerViewHolder extends AbsSearchStaggerViewHolder implements InterfaceC886080Yih, ScrollStateObserver.CoverStateListener, InterfaceC867500Xtp {
    public static final Lazy<Double> S;
    public static final int T;
    public static final int U;
    public SearchMixFeed A;
    public SearchResultParam B;
    public StaggerRecommendWordsBlock C;
    public StaggerVideoBottomBlock D;
    public StaggerVideoItemActionHelper E;
    public C865800Xr5 F;
    public final C867390Xte G;
    public DmtTextView H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public LottieAnimationView f9469J;
    public float K;
    public float L;
    public int M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public QUIManager f9470O;
    public C867320XtX P;
    public C862590Xlu Q;
    public final Lazy R;
    public final Fragment h;
    public final View i;
    public final InterfaceC872300Y3t j;
    public final a0 k;
    public final C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public final SearchRecomWordModel f9471m;
    public final InterfaceC872790Y5q n;
    public final String o;
    public View p;
    public SearchVideoView q;
    public SmartImageView r;
    public SearchVideoItemDelegate s;

    /* renamed from: t, reason: collision with root package name */
    public View f9472t;
    public ViewStub u;
    public View v;
    public View w;
    public View x;
    public final C867740XuD y;
    public Aweme z;

    @Override // X.InterfaceC886250Yiy
    public final void LLLIIL() {
    }

    @Override // X.InterfaceC886250Yiy
    public final Aweme getAwemeInfo() {
        return null;
    }

    public void l2(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public boolean p2() {
        return false;
    }

    public void s2(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    public void t2() {
    }

    public void u2(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public void z2() {
    }

    @Override // X.InterfaceC886250Yiy
    public final SearchResultParam LJJ() {
        return this.B;
    }

    @Override // X.InterfaceC886080Yih
    public final Aweme getAweme() {
        return this.z;
    }

    public void i2() {
        z2();
    }

    @Override // X.InterfaceC886250Yiy
    public final boolean isAttached() {
        return this.c;
    }

    @Override // X.InterfaceC886250Yiy
    public final int LJIIZILJ() {
        return getLayoutPosition();
    }

    public StaggerVideoBottomBlock o2() {
        return new StaggerVideoBottomBlock(this.i);
    }

    @Override // X.InterfaceC886080Yih
    public final int LLLLLL() {
        if (getLayoutPosition() != -1) {
            return getLayoutPosition();
        }
        return this.M;
    }

    @Override // X.InterfaceC886080Yih
    public final String getCardIdInOut() {
        SearchMixFeed searchMixFeed = this.A;
        if (searchMixFeed != null) {
            return searchMixFeed.getCardIdInOut();
        }
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final Integer getDocType() {
        SearchMixFeed searchMixFeed = this.A;
        if (searchMixFeed != null) {
            return Integer.valueOf(searchMixFeed.getDocType());
        }
        return null;
    }

    public void h1() {
        StaggerVideoItemActionHelper staggerVideoItemActionHelper = this.E;
        if (staggerVideoItemActionHelper != null) {
            staggerVideoItemActionHelper.LIZJ();
        }
        t2();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, X.InterfaceC887930Ylg
    public final void l0() {
        StaggerVideoBottomBlock staggerVideoBottomBlock = this.D;
        if (staggerVideoBottomBlock != null) {
            Aweme aweme = this.z;
            C872770Y5o c872770Y5o = staggerVideoBottomBlock.LJIILL;
            if (c872770Y5o != null) {
                c872770Y5o.LIZIZ(aweme);
            }
        }
    }

    @Override // X.InterfaceC886080Yih
    public final PopularRecommendConfig LJJJJZ() {
        Data data;
        SearchMixFeed searchMixFeed = this.A;
        if (searchMixFeed != null && (data = searchMixFeed.getData()) != null) {
            return data.getPopularRecommendConfig();
        }
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final String getAlaSrc() {
        C887790YlS searchCardInfo;
        SearchMixFeed searchMixFeed = this.A;
        if (searchMixFeed != null && (searchCardInfo = searchMixFeed.getSearchCardInfo()) != null) {
            return searchCardInfo.LIZ();
        }
        return null;
    }

    static {
        int i;
        int i2;
        new C867490Xto();
        S = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(282));
        if (!SearchIterationCodeSettings.LIZIZ("fix_font_model_height_100_to_98")) {
            i = 84;
        } else {
            i = 86;
        }
        T = i;
        if (!SearchIterationCodeSettings.LIZIZ("fix_font_model_height_100_to_98")) {
            i2 = 90;
        } else {
            i2 = 92;
        }
        U = i2;
    }

    @Override // X.InterfaceC886080Yih
    public final C877220YMr LJJJLZIJ() {
        Aweme aweme = this.z;
        if (aweme == null) {
            return null;
        }
        Triple tripleLIZ = C867490Xto.LIZ(aweme);
        return new C877220YMr(Integer.valueOf(((Number) tripleLIZ.getFirst()).intValue()), Integer.valueOf(((Number) tripleLIZ.getSecond()).intValue()), Float.valueOf(DualColumnCoverStyleUi.LIZLLL(((Number) tripleLIZ.getThird()).floatValue())));
    }

    @Override // X.InterfaceC886080Yih
    public final boolean LJJLIIJ() {
        Integer numValueOf;
        SearchMixFeed searchMixFeed = this.A;
        if (searchMixFeed != null) {
            numValueOf = Integer.valueOf(searchMixFeed.getDoubleColumnLayoutType());
        } else {
            numValueOf = null;
        }
        if (p2() && numValueOf != null && numValueOf.intValue() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver.CoverStateListener
    public final void hide(ScrollStateObserver scrollStateObserver) {
        SmartImageView smartImageView = this.r;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        w2(false);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver.CoverStateListener
    public final void show(ScrollStateObserver scrollStateObserver) {
        SmartImageView smartImageView = this.r;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
        }
        w2(true);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, X.InterfaceC887930Ylg
    public final void y(Aweme aweme) {
        C872770Y5o c872770Y5o;
        StaggerVideoBottomBlock staggerVideoBottomBlock = this.D;
        if (staggerVideoBottomBlock != null && (c872770Y5o = staggerVideoBottomBlock.LJIILL) != null) {
            c872770Y5o.LIZLLL(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.C;
        if (staggerRecommendWordsBlock != null) {
            staggerRecommendWordsBlock.LJII();
        }
        StaggerVideoBottomBlock staggerVideoBottomBlock = this.D;
        if (staggerVideoBottomBlock != null && !EventBusWrapper.isRegistered(staggerVideoBottomBlock)) {
            EventBusWrapper.register(staggerVideoBottomBlock);
        }
    }

    public void q2(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        boolean zLJ = DualColumnCoverStyleUi.LJ();
        int i = R.layout.__res_0x7f0d30bb;
        if (!zLJ && DualColumnCoverStyleExperiment.LIZ()) {
            i = R.layout.__res_0x7f0d30bc;
        }
        viewStub.setLayoutResource(i);
        C863750Xnm.LIZ(viewStub);
    }

    public void r2(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d30aa);
        C863750Xnm.LIZ(viewStub).setPadding((int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), 0);
    }

    public final boolean m2(Aweme item) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.getSearchRecalled()) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            String aid = item.getAid();
            feedRecallHelper.getClass();
            if (!FeedRecallHelper.LIZIZ(aid)) {
                View view = this.i;
                if ((view instanceof ViewGroup) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ofj)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    return false;
                }
                return false;
            }
        }
        Aweme aweme = this.z;
        if (aweme != null) {
            aweme.setSearchRecalled(true);
        }
        ViewStub viewStub = this.u;
        if (viewStub != null) {
            TimonTransmit.android_view_View_post(viewStub, new RunnableC867080Xt9(this));
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        InterfaceC872040Y2t core;
        SearchPlayerCore searchPlayerCore;
        SearchPlayerCore searchPlayerCore2;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        StaggerVideoBottomBlock staggerVideoBottomBlock = this.D;
        if (staggerVideoBottomBlock != null && EventBusWrapper.isRegistered(staggerVideoBottomBlock)) {
            EventBusWrapper.unregister(staggerVideoBottomBlock);
        }
        SearchVideoView searchVideoView = this.q;
        InterfaceC872040Y2t core2 = null;
        if (searchVideoView != null) {
            core = searchVideoView.getCore();
        } else {
            core = null;
        }
        if ((core instanceof SearchPlayerCore) && (searchPlayerCore2 = (SearchPlayerCore) core) != null) {
            searchPlayerCore2.LJIIIZ();
        }
        SearchVideoView searchVideoView2 = this.q;
        if (searchVideoView2 != null) {
            core2 = searchVideoView2.getCore();
        }
        if ((core2 instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core2) != null) {
            searchPlayerCore.releaseMedia();
        }
        z2();
    }

    public void v2(Set<String> aidSet) {
        String aid;
        SearchVideoDataProvider dataProvider;
        Aweme aweme;
        SearchVideoDataProvider dataProvider2;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(aidSet, "aidSet");
        if (!CollectionUtils.isEmpty(aidSet)) {
            SearchVideoView searchVideoView = this.q;
            if (searchVideoView != null && (dataProvider2 = searchVideoView.getDataProvider()) != null && (aweme2 = dataProvider2.d) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (CollectionsKt___CollectionsKt.contains(aidSet, aid)) {
                ViewStub viewStub = this.u;
                if (viewStub != null) {
                    TimonTransmit.android_view_View_post(viewStub, new RunnableC867080Xt9(this));
                }
                Aweme aweme3 = this.z;
                if (aweme3 != null) {
                    aweme3.setSearchRecalled(true);
                }
                SearchVideoView searchVideoView2 = this.q;
                if (searchVideoView2 != null && (dataProvider = searchVideoView2.getDataProvider()) != null && (aweme = dataProvider.d) != null) {
                    aweme.setSearchRecalled(true);
                }
            }
        }
    }

    public final void w2(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (z) {
            if (C0Z8X.LIZ(this.itemView.getContext())) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f06010e);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A161823");
            }
            View view = this.x;
            if (view != null) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor});
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(0);
                view.setBackground(gradientDrawable);
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.x;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void x2(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        if (z) {
            View view = this.I;
            if (view != null) {
                view.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView = this.f9469J;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView2 = this.f9469J;
            if (lottieAnimationView2 != null) {
                layoutParams = lottieAnimationView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (MixMultiColumnExperiment.LIZJ) {
                if (layoutParams != null) {
                    layoutParams.width = (int) C938603ev.LIZ(175);
                    layoutParams.height = (int) C938603ev.LIZ(175);
                }
                DmtTextView dmtTextView = this.H;
                if (dmtTextView != null) {
                    dmtTextView.setTextSize(16.0f);
                }
                DmtTextView dmtTextView2 = this.H;
                if (dmtTextView2 != null) {
                    dmtTextView2.setPadding(0, 0, 0, (int) C938603ev.LIZ(30));
                }
            } else if (MixMultiColumnExperiment.LIZLLL) {
                if (layoutParams != null) {
                    layoutParams.width = (int) C938603ev.LIZ(131);
                    layoutParams.height = (int) C938603ev.LIZ(131);
                }
                DmtTextView dmtTextView3 = this.H;
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextSize(14.0f);
                }
                DmtTextView dmtTextView4 = this.H;
                if (dmtTextView4 != null) {
                    dmtTextView4.setPadding(0, 0, 0, (int) C938603ev.LIZ(14));
                }
            }
            LottieAnimationView lottieAnimationView3 = this.f9469J;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setImageAssetsFolder("lottie/images");
                lottieAnimationView3.setAnimation("lottie/search_stagger_slide_to_play_guide.json");
                lottieAnimationView3.setRepeatCount(-1);
                lottieAnimationView3.playAnimation();
            }
            DmtTextView dmtTextView5 = this.H;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.I;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        DmtTextView dmtTextView6 = this.H;
        if (dmtTextView6 != null) {
            dmtTextView6.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView4 = this.f9469J;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.pauseAnimation();
        }
        LottieAnimationView lottieAnimationView5 = this.f9469J;
        if (lottieAnimationView5 == null) {
            return;
        }
        lottieAnimationView5.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k2(com.ss.android.ugc.aweme.feed.model.Aweme r13, com.bytedance.lighten.loader.SmartImageView r14) {
        /*
            r12 = this;
            java.lang.String r11 = "SearchVideoStaggerViewHolder"
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r5 = r14
            if (r5 != 0) goto Lb
            return
        Lb:
            boolean r0 = r12.m2(r13)
            if (r0 == 0) goto L12
            return
        L12:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r13.getVideo()
            X.C870570Xym.LIZIZ(r5)
            r4 = 0
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.base.model.UrlModel r6 = r0.getIntelligentCover()
            if (r6 != 0) goto L81
            com.ss.android.ugc.aweme.base.model.UrlModel r6 = r0.getResetCover()
            if (r6 != 0) goto L81
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.base.model.UrlModel r6 = r0.getCover()
            if (r6 != 0) goto L81
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.base.model.UrlModel r6 = r0.getOriginCover()
            if (r6 != 0) goto L81
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getCover()
            if (r3 != 0) goto L61
        L40:
            java.util.List r0 = r13.getImageInfos()
            r2 = 0
            if (r0 == 0) goto L61
            int r1 = r0.size()
            r0 = 1
            if (r1 <= r0) goto L61
            java.util.List r0 = r13.getImageInfos()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r0.get(r2)
            com.ss.android.ugc.aweme.feed.model.ImageInfo r0 = (com.ss.android.ugc.aweme.feed.model.ImageInfo) r0
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r0.getLabelThumb()
        L60:
            r3 = r4
        L61:
            X.08hE r0 = X.C2227308hI.LIZ(r3)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            java.lang.String r0 = "load(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.exp.SearchCustomImageCacheExp.LIZ()
            X.C1008210cEa.LIZ(r1, r0)
            r1.callerId(r11)
            r1.into(r5)
            r1.display()
            return
        L7f:
            r3 = r4
            goto L40
        L81:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r13.getVideo()
            if (r0 == 0) goto Lc4
            int r0 = r0.getHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L8f:
            int r0 = X.C0G0D.LJI(r0)
            float r3 = (float) r0
            com.ss.android.ugc.aweme.feed.model.Video r0 = r13.getVideo()
            if (r0 == 0) goto Lc2
            int r0 = r0.getWidth()
            float r0 = (float) r0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        La3:
            float r0 = X.C0G0D.LJFF(r0)
            float r3 = r3 / r0
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lc6
            android.view.ViewGroup$LayoutParams r2 = r5.getLayoutParams()
            int r1 = r2.width
            float r0 = (float) r1
            float r0 = r0 * r3
            int r0 = (int) r0
            r2.width = r1
            r2.height = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r2)
            com.ss.android.ugc.aweme.base.FrescoHelper.LIZLLL(r5, r6, r1, r0, r4)
            return
        Lc2:
            r0 = r4
            goto La3
        Lc4:
            r0 = r4
            goto L8f
        Lc6:
            r7 = 0
            r9 = 0
            r8 = r7
            r10 = r9
            X.C1883260yzx.LIZ(r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder.k2(com.ss.android.ugc.aweme.feed.model.Aweme, com.bytedance.lighten.loader.SmartImageView):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03ab  */
    /* JADX WARN: Type inference failed for: r0v123, types: [X.0Xtl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j2(com.ss.android.ugc.aweme.feed.model.Aweme r20, X.InterfaceC868510XvS r21, com.ss.android.ugc.aweme.search.model.SearchResultParam r22, int r23) {
        /*
            Method dump skipped, instructions count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder.j2(com.ss.android.ugc.aweme.feed.model.Aweme, X.0XvS, com.ss.android.ugc.aweme.search.model.SearchResultParam, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Xte] */
    public SearchBaseVideoStaggerViewHolder(View mItemView, Fragment fragment, SearchRecomWordModel searchRecomWordModel, InterfaceC872790Y5q interfaceC872790Y5q, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String mEventType) {
        StaggerVideoItemActionHelper staggerVideoItemActionHelper;
        SearchVideoDataProvider dataProvider;
        C862590Xlu c862590Xlu;
        C867320XtX c867320XtX;
        SearchVideoItemDelegate searchVideoItemDelegate;
        super(mItemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        this.h = fragment;
        this.i = mItemView;
        this.j = interfaceC872300Y3t;
        this.k = a0Var;
        this.l = c0y11;
        this.f9471m = searchRecomWordModel;
        this.n = interfaceC872790Y5q;
        this.o = mEventType;
        this.y = C867380Xtd.LIZ(fragment);
        final C867130XtE c867130XtE = (C867130XtE) this;
        this.G = new InterfaceC1971307h6() { // from class: X.0Xte
            @Override // X.InterfaceC1971307h6
            public final void LLLLLJLJLL(Set<String> aidSet) {
                Intrinsics.checkNotNullParameter(aidSet, "aidSet");
                c867130XtE.v2(aidSet);
            }
        };
        this.M = -1;
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 493));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 494));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.c4h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        q2((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.c4o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        r2((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.h5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        s2((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.yjq);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d30ba);
            C863750Xnm.LIZ(viewStub);
        }
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.c47);
        this.q = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id._4aw_res_0x7f0ac4cc);
        this.r = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.cover);
        this.f9472t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.c4t);
        this.u = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.vi1);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id._4f__res_0x7f0ac5a7);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.z2u);
        this.H = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id._2_d_res_0x7f0abe41);
        this.f9469J = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.njz);
        this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mItemView, R.id.yjp);
        mItemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0XtY
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                InterfaceC872040Y2t core;
                Intrinsics.checkNotNullParameter(v, "v");
                FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                C867390Xte c867390Xte = c867130XtE.G;
                feedRecallHelper.getClass();
                FeedRecallHelper.LJIIIZ(c867390Xte);
                SearchVideoView searchVideoView = c867130XtE.q;
                if (searchVideoView != null && (core = searchVideoView.getCore()) != null) {
                    SearchMediaCenter.LIZ.LJIJ(core);
                }
                EventBusWrapper.unregister(c867130XtE);
                c867130XtE.x2(false);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                LiveData liveData;
                InterfaceC872040Y2t core;
                SearchVideoDataProvider dataProvider2;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(v, "v");
                SearchVideoView searchVideoView = c867130XtE.q;
                if (searchVideoView == null || (dataProvider2 = searchVideoView.getDataProvider()) == null || (aweme = dataProvider2.d) == null || !aweme.getSearchRecalled()) {
                    FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                    C867390Xte c867390Xte = c867130XtE.G;
                    feedRecallHelper.getClass();
                    FeedRecallHelper.LJII(c867390Xte);
                }
                SearchVideoView searchVideoView2 = c867130XtE.q;
                if (searchVideoView2 != null && (core = searchVideoView2.getCore()) != null) {
                    SearchMediaCenter.LIZ.LJIILJJIL(core);
                }
                EventBusWrapper.register(c867130XtE);
                InterceptTouchEventViewModel interceptTouchEventViewModel = (InterceptTouchEventViewModel) c867130XtE.N.getValue();
                if (interceptTouchEventViewModel != null && (liveData = (LiveData) interceptTouchEventViewModel.a.getValue()) != null) {
                    Object context = c867130XtE.itemView.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    liveData.observe((LifecycleOwner) context, new AObjectS159S0100000_21(c867130XtE, 231));
                }
            }
        });
        this.s = new SearchVideoItemDelegate(this.q, this.r, interfaceC872300Y3t, a0Var, c0y11, mItemView);
        if (GeneralSearchColumnAutoPlayCardWhitelist.LIZ(false) && (searchVideoItemDelegate = this.s) != null) {
            searchVideoItemDelegate.e();
        }
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            if (searchRecomWordModel != null) {
                QUIManager qUIManager = new QUIManager();
                this.f9470O = qUIManager;
                C09CR.LIZ(qUIManager, C866170Xrg.class);
                QUIManager qUIManager2 = this.f9470O;
                if (qUIManager2 != null) {
                    c862590Xlu = (C862590Xlu) C09CR.LIZ(qUIManager2, C862590Xlu.class);
                } else {
                    c862590Xlu = null;
                }
                this.Q = c862590Xlu;
                QUIManager qUIManager3 = this.f9470O;
                if (qUIManager3 != null) {
                    c867320XtX = (C867320XtX) C09CR.LIZ(qUIManager3, C867320XtX.class);
                } else {
                    c867320XtX = null;
                }
                this.P = c867320XtX;
                QUIManager qUIManager4 = this.f9470O;
                if (qUIManager4 != null) {
                    StaggerCardRecommendForUnQuickCardModule staggerCardRecommendForUnQuickCardModule = new StaggerCardRecommendForUnQuickCardModule(mItemView);
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    qUIManager4.init((QUIModule) staggerCardRecommendForUnQuickCardModule, context, true);
                }
            }
        } else if (searchRecomWordModel != null) {
            this.C = new StaggerRecommendWordsBlock(mItemView, searchRecomWordModel, this);
        }
        this.D = o2();
        if (SearchStaggerRecommendQuickExp.LIZ()) {
            View view = this.i;
            SearchVideoItemDelegate searchVideoItemDelegate2 = this.s;
            dataProvider = searchVideoItemDelegate2 != null ? searchVideoItemDelegate2.getDataProvider() : null;
            View view2 = this.q;
            staggerVideoItemActionHelper = new StaggerVideoItemActionHelper(view, dataProvider, view2 == null ? this.r : view2, null, this.P, this.o, this.j, this.y);
        } else {
            View view3 = this.i;
            SearchVideoItemDelegate searchVideoItemDelegate3 = this.s;
            dataProvider = searchVideoItemDelegate3 != null ? searchVideoItemDelegate3.getDataProvider() : null;
            View view4 = this.q;
            staggerVideoItemActionHelper = new StaggerVideoItemActionHelper(view3, dataProvider, view4 == null ? this.r : view4, this.C, null, this.o, this.j, this.y);
        }
        this.E = staggerVideoItemActionHelper;
    }
}
