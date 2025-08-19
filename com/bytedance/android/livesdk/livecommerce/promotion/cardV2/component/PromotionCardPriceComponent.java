package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component;

import X.C0OK8;
import X.C0XNL;
import X.C1162404Zv;
import X.C622590ONi;
import X.C622940OOr;
import X.C623060OPd;
import X.C623260OPx;
import X.InterfaceC622650ONo;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.ECPromotionRollPriceView;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardPriceComponent extends ECLargePriceAutoLocateLayout {
    public LivePromotionCardArgsV2 d;
    public C622940OOr e;
    public InterfaceC622650ONo f;
    public final PriceView g;
    public final TextView h;
    public final PriceView i;
    public final PriceView j;
    public final ECPromotionRollPriceView k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6836m;

    private final TickListener getTICK_LISTENER() {
        return (TickListener) this.f6836m.getValue();
    }

    public final void LIZJ() {
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        ILivePromotionCardContainerHandler containerHandler;
        LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.d;
        if (livePromotionCardArgsV2 == null || (containerHandler = livePromotionCardArgsV2.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler.tickManager()) == null) {
            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
        }
        iPromotionCardTickManagerTickManager.unRegisterTickListener(getTICK_LISTENER());
    }

    public final String getReadableText() {
        boolean z;
        if (this.g.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        String strRelease = "";
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this.g.toReadableText());
            strRelease = StringBuilderCache.release(sb);
        }
        if (this.i.getVisibility() == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            sb2.append(PluginResourcesKt.string(context, R.string.__res_0x7f1182d3));
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(this.i.toReadableText());
            strRelease = StringBuilderCache.release(sb3);
        }
        if (this.j.getVisibility() == 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(this.j.toReadableText());
            return StringBuilderCache.release(sb4);
        }
        return strRelease;
    }

    public final void setAbility(InterfaceC622650ONo ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.f = ability;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.pro253", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_component_PromotionCardPriceComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setArgument(LivePromotionCardArgsV2 argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.d = argument;
        try {
            this.g.updatePrice(AFLambdaS359S0000000_7.get$arr$(50));
            this.j.updatePrice(AFLambdaS368S0000000_14.get$arr$(69));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.com3.pro253", "inoptsty", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        if (isBaselineAligned()) {
            setBaselineAligned(false);
        }
    }

    public final void LIZLLL(boolean z) {
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        ILivePromotionCardContainerHandler containerHandler;
        C623060OPd c623060OPd;
        C623260OPx c623260OPxLIZ;
        C0OK8 c0ok8LIZ;
        long jLongValue;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager2;
        ILivePromotionCardContainerHandler containerHandler2;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager3;
        ILivePromotionCardContainerHandler containerHandler3;
        C623060OPd c623060OPd2;
        C623260OPx c623260OPxLIZ2;
        Long lLJ;
        C622940OOr c622940OOr = this.e;
        String strString = null;
        if (c622940OOr != null && (c623060OPd = c622940OOr.LIZ) != null && (c623260OPxLIZ = c623060OPd.LIZ()) != null && (c0ok8LIZ = c623260OPxLIZ.LIZ()) != null) {
            InterfaceC622650ONo interfaceC622650ONo = this.f;
            if (interfaceC622650ONo != null && (lLJ = interfaceC622650ONo.LJ(c0ok8LIZ.LIZJ(), c0ok8LIZ.LIZ(), false, false)) != null) {
                jLongValue = lLJ.longValue();
            } else {
                jLongValue = 0;
            }
            String strLIZ = C1162404Zv.LIZ(jLongValue - SystemClock.elapsedRealtime());
            C622940OOr c622940OOr2 = this.e;
            if (c622940OOr2 != null && (c623060OPd2 = c622940OOr2.LIZ) != null && (c623260OPxLIZ2 = c623060OPd2.LIZ()) != null) {
                strString = c623260OPxLIZ2.LIZIZ();
            }
            if (strLIZ.length() > 0) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                strString = PluginResourcesKt.string(context, R.string.__res_0x7f112872, strLIZ);
            } else {
                LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.d;
                if (livePromotionCardArgsV2 == null || (containerHandler2 = livePromotionCardArgsV2.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager2 = containerHandler2.tickManager()) == null) {
                    iPromotionCardTickManagerTickManager2 = C622590ONi.LIZ;
                }
                iPromotionCardTickManagerTickManager2.unRegisterTickListener(getTICK_LISTENER());
            }
            this.g.setText(strString);
            if (z) {
                LivePromotionCardArgsV2 livePromotionCardArgsV22 = this.d;
                if (livePromotionCardArgsV22 == null || (containerHandler3 = livePromotionCardArgsV22.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager3 = containerHandler3.tickManager()) == null) {
                    iPromotionCardTickManagerTickManager3 = C622590ONi.LIZ;
                }
                iPromotionCardTickManagerTickManager3.registerTickListener(getTICK_LISTENER());
                return;
            }
            return;
        }
        LivePromotionCardArgsV2 livePromotionCardArgsV23 = this.d;
        if (livePromotionCardArgsV23 == null || (containerHandler = livePromotionCardArgsV23.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler.tickManager()) == null) {
            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
        }
        iPromotionCardTickManagerTickManager.unRegisterTickListener(getTICK_LISTENER());
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C622940OOr r21) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardPriceComponent.LIZIZ(X.0OOr):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardPriceComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6836m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 171));
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3491, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_b_res_0x7f0a8b39);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._14r_res_0x7f0ab696);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_e_res_0x7f0a8b3c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u9__res_0x7f0a8b36);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        PriceView priceView = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.j = priceView;
        priceView.setMaxWidth(UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(46.0f)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.we3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (ECPromotionRollPriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int spFloat;
        super.onMeasure(i, i2);
        if (this.l == 1) {
            float textSize = this.g.getTextSize();
            if (textSize >= DimensUtilKt.getSpFloat(Float.valueOf(12.0f))) {
                spFloat = (int) ((textSize - DimensUtilKt.getSpFloat(Float.valueOf(12.0f))) * 0.6f);
            } else {
                spFloat = 0;
            }
            ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.bottomMargin != spFloat) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, spFloat);
            }
        }
    }
}
