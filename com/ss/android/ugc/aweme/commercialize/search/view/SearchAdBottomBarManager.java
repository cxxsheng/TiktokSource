package com.ss.android.ugc.aweme.commercialize.search.view;

import X.C0YDZ;
import X.C0YNY;
import X.C0YU6;
import X.C0YUU;
import X.C193I;
import X.C869560Xx9;
import X.C879230YUk;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdMixVideoCardUIExperiment;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.model.AdSearchOutflowStyleInfo;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdBottomBarManager;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.SearchAdBottomBar;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.SearchBottomDownloadPresenter;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdUtils;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdBottomBarManager {
    public final View LIZ;
    public final View LIZIZ;
    public final ICommercializeFlowFeedCallback LIZJ;
    public Aweme LIZLLL;
    public SearchAdBottomBar LJ;
    public SearchAdBottomBar LJFF;
    public SearchAdBottomBar LJI;
    public FrameLayout LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public final C0YU6 LJIIJJI;

    public final void LIZLLL() {
        String str = this.LJIIIZ;
        if (str != null && str.length() != 0) {
            AppDownloadServiceDelegate.LJIIL().LJIIJ().unbind(this.LJIIIZ, hashCode());
            this.LJIIIZ = null;
        }
    }

    public final void LJFF() {
        AwemeRawAd awemeRawAdLIZIZ;
        int i;
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (!C879230YUk.LJIIJ(awemeRawAdLIZIZ) && !this.LJIIIIZZ) {
            return;
        }
        SearchAdBottomBar searchAdBottomBar = this.LJ;
        if (((Boolean) SearchAdMixVideoCardUIExperiment.LIZ.getValue()).booleanValue()) {
            i = R.dimen.__res_0x7f0709fb;
        } else {
            i = R.dimen.__res_0x7f0709fc;
        }
        View view = this.LIZIZ;
        if (view != null) {
            view.setOutlineProvider(new C869560Xx9(view.getResources().getDimensionPixelOffset(i)));
            view.setClipToOutline(true);
            if (searchAdBottomBar != null) {
                searchAdBottomBar.setOutlineProvider(new C0YDZ(view.getResources().getDimensionPixelOffset(i)));
                searchAdBottomBar.setClipToOutline(true);
                this.LIZJ.LJ(searchAdBottomBar);
            }
        }
    }

    public final void LIZIZ(boolean z) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchAdBottomBar searchAdBottomBar;
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            if ((awemeRawAdLIZIZ.isAppAd() && this.LJIIJ != 0 && !C879230YUk.LJI(awemeRawAdLIZIZ)) || (searchAdBottomBar = this.LJ) == null) {
                return;
            }
            searchAdBottomBar.LIZ(z);
        }
    }

    public final void LJ(String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchAdBottomBar searchAdBottomBar;
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if ((C879230YUk.LJIIIZ(awemeRawAdLIZIZ) || this.LJIIIIZZ) && (searchAdBottomBar = this.LJ) != null) {
            int i = this.LJIIJ;
            BaseSearchBottomPresenter baseSearchBottomPresenter = searchAdBottomBar.l;
            if (baseSearchBottomPresenter != null) {
                baseSearchBottomPresenter.LJIIZILJ(i, str);
            }
        }
    }

    public final void LIZJ(Context context, Aweme aweme) {
        if (context == null || aweme == null) {
            return;
        }
        this.LIZLLL = aweme;
        LIZLLL();
        String strLIZIZ = C193I.LIZIZ(AwemeRawAdExtensions.LIZIZ(aweme));
        this.LJIIIZ = strLIZIZ;
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            AppDownloadServiceDelegate.LJIIL().LJIIJ().bind(hashCode(), this.LJIIJJI, AppDownloadServiceDelegate.LJIIL().createDownloadModel(context, AwemeRawAdExtensions.LIZIZ(this.LIZLLL)));
        }
    }

    public final void LIZ(Aweme aweme, boolean z) {
        int outFlowButtonStyle;
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z2;
        AwemeRawAd awemeRawAdLIZIZ2;
        AdSearchOutflowStyleInfo adSearchOutflowStyleInfo;
        String buttonText;
        AwemeRawAd awemeRawAdLIZIZ3;
        AdSearchOutflowStyleInfo adSearchOutflowStyleInfo2;
        AwemeRawAd awemeRawAdLIZIZ4;
        AdSearchOutflowStyleInfo adSearchOutflowStyleInfo3;
        String buttonText2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LJIIIIZZ = z;
        if ((C879230YUk.LJIIIZ(AwemeRawAdExtensions.LIZIZ(aweme)) || z) && !SearchAdUtils.supportShowcaseStyle(aweme) && !SearchAdUtils.supportGridsStyle(aweme)) {
            this.LIZLLL = aweme;
            AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ5 != null) {
                outFlowButtonStyle = awemeRawAdLIZIZ5.getOutFlowButtonStyle();
            } else {
                outFlowButtonStyle = -1;
            }
            BaseSearchBottomPresenter baseSearchBottomPresenter = null;
            String type = null;
            baseSearchBottomPresenter = null;
            baseSearchBottomPresenter = null;
            if (outFlowButtonStyle == 2 || outFlowButtonStyle == 1 || z) {
                FrameLayout frameLayout = this.LJII;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                if (this.LJII == null) {
                    this.LJII = (FrameLayout) C0YNY.LIZ(R.id.y_a_res_0x7f0aa4d3, R.layout.__res_0x7f0d20d8, this.LIZ);
                }
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                if (C879230YUk.LJI(awemeRawAdLIZIZ) && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isAppAd()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    View view = this.LIZ;
                    if (view != null && this.LJII != null) {
                        this.LJFF = (SearchAdBottomBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d1198, this.LJII, true), R.id.w04);
                    }
                    this.LJ = this.LJFF;
                } else {
                    Aweme aweme3 = this.LIZLLL;
                    if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (adSearchOutflowStyleInfo = awemeRawAdLIZIZ2.getAdSearchOutflowStyleInfo()) != null && adSearchOutflowStyleInfo.getButtonIcon() != null && (buttonText = adSearchOutflowStyleInfo.getButtonText()) != null && buttonText.length() != 0) {
                        View view2 = this.LIZ;
                        if (view2 != null && this.LJII != null) {
                            this.LJI = (SearchAdBottomBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view2.getContext()), R.layout.__res_0x7f0d1199, this.LJII, true), R.id.w04);
                        }
                        this.LJ = this.LJI;
                    } else {
                        View view3 = this.LIZ;
                        if (view3 != null && this.LJII != null) {
                            this.LJFF = (SearchAdBottomBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view3.getContext()), R.layout.__res_0x7f0d1197, this.LJII, true), R.id.w04);
                        }
                        this.LJ = this.LJFF;
                    }
                }
            }
            SearchAdBottomBar searchAdBottomBar = this.LJ;
            if (searchAdBottomBar != null) {
                searchAdBottomBar.setCallback(this.LIZJ);
            }
            SearchAdBottomBar searchAdBottomBar2 = this.LJ;
            if (searchAdBottomBar2 != null) {
                searchAdBottomBar2.setUpdateRoundCornerCallback(new ALambdaS852S0100000_21(this, 157));
            }
            final SearchAdBottomBar searchAdBottomBar3 = this.LJ;
            if (searchAdBottomBar3 != null) {
                final Aweme aweme4 = this.LIZLLL;
                Context context = searchAdBottomBar3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (aweme4 != null && aweme4.isAd() && AwemeRawAdExtensions.LIZIZ(aweme4) != null) {
                    AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme4);
                    if (C879230YUk.LJI(awemeRawAdLIZIZ6) && awemeRawAdLIZIZ6 != null && awemeRawAdLIZIZ6.isAppAd()) {
                        baseSearchBottomPresenter = new SearchBottomDownloadPresenter(searchAdBottomBar3, aweme4) { // from class: X.0YU9
                            @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.SearchBottomDownloadPresenter, com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                            public final void LJIIL() {
                                super.LJIIL();
                                EventBusWrapper.post(new C870250XyG(C877410YNk.LIZIZ(this.LIZIZ)));
                            }

                            @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.SearchBottomDownloadPresenter, com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                            public final void LJIIJ() {
                                super.LJIIJ();
                                AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                if (awemeRawAdLIZIZ7 != null && C879230YUk.LJI(awemeRawAdLIZIZ7) && awemeRawAdLIZIZ7.getPkgInfos() != null) {
                                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAdLIZIZ7, "othershow", null);
                                    c19818112ZcLJ.LIZLLL("information", "refer");
                                    c19818112ZcLJ.LJIIIZ();
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                            public final void LJIILJJIL() {
                                String permissionUrl;
                                PkgInfos pkgInfos;
                                String permissionUrl2;
                                PkgInfos pkgInfos2;
                                C0YUB c0yubLJII = C21400218iD.LJII();
                                AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                if (awemeRawAdLIZIZ7 != null && (pkgInfos2 = awemeRawAdLIZIZ7.getPkgInfos()) != null) {
                                    permissionUrl = pkgInfos2.getPermissionUrl();
                                } else {
                                    permissionUrl = null;
                                }
                                ((C19592211eH) c0yubLJII).LJ(this.LJI, permissionUrl, "result_ad");
                                AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                if (awemeRawAdLIZIZ8 != null && (pkgInfos = awemeRawAdLIZIZ8.getPkgInfos()) != null && (permissionUrl2 = pkgInfos.getPermissionUrl()) != null) {
                                    SmartRouter.buildRoute(this.LJ, permissionUrl2).open();
                                    LJIJJ("permission");
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                            public final void LJIILL() {
                                String policyUrl;
                                PkgInfos pkgInfos;
                                String policyUrl2;
                                PkgInfos pkgInfos2;
                                C0YUB c0yubLJII = C21400218iD.LJII();
                                AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                if (awemeRawAdLIZIZ7 != null && (pkgInfos2 = awemeRawAdLIZIZ7.getPkgInfos()) != null) {
                                    policyUrl = pkgInfos2.getPolicyUrl();
                                } else {
                                    policyUrl = null;
                                }
                                ((C19592211eH) c0yubLJII).LJI(this.LJI, policyUrl, "result_ad");
                                AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                if (awemeRawAdLIZIZ8 != null && (pkgInfos = awemeRawAdLIZIZ8.getPkgInfos()) != null && (policyUrl2 = pkgInfos.getPolicyUrl()) != null) {
                                    SmartRouter.buildRoute(this.LJ, policyUrl2).open();
                                    LJIJJ("privacy");
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.SearchBottomDownloadPresenter, com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                            public final int LJ(boolean z3) {
                                String brandIconColor;
                                if (z3) {
                                    if (!C877350YNe.LIZIZ(this.LJIIJJI)) {
                                        return R.drawable.__res_0x7f081f5d;
                                    }
                                } else {
                                    AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                    if (awemeRawAdLIZIZ7 != null) {
                                        brandIconColor = awemeRawAdLIZIZ7.getBrandIconColor();
                                    } else {
                                        brandIconColor = null;
                                    }
                                    if (!Intrinsics.areEqual(brandIconColor, "light") && Intrinsics.areEqual(brandIconColor, "dark")) {
                                        return R.drawable.__res_0x7f081f5d;
                                    }
                                }
                                return R.drawable.__res_0x7f081f88;
                            }

                            public final void LJIJJ(String str) {
                                AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                if (awemeRawAdLIZIZ7 == null) {
                                    return;
                                }
                                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAdLIZIZ7, "otherclick", null);
                                c19818112ZcLJ.LIZLLL("download_compliance", "refer");
                                c19818112ZcLJ.LIZJ(str, "click_type");
                                c19818112ZcLJ.LJIIIZ();
                            }

                            @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.SearchBottomDownloadPresenter, com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                            public final /* bridge */ /* synthetic */ void LJIIZILJ(int i, String str) {
                                LJIIZILJ(str, i);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(searchAdBottomBar3, aweme4);
                                Intrinsics.checkNotNullParameter(searchAdBottomBar3, "searchAdBottomBar");
                                Intrinsics.checkNotNullParameter(aweme4, "aweme");
                            }

                            @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.SearchBottomDownloadPresenter
                            /* renamed from: LJIJI */
                            public final void LJIIZILJ(String str, int i) {
                                DmtTextView bottomBarText = this.LIZ.getBottomBarText();
                                if (bottomBarText != null) {
                                    bottomBarText.setText(str);
                                }
                                if (this.LJIIL != i) {
                                    this.LJIIL = i;
                                }
                            }
                        };
                    } else {
                        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme4);
                        if (awemeRawAdLIZIZ7 != null && (adSearchOutflowStyleInfo2 = awemeRawAdLIZIZ7.getAdSearchOutflowStyleInfo()) != null && adSearchOutflowStyleInfo2.getButtonIcon() != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (adSearchOutflowStyleInfo3 = awemeRawAdLIZIZ4.getAdSearchOutflowStyleInfo()) != null && (buttonText2 = adSearchOutflowStyleInfo3.getButtonText()) != null && buttonText2.length() != 0) {
                            baseSearchBottomPresenter = new BaseSearchBottomPresenter(searchAdBottomBar3, aweme4) { // from class: X.0YU8
                                @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                                public final int LIZIZ() {
                                    return UnitUtils.dp2px(-48.0d);
                                }

                                @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                                public final void LJIIJ() {
                                    String microAppUrl;
                                    super.LJIIJ();
                                    AwemeRawAd awemeRawAd = this.LJI;
                                    if (awemeRawAd != null) {
                                        microAppUrl = awemeRawAd.getMicroAppUrl();
                                    } else {
                                        microAppUrl = null;
                                    }
                                    C1678590tfq.LIZJ(microAppUrl, "show");
                                }

                                @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                                public final void LJIIIIZZ() {
                                    UrlModel buttonIcon;
                                    AdSearchOutflowStyleInfo adSearchOutflowStyleInfo4;
                                    GenericDraweeHierarchy hierarchy;
                                    RoundingParams roundingParams = new RoundingParams();
                                    roundingParams.setRoundAsCircle(true);
                                    roundingParams.setBorderWidth(UnitUtils.dp2px(0.5d));
                                    roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LJ, R.color.__res_0x7f0600f2));
                                    SimpleDraweeView bottomBarIcon = this.LIZ.getBottomBarIcon();
                                    if (bottomBarIcon != null && (hierarchy = bottomBarIcon.getHierarchy()) != null) {
                                        hierarchy.setRoundingParams(roundingParams);
                                        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                                    }
                                    SimpleDraweeView bottomBarIcon2 = this.LIZ.getBottomBarIcon();
                                    AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                    if (awemeRawAdLIZIZ8 != null && (adSearchOutflowStyleInfo4 = awemeRawAdLIZIZ8.getAdSearchOutflowStyleInfo()) != null) {
                                        buttonIcon = adSearchOutflowStyleInfo4.getButtonIcon();
                                    } else {
                                        buttonIcon = null;
                                    }
                                    FrescoHelper.LIZJ(bottomBarIcon2, buttonIcon);
                                }

                                @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                                public final void LJIIL() {
                                    String microAppUrl;
                                    C1554520qRj c1554520qRjLIZ = C1550910qLu.LIZ(this.LIZIZ, "button");
                                    AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                    if (awemeRawAdLIZIZ8 != null) {
                                        microAppUrl = awemeRawAdLIZIZ8.getMicroAppUrl();
                                    } else {
                                        microAppUrl = null;
                                    }
                                    String strLIZ = C1678590tfq.LIZ(microAppUrl);
                                    if (strLIZ != null) {
                                        C1554530qRk c1554530qRk = c1554520qRjLIZ.LIZLLL;
                                        c1554530qRk.getClass();
                                        c1554530qRk.LIZ = strLIZ;
                                    }
                                    C1678590tfq.LIZJ(strLIZ, "click");
                                    ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIIJJI(c1554520qRjLIZ, this.LJ).execute();
                                    AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ);
                                    if (awemeRawAdLIZIZ9 != null) {
                                        C0YUT.LIZ(awemeRawAdLIZIZ9.getCreativeIdStr(), "button", awemeRawAdLIZIZ9.getLogExtra());
                                        C875460YFx.LIZ(awemeRawAdLIZIZ9);
                                    }
                                    EventBusWrapper.post(new C870250XyG(C877410YNk.LIZIZ(this.LIZIZ)));
                                }

                                @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                                public final void LJIILLIIL() {
                                    int i;
                                    SearchAdBottomBar searchAdBottomBar4 = this.LIZ;
                                    int iLIZ = C877350YNe.LIZ(this.LJIIJJI, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae);
                                    DmtTextView bottomBarText = searchAdBottomBar4.getBottomBarText();
                                    if (bottomBarText != null) {
                                        bottomBarText.setTextColor(iLIZ);
                                    }
                                    DmtTextView bottomBarTitle = searchAdBottomBar4.getBottomBarTitle();
                                    if (bottomBarTitle != null) {
                                        bottomBarTitle.setTextColor(iLIZ);
                                    }
                                    LJIIIIZZ();
                                    ImageView bottomBarArrow = searchAdBottomBar4.getBottomBarArrow();
                                    if (bottomBarArrow != null) {
                                        if (C877350YNe.LIZIZ(this.LJIIJJI)) {
                                            i = R.drawable.__res_0x7f081f8f;
                                        } else {
                                            i = R.drawable.__res_0x7f081f90;
                                        }
                                        bottomBarArrow.setImageResource(i);
                                    }
                                    searchAdBottomBar4.setBackgroundColor(LJFF());
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    AdSearchOutflowStyleInfo adSearchOutflowStyleInfo4;
                                    String buttonText3;
                                    DmtTextView bottomBarText;
                                    super(searchAdBottomBar3, aweme4);
                                    Intrinsics.checkNotNullParameter(searchAdBottomBar3, "searchAdBottomBar");
                                    Intrinsics.checkNotNullParameter(aweme4, "aweme");
                                    AwemeRawAd awemeRawAd = this.LJI;
                                    if (awemeRawAd != null && (adSearchOutflowStyleInfo4 = awemeRawAd.getAdSearchOutflowStyleInfo()) != null && (buttonText3 = adSearchOutflowStyleInfo4.getButtonText()) != null && (bottomBarText = searchAdBottomBar3.getBottomBarText()) != null) {
                                        bottomBarText.setText(buttonText3);
                                    }
                                }
                            };
                        } else {
                            AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme4);
                            if (awemeRawAdLIZIZ8 != null) {
                                type = awemeRawAdLIZIZ8.getType();
                            }
                            if (Intrinsics.areEqual(type, "live_appoint")) {
                                baseSearchBottomPresenter = new C0YUU(searchAdBottomBar3, aweme4);
                            } else {
                                AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme4);
                                if (awemeRawAdLIZIZ9 != null && awemeRawAdLIZIZ9.isAppAd()) {
                                    baseSearchBottomPresenter = new SearchBottomDownloadPresenter(searchAdBottomBar3, aweme4);
                                } else if (AwemeRawAdExtensions.LJIIIIZZ(aweme4)) {
                                    baseSearchBottomPresenter = new BaseSearchBottomPresenter(searchAdBottomBar3, aweme4) { // from class: X.0YU7
                                        @Override // com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter
                                        public final int LJ(boolean z3) {
                                            return R.drawable.__res_0x7f081f87;
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            SearchData searchAdData;
                                            List<AdQpons> adQpons;
                                            AdQpons adQpons2;
                                            String strLJ;
                                            super(searchAdBottomBar3, aweme4);
                                            Intrinsics.checkNotNullParameter(searchAdBottomBar3, "searchAdBottomBar");
                                            Intrinsics.checkNotNullParameter(aweme4, "aweme");
                                            DmtTextView bottomBarText = searchAdBottomBar3.getBottomBarText();
                                            if (bottomBarText != null) {
                                                AwemeRawAd awemeRawAd = this.LJI;
                                                bottomBarText.setText((awemeRawAd == null || (searchAdData = awemeRawAd.getSearchAdData()) == null || (adQpons = searchAdData.getAdQpons()) == null || (adQpons2 = (AdQpons) CollectionsKt___CollectionsKt.firstOrNull((List) adQpons)) == null || (strLJ = adQpons2.LJ()) == null) ? "" : strLJ);
                                            }
                                        }
                                    };
                                } else {
                                    baseSearchBottomPresenter = new BaseSearchBottomPresenter(searchAdBottomBar3, aweme4);
                                }
                            }
                        }
                    }
                    baseSearchBottomPresenter.LJ = context;
                }
                searchAdBottomBar3.l = baseSearchBottomPresenter;
                if (baseSearchBottomPresenter != null) {
                    baseSearchBottomPresenter.LIZLLL = searchAdBottomBar3.k;
                    baseSearchBottomPresenter.LIZJ = searchAdBottomBar3.f9208m;
                }
                if (aweme4 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
                    awemeRawAdLIZIZ3.getOutFlowButtonStyle();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YU6] */
    public SearchAdBottomBarManager(View view, View view2, ICommercializeFlowFeedCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = callback;
        this.LJIIJJI = new DownloadStatusChangeListener() { // from class: X.0YU6
            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onIdle() {
                AwemeRawAd awemeRawAdLIZIZ;
                String buttonText;
                SearchAdBottomBarManager searchAdBottomBarManager = this.a;
                searchAdBottomBarManager.LJIIJ = 0;
                Aweme aweme = searchAdBottomBarManager.LIZLLL;
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (buttonText = awemeRawAdLIZIZ.getButtonText()) != null) {
                    this.a.LJ(buttonText);
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFailed(DownloadShortInfo shortInfo) throws Resources.NotFoundException {
                String string;
                Context context;
                Resources resources;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                SearchAdBottomBarManager searchAdBottomBarManager = this.a;
                searchAdBottomBarManager.LJIIJ = 4;
                View view3 = searchAdBottomBarManager.LIZ;
                if (view3 != null && (context = view3.getContext()) != null && (resources = context.getResources()) != null) {
                    string = resources.getString(R.string.detail_download_restart);
                } else {
                    string = null;
                }
                searchAdBottomBarManager.LJ(string);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFinished(DownloadShortInfo shortInfo) throws Resources.NotFoundException {
                String string;
                Context context;
                Resources resources;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                SearchAdBottomBarManager searchAdBottomBarManager = this.a;
                searchAdBottomBarManager.LJIIJ = 5;
                View view3 = searchAdBottomBarManager.LIZ;
                if (view3 != null && (context = view3.getContext()) != null && (resources = context.getResources()) != null) {
                    string = resources.getString(R.string.detail_download_install);
                } else {
                    string = null;
                }
                searchAdBottomBarManager.LJ(string);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onInstalled(DownloadShortInfo shortInfo) throws Resources.NotFoundException {
                String string;
                Context context;
                Resources resources;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                SearchAdBottomBarManager searchAdBottomBarManager = this.a;
                searchAdBottomBarManager.LJIIJ = 6;
                View view3 = searchAdBottomBarManager.LIZ;
                if (view3 != null && (context = view3.getContext()) != null && (resources = context.getResources()) != null) {
                    string = resources.getString(R.string.detail_download_open);
                } else {
                    string = null;
                }
                searchAdBottomBarManager.LJ(string);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                this.a.LJIIJ = 1;
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadActive(DownloadShortInfo shortInfo, int i) throws Resources.NotFoundException {
                String string;
                Context context;
                Resources resources;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                SearchAdBottomBarManager searchAdBottomBarManager = this.a;
                searchAdBottomBarManager.LJIIJ = 2;
                View view3 = searchAdBottomBarManager.LIZ;
                if (view3 != null && (context = view3.getContext()) != null && (resources = context.getResources()) != null) {
                    string = resources.getString(R.string.__res_0x7f112641, Integer.valueOf(i));
                } else {
                    string = null;
                }
                searchAdBottomBarManager.LJ(string);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadPaused(DownloadShortInfo shortInfo, int i) throws Resources.NotFoundException {
                String string;
                Context context;
                Resources resources;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                SearchAdBottomBarManager searchAdBottomBarManager = this.a;
                searchAdBottomBarManager.LJIIJ = 3;
                View view3 = searchAdBottomBarManager.LIZ;
                if (view3 != null && (context = view3.getContext()) != null && (resources = context.getResources()) != null) {
                    string = resources.getString(R.string.detail_resume_download);
                } else {
                    string = null;
                }
                searchAdBottomBarManager.LJ(string);
            }
        };
    }
}
