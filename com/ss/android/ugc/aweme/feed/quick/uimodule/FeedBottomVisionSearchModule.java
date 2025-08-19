package com.ss.android.ugc.aweme.feed.quick.uimodule;

import O.O;
import X.C1347650l44;
import X.C1349370l6q;
import X.C1699130uCy;
import X.C16DV;
import X.C21577819Px;
import X.C21621719cq;
import X.C3100011z;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.VisionSearch;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVisionSearchEntrancePresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.utils.RelatedLiveBarLargeFontAdaptConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class FeedBottomVisionSearchModule extends FeedBottomBaseModule {
    public Context d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomVisionSearchModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.GUEST_STATE;
    }

    public FeedBottomVisionSearchModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.RELATED_LIVE.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJI;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new QGroupPresenter() { // from class: X.0Uux
            {
                add(new FeedKtAsyncPresenter() { // from class: X.0l3f
                    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
                    public final void LJJJIL(View view, QModel qModel) {
                        boolean z;
                        VisionSearch visionSearch;
                        Integer numValueOf;
                        String string;
                        final String uri;
                        final SmartImageView smartImageView;
                        Intrinsics.checkNotNullParameter(view, "view");
                        int intValue = ABManager.getInstance().getIntValue(true, "visual_search_entry", 31744, 1);
                        if (intValue != 2 && intValue != 4) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            getQuery().LJIIJ(R.id._4vh_res_0x7f0ac80c).LJIILIIL(R.drawable.__res_0x7f08747d);
                        } else {
                            getQuery().LJIIJ(R.id._4vh_res_0x7f0ac80c).LJIILIIL(R.drawable.__res_0x7f08747c);
                        }
                        Aweme awemeLJJIJLIJ = LJJIJLIJ();
                        if (awemeLJJIJLIJ == null || (visionSearch = awemeLJJIJLIJ.getVisionSearch()) == null) {
                            visionSearch = new VisionSearch();
                        }
                        UrlModel iconUrl = visionSearch.getIconUrl();
                        if (iconUrl != null && (uri = iconUrl.getUri()) != null && (smartImageView = (SmartImageView) getQuery().LJIIJ(R.id._4vk_res_0x7f0ac80f).LJJIJL()) != null) {
                            TimonTransmit.android_view_View_post(smartImageView, new Runnable() { // from class: X.03nP
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(uri));
                                    lightenImageRequestBuilderLIZJ.into(smartImageView);
                                    lightenImageRequestBuilderLIZJ.resize(smartImageView.getWidth(), smartImageView.getHeight());
                                    lightenImageRequestBuilderLIZJ.callerId("VisionSearchTitleView");
                                    lightenImageRequestBuilderLIZJ.display();
                                }
                            });
                        }
                        try {
                            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(visionSearch.getTextColor()));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee190", "oasbi", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            numValueOf = null;
                        }
                        String title = visionSearch.getTitle();
                        if (title != null && title.length() != 0) {
                            string = visionSearch.getTitle();
                        } else {
                            string = getQContext().context().getString(R.string.__res_0x7f115e46);
                        }
                        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.title);
                        String strC = "";
                        if (string == null) {
                            string = "";
                        }
                        asyncQueryLJIIJ.LJJIII(string);
                        if (numValueOf != null) {
                            getQuery().LJIIJ(R.id.title).LJJIIJ(numValueOf.intValue());
                        }
                        String subTitle = visionSearch.getSubTitle();
                        if (subTitle != null && subTitle.length() != 0) {
                            strC = O.C(" | ", visionSearch.getSubTitle());
                        }
                        getQuery().LJIIJ(R.id.uvg).LJJIII(strC);
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            getQuery().LJIIJ(R.id.uvg).LJJIIJ(iIntValue);
                            getQuery().LJIIJ(R.id._4vh_res_0x7f0ac80c).LJI(iIntValue);
                        }
                        C21620319cc c21620319cc = C21620319cc.LIZIZ;
                        if (c21620319cc.LIZJ().LIZLLL() != null) {
                            getQuery().LJIIJ(R.id.title).LJJIJ(r9.LIZIZ, 1);
                            getQuery().LJIIJ(R.id.uvg).LJJIJ(r9.LIZJ, 1);
                            View viewLJJIJL = getQuery().LJIIJ(R.id._4vh_res_0x7f0ac80c).LJJIJL();
                            if (viewLJJIJL != null) {
                                ViewGroup.LayoutParams layoutParams = viewLJJIJL.getLayoutParams();
                                Context context = viewLJJIJL.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                layoutParams.width = (int) UIUtils.dip2Px(context, r9.LIZLLL);
                                ViewGroup.LayoutParams layoutParams2 = viewLJJIJL.getLayoutParams();
                                Context context2 = viewLJJIJL.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                layoutParams2.height = (int) UIUtils.dip2Px(context2, r9.LIZLLL);
                            }
                            View viewLJJIJL2 = getQuery().LJIIJ(R.id._4vk_res_0x7f0ac80f).LJJIJL();
                            if (viewLJJIJL2 != null) {
                                ViewGroup.LayoutParams layoutParams3 = viewLJJIJL2.getLayoutParams();
                                Context context3 = viewLJJIJL2.getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                layoutParams3.width = (int) UIUtils.dip2Px(context3, r9.LIZ);
                                ViewGroup.LayoutParams layoutParams4 = viewLJJIJL2.getLayoutParams();
                                Context context4 = viewLJJIJL2.getContext();
                                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                layoutParams4.height = (int) UIUtils.dip2Px(context4, r9.LIZ);
                                return;
                            }
                            return;
                        }
                        Lazy lazy = RelatedLiveBarLargeFontAdaptConfig.LIZ;
                        if (!c21620319cc.LIZ() || !((Boolean) RelatedLiveBarLargeFontAdaptConfig.LIZ.getValue()).booleanValue()) {
                            return;
                        }
                        int i = C2173308Wq.LIZ[c21620319cc.LIZIZ().ordinal()];
                        if (i != 1) {
                            if (i != 2 && i != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            getQuery().LJIIJ(R.id.title).LJJIJ(15.0f, 1);
                            getQuery().LJIIJ(R.id.uvg).LJJIJ(15.0f, 1);
                            View viewLJJIJL3 = getQuery().LJIIJ(R.id._4vh_res_0x7f0ac80c).LJJIJL();
                            if (viewLJJIJL3 != null) {
                                ViewGroup.LayoutParams layoutParams5 = viewLJJIJL3.getLayoutParams();
                                Context context5 = viewLJJIJL3.getContext();
                                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                                layoutParams5.width = (int) UIUtils.dip2Px(context5, 14.0f);
                                ViewGroup.LayoutParams layoutParams6 = viewLJJIJL3.getLayoutParams();
                                Context context6 = viewLJJIJL3.getContext();
                                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                                layoutParams6.height = (int) UIUtils.dip2Px(context6, 14.0f);
                            }
                            View viewLJJIJL4 = getQuery().LJIIJ(R.id._4vk_res_0x7f0ac80f).LJJIJL();
                            if (viewLJJIJL4 == null) {
                                return;
                            }
                            ViewGroup.LayoutParams layoutParams7 = viewLJJIJL4.getLayoutParams();
                            Context context7 = viewLJJIJL4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                            layoutParams7.width = (int) UIUtils.dip2Px(context7, 23.0f);
                            ViewGroup.LayoutParams layoutParams8 = viewLJJIJL4.getLayoutParams();
                            Context context8 = viewLJJIJL4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                            layoutParams8.height = (int) UIUtils.dip2Px(context8, 23.0f);
                            return;
                        }
                        getQuery().LJIIJ(R.id.title).LJJIJ(13.0f, 1);
                        getQuery().LJIIJ(R.id.uvg).LJJIJ(13.0f, 1);
                        View viewLJJIJL5 = getQuery().LJIIJ(R.id._4vh_res_0x7f0ac80c).LJJIJL();
                        if (viewLJJIJL5 != null) {
                            ViewGroup.LayoutParams layoutParams9 = viewLJJIJL5.getLayoutParams();
                            Context context9 = viewLJJIJL5.getContext();
                            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                            layoutParams9.width = (int) UIUtils.dip2Px(context9, 12.0f);
                            ViewGroup.LayoutParams layoutParams10 = viewLJJIJL5.getLayoutParams();
                            Context context10 = viewLJJIJL5.getContext();
                            Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                            layoutParams10.height = (int) UIUtils.dip2Px(context10, 12.0f);
                        }
                        View viewLJJIJL6 = getQuery().LJIIJ(R.id._4vk_res_0x7f0ac80f).LJJIJL();
                        if (viewLJJIJL6 == null) {
                            return;
                        }
                        ViewGroup.LayoutParams layoutParams11 = viewLJJIJL6.getLayoutParams();
                        Context context11 = viewLJJIJL6.getContext();
                        Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                        layoutParams11.width = (int) UIUtils.dip2Px(context11, 20.0f);
                        ViewGroup.LayoutParams layoutParams12 = viewLJJIJL6.getLayoutParams();
                        Context context12 = viewLJJIJL6.getContext();
                        Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                        layoutParams12.height = (int) UIUtils.dip2Px(context12, 20.0f);
                    }
                });
                add(new FeedBottomVisionSearchEntrancePresenter());
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.d = context;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d214d);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        boolean z;
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        String eventType2 = params.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
        boolean z2 = true;
        if (Intrinsics.areEqual(eventType2, "homepage_hot") && C1349370l6q.LIZLLL().LJ(params.getAweme())) {
            z = true;
        } else {
            z = false;
        }
        C16DV c16dv = C16DV.LIZ;
        Aweme aweme2 = params.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
        String eventType3 = params.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType3, "getEventType(...)");
        Context context = this.d;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        c16dv.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (!aweme2.isAd()) {
            C1347650l44.LIZ.getClass();
            if (!C1347650l44.LIZLLL(aweme2, eventType3) && !C16DV.LJI(aweme2) && !C16DV.LIZLLL(context, aweme2, false, eventType3) && !C16DV.LJ(context, aweme2, false) && ((C1349370l6q.LIZIZ().LJIILJJIL(context) || TextUtils.equals(eventType3, "discovery_hot_search_video") || TextUtils.equals(eventType3, "hot_search_video_board") || !aweme2.isHotSearchAweme()) && ((C1349370l6q.LIZIZ().LJIILJJIL(context) || !aweme2.isHotVideoAweme()) && (((listLIZ = C3100011z.LIZ()) == null || !CollectionsKt___CollectionsKt.contains(listLIZ, aweme2.getAid())) && ((!TextUtils.equals(eventType3, "homepage_hot") || aweme2.getBannerTip() == null || aweme2.getBannerTip().getBannerType() != 1 || C21621719cq.LJJI(aweme2)) && !C1699130uCy.LJJIFFI(aweme2, eventType3)))))) {
                z2 = false;
            }
        }
        if (z && !z2) {
            return 0;
        }
        return 8;
    }
}
