package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.info;

import X.C0OIG;
import X.C0OQD;
import X.C0XNL;
import X.C1095504Ac;
import X.C617620O4f;
import X.C622560ONf;
import X.C622580ONh;
import X.C622590ONi;
import X.C622770OOa;
import X.C622780OOb;
import X.C622790OOc;
import X.C622800OOd;
import X.C622860OOj;
import X.C622960OOt;
import X.C622990OOw;
import X.C623180OPp;
import X.C623290OQa;
import X.InterfaceC622650ONo;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.response.ECBlockTagsDTO;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.PromotionBenefitType;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.promotion.card.view.CountDownView;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.info.widget.ECStockProgressLayout;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardInfoLineContainer extends LinearLayout {
    public final InterfaceC622650ONo a;
    public final LivePromotionCardArgsV2 b;
    public final Map<String, C0OQD> c;

    public final void LIZLLL() {
        List<View> children = ViewKt.getChildren(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (obj instanceof C0OQD) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C0OQD) it.next()).release();
        }
    }

    public final String getLineContentDescription() {
        StringBuilder sb = new StringBuilder();
        List<View> children = ViewKt.getChildren(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (obj instanceof C0OQD) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((C0OQD) it.next()).getCurrentContentDescription());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.PromotionCardInfoLineContainer", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_PromotionCardInfoLineContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends C0OQD> T LIZJ(String str, Function0<? extends T> function0) {
        View view;
        if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
            T t2 = (T) ((LinkedHashMap) this.c).get(str);
            if (t2 != 0) {
                if ((t2 instanceof View) && (view = (View) t2) != null && view.getParent() != null) {
                    T tInvoke = function0.invoke();
                    this.c.put(str, tInvoke);
                    if (tInvoke != null) {
                        return tInvoke;
                    }
                } else {
                    return t2;
                }
            }
            T tInvoke2 = function0.invoke();
            this.c.put(str, tInvoke2);
            return tInvoke2;
        }
        return function0.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardInfoLineContainer(Context context, InterfaceC622650ONo interfaceC622650ONo, LivePromotionCardArgsV2 livePromotionCardArgsV2) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = interfaceC622650ONo;
        this.b = livePromotionCardArgsV2;
        this.c = new LinkedHashMap();
        setGravity(16);
        setOrientation(0);
        setImportantForAccessibility(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C0OQD widget, int i, boolean z) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget instanceof View) {
            View view = (View) widget;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, -2);
            if (!z && i != -1) {
                layoutParams.setMarginStart(UtilityKotlinExtentionsKt.LIZJ(4));
            }
            addView(view, layoutParams);
        }
    }

    public final void LIZIZ(C623180OPp linePromotionBenefit, boolean z, long j, C0OIG uiConfig, String uniqueNodeId) {
        int i;
        boolean z2;
        IPromotionUIConfig.Design design;
        IPromotionUIConfig.Design design2;
        boolean z3;
        View childAt;
        int i2;
        int i3;
        IPromotionUIConfig.Layout layout;
        C622990OOw c622990OOw;
        boolean z4;
        Float fValueOf;
        IPromotionUIConfig.Layout layout2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        IPromotionUIConfig.Design design3;
        Intrinsics.checkNotNullParameter(linePromotionBenefit, "linePromotionBenefit");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(uniqueNodeId, "uniqueNodeId");
        if (Intrinsics.areEqual((Object) null, linePromotionBenefit)) {
            return;
        }
        LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        List<C622860OOj> listLIZ = linePromotionBenefit.LIZ();
        if (listLIZ != null) {
            int i4 = 0;
            int i5 = 0;
            for (Object obj : listLIZ) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C622860OOj c622860OOj = (C622860OOj) obj;
                PromotionBenefitType promotionBenefitTypeLIZIZ = c622860OOj.LIZIZ();
                if (promotionBenefitTypeLIZIZ == null) {
                    i = -1;
                } else {
                    i = C623290OQa.LIZ[promotionBenefitTypeLIZIZ.ordinal()];
                }
                int i7 = 16;
                boolean z5 = true;
                switch (i) {
                    case 1:
                        C622560ONf c622560ONf = (C622560ONf) LIZJ("tag_and_sales_point", new ALambdaS845S0100000_14(this, 172));
                        if (i5 != 0) {
                            z5 = false;
                        }
                        LIZ(c622560ONf, -2, z5);
                        C622580ONh c622580ONhLJ = c622860OOj.LJ();
                        if (c622580ONhLJ != null) {
                            c622560ONf.LIZ(c622580ONhLJ, z, j, uiConfig);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        C617620O4f c617620O4f = (C617620O4f) LIZJ("user_right_tag_widget", new ALambdaS845S0100000_14(this, 173));
                        if (i5 != 0) {
                            z5 = false;
                        }
                        LIZ(c617620O4f, -2, z5);
                        List<ECRitTag> listLJI = c622860OOj.LJI();
                        if (listLJI != null) {
                            c617620O4f.LIZ(listLJI, uiConfig);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.b;
                        if (livePromotionCardArgsV2 != null) {
                            C622780OOb c622780OOb = (C622780OOb) LIZJ("coupon_group_widget", new ALambdaS539S0200000_14(this, livePromotionCardArgsV2, 35));
                            if (i5 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            LIZ(c622780OOb, -2, z3);
                            List<PromotionBenefitLabel> listLIZ2 = c622860OOj.LIZ();
                            if (listLIZ2 != null) {
                                c622780OOb.getClass();
                                int i8 = 0;
                                for (Object obj2 : listLIZ2) {
                                    i4++;
                                    if (i8 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    PromotionBenefitLabel promotionBenefitLabel = (PromotionBenefitLabel) obj2;
                                    View childAt2 = c622780OOb.getChildAt(i8);
                                    if ((childAt2 instanceof C622990OOw) && (c622990OOw = (C622990OOw) childAt2) != null) {
                                        c622990OOw.setVisibility(0);
                                        c622990OOw.LIZ(promotionBenefitLabel, null);
                                    } else {
                                        Context context = c622780OOb.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        C622990OOw c622990OOw2 = new C622990OOw(context, c622780OOb.a, c622780OOb.b, uiConfig);
                                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(16));
                                        if (i8 == 0) {
                                            i2 = 0;
                                            i3 = 0;
                                        } else {
                                            i2 = 0;
                                            i3 = 4;
                                        }
                                        layoutParams3.setMargins(UtilityKotlinExtentionsKt.LIZJ(i3), i2, i2, i2);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c622990OOw2, layoutParams3);
                                        c622990OOw2.setFocusable(true);
                                        IPromotionUIConfig.Style styleLIZ = uiConfig.LIZ(PromotionCardModuleName.InfoAreaBenefitLabelModule);
                                        if (styleLIZ != null && (layout = styleLIZ.getLayout()) != null) {
                                            Integer numValueOf = Integer.valueOf(layout.getHeight());
                                            if (numValueOf.intValue() > 0) {
                                                int iIntValue = numValueOf.intValue();
                                                ViewGroup.LayoutParams layoutParams4 = c622990OOw2.getLayoutParams();
                                                if (layoutParams4 != null) {
                                                    layoutParams4.height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue));
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c622990OOw2, layoutParams4);
                                                }
                                            }
                                        }
                                        c622780OOb.addView(c622990OOw2, i8);
                                        c622990OOw2.LIZ(promotionBenefitLabel, null);
                                    }
                                    i8 = i4;
                                }
                                Iterator<T> it = ViewKt.getChildren(c622780OOb).subList(listLIZ2.size(), ViewKt.getChildren(c622780OOb).size()).iterator();
                                while (it.hasNext()) {
                                    ((View) it.next()).setVisibility(8);
                                }
                                if (c622780OOb.getChildAt(c622780OOb.getChildCount() - 1) instanceof C622990OOw) {
                                    c622780OOb.addView(new Space(c622780OOb.getContext()), new LinearLayout.LayoutParams(1, 0));
                                    break;
                                } else if (!(c622780OOb.getChildAt(c622780OOb.getChildCount() - 1) instanceof Space) || (childAt = c622780OOb.getChildAt(c622780OOb.getChildCount() - 1)) == null) {
                                    break;
                                } else {
                                    childAt.setVisibility(0);
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                        break;
                    case 4:
                        LivePromotionCardArgsV2 livePromotionCardArgsV22 = this.b;
                        if (livePromotionCardArgsV22 != null) {
                            C622770OOa c622770OOa = (C622770OOa) LIZJ("seckill_bar_widget", new ALambdaS539S0200000_14(this, livePromotionCardArgsV22, 36));
                            if (i5 == 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            LIZ(c622770OOa, -1, z4);
                            C622960OOt c622960OOtLJFF = c622860OOj.LJFF();
                            if (c622960OOtLJFF != null) {
                                c622770OOa.getClass();
                                if (Intrinsics.areEqual(c622770OOa.c, c622960OOtLJFF)) {
                                    break;
                                } else {
                                    c622770OOa.c = c622960OOtLJFF;
                                    IPromotionUIConfig.Style styleLIZ2 = uiConfig.LIZ(PromotionCardModuleName.InfoAreaSecKillTextModule);
                                    if (styleLIZ2 != null && (design3 = styleLIZ2.getDesign()) != null) {
                                        CountDownView countDownView = (CountDownView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c622770OOa, R.id.dpi);
                                        if (countDownView != null) {
                                            countDownView.LIZIZ(design3);
                                        }
                                        ECStockProgressLayout eCStockProgressLayout = (ECStockProgressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c622770OOa, R.id.c1j);
                                        if (eCStockProgressLayout != null) {
                                            TextView textView = eCStockProgressLayout.c;
                                            if (textView != null) {
                                                UIConfigHelper.LIZJ(textView, design3);
                                            }
                                            TextView textView2 = eCStockProgressLayout.d;
                                            if (textView2 != null) {
                                                UIConfigHelper.LIZJ(textView2, design3);
                                            }
                                            Float fValueOf2 = Float.valueOf(design3.getFontSize());
                                            if (fValueOf2.floatValue() > 0.0f) {
                                                eCStockProgressLayout.f = fValueOf2.floatValue();
                                            }
                                        }
                                    }
                                    IPromotionUIConfig.Style styleLIZ3 = uiConfig.LIZ(PromotionCardModuleName.InfoAreaSecKillModule);
                                    if (styleLIZ3 != null && (layout2 = styleLIZ3.getLayout()) != null) {
                                        Integer numValueOf2 = Integer.valueOf(layout2.getHeight());
                                        if (numValueOf2.intValue() > 0) {
                                            int iIntValue2 = numValueOf2.intValue();
                                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c622770OOa, R.id.c1j);
                                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                                ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                                                if (layoutParams5 != null) {
                                                    layoutParams5.height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue2));
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams5);
                                                }
                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c622770OOa, R.id.g2a);
                                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                                                    layoutParams2.height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue2));
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
                                                }
                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c622770OOa, R.id.grk);
                                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams()) != null) {
                                                    layoutParams.height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue2));
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
                                                }
                                            }
                                        }
                                    }
                                    ECStockProgressLayout eCStockProgressLayout2 = (ECStockProgressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c622770OOa, R.id.c1j);
                                    String strLIZIZ = c622960OOtLJFF.LIZIZ();
                                    if (c622960OOtLJFF.LIZJ() != null) {
                                        fValueOf = Float.valueOf(r0.longValue());
                                    } else {
                                        fValueOf = null;
                                    }
                                    eCStockProgressLayout2.LIZIZ(strLIZIZ, fValueOf, c622960OOtLJFF.LIZLLL());
                                    if (c622960OOtLJFF.LIZ() != null) {
                                        IPromotionCardTickManager iPromotionCardTickManagerTickManager = c622770OOa.b.getContainerHandler().tickManager();
                                        if (iPromotionCardTickManagerTickManager == null) {
                                            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
                                        }
                                        iPromotionCardTickManagerTickManager.registerTickListener(c622770OOa.d);
                                        break;
                                    } else {
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c622770OOa, R.id.dpi);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
                                        IPromotionCardTickManager iPromotionCardTickManagerTickManager2 = c622770OOa.b.getContainerHandler().tickManager();
                                        if (iPromotionCardTickManagerTickManager2 == null) {
                                            iPromotionCardTickManagerTickManager2 = C622590ONi.LIZ;
                                        }
                                        iPromotionCardTickManagerTickManager2.unRegisterTickListener(c622770OOa.d);
                                        break;
                                    }
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                        break;
                    case 5:
                        C1095504Ac c1095504Ac = (C1095504Ac) LIZJ("flash_material_info", new ALambdaS845S0100000_14(this, 174));
                        if (i5 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        LIZ(c1095504Ac, -2, z2);
                        List<ECRitTag> listLIZLLL = c622860OOj.LIZLLL();
                        if (listLIZLLL != null) {
                            c1095504Ac.getClass();
                            if (!listLIZLLL.isEmpty()) {
                                ArrayList arrayList = new ArrayList();
                                Iterator<T> it2 = listLIZLLL.iterator();
                                while (it2.hasNext()) {
                                    String firstText = ((ECRitTag) it2.next()).getFirstText();
                                    if (firstText != null) {
                                        arrayList.add(firstText);
                                    }
                                }
                                if (Intrinsics.areEqual(c1095504Ac.a, arrayList)) {
                                    break;
                                } else {
                                    c1095504Ac.a = arrayList;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1095504Ac);
                                    c1095504Ac.b = new StringBuilder();
                                    Iterator it3 = arrayList.iterator();
                                    int i9 = 0;
                                    while (it3.hasNext()) {
                                        Object next = it3.next();
                                        int i10 = i9 + 1;
                                        if (i9 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        String str = (String) next;
                                        if (i9 == 0) {
                                            TextView textViewLIZ = c1095504Ac.LIZ(i4, str);
                                            IPromotionUIConfig.Style styleLIZ4 = uiConfig.LIZ(PromotionCardModuleName.InfoAreaSalePointModule);
                                            if (styleLIZ4 != null && (design2 = styleLIZ4.getDesign()) != null) {
                                                UIConfigHelper.LIZJ(textViewLIZ, design2);
                                            }
                                            c1095504Ac.addView(textViewLIZ);
                                        } else {
                                            View view = new View(c1095504Ac.getContext());
                                            view.setTag("divider");
                                            Context context2 = view.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                            view.setBackgroundColor(PluginResourcesKt.color(context2, R.color.__res_0x7f061a28));
                                            c1095504Ac.setGravity(i7);
                                            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(0.5f)), UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(8.0f)));
                                            layoutParams6.leftMargin = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(4.0f));
                                            layoutParams6.topMargin = UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(1.0f));
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams6);
                                            c1095504Ac.addView(view);
                                            TextView textViewLIZ2 = c1095504Ac.LIZ(i9, str);
                                            IPromotionUIConfig.Style styleLIZ5 = uiConfig.LIZ(PromotionCardModuleName.InfoAreaSalePointModule);
                                            if (styleLIZ5 != null && (design = styleLIZ5.getDesign()) != null) {
                                                UIConfigHelper.LIZJ(textViewLIZ2, design);
                                            }
                                            c1095504Ac.addView(textViewLIZ2);
                                        }
                                        i9 = i10;
                                        i7 = 16;
                                        i4 = 0;
                                    }
                                    if (c1095504Ac.getChildCount() > 0) {
                                        c1095504Ac.addView(new Space(c1095504Ac.getContext()), new LinearLayout.LayoutParams(1, i4));
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                        break;
                    case 6:
                        LivePromotionCardArgsV2 livePromotionCardArgsV23 = this.b;
                        if (livePromotionCardArgsV23 == null) {
                            break;
                        } else if (ECLiveABUtils.INSTANCE.getEC_LIVE_OPT_EC_TAG_PERF()) {
                            C622800OOd c622800OOd = (C622800OOd) LIZJ("platform_tag_widget", new ALambdaS539S0200000_14(this, livePromotionCardArgsV23, 37));
                            if (i5 != 0) {
                                z5 = false;
                            }
                            LIZ(c622800OOd, -2, z5);
                            ECBlockTagsDTO eCBlockTagsDTOLIZJ = c622860OOj.LIZJ();
                            if (eCBlockTagsDTOLIZJ != null) {
                                c622800OOd.LIZ(eCBlockTagsDTOLIZJ, uiConfig, uniqueNodeId);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            C622790OOc c622790OOc = (C622790OOc) LIZJ("platform_tag_widget", new ALambdaS539S0200000_14(this, livePromotionCardArgsV23, 38));
                            if (i5 != 0) {
                                z5 = false;
                            }
                            LIZ(c622790OOc, -2, z5);
                            ECBlockTagsDTO eCBlockTagsDTOLIZJ2 = c622860OOj.LIZJ();
                            if (eCBlockTagsDTOLIZJ2 != null) {
                                c622790OOc.LIZ(eCBlockTagsDTOLIZJ2, uiConfig, uniqueNodeId);
                                break;
                            } else {
                                break;
                            }
                        }
                }
                i4 = 0;
                i5 = i6;
            }
        }
    }
}
