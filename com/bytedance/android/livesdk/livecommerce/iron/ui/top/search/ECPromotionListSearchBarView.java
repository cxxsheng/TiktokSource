package com.bytedance.android.livesdk.livecommerce.iron.ui.top.search;

import X.C0OJU;
import X.C0XNL;
import X.C321390Cc2;
import X.C621440OIx;
import X.C622130OLo;
import X.InterfaceC624230OTq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.TrackInfo;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.largemode.LargeModeConfigHelper;
import com.bytedance.android.livesdk.livecommerce.largemode.model.ComponentLargeModeConfig;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEnhancedSearchEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionSearchHint;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS96S1200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes7.dex */
public final class ECPromotionListSearchBarView extends ConstraintLayout {
    public final ImageView a;
    public final TextView b;
    public final View c;
    public final ECDraweeView d;
    public Function0<Unit> e;
    public Map<String, String> f;

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.top5.sea.ECPromotionListSearchBarView", "com_bytedance_android_livesdk_livecommerce_iron_ui_top_search_ECPromotionListSearchBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setHintWithBoundCheck(ECPromotionEnhancedSearchEntry eCPromotionEnhancedSearchEntry) {
        String hintText;
        ECUrlModel tagIcon;
        if (eCPromotionEnhancedSearchEntry != null) {
            ECPromotionSearchHint hint = eCPromotionEnhancedSearchEntry.getHint();
            if (hint != null && (tagIcon = hint.getTagIcon()) != null) {
                ImageHelper.LIZIZ(this.d, tagIcon, null, Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(tagIcon.getWidth()))), Integer.valueOf(UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(tagIcon.getHeight()))), null, null);
                ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(tagIcon.getHeight()));
                    layoutParams.width = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(tagIcon.getWidth()));
                }
            }
            ECPromotionSearchHint hint2 = eCPromotionEnhancedSearchEntry.getHint();
            if (hint2 != null && (hintText = hint2.getHintText()) != null && hintText.length() > 0) {
                this.b.setText(hintText);
                this.c.setVisibility(0);
                TrackInfo showTrackInfo = eCPromotionEnhancedSearchEntry.getHint().getShowTrackInfo();
                if (showTrackInfo != null) {
                    String trackName = showTrackInfo.getTrackName();
                    if (trackName == null) {
                        trackName = "trending_words_show";
                    }
                    C0OJU c0oju = new C0OJU(trackName);
                    c0oju.LIZLLL("enter_from_second", C622130OLo.LJFF());
                    c0oju.LJIIJ(showTrackInfo.getTrackParams());
                    c0oju.LJII();
                    return;
                }
                return;
            }
        }
        this.c.setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECPromotionListSearchBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECPromotionListSearchBarView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0e08, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kbl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x9v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.np5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.not);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    public final void D1(ECPromotionEnhancedSearchEntry eCPromotionEnhancedSearchEntry, Map<String, String> map, boolean z, InterfaceC624230OTq interfaceC624230OTq, Function0<Unit> onClicked) {
        String schema;
        String schema2;
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.e = onClicked;
        this.f = map;
        if (interfaceC624230OTq != null) {
            ComponentLargeModeConfig componentLargeModeConfigLIZIZ = interfaceC624230OTq.LIZIZ("List", "List.Header.SearchBar.Icon");
            if (componentLargeModeConfigLIZIZ != null) {
                LargeModeConfigHelper.LIZ(this.a, componentLargeModeConfigLIZIZ);
            }
            ComponentLargeModeConfig componentLargeModeConfigLIZIZ2 = interfaceC624230OTq.LIZIZ("List", "List.Header.SearchBar.Hint");
            if (componentLargeModeConfigLIZIZ2 != null) {
                LargeModeConfigHelper.LIZ(this.b, componentLargeModeConfigLIZIZ2);
            }
        }
        setHintWithBoundCheck(eCPromotionEnhancedSearchEntry);
        String strTake = null;
        if (eCPromotionEnhancedSearchEntry != null) {
            schema = eCPromotionEnhancedSearchEntry.getSchema();
        } else {
            schema = null;
        }
        Map<String, String> map2 = this.f;
        if (schema != null) {
            C321390Cc2.LIZIZ(this, null, "bind_key_live_promotion_list", new ALambdaS96S1200000_14(this, (ECPromotionListSearchBarView) schema, (String) map2, (Map<String, String>) 7));
        }
        C621440OIx c621440OIx = new C621440OIx(true);
        if (z) {
            c621440OIx.LIZLLL("page_name", "live_instant_store");
        }
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
            if (eCPromotionEnhancedSearchEntry != null && (schema2 = eCPromotionEnhancedSearchEntry.getSchema()) != null) {
                Integer ec_live_report_platform_max_length = eCLiveABUtils.getEC_LIVE_REPORT_PLATFORM_MAX_LENGTH();
                Intrinsics.checkNotNullExpressionValue(ec_live_report_platform_max_length, "<get-EC_LIVE_REPORT_PLATFORM_MAX_LENGTH>(...)");
                strTake = StringsKt___StringsKt.take(schema2, ec_live_report_platform_max_length.intValue());
            }
            c621440OIx.LJIIJJI(strTake);
        }
        c621440OIx.LJIIIIZZ("a1.b0715.c9204.d70073", BtmSDK.INSTANCE.getPageId(PageFinder.via((View) this)));
    }
}
