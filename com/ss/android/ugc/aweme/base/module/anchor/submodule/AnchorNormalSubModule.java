package com.ss.android.ugc.aweme.base.module.anchor.submodule;

import X.AbstractC871750Y1q;
import X.C0Y1T;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public final class AnchorNormalSubModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AnchorNormalSubModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.ANCHOR_NORMAL_SUB_MODULE;
    }

    public AnchorNormalSubModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC871750Y1q() { // from class: X.0Y1u
            public SmartImageView k;
            public DuxTextView l;

            /* renamed from: m, reason: collision with root package name */
            public View f2496m;
            public DuxTextView n;

            @Override // X.AbstractC871750Y1q
            public final void e0() {
                this.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ame);
                this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ant);
                this.f2496m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.al9);
                this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ans);
            }

            @Override // X.AbstractC871750Y1q
            public final void c0() {
                Aweme aweme;
                SearchExtraStruct searchExtraStruct;
                NormalAnchorInfo normalAnchorInfo;
                C871780Y1t c871780Y1t;
                Aweme aweme2;
                SearchExtraStruct searchExtraStruct2;
                NormalAnchorInfo normalAnchorInfo2;
                NormalAnchorInfo.AnchorStatus anchorStatus;
                Integer numIsNormalUI;
                View view;
                Aweme aweme3;
                SearchExtraStruct searchExtraStruct3;
                NormalAnchorInfo normalAnchorInfo3;
                NormalAnchorInfo.UiInfo uiInfo;
                String title;
                C871780Y1t c871780Y1t2 = this.i;
                if (c871780Y1t2 != null && (aweme = c871780Y1t2.a) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null && (c871780Y1t = this.i) != null && (aweme2 = c871780Y1t.a) != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null && (normalAnchorInfo2 = searchExtraStruct2.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo2.getAnchorStatus()) != null && (numIsNormalUI = anchorStatus.isNormalUI()) != null && numIsNormalUI.intValue() == 1) {
                    SmartImageView smartImageView = this.k;
                    if (smartImageView != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(normalAnchorInfo.getIcon()));
                        lightenImageRequestBuilderLoad.callerId(this.a);
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS16S0200000_2(this, smartImageView, 320));
                    }
                    DuxTextView duxTextView = this.l;
                    if (duxTextView != null) {
                        String titleTag = normalAnchorInfo.getTitleTag();
                        if (titleTag != null && !StringsKt__StringsKt.isBlank(titleTag)) {
                            duxTextView.setText(normalAnchorInfo.getTitleTag());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(this, duxTextView, 321));
                        } else {
                            duxTextView.setVisibility(8);
                        }
                    }
                    DuxTextView duxTextView2 = this.n;
                    if (duxTextView2 != null) {
                        String title2 = normalAnchorInfo.getTitle();
                        if (title2 != null && !StringsKt__StringsKt.isBlank(title2)) {
                            duxTextView2.setText(normalAnchorInfo.getTitle());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(this, duxTextView2, 322));
                        } else {
                            duxTextView2.setVisibility(8);
                        }
                    }
                    String titleTag2 = normalAnchorInfo.getTitleTag();
                    if ((titleTag2 == null || StringsKt__StringsKt.isBlank(titleTag2) || (title = normalAnchorInfo.getTitle()) == null || StringsKt__StringsKt.isBlank(title)) && (view = this.f2496m) != null) {
                        view.setVisibility(8);
                    }
                    C871780Y1t c871780Y1t3 = this.i;
                    if (c871780Y1t3 != null && (aweme3 = c871780Y1t3.a) != null && (searchExtraStruct3 = aweme3.getSearchExtraStruct()) != null && (normalAnchorInfo3 = searchExtraStruct3.getNormalAnchorInfo()) != null && (uiInfo = normalAnchorInfo3.getUiInfo()) != null) {
                        C0YN2.LJIIJ(getView(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, uiInfo.getMarkCornerRadius(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), true, true, true, true);
                        C1214150hak.LJI(getView(), uiInfo.getMarkLeftMargin());
                        DuxTextView duxTextView3 = this.l;
                        if (duxTextView3 != null) {
                            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(uiInfo.getMarkLabelTextColor()));
                        }
                        DuxTextView duxTextView4 = this.n;
                        if (duxTextView4 != null) {
                            duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(uiInfo.getMarkLabelTextColor()));
                        }
                        getView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(uiInfo.getContainerViewBackgroundColor()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.al9).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(uiInfo.getSeparateLineBackgroundColor()));
                        DuxTextView duxTextView5 = this.l;
                        if (duxTextView5 != null) {
                            C1214150hak.LJI(duxTextView5, uiInfo.getSpaceBetweenTagAndLocLabel());
                        }
                    }
                }
            }

            @Override // X.AbstractC871750Y1q
            public final void k0(Context context) {
                Aweme aweme;
                SearchExtraStruct searchExtraStruct;
                NormalAnchorInfo normalAnchorInfo;
                NormalAnchorInfo.AnchorStatus anchorStatus;
                Integer numIsNormalJump;
                Intrinsics.checkNotNullParameter(context, "context");
                C871780Y1t c871780Y1t = this.i;
                Aweme aweme2 = null;
                if (c871780Y1t != null && (aweme = c871780Y1t.a) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo.getAnchorStatus()) != null && (numIsNormalJump = anchorStatus.isNormalJump()) != null && numIsNormalJump.intValue() == 1) {
                    if (Intrinsics.areEqual(normalAnchorInfo.getAnchorCardName(), "xigua")) {
                        C1570370qrI c1570370qrILJII = CommercializeGlueService.LJJIFFI().LJII();
                        C871780Y1t c871780Y1t2 = this.i;
                        if (c871780Y1t2 != null) {
                            aweme2 = c871780Y1t2.a;
                        }
                        c1570370qrILJII.LJIJI(getView().getContext(), aweme2);
                        return;
                    }
                    super.k0(context);
                }
            }
        };
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.NORMAL_SUB_ANCHOR.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        NormalAnchorInfo.AnchorStatus anchorStatus;
        Integer numIsNormalUI;
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) == null || (anchorStatus = normalAnchorInfo.getAnchorStatus()) == null || (numIsNormalUI = anchorStatus.isNormalUI()) == null || numIsNormalUI.intValue() != 1 || C0Y1T.LJFF(aweme)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (SearchUiQualityNativeCardExperiment.LIZ()) {
            i = R.layout.__res_0x7f0d318e;
        } else {
            i = R.layout.__res_0x7f0d318d;
        }
        return LJIIZILJ(context, viewGroup, i);
    }
}
