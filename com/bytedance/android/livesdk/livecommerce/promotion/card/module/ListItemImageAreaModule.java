package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import X.C0ORB;
import X.C0XNL;
import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C2345511Gks;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.core.widget.ECPromotionImageView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.promotion.ECUIAskExplainInfoKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.actionrecord.node.Action;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.PromotionListEventActionImpl;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.view.roundcorner.ECPromotionTopTagLinearlayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes7.dex */
public final class ListItemImageAreaModule extends FrameLayout {
    public LivePromotionCardArgs a;
    public ECUIPromotion b;
    public PromotionCardItem c;
    public final ECPromotionImageView d;
    public final ECPromotionTopTagLinearlayout e;
    public final ECDraweeView f;
    public final ECNetImageView g;
    public final ECDraweeView h;
    public final TextView i;
    public final TextView j;
    public final ECHotAtmosphereView k;
    public final C0ORB l;

    /* renamed from: m, reason: collision with root package name */
    public Runnable f6832m;
    public final boolean n;
    public boolean o;

    public final void setArgument(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
        this.k.setDegradeModeCallback(new ALambdaS845S0100000_14(argument, 156));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.mod.ListItemImageAreaModule", "com_bytedance_android_livesdk_livecommerce_promotion_card_module_ListItemImageAreaModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(boolean z) {
        String str;
        String promotionId;
        String productId;
        if (z) {
            str = "cell_ask_explain";
        } else {
            str = "cell_watch_explain";
        }
        C2214481Bf1.LIZ.getClass();
        C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
        Pair[] pairArr = new Pair[2];
        ECUIPromotion eCUIPromotion = this.b;
        String str2 = "";
        if (eCUIPromotion == null || (promotionId = eCUIPromotion.getPromotionId()) == null) {
            promotionId = "";
        }
        pairArr[0] = TuplesKt.to("promotion_id", promotionId);
        ECUIPromotion eCUIPromotion2 = this.b;
        if (eCUIPromotion2 != null && (productId = eCUIPromotion2.getProductId()) != null) {
            str2 = productId;
        }
        pairArr[1] = TuplesKt.to("product_id", str2);
        c2214471Bf0LIZ.LIZLLL(MapsKt__MapsKt.mapOf(pairArr), "good_list", str);
    }

    public final void LJ(PromotionCardItem promotionCardItem, boolean z) {
        String str;
        String roomId;
        String roomUniqueKey;
        Integer intOrNull;
        ECHotAtmosphere hotAtmosphere = promotionCardItem.a.a.getHotAtmosphere();
        if (hotAtmosphere != null && ((str = hotAtmosphere.num) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() <= 0)) {
            LiveRoomParams liveRoomParams = (LiveRoomParams) promotionCardItem.a.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
            if (liveRoomParams != null) {
                roomId = liveRoomParams.getRoomId();
                roomUniqueKey = liveRoomParams.getRoomUniqueKey();
            } else {
                roomId = null;
                roomUniqueKey = null;
            }
            C2345511Gks.LIZ(roomId, roomUniqueKey, Action.SHOP_LIST_HOT_ATMOSPHERE_DATA_ERR, null);
        }
        C0ORB c0orb = this.l;
        if (c0orb != null) {
            c0orb.LIZ(promotionCardItem.a, z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemImageAreaModule(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = EComABUtils.enableListFlickerIconFix();
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d348c, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.te2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ECPromotionImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0y__res_0x7f0aaf75);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ECPromotionTopTagLinearlayout eCPromotionTopTagLinearlayout = (ECPromotionTopTagLinearlayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = eCPromotionTopTagLinearlayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m2v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (ECNetImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wz1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nls);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._21i_res_0x7f0abc62);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1_s_res_0x7f0ab788);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oc4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ECHotAtmosphereView eCHotAtmosphereView = (ECHotAtmosphereView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.k = eCHotAtmosphereView;
        this.l = new C0ORB(eCHotAtmosphereView, eCPromotionTopTagLinearlayout, new ALambdaS951S0100000_14(this, 11));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemImageAreaModule.LIZLLL(com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem, boolean):void");
    }

    public final void LJFF(PromotionCardItem promotionCardItem, boolean z) {
        String firstUrl;
        Map<String, String> map;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ECUIPromotion eCUIPromotion = promotionCardItem.a.a;
        if (StringUtilsKt.takeIfNotEmpty(eCUIPromotion.flashIcon) != null) {
            this.i.setVisibility(8);
            this.h.setVisibility(8);
            this.f.setVisibility(0);
            ECFrescoHelper.bindImage(this.f, eCUIPromotion.flashIcon);
        } else {
            this.i.setVisibility(0);
            this.f.setVisibility(8);
            this.i.setText(String.valueOf(eCUIPromotion.getIronIndex()));
            ECFontHelper.LIZ.getClass();
            Typeface typefaceLIZIZ = ECFontHelper.LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, false);
            if (typefaceLIZIZ != null) {
                this.i.setTypeface(typefaceLIZIZ);
            }
            ECUrlModel eCUrlModel = eCUIPromotion.statusImgUrl;
            String str = null;
            if (eCUrlModel != null) {
                firstUrl = eCUrlModel.getFirstUrl();
            } else {
                firstUrl = null;
            }
            if (StringUtilKt.isNotNullOrEmpty(firstUrl)) {
                ECFrescoHelper.bindImage(this.h, eCUIPromotion.statusImgUrl.getFirstUrl());
                this.h.setVisibility(0);
            } else if (eCUIPromotion.isPreheat() && (map = eCUIPromotion.statusImgMap) != null && map.get("7000") != null) {
                ECDraweeView eCDraweeView = this.h;
                Map<String, String> map2 = eCUIPromotion.statusImgMap;
                if (map2 != null) {
                    str = map2.get("7000");
                }
                ECFrescoHelper.bindImage(eCDraweeView, str);
                this.h.setVisibility(0);
            } else if (!this.n || !z || !this.o) {
                this.h.setVisibility(8);
            }
        }
        IPromotionUIConfig.Style styleLIZ = promotionCardItem.c.LIZ(PromotionCardModuleName.ImageAreaIndex);
        if (styleLIZ != null) {
            UIConfigHelper.LIZLLL(this.i, styleLIZ);
        }
        IPromotionUIConfig.Style styleLIZ2 = promotionCardItem.c.LIZ(PromotionCardModuleName.ImageAreaStatusTag);
        if (styleLIZ2 != null) {
            UIConfigHelper.LIZLLL(this.h, styleLIZ2);
        }
        IPromotionUIConfig.Style styleLIZ3 = promotionCardItem.c.LIZ(PromotionCardModuleName.ImageAreaFlickerIcon);
        if (styleLIZ3 != null) {
            UIConfigHelper.LIZLLL(this.f, styleLIZ3);
        }
        IPromotionUIConfig.Style styleLIZ4 = promotionCardItem.c.LIZ(PromotionCardModuleName.ImageAreaExplainingBarTip);
        if (styleLIZ4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id._1_x_res_0x7f0ab78d)) != null) {
            UIConfigHelper.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, styleLIZ4);
        }
        IPromotionUIConfig.Style styleLIZ5 = promotionCardItem.c.LIZ(PromotionCardModuleName.ImageAreaExplainingBar);
        if (styleLIZ5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.h3o)) != null) {
            UIConfigHelper.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, styleLIZ5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem r21, com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType r22) {
        /*
            Method dump skipped, instructions count: 814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemImageAreaModule.LIZ(com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem, com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType):void");
    }

    public final void LIZJ(PromotionCardItem promotionCardItem, boolean z, long j) {
        int iColor;
        Drawable drawable;
        final PromotionListEventActionImpl promotionListEventActionImpl;
        final PromotionListEventActionImpl promotionListEventActionImpl2;
        if (z) {
            final int i = 1;
            if (j < 10) {
                TextView textView = this.j;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setText(PluginResourcesKt.string(context, R.string.__res_0x7f1128b2));
                LivePromotionCardArgs livePromotionCardArgs = this.a;
                if (livePromotionCardArgs != null && (promotionListEventActionImpl2 = livePromotionCardArgs.LJII) != null) {
                    final PromotionParams promotionParams = promotionCardItem.a.b;
                    Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
                    AsyncTaskKt.asyncEventWithoutLibra("", new Runnable() { // from class: X.0OMj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PromotionListEventActionImpl promotionListEventActionImpl3 = promotionListEventActionImpl2;
                            C622230OLy c622230OLy = new C622230OLy("livesdk_product_apply_explain_show", promotionParams);
                            c622230OLy.LIZ(i, "explain_apply_type");
                            promotionListEventActionImpl3.LJIIJ(c622230OLy, null);
                        }
                    });
                }
            } else {
                String strTransAskExplainNum = ECUIAskExplainInfoKt.transAskExplainNum(j);
                TextView textView2 = this.j;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView2.setText(PluginResourcesKt.string(context2, R.string.__res_0x7f1128ac, strTransAskExplainNum));
                LivePromotionCardArgs livePromotionCardArgs2 = this.a;
                if (livePromotionCardArgs2 != null && (promotionListEventActionImpl = livePromotionCardArgs2.LJII) != null) {
                    final PromotionParams promotionParams2 = promotionCardItem.a.b;
                    Intrinsics.checkNotNullParameter(promotionParams2, "promotionParams");
                    final int i2 = 2;
                    AsyncTaskKt.asyncEventWithoutLibra("", new Runnable() { // from class: X.0OMj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PromotionListEventActionImpl promotionListEventActionImpl3 = promotionListEventActionImpl;
                            C622230OLy c622230OLy = new C622230OLy("livesdk_product_apply_explain_show", promotionParams2);
                            c622230OLy.LIZ(i2, "explain_apply_type");
                            promotionListEventActionImpl3.LJIIJ(c622230OLy, null);
                        }
                    });
                }
            }
        } else {
            TextView textView3 = this.j;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setText(PluginResourcesKt.string(context3, R.string.__res_0x7f1128b1));
        }
        TextView textView4 = this.j;
        if (z) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            iColor = PluginResourcesKt.color(context4, R.color.__res_0x7f060a3f);
        } else {
            iColor = -1;
        }
        textView4.setTextColor(iColor);
        if (z) {
            drawable = null;
        } else {
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            drawable = PluginResourcesKt.drawable(context5, R.drawable.__res_0x7f0819c9);
        }
        this.j.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }
}
