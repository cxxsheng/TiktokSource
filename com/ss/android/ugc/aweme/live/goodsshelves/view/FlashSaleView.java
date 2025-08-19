package com.ss.android.ugc.aweme.live.goodsshelves.view;

import X.C0XNL;
import X.C1FZO;
import X.C2343121Gh1;
import X.C461930HxE;
import X.C817760Vvn;
import X.RunnableC952230amI;
import X.RunnableC952240amJ;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.text.DecimalFormat;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class FlashSaleView extends FrameLayout {
    public final SmartImageView a;
    public final TextView b;
    public final TextView c;
    public long d;
    public long e;
    public GroupPurchaseFlashSale f;
    public int g;
    public final RunnableC952230amI h;
    public final RunnableC952240amJ i;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.h);
        TimonTransmit.android_view_View_removeCallbacks(this, this.i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.d;
        long j2 = this.e;
        long jLJIIJ = C2343121Gh1.LJIIJ();
        if (j <= jLJIIJ && jLJIIJ <= j2) {
            LIZJ();
        } else {
            LIZLLL();
        }
    }

    public final void LJ() {
        long jLJIIJ = this.d - C2343121Gh1.LJIIJ();
        TimonTransmit.android_view_View_removeCallbacks(this, this.h);
        TimonTransmit.android_view_View_removeCallbacks(this, this.i);
        if (jLJIIJ > 0) {
            String strLIZ = C461930HxE.LIZ(jLJIIJ);
            this.c.setVisibility(0);
            this.c.setText(strLIZ);
            TimonTransmit.android_view_View_postDelayed(this, this.i, 1000L);
            return;
        }
        String strLIZ2 = C461930HxE.LIZ(0L);
        this.c.setVisibility(0);
        this.c.setText(strLIZ2);
    }

    public final void LIZIZ() {
        long j;
        long jLJIIJ = C2343121Gh1.LJIIJ();
        long j2 = this.e;
        if (jLJIIJ > j2) {
            j = 0;
        } else {
            j = j2 - jLJIIJ;
        }
        String strLIZ = C461930HxE.LIZ(j);
        int iMeasureText = (int) this.c.getPaint().measureText(strLIZ);
        TimonTransmit.android_view_View_removeCallbacks(this, this.h);
        TimonTransmit.android_view_View_removeCallbacks(this, this.i);
        if (getLayoutParams().width - this.g < iMeasureText + this.c.getPaddingLeft() + this.c.getPaddingRight()) {
            this.c.setVisibility(8);
            return;
        }
        this.c.setVisibility(0);
        this.c.setText(strLIZ);
        if (j <= 0) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(this, this.h, 1000L);
    }

    public final void LIZLLL() {
        String strRelease;
        Float fValueOf;
        String strSubstring;
        this.a.setVisibility(8);
        this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        TextView textView = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("即将开抢");
        GroupPurchaseFlashSale groupPurchaseFlashSale = this.f;
        LiveLocalLifeUtil liveLocalLifeUtil = LiveLocalLifeUtil.LIZ;
        Float fValueOf2 = null;
        if (groupPurchaseFlashSale != null && (fValueOf = Float.valueOf(groupPurchaseFlashSale.getFlashSalePrice() / 100.0f)) != null) {
            if (fValueOf.floatValue() <= 9999.0f) {
                String str = new DecimalFormat("0.00").format(fValueOf);
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                if (StringsKt__StringsKt.indexOf$default((CharSequence) str, ".00", 0, false, 6, (Object) null) != -1) {
                    strSubstring = StringsKt__StringsJVMKt.replace$default(str, ".00", "", false, 4, (Object) null);
                } else {
                    strSubstring = str;
                    if (StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, ".", 0, false, 6, (Object) null) != -1 && strSubstring.charAt(strSubstring.length() - 1) == '0' && strSubstring.length() > 0) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((char) 65509);
                sb2.append(strSubstring);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                if (groupPurchaseFlashSale != null) {
                    fValueOf2 = Float.valueOf(groupPurchaseFlashSale.getFlashSalePrice() / 1000000.0f);
                }
                String str2 = new DecimalFormat("0.0").format(fValueOf2);
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append((char) 65509);
                sb3.append(str2);
                sb3.append((char) 19975);
                strRelease = StringBuilderCache.release(sb3);
            }
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        textView.setText(StringBuilderCache.release(sb));
        LJ();
    }

    public final void LIZJ() {
        String strLJFF;
        int quantityPercentage;
        GroupPurchaseFlashSale groupPurchaseFlashSale = this.f;
        if (groupPurchaseFlashSale == null) {
            return;
        }
        this.a.setVisibility(0);
        TextView textView = this.b;
        if (groupPurchaseFlashSale.getLeftQuantity() != 0 && groupPurchaseFlashSale.getQuantityPercentage() != 1.0f) {
            if (groupPurchaseFlashSale.getLeftQuantity() > 99 && groupPurchaseFlashSale.getQuantityPercentage() <= 0.9f) {
                if (groupPurchaseFlashSale.getQuantityPercentage() <= 0.3f) {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115261);
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                } else {
                    String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f115260);
                    Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
                    strLJFF = String.format(strLJFF2, Arrays.copyOf(new Object[]{Integer.valueOf((int) (groupPurchaseFlashSale.getQuantityPercentage() * 100))}, 1));
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "format(...)");
                }
            } else {
                String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f11525e);
                Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
                strLJFF = String.format(strLJFF3, Arrays.copyOf(new Object[]{Long.valueOf(groupPurchaseFlashSale.getLeftQuantity())}, 1));
                Intrinsics.checkNotNullExpressionValue(strLJFF, "format(...)");
            }
        } else {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11525f);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        }
        textView.setText(strLJFF);
        this.b.setTextColor(-1);
        if (groupPurchaseFlashSale.getLeftQuantity() < 100 && groupPurchaseFlashSale.getQuantityPercentage() <= 0.3f) {
            quantityPercentage = C1FZO.LIZJ(54);
        } else if (groupPurchaseFlashSale.getQuantityPercentage() == 1.0f) {
            quantityPercentage = getLayoutParams().width;
        } else if (groupPurchaseFlashSale.getQuantityPercentage() <= 0.3f) {
            quantityPercentage = C1FZO.LIZJ(46);
        } else if (groupPurchaseFlashSale.getQuantityPercentage() > 0.9f) {
            quantityPercentage = C1FZO.LIZJ(146);
        } else {
            quantityPercentage = ((int) (((groupPurchaseFlashSale.getQuantityPercentage() - 0.3f) / 0.6f) * C1FZO.LIZJ(92))) + C1FZO.LIZJ(54);
        }
        this.g = quantityPercentage;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f084dea);
        lightenImageRequestBuilderLoad.into(this.a);
        lightenImageRequestBuilderLoad.display();
        SmartImageView smartImageView = this.a;
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        layoutParams.width = this.g;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        LIZIZ();
    }

    public final void LIZ(GroupPurchaseFlashSale groupPurchaseFlashSale) throws NumberFormatException {
        long j;
        String endTime;
        String startTime;
        this.f = groupPurchaseFlashSale;
        long j2 = 0;
        if (groupPurchaseFlashSale != null && (startTime = groupPurchaseFlashSale.getStartTime()) != null) {
            j = Long.parseLong(startTime);
        } else {
            j = 0;
        }
        long j3 = 1000;
        this.d = j * j3;
        if (groupPurchaseFlashSale != null && (endTime = groupPurchaseFlashSale.getEndTime()) != null) {
            j2 = Long.parseLong(endTime);
        }
        long j4 = j2 * j3;
        this.e = j4;
        long j5 = this.d;
        long jLJIIJ = C2343121Gh1.LJIIJ();
        if (j5 <= jLJIIJ && jLJIIJ <= j4) {
            LIZJ();
        } else {
            LIZLLL();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.v.FlashSaleView", "com_ss_android_ugc_aweme_live_goodsshelves_view_FlashSaleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0amI] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0amJ] */
    public FlashSaleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = C1FZO.LIZJ(46);
        this.h = new Runnable() { // from class: X.0amI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        };
        this.i = new Runnable() { // from class: X.0amJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        };
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d29cc, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ndt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = smartImageView;
        smartImageView.getHierarchy().setActualImageFocusPoint(new PointF(0.0f, 0.0f));
        smartImageView.setActualImageScaleType(ScaleType.FOCUS_CROP);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_l_res_0x7f0ab7f9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._11g_res_0x7f0ab613);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
