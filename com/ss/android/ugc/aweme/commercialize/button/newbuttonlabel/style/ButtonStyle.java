package com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style;

import X.C146D;
import X.C196U;
import X.C215283196w;
import X.C215285196y;
import X.InterfaceC215268196h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.ButtonViewHolder;
import com.ss.android.ugc.aweme.commercialize.button.shinestyle.BrandShineStyleManager;
import com.ss.android.ugc.aweme.commercialize.button.shinestyle.ShineGradientDraweeView;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonStyleAB;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public abstract class ButtonStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonStyle[] $VALUES;
    public static final ButtonStyle BRAND_NEW_STYLE;
    public static final ButtonStyle COMMON_BUTTON_STYLE;
    public static final ButtonStyle SPLASH_STYLE;
    public static final ButtonStyle WHITE_BUTTON_STYLE;

    public ButtonStyle() {
        throw null;
    }

    public static EnumEntries<ButtonStyle> getEntries() {
        return $ENTRIES;
    }

    public abstract /* synthetic */ InterfaceC215268196h getNativeButtonView(C196U c196u, ButtonViewHolder buttonViewHolder);

    public abstract /* synthetic */ C215285196y getNativeButtonViewParams();

    public abstract /* synthetic */ boolean shouldLoad(C146D c146d);

    public static ButtonStyle[] values() {
        return (ButtonStyle[]) $VALUES.clone();
    }

    static {
        ButtonStyle buttonStyle = new ButtonStyle("WHITE_BUTTON_STYLE", 0) { // from class: com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle.WHITE_BUTTON_STYLE
            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public C215285196y getNativeButtonViewParams() {
                return new C215285196y(36.0f, 20.0f, 20.0f, 8.0f, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ae);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public boolean shouldLoad(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return NativeButtonStyleAB.LIZ(provider.getAweme());
            }

            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public InterfaceC215268196h getNativeButtonView(final C196U buttonData, final ButtonViewHolder buttonViewHolder) {
                Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
                return new C215283196w(buttonData, buttonViewHolder) { // from class: X.196i
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(buttonData, buttonViewHolder);
                        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                        Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView, X.InterfaceC215268196h
                    public final void LJIIIIZZ(float f, int i, int i2) {
                        super.LJIIIIZZ(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.LIZIZ(), R.color.white), 0);
                    }
                };
            }
        };
        WHITE_BUTTON_STYLE = buttonStyle;
        ButtonStyle buttonStyle2 = new ButtonStyle("COMMON_BUTTON_STYLE", 1) { // from class: com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle.COMMON_BUTTON_STYLE
            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public C215285196y getNativeButtonViewParams() {
                return new C215285196y(0.0f, 0.0f, 0.0f, 0.0f, NitaOptAB.OPEN_ALL);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public boolean shouldLoad(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return !NativeButtonStyleAB.LIZ(provider.getAweme());
            }

            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public InterfaceC215268196h getNativeButtonView(C196U buttonData, ButtonViewHolder buttonViewHolder) {
                Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
                return new C215283196w(buttonData, buttonViewHolder);
            }
        };
        COMMON_BUTTON_STYLE = buttonStyle2;
        ButtonStyle buttonStyle3 = new ButtonStyle("SPLASH_STYLE", 2) { // from class: com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle.SPLASH_STYLE
            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public C215285196y getNativeButtonViewParams() {
                return new C215285196y(0.0f, 0.0f, 0.0f, 0.0f, NitaOptAB.OPEN_ALL);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public boolean shouldLoad(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                return CommonAdDataBaseUtils.LJJJ(provider.getAweme());
            }

            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public InterfaceC215268196h getNativeButtonView(final C196U buttonData, final ButtonViewHolder buttonViewHolder) {
                Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
                return new C215283196w(buttonData, buttonViewHolder) { // from class: X.196g
                    public LottieAnimationView LJIIZILJ;

                    @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView, X.InterfaceC215268196h
                    public final void unBindView() {
                        super.unBindView();
                        LottieAnimationView lottieAnimationView = this.LJIIZILJ;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setVisibility(8);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView, X.InterfaceC215268196h
                    public final void LJFF() {
                        super.LJFF();
                        this.LJIIZILJ = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIL(), R.id._01__res_0x7f0aafec);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(buttonData, buttonViewHolder);
                        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                        Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView, X.InterfaceC215268196h
                    public final void LJIIIIZZ(float f, int i, int i2) {
                        if (CommonAdDataBaseUtils.LJJZ(this.LIZ.LIZ())) {
                            LottieAnimationView lottieAnimationView = this.LJIIZILJ;
                            if (lottieAnimationView != null) {
                                lottieAnimationView.setVisibility(0);
                            }
                        } else {
                            LottieAnimationView lottieAnimationView2 = this.LJIIZILJ;
                            if (lottieAnimationView2 != null) {
                                lottieAnimationView2.setVisibility(8);
                            }
                        }
                        super.LJIIIIZZ(f, i, i2);
                    }
                };
            }
        };
        SPLASH_STYLE = buttonStyle3;
        ButtonStyle buttonStyle4 = new ButtonStyle("BRAND_NEW_STYLE", 3) { // from class: com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle.BRAND_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public C215285196y getNativeButtonViewParams() {
                return new C215285196y(36.0f, 20.0f, 20.0f, 8.0f, 14);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public boolean shouldLoad(C146D provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(provider.getAweme());
                if (awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.getUseAuroraPortal() != 1) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle
            public InterfaceC215268196h getNativeButtonView(final C196U buttonData, final ButtonViewHolder buttonViewHolder) {
                Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
                return new C215283196w(buttonData, buttonViewHolder) { // from class: X.196f
                    public ShineGradientDraweeView LJIIZILJ;
                    public ShineGradientDraweeView LJIJ;
                    public BrandShineStyleManager LJIJI;
                    public View LJIJJ;

                    @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView, X.InterfaceC215268196h
                    public final void unBindView() {
                        super.unBindView();
                        if (this.LJIJI != null) {
                            this.LJIJI = null;
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView, X.InterfaceC215268196h
                    public final void LIZIZ() {
                        ((ViewGroup) this.LJII.getValue()).addView(this.LJIJJ);
                        BrandShineStyleManager brandShineStyleManager = this.LJIJI;
                        if (brandShineStyleManager != null) {
                            brandShineStyleManager.LIZ(this.LIZ.LIZ());
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView, X.InterfaceC215268196h
                    public final void LJ() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.LJII.getValue(), this.LJIJJ);
                        BrandShineStyleManager brandShineStyleManager = this.LJIJI;
                        if (brandShineStyleManager != null) {
                            brandShineStyleManager.LIZJ();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView, X.InterfaceC215268196h
                    public final void LJFF() throws Throwable {
                        ShineGradientDraweeView shineGradientDraweeView;
                        AwemeRawAd awemeRawAdLIZIZ;
                        ShineGradientDraweeView shineGradientDraweeView2;
                        ShineGradientDraweeView shineGradientDraweeView3;
                        super.LJFF();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.LIZIZ()), R.layout.__res_0x7f0d1ec6, LJIL(), false);
                        this.LJIJJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        ShineGradientDraweeView shineGradientDraweeView4 = null;
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                            shineGradientDraweeView = (ShineGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_3_res_0x7f0a133e);
                        } else {
                            shineGradientDraweeView = null;
                        }
                        this.LJIIZILJ = shineGradientDraweeView;
                        View view = this.LJIJJ;
                        if (view != null) {
                            shineGradientDraweeView4 = (ShineGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_4_res_0x7f0a133f);
                        }
                        this.LJIJ = shineGradientDraweeView4;
                        Aweme awemeLIZ = this.LIZ.LIZ();
                        if (awemeLIZ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ)) != null && (shineGradientDraweeView2 = this.LJIIZILJ) != null && (shineGradientDraweeView3 = this.LJIJ) != null && awemeRawAdLIZIZ.getUseAuroraPortal() == 1 && this.LJIJI == null) {
                            shineGradientDraweeView2.setRadius(8.0f);
                            shineGradientDraweeView3.setRadius(8.0f);
                            this.LJIJI = new BrandShineStyleManager(shineGradientDraweeView2, shineGradientDraweeView3, this.LIZ.LIZIZ());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(buttonData, buttonViewHolder);
                        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
                        Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.BaseNativeButtonView, X.InterfaceC215268196h
                    public final void LJIIIIZZ(float f, int i, int i2) {
                        AwemeRawAd awemeRawAdLIZIZ;
                        BrandShineStyleManager brandShineStyleManager;
                        if (this.LJIJI == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZ.LIZ())) == null || awemeRawAdLIZIZ.getUseAuroraPortal() != 1 || i == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000") || (((brandShineStyleManager = this.LJIJI) != null && brandShineStyleManager.LIZIZ()) || f != 1.0f)) {
                            super.LJIIIIZZ(f, i, i2);
                            return;
                        }
                        BrandShineStyleManager brandShineStyleManager2 = this.LJIJI;
                        if (brandShineStyleManager2 != null) {
                            brandShineStyleManager2.LIZLLL(i);
                        }
                        super.LJIIIIZZ(1.0f, this.LIZ.LIZJ, LivePhotoEditExperiments.DEFAULT);
                    }
                };
            }
        };
        BRAND_NEW_STYLE = buttonStyle4;
        ButtonStyle[] buttonStyleArr = {buttonStyle, buttonStyle2, buttonStyle3, buttonStyle4};
        $VALUES = buttonStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonStyleArr);
    }

    public static ButtonStyle valueOf(String str) {
        return (ButtonStyle) Enum.valueOf(ButtonStyle.class, str);
    }

    public ButtonStyle(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
