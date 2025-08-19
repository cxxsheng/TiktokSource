package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view;

import X.C047S;
import X.C0XNL;
import X.C20628315h0;
import Y.ACListenerS13S0301000_42;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.ProductCardStruct;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import com.ss.android.ugc.aweme.commerce.sdk.widget.PriceView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS38S1300000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ProductCardView extends FrameLayout {
    public final RoundedFrameLayout a;
    public final SimpleDraweeView b;
    public final RelativeLayout c;
    public final LottieAnimationView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView g;
    public final PriceView h;
    public final RoundedLinearLayout i;
    public TagDetailVM j;
    public final SimpleDateFormat k;

    private final void setPrice(ProductCardStruct productCardStruct) {
        this.h.updatePrice(new ALambdaS926S0100000_42(productCardStruct, 189));
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.tagdetail.v.ProductCardView", "com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_ProductCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setImage(C20628315h0 c20628315h0) {
        String imageUrl;
        Aweme awemeLIZ;
        Video video;
        ECFrescoService eCFrescoService = ECFrescoService.INSTANCE;
        SimpleDraweeView simpleDraweeView = this.b;
        ProductCardStruct productCardStructLIZIZ = c20628315h0.LIZIZ();
        if (productCardStructLIZIZ != null) {
            imageUrl = productCardStructLIZIZ.getImageUrl();
        } else {
            imageUrl = null;
        }
        eCFrescoService.bindImage(simpleDraweeView, imageUrl);
        Integer numLIZJ = c20628315h0.LIZJ();
        if (numLIZJ != null) {
            if (numLIZJ.intValue() == 2) {
                Aweme awemeLIZ2 = c20628315h0.LIZ();
                if (awemeLIZ2 != null && (video = awemeLIZ2.getVideo()) != null) {
                    this.f.setText(this.k.format(Integer.valueOf(video.getDuration())));
                    this.e.setVisibility(0);
                    return;
                }
                return;
            }
            if (numLIZJ.intValue() != 6 || (awemeLIZ = c20628315h0.LIZ()) == null || AwemeUtilsKt.LIZ(awemeLIZ) == null) {
                return;
            }
            this.c.setVisibility(0);
            this.d.setAnimation("ec_commerce_recommend_live_anim.json");
            this.d.playAnimation();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCardView(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = new SimpleDateFormat("mm:ss");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d07b1, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zx7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (RoundedFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ur4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ur7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ur6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ush);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4gb_res_0x7f0ac5aa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.usf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ul6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cvn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.i = (RoundedLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
    }

    public final void LIZ(TagDetailVM tagDetailVM, C20628315h0 c20628315h0, int i) {
        String titleName;
        ECUrlModel eCUrlModel;
        List<ECUrlModel> icon;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(tagDetailVM, "tagDetailVM");
        if (c20628315h0 == null) {
            return;
        }
        this.j = tagDetailVM;
        this.a.setRadius(C047S.LIZ(4));
        this.i.setRadius(C047S.LIZ(2));
        setImage(c20628315h0);
        ProductCardStruct productCardStructLIZIZ = c20628315h0.LIZIZ();
        String str = null;
        if (productCardStructLIZIZ != null) {
            titleName = productCardStructLIZIZ.getTitleName();
        } else {
            titleName = null;
        }
        ProductCardStruct productCardStructLIZIZ2 = c20628315h0.LIZIZ();
        if (productCardStructLIZIZ2 != null && (icon = productCardStructLIZIZ2.getIcon()) != null) {
            eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) icon);
            if (eCUrlModel != null && (urlList = eCUrlModel.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            }
        } else {
            eCUrlModel = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            ECFrescoService.INSTANCE.loadBitmapSynchronized(eCUrlModel, 0, 0, new ALambdaS38S1300000_4(this, eCUrlModel, new SpannableStringBuilder(), titleName, 0));
        } else {
            this.g.setText(titleName);
        }
        setPrice(c20628315h0.LIZIZ());
        TagDetailVM tagDetailVM2 = this.j;
        if (tagDetailVM2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS13S0301000_42(tagDetailVM2, c20628315h0, i, this, 1));
        }
        TagDetailVM tagDetailVM3 = this.j;
        if (tagDetailVM3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS13S0301000_42(tagDetailVM3, c20628315h0, i, this, 0));
        }
    }
}
