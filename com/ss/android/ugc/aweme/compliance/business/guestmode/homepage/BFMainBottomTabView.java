package com.ss.android.ugc.aweme.compliance.business.guestmode.homepage;

import O.O;
import X.C0XNL;
import X.C1312860k9x;
import X.C1312880k9z;
import X.C2207811BMi;
import X.InterfaceC20282114Ho;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.compliance.business.guestmode.homepage.BFMainBottomTabView;
import com.ss.android.ugc.aweme.experiment.HpTabBarDisableManualReleaseBitmapExp;
import com.ss.android.ugc.aweme.experiment.HpTabBarSupportsTransparentSkinExp;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class BFMainBottomTabView extends FrameLayout {
    public final DuxImageView a;
    public final LinearLayout b;
    public final AppCompatImageView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final DuxImageView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public Drawable i;
    public Drawable j;
    public HashMap<String, Bitmap> k;
    public HashMap<String, Bitmap> l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<Integer, Pair<Drawable, Drawable>> f9235m;
    public int n;

    public final DuxImageView getConfigBg() {
        return this.a;
    }

    public final DuxImageView getDivEntrance() {
        return this.f;
    }

    public final LinearLayout getLlMainBottom() {
        return this.b;
    }

    public final AppCompatImageView getRefreshIcon() {
        return this.c;
    }

    public final DuxTextView getTvHome() {
        return this.d;
    }

    public final DuxTextView getTvMessage() {
        return this.g;
    }

    public final DuxTextView getTvSecond() {
        return this.e;
    }

    public final DuxTextView getTvUser() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2207811BMi.LIZIZ.LIZLLL("BFMainBottomTabView", "onDetachedFromWindow");
        C1312880k9z.LIZIZ.LJI(ConfigMode.BASIC_FUNCTION, new C1312860k9x(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2207811BMi.LIZIZ.LIZLLL("BFMainBottomTabView", "onDetachedFromWindow");
        LIZIZ();
        C1312880k9z.LIZIZ.LJ(null);
    }

    public final void LIZ() {
        Pair<Drawable, Drawable> pair;
        int measuredWidth = getMeasuredWidth();
        if (measuredWidth == 0) {
            pair = TuplesKt.to(this.j, this.i);
        } else if (this.f9235m.containsKey(Integer.valueOf(measuredWidth))) {
            pair = this.f9235m.get(Integer.valueOf(measuredWidth));
            if (pair == null) {
                pair = TuplesKt.to(this.j, this.i);
            }
        } else {
            IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
            Drawable drawableLJIILL = iHomepageServiceLJII.LJIILL(measuredWidth, this.l);
            if (drawableLJIILL == null) {
                drawableLJIILL = this.j;
            }
            Drawable drawableLJIILL2 = iHomepageServiceLJII.LJIILL(measuredWidth, this.k);
            if (drawableLJIILL2 == null) {
                drawableLJIILL2 = this.i;
            }
            this.f9235m.put(Integer.valueOf(measuredWidth), TuplesKt.to(drawableLJIILL, drawableLJIILL2));
            pair = TuplesKt.to(drawableLJIILL, drawableLJIILL2);
        }
        Drawable first = pair.getFirst();
        if (first == null) {
            first = this.j;
        }
        if ((pair.getSecond() != null || this.i != null) && first != null) {
            if (!((Boolean) HpTabBarSupportsTransparentSkinExp.LIZ.getValue()).booleanValue() || !C1312880k9z.LIZIZ.LIZ()) {
                if (getBackground() == null) {
                    C2207811BMi.LIZIZ.LIZLLL("BFMainBottomTabView", "resetConfigBg");
                    this.a.setBackground(null);
                    return;
                } else if (getBackground().getAlpha() == 0) {
                    C2207811BMi.LIZIZ.LIZLLL("BFMainBottomTabView", "resetConfigBg");
                    this.a.setBackground(null);
                    return;
                }
            }
            this.a.setBackground(first);
        }
    }

    public final void LIZIZ() {
        Set<Map.Entry<String, Bitmap>> setEntrySet;
        Set<Map.Entry<String, Bitmap>> setEntrySet2;
        if (!((Boolean) HpTabBarDisableManualReleaseBitmapExp.LIZ.getValue()).booleanValue()) {
            try {
                HashMap<String, Bitmap> map = this.k;
                if (map != null && (setEntrySet2 = map.entrySet()) != null) {
                    Iterator<T> it = setEntrySet2.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (!((Bitmap) entry.getValue()).isRecycled()) {
                            ((Bitmap) entry.getValue()).recycle();
                        }
                    }
                }
                HashMap<String, Bitmap> map2 = this.l;
                if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                    Iterator<T> it2 = setEntrySet.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        if (!((Bitmap) entry2.getValue()).isRecycled()) {
                            ((Bitmap) entry2.getValue()).recycle();
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.gue1.ho.bfm", "releaseBackgroundRes", "java/lang/Throwable", ProfileManager.VERSION);
                C2207811BMi.LIZIZ.LIZ("BFMainBottomTabView", O.C("releaseBackgroundRes ", th.getMessage()));
            }
        }
        this.i = null;
        this.j = null;
        HashMap<String, Bitmap> map3 = this.k;
        if (map3 != null) {
            map3.clear();
        }
        HashMap<String, Bitmap> map4 = this.l;
        if (map4 != null) {
            map4.clear();
        }
        this.f9235m.clear();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.ho.bfm", "com_ss_android_ugc_aweme_compliance_business_guestmode_homepage_BFMainBottomTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BFMainBottomTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9235m = new HashMap<>();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1ef7, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bwv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bwu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vt__res_0x7f0a8efb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qd2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qd3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f_i_res_0x7f0a2c6f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gl1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gmu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        C1312880k9z c1312880k9z = C1312880k9z.LIZIZ;
        c1312880k9z.LJI(ConfigMode.BASIC_FUNCTION, new C1312860k9x(this));
        c1312880k9z.LJ(new InterfaceC20282114Ho() { // from class: X.0k9w
            @Override // X.InterfaceC20282114Ho
            public final void LIZ(boolean z) {
                if (!z) {
                    this.LIZ.LIZIZ();
                    this.LIZ.getConfigBg().setBackground(null);
                } else {
                    BFMainBottomTabView bFMainBottomTabView = this.LIZ;
                    bFMainBottomTabView.LIZIZ();
                    C1312880k9z.LIZIZ.LJI(ConfigMode.BASIC_FUNCTION, new C1312860k9x(bFMainBottomTabView));
                }
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.n != getMeasuredWidth()) {
            this.n = getMeasuredWidth();
            LIZ();
        }
    }
}
