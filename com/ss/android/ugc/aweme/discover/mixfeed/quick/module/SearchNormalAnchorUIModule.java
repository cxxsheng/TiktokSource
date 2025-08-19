package com.ss.android.ugc.aweme.discover.mixfeed.quick.module;

import X.AbstractC871810Y1w;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchNormalAnchorPoiStrongStylePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public final class SearchNormalAnchorUIModule extends QUIModule {
    public final View a;
    public final ViewGroup b;
    public final Aweme c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchNormalAnchorUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        NormalAnchorInfo normalAnchorInfo;
        NormalAnchorInfo normalAnchorInfo2;
        NormalAnchorInfo.AnchorStatus anchorStatus;
        Integer numIsNormalUI;
        SearchExtraStruct searchExtraStruct = this.c.getSearchExtraStruct();
        if (searchExtraStruct != null && (normalAnchorInfo2 = searchExtraStruct.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo2.getAnchorStatus()) != null && (numIsNormalUI = anchorStatus.isNormalUI()) != null && numIsNormalUI.intValue() == 1) {
            final View view = this.a;
            return new AbstractC871810Y1w(view) { // from class: X.0Y1v
                public SmartImageView c;
                public DuxTextView d;
                public View e;
                public DuxTextView f;

                @Override // X.AbstractC871810Y1w
                public final void V() {
                    this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ame);
                    this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ant);
                    this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.al9);
                    this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ans);
                }

                @Override // X.AbstractC871810Y1w
                public final void T() {
                    Aweme aweme;
                    SearchExtraStruct searchExtraStruct2;
                    NormalAnchorInfo normalAnchorInfo3;
                    C871780Y1t c871780Y1t;
                    Aweme aweme2;
                    SearchExtraStruct searchExtraStruct3;
                    NormalAnchorInfo normalAnchorInfo4;
                    NormalAnchorInfo.AnchorStatus anchorStatus2;
                    Integer numIsNormalUI2;
                    View view2;
                    Aweme aweme3;
                    SearchExtraStruct searchExtraStruct4;
                    NormalAnchorInfo normalAnchorInfo5;
                    NormalAnchorInfo.UiInfo uiInfo;
                    String title;
                    C871780Y1t c871780Y1t2 = this.b;
                    if (c871780Y1t2 != null && (aweme = c871780Y1t2.a) != null && (searchExtraStruct2 = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo3 = searchExtraStruct2.getNormalAnchorInfo()) != null && (c871780Y1t = this.b) != null && (aweme2 = c871780Y1t.a) != null && (searchExtraStruct3 = aweme2.getSearchExtraStruct()) != null && (normalAnchorInfo4 = searchExtraStruct3.getNormalAnchorInfo()) != null && (anchorStatus2 = normalAnchorInfo4.getAnchorStatus()) != null && (numIsNormalUI2 = anchorStatus2.isNormalUI()) != null && numIsNormalUI2.intValue() == 1) {
                        SmartImageView smartImageView = this.c;
                        if (smartImageView != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(normalAnchorInfo3.getIcon()));
                            lightenImageRequestBuilderLoad.callerId("SEARCH_GENERAL_ANCHOR");
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS16S0200000_2(this, smartImageView, 423));
                        }
                        DuxTextView duxTextView = this.d;
                        if (duxTextView != null) {
                            String titleTag = normalAnchorInfo3.getTitleTag();
                            if (titleTag != null && !StringsKt__StringsKt.isBlank(titleTag)) {
                                duxTextView.setText(normalAnchorInfo3.getTitleTag());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(this, duxTextView, 424));
                            } else {
                                duxTextView.setVisibility(8);
                            }
                        }
                        DuxTextView duxTextView2 = this.f;
                        if (duxTextView2 != null) {
                            String title2 = normalAnchorInfo3.getTitle();
                            if (title2 != null && !StringsKt__StringsKt.isBlank(title2)) {
                                duxTextView2.setText(normalAnchorInfo3.getTitle());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(this, duxTextView2, 425));
                            } else {
                                duxTextView2.setVisibility(8);
                            }
                        }
                        String titleTag2 = normalAnchorInfo3.getTitleTag();
                        if ((titleTag2 == null || StringsKt__StringsKt.isBlank(titleTag2) || (title = normalAnchorInfo3.getTitle()) == null || StringsKt__StringsKt.isBlank(title)) && (view2 = this.e) != null) {
                            view2.setVisibility(8);
                        }
                        C871780Y1t c871780Y1t3 = this.b;
                        if (c871780Y1t3 != null && (aweme3 = c871780Y1t3.a) != null && (searchExtraStruct4 = aweme3.getSearchExtraStruct()) != null && (normalAnchorInfo5 = searchExtraStruct4.getNormalAnchorInfo()) != null && (uiInfo = normalAnchorInfo5.getUiInfo()) != null) {
                            C0YN2.LJIIJ(getView(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, uiInfo.getMarkCornerRadius(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), true, true, true, true);
                            C1214150hak.LJI(getView(), uiInfo.getMarkLeftMargin());
                            String markLabelTextColor = uiInfo.getMarkLabelTextColor();
                            if (markLabelTextColor != null && markLabelTextColor.length() != 0) {
                                Intrinsics.checkNotNull(markLabelTextColor);
                                DuxTextView duxTextView3 = this.d;
                                if (duxTextView3 != null) {
                                    duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(markLabelTextColor));
                                }
                            }
                            String containerViewBackgroundColor = uiInfo.getContainerViewBackgroundColor();
                            if (containerViewBackgroundColor != null && containerViewBackgroundColor.length() != 0) {
                                Intrinsics.checkNotNull(containerViewBackgroundColor);
                                getView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(containerViewBackgroundColor));
                            }
                            String separateLineBackgroundColor = uiInfo.getSeparateLineBackgroundColor();
                            if (separateLineBackgroundColor != null && separateLineBackgroundColor.length() != 0) {
                                Intrinsics.checkNotNull(separateLineBackgroundColor);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.al9).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(separateLineBackgroundColor));
                            }
                            DuxTextView duxTextView4 = this.d;
                            if (duxTextView4 != null) {
                                C1214150hak.LJI(duxTextView4, uiInfo.getSpaceBetweenTagAndLocLabel());
                            }
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view);
                    Intrinsics.checkNotNullParameter(view, "itemView");
                }

                @Override // X.AbstractC871810Y1w
                public final void Y(Context context) {
                    Aweme aweme;
                    SearchExtraStruct searchExtraStruct2;
                    NormalAnchorInfo normalAnchorInfo3;
                    NormalAnchorInfo.AnchorStatus anchorStatus2;
                    Integer numIsNormalJump;
                    Intrinsics.checkNotNullParameter(context, "context");
                    C871780Y1t c871780Y1t = this.b;
                    Aweme aweme2 = null;
                    if (c871780Y1t != null && (aweme = c871780Y1t.a) != null && (searchExtraStruct2 = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo3 = searchExtraStruct2.getNormalAnchorInfo()) != null && (anchorStatus2 = normalAnchorInfo3.getAnchorStatus()) != null && (numIsNormalJump = anchorStatus2.isNormalJump()) != null && numIsNormalJump.intValue() == 1) {
                        if (Intrinsics.areEqual(normalAnchorInfo3.getAnchorCardName(), "xigua")) {
                            C1570370qrI c1570370qrILJII = CommercializeGlueService.LJJIFFI().LJII();
                            C871780Y1t c871780Y1t2 = this.b;
                            if (c871780Y1t2 != null) {
                                aweme2 = c871780Y1t2.a;
                            }
                            c1570370qrILJII.LJIJI(getView().getContext(), aweme2);
                            return;
                        }
                        super.Y(context);
                    }
                }
            };
        }
        SearchExtraStruct searchExtraStruct2 = this.c.getSearchExtraStruct();
        if (searchExtraStruct2 != null && (normalAnchorInfo = searchExtraStruct2.getNormalAnchorInfo()) != null && normalAnchorInfo.getUiStrongInfo() != null) {
            return new SearchNormalAnchorPoiStrongStylePresenter(this.a);
        }
        final View view2 = this.a;
        return new AbstractC871810Y1w(view2) { // from class: X.0Y1v
            public SmartImageView c;
            public DuxTextView d;
            public View e;
            public DuxTextView f;

            @Override // X.AbstractC871810Y1w
            public final void V() {
                this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ame);
                this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ant);
                this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.al9);
                this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ans);
            }

            @Override // X.AbstractC871810Y1w
            public final void T() {
                Aweme aweme;
                SearchExtraStruct searchExtraStruct22;
                NormalAnchorInfo normalAnchorInfo3;
                C871780Y1t c871780Y1t;
                Aweme aweme2;
                SearchExtraStruct searchExtraStruct3;
                NormalAnchorInfo normalAnchorInfo4;
                NormalAnchorInfo.AnchorStatus anchorStatus2;
                Integer numIsNormalUI2;
                View view22;
                Aweme aweme3;
                SearchExtraStruct searchExtraStruct4;
                NormalAnchorInfo normalAnchorInfo5;
                NormalAnchorInfo.UiInfo uiInfo;
                String title;
                C871780Y1t c871780Y1t2 = this.b;
                if (c871780Y1t2 != null && (aweme = c871780Y1t2.a) != null && (searchExtraStruct22 = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo3 = searchExtraStruct22.getNormalAnchorInfo()) != null && (c871780Y1t = this.b) != null && (aweme2 = c871780Y1t.a) != null && (searchExtraStruct3 = aweme2.getSearchExtraStruct()) != null && (normalAnchorInfo4 = searchExtraStruct3.getNormalAnchorInfo()) != null && (anchorStatus2 = normalAnchorInfo4.getAnchorStatus()) != null && (numIsNormalUI2 = anchorStatus2.isNormalUI()) != null && numIsNormalUI2.intValue() == 1) {
                    SmartImageView smartImageView = this.c;
                    if (smartImageView != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(normalAnchorInfo3.getIcon()));
                        lightenImageRequestBuilderLoad.callerId("SEARCH_GENERAL_ANCHOR");
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS16S0200000_2(this, smartImageView, 423));
                    }
                    DuxTextView duxTextView = this.d;
                    if (duxTextView != null) {
                        String titleTag = normalAnchorInfo3.getTitleTag();
                        if (titleTag != null && !StringsKt__StringsKt.isBlank(titleTag)) {
                            duxTextView.setText(normalAnchorInfo3.getTitleTag());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(this, duxTextView, 424));
                        } else {
                            duxTextView.setVisibility(8);
                        }
                    }
                    DuxTextView duxTextView2 = this.f;
                    if (duxTextView2 != null) {
                        String title2 = normalAnchorInfo3.getTitle();
                        if (title2 != null && !StringsKt__StringsKt.isBlank(title2)) {
                            duxTextView2.setText(normalAnchorInfo3.getTitle());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(this, duxTextView2, 425));
                        } else {
                            duxTextView2.setVisibility(8);
                        }
                    }
                    String titleTag2 = normalAnchorInfo3.getTitleTag();
                    if ((titleTag2 == null || StringsKt__StringsKt.isBlank(titleTag2) || (title = normalAnchorInfo3.getTitle()) == null || StringsKt__StringsKt.isBlank(title)) && (view22 = this.e) != null) {
                        view22.setVisibility(8);
                    }
                    C871780Y1t c871780Y1t3 = this.b;
                    if (c871780Y1t3 != null && (aweme3 = c871780Y1t3.a) != null && (searchExtraStruct4 = aweme3.getSearchExtraStruct()) != null && (normalAnchorInfo5 = searchExtraStruct4.getNormalAnchorInfo()) != null && (uiInfo = normalAnchorInfo5.getUiInfo()) != null) {
                        C0YN2.LJIIJ(getView(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, uiInfo.getMarkCornerRadius(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), true, true, true, true);
                        C1214150hak.LJI(getView(), uiInfo.getMarkLeftMargin());
                        String markLabelTextColor = uiInfo.getMarkLabelTextColor();
                        if (markLabelTextColor != null && markLabelTextColor.length() != 0) {
                            Intrinsics.checkNotNull(markLabelTextColor);
                            DuxTextView duxTextView3 = this.d;
                            if (duxTextView3 != null) {
                                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(markLabelTextColor));
                            }
                        }
                        String containerViewBackgroundColor = uiInfo.getContainerViewBackgroundColor();
                        if (containerViewBackgroundColor != null && containerViewBackgroundColor.length() != 0) {
                            Intrinsics.checkNotNull(containerViewBackgroundColor);
                            getView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(containerViewBackgroundColor));
                        }
                        String separateLineBackgroundColor = uiInfo.getSeparateLineBackgroundColor();
                        if (separateLineBackgroundColor != null && separateLineBackgroundColor.length() != 0) {
                            Intrinsics.checkNotNull(separateLineBackgroundColor);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.al9).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(separateLineBackgroundColor));
                        }
                        DuxTextView duxTextView4 = this.d;
                        if (duxTextView4 != null) {
                            C1214150hak.LJI(duxTextView4, uiInfo.getSpaceBetweenTagAndLocLabel());
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view2);
                Intrinsics.checkNotNullParameter(view2, "itemView");
            }

            @Override // X.AbstractC871810Y1w
            public final void Y(Context context) {
                Aweme aweme;
                SearchExtraStruct searchExtraStruct22;
                NormalAnchorInfo normalAnchorInfo3;
                NormalAnchorInfo.AnchorStatus anchorStatus2;
                Integer numIsNormalJump;
                Intrinsics.checkNotNullParameter(context, "context");
                C871780Y1t c871780Y1t = this.b;
                Aweme aweme2 = null;
                if (c871780Y1t != null && (aweme = c871780Y1t.a) != null && (searchExtraStruct22 = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo3 = searchExtraStruct22.getNormalAnchorInfo()) != null && (anchorStatus2 = normalAnchorInfo3.getAnchorStatus()) != null && (numIsNormalJump = anchorStatus2.isNormalJump()) != null && numIsNormalJump.intValue() == 1) {
                    if (Intrinsics.areEqual(normalAnchorInfo3.getAnchorCardName(), "xigua")) {
                        C1570370qrI c1570370qrILJII = CommercializeGlueService.LJJIFFI().LJII();
                        C871780Y1t c871780Y1t2 = this.b;
                        if (c871780Y1t2 != null) {
                            aweme2 = c871780Y1t2.a;
                        }
                        c1570370qrILJII.LJIJI(getView().getContext(), aweme2);
                        return;
                    }
                    super.Y(context);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        NormalAnchorInfo normalAnchorInfo;
        Integer numValueOf;
        NormalAnchorInfo normalAnchorInfo2;
        NormalAnchorInfo.AnchorStatus anchorStatus;
        Integer numIsNormalUI;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        SearchExtraStruct searchExtraStruct = this.c.getSearchExtraStruct();
        if (searchExtraStruct != null && (normalAnchorInfo2 = searchExtraStruct.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo2.getAnchorStatus()) != null && (numIsNormalUI = anchorStatus.isNormalUI()) != null && numIsNormalUI.intValue() == 1) {
            if (SearchUiQualityNativeCardExperiment.LIZ()) {
                i = R.layout.__res_0x7f0d318e;
            } else {
                i = R.layout.__res_0x7f0d318d;
            }
            View viewInflate = LayoutInflater.from(context).inflate(Integer.valueOf(i).intValue(), this.b);
            Intrinsics.checkNotNull(viewInflate);
            return viewInflate;
        }
        SearchExtraStruct searchExtraStruct2 = this.c.getSearchExtraStruct();
        if (searchExtraStruct2 != null && (normalAnchorInfo = searchExtraStruct2.getNormalAnchorInfo()) != null && normalAnchorInfo.getUiStrongInfo() != null) {
            if (SearchUiQualityNativeCardExperiment.LIZ()) {
                numValueOf = Integer.valueOf(R.layout.__res_0x7f0d3190);
            } else {
                numValueOf = Integer.valueOf(R.layout.__res_0x7f0d318f);
            }
            View viewInflate2 = LayoutInflater.from(context).inflate(numValueOf.intValue(), this.b);
            Intrinsics.checkNotNull(viewInflate2);
            return viewInflate2;
        }
        return new View(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchNormalAnchorUIModule(View itemView, ViewGroup container, Aweme aweme) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = itemView;
        this.b = container;
        this.c = aweme;
    }
}
