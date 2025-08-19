package com.bytedance.android.livesdk.livecommerce.promotioncard.dynamic.dynamicslotcarry.view;

import X.C048S;
import X.C0OLC;
import X.C0OLD;
import X.C0OP7;
import X.C0XNL;
import X.C1886380z4z;
import X.C291470BNu;
import X.C321390Cc2;
import X.C622090OLk;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS139S1100000_14;
import kotlin.jvm.internal.ALambdaS19S1400000_14;
import kotlin.jvm.internal.ALambdaS38S2200000_14;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class SearchCarryView extends FrameLayout {
    public final ECCustomizedElementView a;
    public final ECCustomizedElementView b;
    public final LinearLayout c;
    public final Lazy d;
    public C0OLC e;
    public Map<String, String> f;
    public ECEventHistoryMap g;
    public IPromotionJumpDispatcher h;
    public C622090OLk i;

    private final int getScreenWidth() {
        return ((Number) this.d.getValue()).intValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.promotioncard.dy.dynamicslotcarry.v.SearchCarryView", "com_bytedance_android_livesdk_livecommerce_promotioncard_dynamic_dynamicslotcarry_view_SearchCarryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCarryView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 134));
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0d84, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.on0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECCustomizedElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_6_res_0x7f0a91a9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ECCustomizedElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ur5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void LIZIZ(String str, String str2, Map<String, String> map, String str3, AbsBaseParams absBaseParams) {
        ECEventHistoryMap eCEventHistoryMap = this.g;
        if (eCEventHistoryMap != null && absBaseParams != null) {
            eCEventHistoryMap.doActionIfNotContains(str, str3, new ALambdaS38S2200000_14(str, (String) absBaseParams, (AbsBaseParams) map, (Map<String, String>) str2, (String) 1));
        }
    }

    public final void LIZ(C0OLC relatedModule, ECEventHistoryMap eCEventHistoryMap, IPromotionJumpDispatcher iPromotionJumpDispatcher, C622090OLk c622090OLk, Map<String, String> map) {
        boolean z;
        List<ECPromotion> listLIZJ;
        int iLIZJ;
        int iLIZJ2;
        C622090OLk c622090OLk2;
        PromotionParams promotionParams;
        final String str;
        ECUrlModel eCUrlModel;
        List<String> urlList;
        String str2;
        C0OLD c0oldLIZIZ;
        String strLIZ;
        C0OLD c0oldLIZIZ2;
        List<ECCustomizedElement> listLIZJ2;
        C0OLD c0oldLIZIZ3;
        List<ECCustomizedElement> listLIZIZ;
        Intrinsics.checkNotNullParameter(relatedModule, "relatedModule");
        this.e = relatedModule;
        List<ECPromotion> listLIZJ3 = relatedModule.LIZJ();
        if (listLIZJ3 != null && !listLIZJ3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && listLIZJ3.size() >= 3) {
            setVisibility(0);
            this.g = eCEventHistoryMap;
            this.h = iPromotionJumpDispatcher;
            this.i = c622090OLk;
            this.f = map;
            C0OLC c0olc = this.e;
            if (c0olc != null && (c0oldLIZIZ3 = c0olc.LIZIZ()) != null && (listLIZIZ = c0oldLIZIZ3.LIZIZ()) != null) {
                this.a.LIZ(listLIZIZ, false);
            } else {
                this.a.setVisibility(8);
            }
            C0OLC c0olc2 = this.e;
            if (c0olc2 != null && (c0oldLIZIZ2 = c0olc2.LIZIZ()) != null && (listLIZJ2 = c0oldLIZIZ2.LIZJ()) != null) {
                this.b.LIZ(listLIZJ2, false);
            } else {
                this.b.setVisibility(8);
            }
            C0OLC c0olc3 = this.e;
            if (c0olc3 != null && (c0oldLIZIZ = c0olc3.LIZIZ()) != null && (strLIZ = c0oldLIZIZ.LIZ()) != null && strLIZ.length() != 0) {
                C321390Cc2.LIZIZ(this, null, null, new ALambdaS139S1100000_14(this, strLIZ, 4));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            }
            C0OLC c0olc4 = this.e;
            if (c0olc4 != null && (listLIZJ = c0olc4.LIZJ()) != null && !listLIZJ.isEmpty() && listLIZJ.size() >= 3) {
                if (listLIZJ.size() >= 4) {
                    listLIZJ = listLIZJ.subList(0, 4);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
                int size = listLIZJ.size();
                int screenWidth = getScreenWidth() - (UtilityKotlinExtentionsKt.LIZJ(8) * 2);
                int i = size + 1;
                double dLIZJ = ((screenWidth - (UtilityKotlinExtentionsKt.LIZJ(11) * i)) * 1.0d) / size;
                if (dLIZJ > UtilityKotlinExtentionsKt.LIZJ(76)) {
                    iLIZJ = UtilityKotlinExtentionsKt.LIZJ(76);
                    iLIZJ2 = (int) (((screenWidth - (size * iLIZJ)) * 1.0d) / i);
                } else {
                    iLIZJ = (int) dLIZJ;
                    iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(11);
                }
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("SearchCarryView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("screenWidth = ");
                sb.append(getScreenWidth());
                sb.append(" parentWidth = ");
                sb.append(screenWidth);
                sb.append(" realImageSize = ");
                sb.append(iLIZJ);
                sb.append(" margin = ");
                sb.append(iLIZJ2);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                Pair pair = TuplesKt.to(Integer.valueOf(iLIZJ), Integer.valueOf(iLIZJ2));
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                int i2 = 0;
                for (Object obj : listLIZJ) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ECPromotion eCPromotion = (ECPromotion) obj;
                    C291470BNu.LJ(this.c, iIntValue2);
                    LinearLayout linearLayout = this.c;
                    Intrinsics.checkNotNullParameter(linearLayout, "<this>");
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = iIntValue2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                    }
                    LinearLayout linearLayout2 = this.c;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C048S c048s = new C048S(context);
                    ECUIPromotion eCUIPromotionLIZLLL = C0OP7.LIZLLL(eCPromotion);
                    if (eCUIPromotionLIZLLL != null && (c622090OLk2 = this.i) != null) {
                        promotionParams = (PromotionParams) c622090OLk2.buildParams(Reflection.getOrCreateKotlinClass(PromotionParams.class), new PromotionParams.Factory(eCUIPromotionLIZLLL));
                    } else {
                        promotionParams = null;
                    }
                    if (eCPromotion != null && (eCUrlModel = eCPromotion.detailCover) != null && (urlList = eCUrlModel.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                        ImageExtensionsKt.LJFF(str2, new C1886380z4z("ec_live", "list_goods_detail_preload"), null, null, null, null, 120);
                    }
                    String str3 = eCPromotion.cover;
                    String str4 = eCPromotion.title;
                    final String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    ViewGroup.LayoutParams layoutParams2 = c048s.a.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = iIntValue;
                        layoutParams2.height = iIntValue;
                        c048s.requestLayout();
                    }
                    ImageHelper.LJ(c048s.a, str3, new C1886380z4z("ec_live", "search_carry_card_image"), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), 96);
                    c048s.b.setMaxWidth(iIntValue);
                    c048s.b.setText(str4);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("a1.b0715.c949504.d662810_i");
                    sb2.append(i2);
                    String strRelease = StringBuilderCache.release(sb2);
                    final String str6 = "livesdk_list_related_horizontal_goods_show";
                    final Map<String, String> map2 = eCPromotion.eventParams;
                    String str7 = eCPromotion.productId;
                    if (str7 != null) {
                        str5 = str7;
                    }
                    if (isAttachedToWindow()) {
                        str = strRelease;
                        LIZIZ("livesdk_list_related_horizontal_goods_show", str, map2, str5, promotionParams);
                    } else {
                        str = strRelease;
                        final PromotionParams promotionParams2 = promotionParams;
                        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0OLE
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZIZ(str6, str, map2, str5, promotionParams2);
                            }
                        });
                    }
                    if (i2 != 0) {
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams3.leftMargin = iIntValue2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c048s, layoutParams3);
                    }
                    C321390Cc2.LIZIZ(c048s, null, null, new ALambdaS19S1400000_14(promotionParams, this, c048s, str, eCPromotion, 3));
                    linearLayout2.addView(c048s);
                    i2 = i3;
                }
            }
            final String str8 = "livesdk_list_related_horizontal_show";
            final String str9 = "a1.b0715.c949504.d0";
            final Map<String, String> mapLIZ = relatedModule.LIZ();
            final String str10 = "SearchCarryView";
            final C622090OLk c622090OLk3 = this.i;
            if (isAttachedToWindow()) {
                LIZIZ("livesdk_list_related_horizontal_show", "a1.b0715.c949504.d0", mapLIZ, "SearchCarryView", c622090OLk3);
                return;
            } else {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0OLE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ(str8, str9, mapLIZ, str10, c622090OLk3);
                    }
                });
                return;
            }
        }
        setVisibility(8);
    }
}
