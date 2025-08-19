package com.ss.android.ugc.aweme.ad.feed.aigc;

import X.C0LN9;
import X.C0LNA;
import X.C1031830cqg;
import X.C146D;
import X.C19818112Zc;
import X.C19MK;
import X.C21403518ik;
import X.C21629519e6;
import X.C815150Vra;
import X.InterfaceC944310aZW;
import Y.ACListenerS22S0300000_21;
import Y.ACListenerS34S0200000_21;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.AdComponentBigFontExp4;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.commercialize.service.AdLargeFontServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeRiskModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class AdFeedAigcComponent extends BaseAdFeedComponent {
    public final Lazy A;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AIGC;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        LJJLIIIJJIZ().setVisibility(8);
    }

    public final LinearLayout LJJLIIIJJIZ() {
        Object value = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final boolean LJJLIIIJL() {
        boolean z;
        boolean z2;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isHardAd()) {
            z = true;
        } else {
            z = false;
        }
        if (C21403518ik.LIZ(AwemeRawAdExtensions.LIZIZ(this.a.getAweme())) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!AdComponentBigFontExp4.LIZ() || !z || !z2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRiskModel awemeRiskModel;
        boolean z;
        String hintIconUrl;
        AwemeRawAd awemeRawAdLIZIZ2;
        super.LJJJJJL();
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.a.getAweme();
        Object hintText = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
        c19818112ZcLJ.LIZLLL("compliance", "refer");
        Aweme aweme2 = this.a.getAweme();
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
        if (awemeRawAdLIZIZ3 == null || (awemeRiskModel = awemeRawAdLIZIZ3.getRiskInfos()) == null) {
            if (aweme2 != null) {
                awemeRiskModel = aweme2.getAwemeRiskModel();
            } else {
                awemeRiskModel = null;
            }
        }
        if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.isAigc() > 0) {
            Aweme aweme3 = this.a.getAweme();
            if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                hintText = Integer.valueOf(awemeRawAdLIZIZ2.isAigc());
            }
            c19818112ZcLJ.LIZJ(hintText, "AIGC_type");
        } else {
            if (awemeRiskModel != null && awemeRiskModel.isWarn()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c19818112ZcLJ.LIZJ(ProfileManager.VERSION, "data_type");
                c19818112ZcLJ.LIZJ(Integer.valueOf(awemeRiskModel.getType()), "type");
                c19818112ZcLJ.LIZJ(awemeRiskModel.getContent(), "ad_wanring_text");
            } else if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getAdHintData() != null) {
                AdHintData adHintData = awemeRawAdLIZIZ3.getAdHintData();
                if (adHintData != null && (hintIconUrl = adHintData.getHintIconUrl()) != null && hintIconUrl.length() != 0) {
                    c19818112ZcLJ.LIZJ("4", "data_type");
                } else {
                    c19818112ZcLJ.LIZJ("2", "data_type");
                }
                AdHintData adHintData2 = awemeRawAdLIZIZ3.getAdHintData();
                if (adHintData2 != null) {
                    hintText = adHintData2.getHintText();
                }
                c19818112ZcLJ.LIZJ(hintText, "ad_wanring_text");
            } else if (!TextUtils.isEmpty(FeedDetailAdSetting.LIZ().LIZIZ())) {
                C0LNA c0lna = C0LN9.LIZ;
                String eventType = this.a.getEventType();
                c0lna.getClass();
                if (C0LNA.LIZ(eventType)) {
                    c19818112ZcLJ.LIZJ("3", "data_type");
                }
            }
        }
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        String aigcTag;
        AwemeRiskModel riskInfos;
        AwemeRawAd awemeRawAdLIZIZ;
        AdHintData adHintData;
        String content;
        AwemeRiskModel awemeRiskModel;
        AwemeRawAd awemeRawAd;
        AwemeRiskModel riskInfos2;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRiskModel riskInfos3;
        String aigcTag2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        super.LJJIJLIJ();
        AwemeRiskModel awemeRiskModel2 = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJLIIIJJIZ(), null);
        LJJLIIIJJIZ().setClickable(false);
        LinearLayout linearLayoutLJJLIIIJJIZ = LJJLIIIJJIZ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJJLIIIJJIZ, R.id.ngi);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJJLIIIJJIZ, R.id._269_res_0x7f0abd47);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJJLIIIJJIZ, R.id._48i_res_0x7f0aca1d);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id.na_);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id._2wo_res_0x7f0abb9d);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id.f_z_res_0x7f0a2cd6);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060097));
        dmtTextView.setMaxLines(2);
        if (CommonAdUtilsKt.LIZLLL() > 1.0f) {
            textView.setTextSize(1, 12.0f);
            dmtTextView.setTextSize(1, 12.0f);
        } else {
            textView.setTextSize(2, 12.0f);
            dmtTextView.setTextSize(2, 12.0f);
        }
        dmtTextView.setAlpha(1.0f);
        textView.setAlpha(1.0f);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        LJJLIIIJLJLI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 0.5d, 10.0d);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        LJJLIIIJLJLI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 16.0d, 16.0d);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        LJJLIIIJLJLI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 16.0d, 16.0d);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        LJJLIIIJLJLI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 12.0d, 12.0d);
        ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(UnitUtils.dp2px(5.0d));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.rightMargin = UnitUtils.dp2px(0.0d);
        marginLayoutParams2.leftMargin = UnitUtils.dp2px(0.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams2);
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            aigcTag = awemeRawAdLIZIZ4.getAigcTag();
        } else {
            aigcTag = null;
        }
        if (!TextUtils.isEmpty(aigcTag)) {
            LJJLIIIJJIZ().setVisibility(0);
            LJJLIIIJJIZ().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJJLIIIJJIZ().getResources(), R.color.transparent));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id._269_res_0x7f0abd47);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (aigcTag2 = awemeRawAdLIZIZ3.getAigcTag()) == null) {
                aigcTag2 = "";
            }
            textView2.setText(aigcTag2);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.__res_0x7f060095));
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id.ngi);
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f081415);
            ViewGroup.LayoutParams layoutParams3 = simpleDraweeView.getLayoutParams();
            int iDip2Px = (int) UIUtils.dip2Px(this.a.getContext(), 16.0f);
            layoutParams3.width = iDip2Px;
            layoutParams3.height = iDip2Px;
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                int iDp2px = UnitUtils.dp2px(-2.0d);
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.leftMargin = iDp2px;
                marginLayoutParams3.rightMargin = iDp2px;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams3);
            if (CommonAdUtilsKt.LIZLLL() > 1.0f) {
                C1031830cqg.LIZJ(textView2, 1.15f);
                Intrinsics.checkNotNull(simpleDraweeView);
                C1031830cqg.LIZ(1.15f, simpleDraweeView);
                return;
            }
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ5 != null) {
            riskInfos = awemeRawAdLIZIZ5.getRiskInfos();
        } else {
            riskInfos = null;
        }
        if (riskInfos != null && (awemeRawAd = CommonAdDataBaseUtils.getAwemeRawAd(aweme)) != null && (riskInfos2 = awemeRawAd.getRiskInfos()) != null && riskInfos2.isWarn()) {
            if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (riskInfos3 = awemeRawAdLIZIZ2.getRiskInfos()) == null) {
                return;
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id._269_res_0x7f0abd47);
            textView3.setMaxLines(1);
            textView3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView3.getContext(), R.color.SDQuaternary));
            LJJLIIIJJIZ().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJLIIIJJIZ().getContext(), R.color.SDQuaternary));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJLIIIJJIZ(), null);
            LJJLIIIJJIZ().setVisibility(0);
            String content2 = riskInfos3.getContent();
            if (content2 == null) {
                content2 = "";
            }
            textView3.setText(content2);
            C815150Vra.LIZ(riskInfos3, LJJLIIIJJIZ());
            return;
        }
        LinearLayout linearLayoutLJJLIIIJJIZ2 = LJJLIIIJJIZ();
        if (linearLayoutLJJLIIIJJIZ2 == null) {
            return;
        }
        linearLayoutLJJLIIIJJIZ2.setVisibility(8);
        final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id.ngi);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJJLIIIJJIZ2, R.id._269_res_0x7f0abd47);
        final SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id.na_);
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id._2wo_res_0x7f0abb9d);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIJJIZ(), R.id.f_z_res_0x7f0a2cd6);
        textView4.setMaxLines(1);
        textView4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView4.getContext(), R.color.SDQuaternary));
        linearLayoutLJJLIIIJJIZ2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayoutLJJLIIIJJIZ2.getContext(), R.color.SDQuaternary));
        if (C21629519e6.LJJLL(aweme)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLJJLIIIJJIZ2, null);
            linearLayoutLJJLIIIJJIZ2.setVisibility(0);
            if (aweme == null || (awemeRiskModel = aweme.getAwemeRiskModel()) == null || (content = awemeRiskModel.getContent()) == null) {
                content = "";
            }
            textView4.setText(content);
            if (aweme != null) {
                awemeRiskModel2 = aweme.getAwemeRiskModel();
            }
            C815150Vra.LIZ(awemeRiskModel2, linearLayoutLJJLIIIJJIZ2);
            return;
        }
        C19MK c19mkLIZ = FeedDetailAdSetting.LIZ();
        if (!TextUtils.isEmpty(c19mkLIZ.LIZIZ())) {
            C0LNA c0lna = C0LN9.LIZ;
            String eventType = this.a.getEventType();
            c0lna.getClass();
            if (C0LNA.LIZ(eventType)) {
                String strLIZIZ = c19mkLIZ.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                textView4.setText(strLIZIZ);
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.__res_0x7f060095));
                if (c19mkLIZ.LJ() == 0) {
                    smartImageView.setImageResource(R.drawable.__res_0x7f0813dc);
                    ViewGroup.LayoutParams layoutParams4 = smartImageView.getLayoutParams();
                    if (CommonAdUtilsKt.LIZLLL() > 1.0f && !LJJLIIIJL()) {
                        layoutParams4.width = UnitUtils.dp2px(118.0d);
                        layoutParams4.height = UnitUtils.dp2px(17.5d);
                    } else {
                        layoutParams4.width = UnitUtils.dp2px(105.0d);
                        layoutParams4.height = UnitUtils.dp2px(16.0d);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLJJLIIIJJIZ2, new ACListenerS34S0200000_21(aweme, this, 0));
                } else {
                    smartImageView.setImageResource(R.drawable.__res_0x7f081437);
                    if (CommonAdUtilsKt.LIZLLL() > 1.0f) {
                        Intrinsics.checkNotNull(smartImageView);
                        C1031830cqg.LIZ(1.15f, smartImageView);
                    }
                }
                linearLayoutLJJLIIIJJIZ2.setVisibility(0);
                if (CommonAdUtilsKt.LIZLLL() <= 1.0f) {
                    return;
                }
                if (LJJLIIIJL()) {
                    Intrinsics.checkNotNull(textView4);
                    C1031830cqg.LIZJ(textView4, AdLargeFontServiceImpl.LIZIZ().LIZ());
                    return;
                } else {
                    Intrinsics.checkNotNull(textView4);
                    C1031830cqg.LIZJ(textView4, 1.15f);
                    return;
                }
            }
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adHintData = awemeRawAdLIZIZ.getAdHintData()) != null) {
            String hintText = adHintData.getHintText();
            if (hintText == null) {
                hintText = "";
            }
            String hintIconUrl = adHintData.getHintIconUrl();
            if (hintIconUrl != null && hintIconUrl.length() != 0) {
                Lighten.load((Object) adHintData.getHintIconUrl()).loadBitmap(new DummyImageLoadListener() { // from class: X.08ZD
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(final Bitmap bitmap) {
                        if (bitmap != null && bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
                            final ViewGroup.LayoutParams layoutParams5 = smartImageView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            layoutParams5.width = (int) ((layoutParams5.height * bitmap.getWidth()) / bitmap.getHeight());
                            final SmartImageView smartImageView3 = smartImageView;
                            TimonTransmit.android_view_View_post(smartImageView3, new Runnable() { // from class: X.08ZE
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams5);
                                    smartImageView3.setImageBitmap(bitmap);
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        smartImageView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        smartImageView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        smartImageView.setImageResource(R.drawable.__res_0x7f081287);
                    }
                });
            } else {
                smartImageView.setActualImageResource(R.drawable.__res_0x7f081415);
            }
            if (StringExtKt.isNotNullOrEmpty(adHintData.getSubHintIconUrl())) {
                smartImageView2.setVisibility(0);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                Lighten.load((Object) adHintData.getSubHintIconUrl()).loadBitmap(new DummyImageLoadListener() { // from class: X.08ZL
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(final Bitmap bitmap) {
                        if (bitmap != null && bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
                            final ViewGroup.LayoutParams layoutParams5 = smartImageView2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            layoutParams5.width = (int) ((layoutParams5.height * bitmap.getWidth()) / bitmap.getHeight());
                            final SmartImageView smartImageView3 = smartImageView2;
                            TimonTransmit.android_view_View_post(smartImageView3, new Runnable() { // from class: X.08ZK
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView3, layoutParams5);
                                    smartImageView3.setImageBitmap(bitmap);
                                }
                            });
                        }
                    }
                });
                textView5.setVisibility(0);
                textView5.setText(adHintData.getSubHintText());
                ViewGroup.LayoutParams layoutParams5 = textView4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5;
                marginLayoutParams4.setMarginStart(UnitUtils.dp2px(3.0d));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, marginLayoutParams4);
                textView4.setAlpha(0.8f);
                textView5.setAlpha(0.8f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLJJLIIIJJIZ2, null);
            linearLayoutLJJLIIIJJIZ2.setVisibility(0);
            textView4.setText(hintText);
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.__res_0x7f060095));
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.__res_0x7f060095));
            String hintPageUrl = adHintData.getHintPageUrl();
            if (hintPageUrl != null && hintPageUrl.length() != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLJJLIIIJJIZ2, new ACListenerS22S0300000_21(adHintData, aweme, this, 0));
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJJLIIIJJIZ2, R.id._48i_res_0x7f0aca1d);
                String hintIconUrl2 = adHintData.getHintIconUrl();
                if (hintIconUrl2 != null && hintIconUrl2.length() != 0) {
                    ViewExtensionFunctionsKt.setMargin(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
                } else {
                    ViewExtensionFunctionsKt.setMargin(imageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
                }
                imageView.setVisibility(0);
            } else {
                C815150Vra.LJFF(aweme, this.a.getEventType(), LJJLIIIJJIZ(), null);
            }
        } else {
            C815150Vra.LJFF(aweme, this.a.getEventType(), LJJLIIIJJIZ(), null);
        }
        if (CommonAdUtilsKt.LIZLLL() <= 1.0f) {
            return;
        }
        Intrinsics.checkNotNull(textView4);
        C1031830cqg.LIZJ(textView4, 1.15f);
        Intrinsics.checkNotNull(smartImageView);
        C1031830cqg.LIZ(1.15f, smartImageView);
        Intrinsics.checkNotNull(smartImageView2);
        C1031830cqg.LIZ(1.15f, smartImageView2);
        Intrinsics.checkNotNull(textView5);
        C1031830cqg.LIZJ(textView5, 1.15f);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        C1031830cqg.LIZ(1.15f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJJLIIIJJIZ2, R.id._48i_res_0x7f0aca1d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        C1031830cqg.LIZ(1.15f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFeedAigcComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 91));
    }

    public static void LJJLIIIJLJLI(View view, double d, double d2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = UnitUtils.dp2px(d2);
        layoutParams.width = UnitUtils.dp2px(d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
