package com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style;

import X.C1025120cfr;
import X.C1031830cqg;
import X.C10787043q;
import X.C196U;
import X.C19818112Zc;
import X.C21403518ik;
import X.C215285196y;
import X.C215289197c;
import X.InterfaceC215268196h;
import Y.AUListenerS208S0200000_1;
import Y.AUListenerS213S0100000_29;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.AdComponentBigFontExp4;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.ButtonViewHolder;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.homepage.grid.PadHomepageGridServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class BaseNativeButtonView implements InterfaceC215268196h {
    public final C196U LIZ;
    public final ButtonViewHolder LIZIZ;
    public int LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public ObjectAnimator LJIILIIL;
    public ObjectAnimator LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;

    @Override // X.InterfaceC215268196h
    public void LIZIZ() {
    }

    @Override // X.InterfaceC215268196h
    public void LJ() {
    }

    @Override // X.InterfaceC215268196h
    public final int LJIILIIL() {
        return this.LIZJ;
    }

    public final ImageView LJIIZILJ() {
        return (ImageView) this.LJIIIIZZ.getValue();
    }

    public final ViewGroup LJIJ() {
        return (ViewGroup) this.LJ.getValue();
    }

    public final Context LJIJI() {
        return (Context) this.LIZLLL.getValue();
    }

    public final View LJIJJ() {
        return (View) this.LJIIJJI.getValue();
    }

    public final View LJIJJLI() {
        return (View) this.LJIIL.getValue();
    }

    public final ViewGroup LJIL() {
        return (ViewGroup) this.LJFF.getValue();
    }

    public final TextView LJJ() {
        return (TextView) this.LJIIIZ.getValue();
    }

    public final TextView LJJI() {
        return (TextView) this.LJIIJ.getValue();
    }

    public final C215285196y LJJIFFI() {
        return (C215285196y) this.LJI.getValue();
    }

    @Override // X.InterfaceC215268196h
    public final String getTitleText() {
        return LJJI().getText().toString();
    }

    @Override // X.InterfaceC215268196h
    public void unBindView() {
        LJIILLIIL();
        LJJ().setVisibility(8);
        LJIJJLI().setVisibility(8);
        LJIJJ().setVisibility(8);
    }

    @Override // X.InterfaceC215268196h
    public final void LIZJ() throws Resources.NotFoundException {
        int dimensionPixelOffset = LJIJI().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070306);
        if (!LargeFontModeService.LIZ().isLargeFontMode()) {
            dimensionPixelOffset -= (int) (UIUtils.dip2Px(LJIJI(), 5.0f) + 0.5d);
        }
        AdShowUtilsServiceImpl.LJI().LIZJ(LJIJ(), dimensionPixelOffset, 300, false);
    }

    @Override // X.InterfaceC215268196h
    public final void LJIIJJI() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 48));
        valueAnimatorOfFloat.start();
    }

    public final void LJIILLIIL() {
        ObjectAnimator objectAnimator = this.LJIILIIL;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        LJIJJ().clearAnimation();
        ObjectAnimator objectAnimator2 = this.LJIILJJIL;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        LJIJJLI().clearAnimation();
        LJIJJ().setBackground(null);
        LJIJJLI().setBackground(null);
    }

    @Override // X.InterfaceC215268196h
    public final void LJIIL() {
        LJIILLIIL();
        LJIJJ().setVisibility(0);
        LJIJJ().setBackgroundResource(R.drawable.__res_0x7f081281);
        float screenWidth = UIUtils.getScreenWidth(LJIJI());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJIJJ(), "translationX", -screenWidth, screenWidth);
        this.LJIILIIL = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(1500L);
        }
        ObjectAnimator objectAnimator = this.LJIILIIL;
        if (objectAnimator != null) {
            objectAnimator.setRepeatCount(0);
        }
        ObjectAnimator objectAnimator2 = this.LJIILIIL;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
    }

    @Override // X.InterfaceC215268196h
    public void LJFF() {
        boolean z;
        boolean z2;
        boolean z3;
        AwemeRawAd awemeRawAdLIZIZ;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(LJIJI(), LJJIFFI().LJI));
        ViewGroup.LayoutParams layoutParams = LJIIZILJ().getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = LJIL().getLayoutParams();
        Aweme awemeLIZ = this.LIZ.LIZ();
        boolean z4 = true;
        if (awemeLIZ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ)) != null && awemeRawAdLIZIZ.isHardAd()) {
            z = true;
        } else {
            z = false;
        }
        if (C21403518ik.LIZ(AwemeRawAdExtensions.LIZIZ(this.LIZ.LIZ())) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZ.LIZ());
        if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getRit() == 40001) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!AdComponentBigFontExp4.LIZ() || !z || !z2 || !z3) {
            z4 = false;
        }
        if (z4) {
            C1031830cqg.LIZJ(LJJ(), CommonAdUtilsKt.LIZLLL());
            C1031830cqg.LIZJ(LJJI(), CommonAdUtilsKt.LIZLLL());
        } else if (layoutParams2 != null) {
            float fDip2Px = UIUtils.dip2Px(LJIJI(), LJJIFFI().LIZ);
            if (CommonAdUtilsKt.LIZLLL() > 1.0f) {
                fDip2Px *= CommonAdUtilsKt.LIZLLL();
            }
            layoutParams2.height = (int) fDip2Px;
        }
        if (layoutParams != null) {
            float fDip2Px2 = UIUtils.dip2Px(LJIJI(), LJJIFFI().LJ);
            if (CommonAdUtilsKt.LIZLLL() > 1.0f) {
                fDip2Px2 *= CommonAdUtilsKt.LIZLLL();
            }
            layoutParams.width = (int) fDip2Px2;
            float fDip2Px3 = UIUtils.dip2Px(LJIJI(), LJJIFFI().LJFF);
            if (CommonAdUtilsKt.LIZLLL() > 1.0f) {
                fDip2Px3 *= CommonAdUtilsKt.LIZLLL();
            }
            layoutParams.height = (int) fDip2Px3;
        }
        LJJ().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIJI(), LJJIFFI().LIZJ));
        LJJI().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIJI(), LJJIFFI().LIZIZ));
        LJIIZILJ().setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIJI(), LJJIFFI().LIZLLL));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIL(), layoutParams2);
        LJIL().setBackground(gradientDrawable);
        C10787043q.LIZ(LJIJ());
        LJIJ().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.196x
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (Build.VERSION.SDK_INT >= 28) {
                    info.setTooltipText(this.LIZ.LJIJI().getResources().getString(R.string.__res_0x7f110ec1));
                }
            }
        });
    }

    @Override // X.InterfaceC215268196h
    public final void LJI() {
        ViewGroup.LayoutParams layoutParams;
        int iMin;
        IPadHomepageGridService iPadHomepageGridServiceLJFF;
        Fragment fragment = this.LIZ.LIZ.getFragment();
        if (fragment == null || (layoutParams = LJIL().getLayoutParams()) == null) {
            return;
        }
        int iLIZ = C215289197c.LIZ(LJIJI());
        if (!PadCommonServiceImpl.LIZJ().isPad() && !FoldCommonServiceImpl.LJFF().isFoldDevice()) {
            layoutParams.width = (iLIZ - ((Number) this.LJIILL.getValue()).intValue()) - ((Number) this.LJIILLIIL.getValue()).intValue();
            C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("draw_ad", "adtrace_try_show", AwemeRawAdExtensions.LIZIZ(this.LIZ.LIZ()), null);
            c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(layoutParams.width), "width");
            c19818112ZcOnAdEventWithRefer.LIZJ(ProfileManager.VERSION, "is_check_ui");
            c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(iLIZ), "screen_width");
            c19818112ZcOnAdEventWithRefer.LIZJ("0", "is_fit_old");
            c19818112ZcOnAdEventWithRefer.LJIIIZ();
        } else {
            if ((fragment instanceof C1025120cfr) && this.LIZ.LIZ.getEventType() != null) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadHomepageGridService.class, false);
                if (serviceFromMap != null) {
                    iPadHomepageGridServiceLJFF = (IPadHomepageGridService) serviceFromMap;
                } else {
                    iPadHomepageGridServiceLJFF = PadHomepageGridServiceImpl.LJFF();
                }
                String eventType = this.LIZ.LIZ.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                iPadHomepageGridServiceLJFF.LIZ(fragment, eventType, new ALambdaS517S0200000_44(this, layoutParams, 13));
            }
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                iMin = (int) UIUtils.dip2Px(LJIJI(), 500.0f);
            } else {
                DuxWindowAdaptManager.INSTANCE.getClass();
                iMin = (int) Math.min((DuxWindowAdaptManager.LJI(null).LIZJ - ((Number) this.LJIILL.getValue()).intValue()) - ((Number) this.LJIILLIIL.getValue()).intValue(), UIUtils.dip2Px(LJIJI(), 500.0f));
            }
            layoutParams.width = iMin;
            ViewGroup viewGroupLJIJ = LJIJ();
            ViewGroup.LayoutParams layoutParams2 = LJIJ().getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = layoutParams.width;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJIJ, layoutParams2);
            C19818112Zc c19818112ZcOnAdEventWithRefer2 = AdLogService.LJI().onAdEventWithRefer("draw_ad", "adtrace_try_show", AwemeRawAdExtensions.LIZIZ(this.LIZ.LIZ()), null);
            c19818112ZcOnAdEventWithRefer2.LIZJ(Integer.valueOf(layoutParams.width), "width");
            c19818112ZcOnAdEventWithRefer2.LIZJ(ProfileManager.VERSION, "is_check_ui");
            c19818112ZcOnAdEventWithRefer2.LIZJ(Integer.valueOf(iLIZ), "screen_width");
            c19818112ZcOnAdEventWithRefer2.LIZJ(ProfileManager.VERSION, "is_fit_old");
            c19818112ZcOnAdEventWithRefer2.LJIIIZ();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIL(), layoutParams);
    }

    @Override // X.InterfaceC215268196h
    public final void setText(CharSequence charSequence) {
        this.LIZJ = 1;
        LJIJJ().setVisibility(8);
        LJIJJLI().setVisibility(8);
        LJJI().setVisibility(0);
        LJJI().setText(charSequence);
        LJJI().setContentDescription(charSequence);
        LJJI().setAlpha(1.0f);
        LJJ().setVisibility(8);
    }

    @Override // X.InterfaceC215268196h
    public final void LJIIIZ(int i) {
        int iDip2Px;
        if (!LargeFontModeService.LIZ().isLargeFontMode()) {
            iDip2Px = (int) (UIUtils.dip2Px(LJIJI(), 5.0f) + 0.5d);
        } else {
            iDip2Px = 0;
        }
        AdShowUtilsServiceImpl.LJI().LIZJ(LJIJ(), iDip2Px, i, true);
        if (!LargeFontModeService.LIZ().isLargeFontMode()) {
            int iDip2Px2 = (int) (UIUtils.dip2Px(LJIJI(), 5.0f) + 0.5d);
            UIUtils.expandClickRegion(LJIJ(), 0, iDip2Px2, 0, iDip2Px2);
        }
    }

    public BaseNativeButtonView(C196U buttonData, ButtonViewHolder buttonViewHolder) {
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
        this.LIZ = buttonData;
        this.LIZIZ = buttonViewHolder;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 197));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 196));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 202));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 206));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 205));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 195));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 203));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 204));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, CameraPositionSearchWaitTime.DEFAULT));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 201));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 198));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 199));
    }

    @Override // X.InterfaceC215268196h
    public void LJIIIIZZ(float f, int i, int i2) {
        Drawable background = LJIL().getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        if (i2 == 0) {
            gradientDrawable.setColor(i);
            LJIL().setBackground(gradientDrawable);
            LJJI().setAlpha(f);
            LJIIZILJ().setAlpha(f);
            return;
        }
        gradientDrawable.setColor(this.LIZ.LIZLLL);
        ViewGroup viewGroupLJIL = LJIL();
        int i3 = this.LIZ.LIZLLL;
        long j = i2;
        if (viewGroupLJIL != null) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i3), Integer.valueOf(i));
            valueAnimatorOfObject.addUpdateListener(new AUListenerS208S0200000_1(gradientDrawable, viewGroupLJIL, 21));
            valueAnimatorOfObject.setDuration(j);
            valueAnimatorOfObject.start();
        }
        LJJI().animate().alpha(f).setDuration(j).start();
        LJIIZILJ().animate().alpha(f).setDuration(j).start();
    }
}
