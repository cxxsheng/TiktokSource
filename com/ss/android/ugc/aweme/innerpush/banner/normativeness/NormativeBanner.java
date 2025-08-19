package com.ss.android.ugc.aweme.innerpush.banner.normativeness;

import X.C0XNL;
import X.InterfaceC1861020yQ5;
import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushActionTextExperiment;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushFixQrCodeSetting;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIntensifyActionAreaSettings;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerImgRes;
import com.ss.android.ugc.aweme.innerpush.api.model.BaseBannerBuildParam;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerBuildParams;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.innerpush.banner.normativeness.AbsBaseNormativeBanner;
import com.ss.android.ugc.aweme.innerpush.banner.widget.PaddingGradientDrawable;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushBizMobUtils;
import com.ss.android.ugc.aweme.innerpush.preload.InnerPushViewPreloader;
import com.ss.android.ugc.aweme.innerpush.tools.ExViewStub;
import com.ss.android.ugc.aweme.innerpush.tools.FrescoLoadParamsBuilder;
import com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.innerpush.tools.NormativeBannerHelper;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS173S0101000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class NormativeBanner extends AbsBaseNormativeBanner implements View.OnTouchListener {
    public static final Companion Companion = new Companion();
    public static NormativeBanner normativeBannerInstance;
    public final View contentView;
    public float curTransX;
    public boolean hasMoved;
    public int[] lastFirstLineOrder;
    public float lastMoveVelocity;
    public int[] lastSecondLineOrder;
    public long lastTime;
    public float lastTransX;
    public float lastTransY;
    public final CircleImageView mAvatarCircleIv;
    public final LinearLayout mAvatarCustomPlaceHolder;
    public final CircleImageView mAvatarIconIv;
    public final LottieAnimationView mAvatarIvLottie;
    public final FrameLayout mAvatarPlaceHolder;
    public final ExViewStub mAvatarSmallIconIv;
    public final ExViewStub mAvatarSquare;
    public final View mButtonLeftMarginHolder;
    public final View mContentView;
    public final SmartImageView mDescriptionIconIv;
    public final View mHeightHolder;
    public RemoteImageView mLine1ChatIconIv;
    public final FrameLayout mLine1Posi0;
    public View mLine1Posi0MainTitleView;
    public final FrameLayout mLine1Posi1;
    public View mLine1Posi1ChatIconView;
    public final FrameLayout mLine1Posi2;
    public View mLine1Posi2TagView;
    public final FrameLayout mLine1Posi3;
    public View mLine1Posi3TitleSecondView;
    public RemoteImageView mLine2ChatIconIv;
    public final FrameLayout mLine2Posi0;
    public View mLine2Posi0ChatIconView;
    public final FrameLayout mLine2Posi1;
    public View mLine2Posi1DescriptionFirstView;
    public final FrameLayout mLine2Posi2;
    public View mLine2Posi2DescriptionView;
    public NormativeBannerBuildParams mParams;
    public final ExViewStub mPushAvatarStubLeft;
    public final ExViewStub mPushAvatarStubRight;
    public final ExViewStub mTailArrowIv;
    public final ExViewStub mTailCircleLayerIv;
    public final ExViewStub mTailCoverIv;
    public final ExViewStub mTailLeftIv;
    public final FrameLayout mTailPlaceHolder;
    public final ExViewStub mTailRightIv;
    public final DuxTextView mTailTextTv;
    public final LinearLayout mTailTextWrapper;
    public InterfaceC1861020yQ5 streak;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner
    public View getContentView() {
        return this.contentView;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner
    public DuxTextView getMTailTextTv() {
        return this.mTailTextTv;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner
    public void onDestroy() {
        NormativeBannerBuildParams normativeBannerBuildParams = this.mParams;
        if (normativeBannerBuildParams != null) {
            normativeBannerBuildParams.onDestroy();
        }
        this.mParams = null;
    }

    public static final class Companion {
        public final NormativeBanner obtain() {
            if (NormativeBanner.normativeBannerInstance == null) {
                NormativeBanner.normativeBannerInstance = new NormativeBanner();
            }
            NormativeBanner normativeBanner = NormativeBanner.normativeBannerInstance;
            Intrinsics.checkNotNull(normativeBanner);
            return normativeBanner;
        }
    }

    private final void adaptBigFontModeOpt() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (AbsBaseNormativeBanner.Companion.getScaleRatio() <= 1.0f) {
            return;
        }
        FrameLayout frameLayout = this.mLine1Posi0;
        ViewGroup.LayoutParams layoutParams = null;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = -2;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        }
        scaleView(this.mTailArrowIv.getRealView(), calculateTailImgScaleRatio(12));
        if (this.mTailLeftIv.getVisibility() == 0) {
            View realView = this.mTailLeftIv.getRealView();
            if (realView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView, R.id.z0l)) != null) {
                scaleView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, calculateTailImgScaleRatio(44));
            }
            View realView2 = this.mTailLeftIv.getRealView();
            if (realView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView2, R.id.z0m)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = -2;
                } else {
                    layoutParams3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams3);
            }
        }
        if (this.mTailRightIv.getVisibility() == 0) {
            View realView3 = this.mTailRightIv.getRealView();
            if (realView3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView3, R.id.z0o)) != null) {
                scaleView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, calculateTailImgScaleRatio(44));
            }
            View realView4 = this.mTailRightIv.getRealView();
            if (realView4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView4, R.id.z0p)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.width = -2;
                    layoutParams = layoutParams4;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
        }
    }

    private final void adjustConstraintChain() {
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        int i = 0;
        do {
            boolean zOptContentView = InnerPushOptExp.INSTANCE.optContentView();
            int i2 = R.id.ak8;
            ConstraintLayout.LayoutParams layoutParams3 = null;
            if (!zOptContentView) {
                if (getLine2ParentView(i) != null) {
                    FrameLayout line2ParentView = getLine2ParentView(i);
                    Intrinsics.checkNotNull(line2ParentView);
                    if (line2ParentView.getChildCount() > 0 && i != 0) {
                        FrameLayout frameLayout = this.mLine1Posi0;
                        ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
                        if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                            if (i != 1) {
                                if (i == 2) {
                                    i2 = R.id.ak__res_0x7f0a0856;
                                }
                            } else {
                                i2 = R.id.ak9;
                            }
                            layoutParams2.bottomToTop = i2;
                            layoutParams3 = layoutParams2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams3);
                    }
                }
            } else if (getLine2ParentView(i) != null) {
                FrameLayout line2ParentView2 = getLine2ParentView(i);
                Intrinsics.checkNotNull(line2ParentView2);
                if (line2ParentView2.getChildCount() > 0) {
                    FrameLayout line2ParentView3 = getLine2ParentView(i);
                    Intrinsics.checkNotNull(line2ParentView3);
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(line2ParentView3, 0).getVisibility() == 0) {
                        FrameLayout frameLayout2 = this.mLine1Posi0;
                        ViewGroup.LayoutParams layoutParams5 = frameLayout2.getLayoutParams();
                        if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams5) != null) {
                            if (i != 1) {
                                if (i == 2) {
                                    i2 = R.id.ak__res_0x7f0a0856;
                                }
                            } else {
                                i2 = R.id.ak9;
                            }
                            layoutParams.bottomToTop = i2;
                            layoutParams3 = layoutParams;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams3);
                    }
                }
            }
            i++;
        } while (i < 3);
    }

    private final void modifyTailTextBg() {
        boolean z;
        int iRoundToInt;
        float fFloatValue;
        DisplayMetrics displayMetrics;
        float fFloatValue2;
        DisplayMetrics displayMetrics2;
        float fFloatValue3;
        DisplayMetrics displayMetrics3;
        ViewGroup.LayoutParams layoutParams = null;
        this.mTailTextWrapper.setBackground(null);
        LinearLayout linearLayout = this.mTailTextWrapper;
        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
        if (getMTailTextTv().getVisibility() == 0) {
            NormativeBannerBuildParams normativeBannerBuildParams = this.mParams;
            if (normativeBannerBuildParams != null && normativeBannerBuildParams.getEmphasizedButton()) {
                z = true;
            } else {
                z = false;
            }
            String str = "#FE2C55";
            float fFloatValue4 = 1.0f;
            if (z) {
                InnerPushIntensifyActionAreaSettings.Config configPushTailStyle = InnerPushIntensifyActionAreaSettings.pushTailStyle();
                AbsBaseNormativeBanner.Companion companion = AbsBaseNormativeBanner.Companion;
                if (companion.getScaleRatio() > 1.0f && companion.getBigFontOptOpen()) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 7.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    LinearLayout linearLayout2 = this.mTailTextWrapper;
                    ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
                    if (layoutParams3 != null) {
                        Float buttonHeight = configPushTailStyle.getButtonHeight();
                        if (buttonHeight != null) {
                            fFloatValue = buttonHeight.floatValue();
                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                        } else {
                            fFloatValue = 36;
                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                        }
                        layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, displayMetrics));
                        layoutParams = layoutParams3;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
                    iRoundToInt = 0;
                }
                Float buttonInnerPadding = configPushTailStyle.getButtonInnerPadding();
                if (buttonInnerPadding != null) {
                    fFloatValue2 = buttonInnerPadding.floatValue();
                    displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                } else {
                    fFloatValue2 = 18;
                    displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                }
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue2, displayMetrics2));
                PaddingGradientDrawable paddingGradientDrawable = new PaddingGradientDrawable();
                paddingGradientDrawable.setShape(0);
                Float buttonCornerRadius = configPushTailStyle.getButtonCornerRadius();
                if (buttonCornerRadius != null) {
                    fFloatValue3 = buttonCornerRadius.floatValue();
                    displayMetrics3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                } else {
                    fFloatValue3 = 8;
                    displayMetrics3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                }
                paddingGradientDrawable.setCornerRadius(TypedValue.applyDimension(1, fFloatValue3, displayMetrics3));
                String buttonBgColor = configPushTailStyle.getButtonBgColor();
                if (buttonBgColor == null) {
                    buttonBgColor = "#0FFE2C55";
                }
                paddingGradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(buttonBgColor));
                Float buttonBgAlpha = configPushTailStyle.getButtonBgAlpha();
                if (buttonBgAlpha != null) {
                    fFloatValue4 = buttonBgAlpha.floatValue();
                }
                paddingGradientDrawable.setAlpha((int) (fFloatValue4 * 255));
                paddingGradientDrawable.setPaddingCompat(iRoundToInt2, iRoundToInt, iRoundToInt2, iRoundToInt);
                this.mTailTextWrapper.setBackground(paddingGradientDrawable);
                DuxTextView mTailTextTv = getMTailTextTv();
                String textColor = configPushTailStyle.getTextColor();
                if (textColor != null) {
                    str = textColor;
                }
                mTailTextTv.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                Float textAlpha = configPushTailStyle.getTextAlpha();
                if (textAlpha != null) {
                    getMTailTextTv().setAlpha(textAlpha.floatValue());
                    return;
                }
                return;
            }
            if (!InnerPushOptExp.INSTANCE.optContentView()) {
                return;
            }
            LinearLayout linearLayout3 = this.mTailTextWrapper;
            ViewGroup.LayoutParams layoutParams4 = linearLayout3.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = -2;
            } else {
                layoutParams4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams4);
            this.mTailTextWrapper.setPadding(0, 0, 0, 0);
            this.mTailTextWrapper.setBackground(null);
            getMTailTextTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            getMTailTextTv().setAlpha(1.0f);
        }
    }

    public NormativeBanner() {
        View viewInflate;
        if (InnerPushOptExp.INSTANCE.optNitaPreload()) {
            viewInflate = InnerPushViewPreloader.INSTANCE.getContentPreloadView(PageUtil.INSTANCE.getCurrentActivity(), AFLambdaS297S0000000_1.get$arr$(627));
        } else {
            viewInflate = LayoutInflater.from(AppContextManager.INSTANCE.getApplicationContext()).inflate(R.layout.__res_0x7f0d1d4c, (ViewGroup) null);
        }
        Intrinsics.checkNotNull(viewInflate);
        addTestTagView(viewInflate);
        this.contentView = viewInflate;
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.content);
        this.mAvatarPlaceHolder = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.bfr);
        this.mAvatarCustomPlaceHolder = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.bdm);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.avatar_iv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mAvatarCircleIv = (CircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.bez);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mAvatarIvLottie = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.mAvatarSquare = new ExViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.bf9));
        this.mPushAvatarStubRight = new ExViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.u8d));
        this.mPushAvatarStubLeft = new ExViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.u8f));
        this.mAvatarIconIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.bet);
        this.mAvatarSmallIconIv = new ExViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.bf6));
        this.mLine1Posi0 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ak4);
        this.mLine1Posi1 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ak5);
        this.mLine1Posi2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ak6);
        this.mLine1Posi3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ak7);
        this.mLine2Posi0 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ak8);
        this.mLine2Posi1 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ak9);
        this.mLine2Posi2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ak__res_0x7f0a0856);
        this.mDescriptionIconIv = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.fxf);
        this.mTailPlaceHolder = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.z0n);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.zz__res_0x7f0aa93a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mTailTextTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.z0t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mTailTextWrapper = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.mButtonLeftMarginHolder = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.cur);
        this.mTailArrowIv = new ExViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.zz__res_0x7f0aa939));
        this.mTailCoverIv = new ExViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.z0i));
        this.mTailCircleLayerIv = new ExViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.z0f));
        this.mTailLeftIv = new ExViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.z0m));
        this.mTailRightIv = new ExViewStub((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.z0p));
        this.mHeightHolder = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.kmx);
    }

    private final void adaptBigFontMode() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        String avatarStyle;
        String avatarStyle2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.LayoutParams layoutParams;
        String bannerStyle;
        int iDp2px;
        AbsBaseNormativeBanner.Companion companion = AbsBaseNormativeBanner.Companion;
        if (companion.getScaleRatio() > 1.0f) {
            View view = this.mHeightHolder;
            ViewGroup.MarginLayoutParams marginLayoutParams5 = null;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                NormativeBannerBuildParams normativeBannerBuildParams = this.mParams;
                if (normativeBannerBuildParams != null) {
                    bannerStyle = normativeBannerBuildParams.getBannerStyle();
                } else {
                    bannerStyle = null;
                }
                if (Intrinsics.areEqual(bannerStyle, "low")) {
                    iDp2px = UnitUtils.dp2px((24 * companion.getScaleRatio()) + 34);
                } else {
                    iDp2px = UnitUtils.dp2px((48 * companion.getScaleRatio()) + 32);
                }
                layoutParams.height = iDp2px;
            }
            FrameLayout frameLayout = this.mLine1Posi0;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = -2;
                } else {
                    layoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
            }
            scaleView(this.mLine1ChatIconIv, companion.getScaleRatio());
            scaleView(this.mLine2ChatIconIv, companion.getScaleRatio());
            scaleView(this.mAvatarCircleIv, companion.getScaleRatio());
            scaleView(this.mAvatarIvLottie, companion.getScaleRatio());
            scaleView(this.mAvatarSquare.getRealView(), companion.getScaleRatio());
            scaleView(this.mPushAvatarStubLeft.getRealView(), companion.getScaleRatio());
            scaleView(this.mPushAvatarStubRight.getRealView(), companion.getScaleRatio());
            View realView = this.mPushAvatarStubLeft.getRealView();
            if (realView != null) {
                ViewGroup.LayoutParams layoutParams3 = realView.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams4.setMargins(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                } else {
                    marginLayoutParams4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realView, marginLayoutParams4);
            }
            scaleView(this.mAvatarIconIv, companion.getScaleRatio());
            scaleView(this.mAvatarSmallIconIv.getRealView(), companion.getScaleRatio());
            CircleImageView circleImageView = this.mAvatarIconIv;
            String str = "";
            if (circleImageView != null && circleImageView.getVisibility() == 0) {
                NormativeBannerBuildParams normativeBannerBuildParams2 = this.mParams;
                if (normativeBannerBuildParams2 == null || (avatarStyle2 = normativeBannerBuildParams2.getAvatarStyle()) == null) {
                    avatarStyle2 = "";
                }
                Pair<Integer, Integer> pairCalculateMarginForBigFontMode = calculateMarginForBigFontMode(avatarStyle2, 24, companion.getScaleRatio());
                ViewGroup.LayoutParams layoutParams4 = circleImageView.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams3.setMargins(pairCalculateMarginForBigFontMode.getFirst().intValue(), pairCalculateMarginForBigFontMode.getSecond().intValue(), marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                } else {
                    marginLayoutParams3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleImageView, marginLayoutParams3);
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2 * companion.getScaleRatio(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                circleImageView.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
            }
            View realView2 = this.mAvatarSmallIconIv.getRealView();
            if (realView2 != null && realView2.getVisibility() == 0) {
                NormativeBannerBuildParams normativeBannerBuildParams3 = this.mParams;
                if (normativeBannerBuildParams3 != null && (avatarStyle = normativeBannerBuildParams3.getAvatarStyle()) != null) {
                    str = avatarStyle;
                }
                Pair<Integer, Integer> pairCalculateMarginForBigFontMode2 = calculateMarginForBigFontMode(str, 18, companion.getScaleRatio());
                ViewGroup.LayoutParams layoutParams5 = realView2.getLayoutParams();
                if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                    marginLayoutParams2.setMargins(pairCalculateMarginForBigFontMode2.getFirst().intValue(), pairCalculateMarginForBigFontMode2.getSecond().intValue(), marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                } else {
                    marginLayoutParams2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realView2, marginLayoutParams2);
            }
            DuxTextView mTailTextTv = getMTailTextTv();
            if (mTailTextTv != null) {
                mTailTextTv.setTextSize(15.0f);
            }
            scaleView(this.mTailArrowIv.getRealView(), companion.getScaleRatio());
            if (this.mTailCoverIv.getVisibility() == 0) {
                View realView3 = this.mTailCoverIv.getRealView();
                if (realView3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView3, R.id.z0h)) != null) {
                    scaleView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, companion.getScaleRatio());
                }
                View realView4 = this.mTailCoverIv.getRealView();
                if (realView4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView4, R.id.z0i)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
                    if (layoutParams6 != null) {
                        layoutParams6.width = -2;
                    } else {
                        layoutParams6 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, layoutParams6);
                }
            }
            if (this.mTailLeftIv.getVisibility() == 0) {
                View realView5 = this.mTailLeftIv.getRealView();
                if (realView5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView5, R.id.z0l)) != null) {
                    scaleView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, companion.getScaleRatio());
                }
                View realView6 = this.mTailLeftIv.getRealView();
                if (realView6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView6, R.id.z0m)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                    if (layoutParams7 != null) {
                        layoutParams7.width = -2;
                    } else {
                        layoutParams7 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams7);
                }
            }
            if (this.mTailRightIv.getVisibility() == 0) {
                View realView7 = this.mTailRightIv.getRealView();
                if (realView7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView7, R.id.z0o)) != null) {
                    scaleView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, companion.getScaleRatio());
                }
                View realView8 = this.mTailRightIv.getRealView();
                if (realView8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView8, R.id.z0p)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams8 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if (layoutParams8 != null) {
                        layoutParams8.width = -2;
                    } else {
                        layoutParams8 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams8);
                    ViewGroup.LayoutParams layoutParams9 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams9 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams9) != null) {
                        marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (44 * companion.getScaleRatio()) + 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                        marginLayoutParams5 = marginLayoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams5);
                }
            }
        }
    }

    private final void addTestTagView(View view) {
    }

    private final FrameLayout getLine1ParentView(int i) {
        if (i < 0) {
            return null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return this.mLine1Posi3;
                }
                return this.mLine1Posi2;
            }
            return this.mLine1Posi1;
        }
        return this.mLine1Posi0;
    }

    private final boolean isBannerImgResAvailable(BannerImgRes bannerImgRes) {
        if (TextUtils.isEmpty(bannerImgRes.getUrl()) && bannerImgRes.getUrlModel() == null && bannerImgRes.getResID() == -1) {
            return false;
        }
        return true;
    }

    private final boolean savePosition(MotionEvent motionEvent) {
        float rawX;
        this.hasMoved = false;
        float rawY = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = 0.0f;
        }
        this.lastTransX = rawX;
        if (motionEvent != null) {
            rawY = motionEvent.getRawY();
        }
        this.lastTransY = rawY;
        return false;
    }

    public final FrameLayout getLine2ParentView(int i) {
        if (i < 0) {
            return null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return this.mLine2Posi2;
            }
            return this.mLine2Posi1;
        }
        return this.mLine2Posi0;
    }

    public final void logInnerPushEvent(String str) {
        NormativeBannerMobParams mobParams;
        NormativeBannerBuildParams normativeBannerBuildParams = this.mParams;
        if (normativeBannerBuildParams != null && normativeBannerBuildParams.getMobParams() != null) {
            NormativeBannerHelper normativeBannerHelper = NormativeBannerHelper.INSTANCE;
            NormativeBannerBuildParams normativeBannerBuildParams2 = this.mParams;
            if (normativeBannerBuildParams2 != null) {
                mobParams = normativeBannerBuildParams2.getMobParams();
            } else {
                mobParams = null;
            }
            normativeBannerHelper.logInnerPushEvent(str, mobParams);
        }
    }

    private final boolean moveBannerView(MotionEvent motionEvent) {
        float rawX;
        float rawX2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        float rawX3 = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = 0.0f;
        }
        this.lastMoveVelocity = (rawX - this.curTransX) / (jCurrentTimeMillis - this.lastTime);
        if (motionEvent != null) {
            rawX2 = motionEvent.getRawX();
        } else {
            rawX2 = 0.0f;
        }
        this.curTransX = rawX2;
        this.lastTime = jCurrentTimeMillis;
        if (motionEvent != null) {
            rawX3 = motionEvent.getRawX();
        }
        if (Math.abs(rawX3 - this.lastTransX) > 50.0f) {
            this.hasMoved = true;
            return false;
        }
        return false;
    }

    private final boolean resetOrHide(MotionEvent motionEvent) {
        float rawX;
        Function1<Boolean, Unit> closeListener;
        float rawY = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = 0.0f;
        }
        float f = rawX - this.lastTransX;
        if (motionEvent != null) {
            rawY = motionEvent.getRawY();
        }
        if (Math.abs(rawY - this.lastTransY) >= getMTailTextTv().getHeight() * 0.5d) {
            NormativeBannerBuildParams normativeBannerBuildParams = this.mParams;
            if (normativeBannerBuildParams != null && (closeListener = normativeBannerBuildParams.getCloseListener()) != null) {
                closeListener.invoke(Boolean.TRUE);
            }
            return true;
        }
        if (Math.abs(f) > 500.0f || Math.abs(this.lastMoveVelocity) > 2.0f) {
            return true;
        }
        return this.hasMoved;
    }

    private final void resetViewStates(NormativeBannerBuildParams normativeBannerBuildParams) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ConstraintLayout.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        ConstraintLayout.LayoutParams layoutParams2;
        if (!InnerPushOptExp.INSTANCE.optContentView()) {
            return;
        }
        ViewExtensionsKt.LJIIIZ(getContentView());
        this.mAvatarPlaceHolder.setVisibility(0);
        this.mAvatarCustomPlaceHolder.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mAvatarCustomPlaceHolder);
        this.mAvatarCircleIv.setVisibility(8);
        this.mAvatarIvLottie.setVisibility(8);
        this.mAvatarSquare.setVisibility(8);
        this.mPushAvatarStubRight.setVisibility(8);
        this.mPushAvatarStubLeft.setVisibility(8);
        this.mAvatarSmallIconIv.setVisibility(8);
        this.mAvatarIconIv.setVisibility(8);
        int[] iArr = this.lastFirstLineOrder;
        if (iArr != null) {
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                FrameLayout line1ParentView = getLine1ParentView(i);
                if (line1ParentView != null) {
                    ViewGroup.LayoutParams layoutParams3 = line1ParentView.getLayoutParams();
                    if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams2.constrainedWidth = false;
                        layoutParams2.matchConstraintMinWidth = 0;
                    } else {
                        layoutParams2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(line1ParentView, layoutParams2);
                }
                if (iArr[i] != normativeBannerBuildParams.getFirstLineOrder()[i]) {
                    if (line1ParentView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(line1ParentView);
                    }
                } else if (line1ParentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(line1ParentView, 0)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setVisibility(8);
                }
            }
        }
        int[] iArr2 = this.lastSecondLineOrder;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                FrameLayout line2ParentView = getLine2ParentView(i2);
                if (line2ParentView != null) {
                    ViewGroup.LayoutParams layoutParams4 = line2ParentView.getLayoutParams();
                    if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                        layoutParams.constrainedWidth = false;
                        layoutParams.matchConstraintMinWidth = 0;
                    } else {
                        layoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(line2ParentView, layoutParams);
                }
                if (iArr2[i2] != normativeBannerBuildParams.getSecondLineOrder()[i2]) {
                    if (line2ParentView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(line2ParentView);
                    }
                } else if (line2ParentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(line2ParentView, 0)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                }
            }
        }
        this.mDescriptionIconIv.setVisibility(8);
        this.mTailPlaceHolder.setVisibility(8);
        this.mTailTextWrapper.setVisibility(8);
        getMTailTextTv().setVisibility(8);
        this.mTailArrowIv.setVisibility(8);
        this.mTailCoverIv.setVisibility(8);
        this.mTailCircleLayerIv.setVisibility(8);
        this.mTailLeftIv.setVisibility(8);
        this.mTailRightIv.setVisibility(8);
    }

    private final void appendTailTextImg(BannerImgRes bannerImgRes) {
        View elementView;
        int iRoundToInt;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InnerPushOptExp innerPushOptExp = InnerPushOptExp.INSTANCE;
        if (innerPushOptExp.optContentView() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mTailTextWrapper, R.id.z0s)) != null) {
            ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (this.mTailTextWrapper.getVisibility() == 0 && isBannerImgResAvailable(bannerImgRes)) {
            if (!innerPushOptExp.optNitaPreload()) {
                elementView = View.inflate(AppContextManager.INSTANCE.getApplicationContext(), R.layout.__res_0x7f0d1d4e, null);
            } else {
                Context context = this.mTailTextWrapper.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                elementView = getElementView(R.layout.__res_0x7f0d1d4e, context);
            }
            int i = -1;
            if (elementView != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(elementView, R.id.z0s)) != null) {
                if (bannerImgRes.getResID() != -1) {
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(imageView);
                    frescoLoadParamsBuilder.setResId(bannerImgRes.getResID());
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder.build());
                } else if (!TextUtils.isEmpty(bannerImgRes.getUrl())) {
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder2 = new FrescoLoadParamsBuilder(imageView);
                    frescoLoadParamsBuilder2.setUrl(bannerImgRes.getUrl());
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder2.build());
                } else if (bannerImgRes.getUrlModel() != null) {
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder3 = new FrescoLoadParamsBuilder(imageView);
                    frescoLoadParamsBuilder3.setUrlModel(bannerImgRes.getUrlModel());
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder3.build());
                }
            }
            if (AbsBaseNormativeBanner.Companion.getBigFontOptOpen()) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4.getTailFontSizeAddition() + 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iRoundToInt, iRoundToInt);
            layoutParams.gravity = 16;
            if (bannerImgRes.getPosi() == 0) {
                layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), layoutParams.bottomMargin);
            } else {
                layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin);
            }
            if (bannerImgRes.getPosi() == 0) {
                i = 0;
            }
            this.mTailTextWrapper.addView(elementView, i, layoutParams);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    private final void bindAvatar(NormativeBannerBuildParams normativeBannerBuildParams) {
        if (normativeBannerBuildParams.getAvatarCustomView() != null) {
            View avatarCustomView = normativeBannerBuildParams.getAvatarCustomView();
            if (avatarCustomView != null) {
                removeSelf(avatarCustomView);
            }
            this.mAvatarCustomPlaceHolder.setVisibility(0);
            this.mAvatarCustomPlaceHolder.addView(normativeBannerBuildParams.getAvatarCustomView(), new LinearLayout.LayoutParams(-2, -1));
            if (normativeBannerBuildParams.getAvatarCustomML() > 1.0d) {
                FrameLayout frameLayout = this.mAvatarPlaceHolder;
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(UnitUtils.dp2px(normativeBannerBuildParams.getAvatarCustomML() - 1), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
                return;
            }
            return;
        }
        String avatarStyle = normativeBannerBuildParams.getAvatarStyle();
        switch (avatarStyle.hashCode()) {
            case -1360216880:
                if (avatarStyle.equals("circle")) {
                    setSingleImg(this.mAvatarCircleIv, normativeBannerBuildParams.getAvatarLeftImgRes(), true);
                    return;
                }
                break;
            case -1325958191:
                if (avatarStyle.equals("double")) {
                    setDoubleAvatarVisible(0, normativeBannerBuildParams.getAvatarLeftImgRes(), normativeBannerBuildParams.getAvatarRightImgRes());
                    return;
                }
                break;
            case 1121299823:
                if (avatarStyle.equals("rectangle")) {
                    setSquareAvatar(normativeBannerBuildParams.getAvatarLeftImgRes(), 42.0d, 56.0d, 0.0d, 4.0d);
                    return;
                }
                break;
            case 1314365604:
                if (avatarStyle.equals("square_24")) {
                    setSquareAvatar(normativeBannerBuildParams.getAvatarLeftImgRes(), 24.0d, 24.0d, 0.0d, 0.0d);
                    return;
                }
                break;
            case 1314365608:
                if (avatarStyle.equals("square_28")) {
                    setSquareAvatar(normativeBannerBuildParams.getAvatarLeftImgRes(), 28.0d, 28.0d, 0.0d, 0.0d);
                    return;
                }
                break;
            case 1314365637:
                if (avatarStyle.equals("square_36")) {
                    setSquareAvatar(normativeBannerBuildParams.getAvatarLeftImgRes(), 36.0d, 36.0d, 10.0d, 0.0d);
                    return;
                }
                break;
            case 1314365664:
                if (avatarStyle.equals("square_42")) {
                    setSquareAvatar(normativeBannerBuildParams.getAvatarLeftImgRes(), 42.0d, 42.0d, 0.0d, 0.0d);
                    return;
                }
                break;
            case 1314365670:
                if (avatarStyle.equals("square_48")) {
                    setSquareAvatar(normativeBannerBuildParams.getAvatarLeftImgRes(), 48.0d, 48.0d, 0.0d, 0.0d);
                    return;
                }
                break;
        }
        this.mAvatarPlaceHolder.setVisibility(8);
        this.mAvatarIconIv.setVisibility(8);
    }

    private final void bindTailCircleLayerImg(final NormativeBannerBuildParams normativeBannerBuildParams) {
        String groupTag;
        String typeTag;
        Long templateId;
        String businessType;
        ImageView imageView;
        View realView;
        InnerPushTemplateInfo templateInfo;
        InnerPushTemplateInfo templateInfo2;
        if (!isBannerImgResAvailable(normativeBannerBuildParams.getTailCircleLayerImgRes())) {
            return;
        }
        InnerPushBizMobUtils innerPushBizMobUtils = InnerPushBizMobUtils.INSTANCE;
        InnerPushMessage pushMessage = normativeBannerBuildParams.getPushMessage();
        if (pushMessage != null && (templateInfo2 = pushMessage.getTemplateInfo()) != null) {
            groupTag = templateInfo2.getGroupTag();
        } else {
            groupTag = null;
        }
        InnerPushMessage pushMessage2 = normativeBannerBuildParams.getPushMessage();
        if (pushMessage2 != null && (templateInfo = pushMessage2.getTemplateInfo()) != null) {
            typeTag = templateInfo.getTypeTag();
        } else {
            typeTag = null;
        }
        InnerPushMessage pushMessage3 = normativeBannerBuildParams.getPushMessage();
        if (pushMessage3 != null) {
            templateId = pushMessage3.getTemplateId();
        } else {
            templateId = null;
        }
        InnerPushMessage pushMessage4 = normativeBannerBuildParams.getPushMessage();
        if (pushMessage4 != null) {
            businessType = pushMessage4.getBusinessType();
        } else {
            businessType = null;
        }
        innerPushBizMobUtils.reportPushActionText("", "circle_layer", groupTag, typeTag, templateId, businessType);
        int i = 0;
        this.mTailCircleLayerIv.setVisibility(0);
        View realView2 = this.mTailCircleLayerIv.getRealView();
        if (realView2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView2, R.id.z0e);
        } else {
            imageView = null;
        }
        if (normativeBannerBuildParams.getTailCircleLayerImgRes().getResID() != -1) {
            FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(imageView);
            frescoLoadParamsBuilder.setResId(normativeBannerBuildParams.getTailCircleLayerImgRes().getResID());
            ImFrescoHelper.loadFresco(frescoLoadParamsBuilder.build());
        } else if (!TextUtils.isEmpty(normativeBannerBuildParams.getTailCircleLayerImgRes().getUrl())) {
            FrescoLoadParamsBuilder frescoLoadParamsBuilder2 = new FrescoLoadParamsBuilder(imageView);
            frescoLoadParamsBuilder2.setUrl(normativeBannerBuildParams.getTailCircleLayerImgRes().getUrl());
            ImFrescoHelper.loadFresco(frescoLoadParamsBuilder2.build());
        } else {
            this.mTailCircleLayerIv.setVisibility(8);
        }
        if (this.mTailCircleLayerIv.getVisibility() == 0) {
            AbsBaseNormativeBanner.Companion companion = AbsBaseNormativeBanner.Companion;
            if (companion.getScaleRatio() > 1.0f) {
                if (companion.getScaleRatio() != FontMode.LargeFont115.getFontScale() && companion.getScaleRatio() != FontMode.LargeFont115V2.getFontScale()) {
                    if (companion.getScaleRatio() == FontMode.LargeFont130.getFontScale() || companion.getScaleRatio() == FontMode.LargeFont130V2.getFontScale()) {
                        i = 4;
                    }
                } else {
                    i = 2;
                }
            }
            float f = (i + 50.0f) / 50.0f;
            NormativeBannerHelper normativeBannerHelper = NormativeBannerHelper.INSTANCE;
            Intrinsics.checkNotNull(imageView);
            normativeBannerHelper.setViewBgColor(imageView, normativeBannerBuildParams.getTailCircleLayerBgColorInt(), "bindTailCircleLayerImg", 1, -1.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7 * f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            scaleView(imageView, f);
            if (normativeBannerBuildParams.getAction1Listener() != null) {
                final View realView3 = this.mTailCircleLayerIv.getRealView();
                if (realView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(realView3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                        }

                        public final void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1__onClick$___twin___(View view) {
                            if (NoDoubleClickUtils.isDoubleClick(realView3)) {
                                return;
                            }
                            Function3<View, View, View, Unit> action1Listener = normativeBannerBuildParams.getAction1Listener();
                            if (action1Listener != null) {
                                View realView4 = this.mTailCircleLayerIv.getRealView();
                                NormativeBanner normativeBanner = this;
                                action1Listener.invoke(realView4, normativeBanner.mAvatarCircleIv, normativeBanner.getLine2ParentView(ArraysKt___ArraysKt.indexOf(normativeBannerBuildParams.getSecondLineOrder(), 2)));
                            }
                            this.logInnerPushEvent("click_detail");
                        }

                        public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1 normativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1, View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1, view);
                            } else {
                                OperateMonitor.onClick(view, normativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1.getClass().getName());
                                com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1, view);
                            }
                        }

                        public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1 normativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1, View view) {
                            String simpleName;
                            normativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1.com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1__onClick$___twin___(view);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(normativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.nor1.NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTailCircleLayerImg$lambda$62$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            if (!InnerPushOptExp.INSTANCE.optContentView() || (realView = this.mTailCircleLayerIv.getRealView()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(realView, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner
    public View bindLayout(final BaseBannerBuildParam params) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(params, "params");
        ViewGroup.LayoutParams layoutParams3 = null;
        if (!(params instanceof NormativeBannerBuildParams)) {
            InnerPushLog2.e(InnerPushModuleTag.ERROR, "params !is NormativeBannerBuildParams", null, null);
            return null;
        }
        NormativeBannerBuildParams normativeBannerBuildParams = (NormativeBannerBuildParams) params;
        resetViewStates(normativeBannerBuildParams);
        this.mParams = normativeBannerBuildParams;
        InnerPushOptExp innerPushOptExp = InnerPushOptExp.INSTANCE;
        if (innerPushOptExp.optContentView()) {
            this.lastFirstLineOrder = normativeBannerBuildParams.getFirstLineOrder();
            this.lastSecondLineOrder = normativeBannerBuildParams.getSecondLineOrder();
        }
        float scaleRatio = 1.0f;
        if (Intrinsics.areEqual(normativeBannerBuildParams.getBannerStyle(), "low")) {
            View view = this.mHeightHolder;
            if (view != null) {
                layoutParams2 = view.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            if (innerPushOptExp.optContentView()) {
                AbsBaseNormativeBanner.Companion companion = AbsBaseNormativeBanner.Companion;
                if (!companion.getBigFontOptOpen()) {
                    scaleRatio = companion.getScaleRatio();
                }
            }
            layoutParams2.height = (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * scaleRatio);
            FrameLayout frameLayout = this.mLine1Posi0;
            if (frameLayout != null) {
                layoutParams3 = frameLayout.getLayoutParams();
            }
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams2.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
            }
        } else if (innerPushOptExp.optContentView()) {
            View view2 = this.mHeightHolder;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            AbsBaseNormativeBanner.Companion companion2 = AbsBaseNormativeBanner.Companion;
            if (!companion2.getBigFontOptOpen()) {
                scaleRatio = companion2.getScaleRatio();
            }
            layoutParams.height = (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * scaleRatio);
            FrameLayout frameLayout2 = this.mLine1Posi0;
            if (frameLayout2 != null) {
                layoutParams3 = frameLayout2.getLayoutParams();
            }
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
        }
        bindAvatar(normativeBannerBuildParams);
        bindAvatarIcon(normativeBannerBuildParams);
        bindTitle(normativeBannerBuildParams);
        bindDescription(normativeBannerBuildParams);
        bindTail(normativeBannerBuildParams);
        adjustConstraintChain();
        View view3 = this.mContentView;
        if (view3 != null) {
            TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner$bindLayout$1$5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strRelease;
                    View view4 = this.this$0.mContentView;
                    if (view4 != null) {
                        if (!TextUtils.isEmpty(((NormativeBannerBuildParams) params).getTitle())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(((NormativeBannerBuildParams) params).getTitle());
                            sb.append(' ');
                            CharSequence description = ((NormativeBannerBuildParams) params).getDescription();
                            if (description == null) {
                                description = "";
                            }
                            sb.append((Object) description);
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            strRelease = "收到了一条站内推送";
                        }
                        view4.setContentDescription(strRelease);
                    }
                    View view5 = this.this$0.mContentView;
                    if (view5 != null) {
                        view5.sendAccessibilityEvent(128);
                    }
                }
            }, 200L);
        }
        if (AbsBaseNormativeBanner.Companion.getBigFontOptOpen()) {
            adaptBigFontModeOpt();
        } else {
            adaptBigFontMode();
        }
        return getContentView();
    }

    private final void bindAvatarIcon(NormativeBannerBuildParams normativeBannerBuildParams) {
        CircleImageView circleImageView;
        View realView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        CircleImageView circleImageView2;
        CircleImageView circleImageView3;
        if (this.mAvatarPlaceHolder.getVisibility() != 0 || Intrinsics.areEqual(normativeBannerBuildParams.getBannerStyle(), "low") || (!Intrinsics.areEqual(normativeBannerBuildParams.getAvatarStyle(), "circle") && !Intrinsics.areEqual(normativeBannerBuildParams.getAvatarStyle(), "double") && !Intrinsics.areEqual(normativeBannerBuildParams.getAvatarStyle(), "rectangle"))) {
            this.mAvatarIconIv.setVisibility(8);
            return;
        }
        this.mAvatarIconIv.setVisibility(0);
        if (!TextUtils.isEmpty(normativeBannerBuildParams.getAvatarIconImgRes().getUrl())) {
            try {
                FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(this.mAvatarIconIv);
                frescoLoadParamsBuilder.setUrl(normativeBannerBuildParams.getAvatarIconImgRes().getUrl());
                ImFrescoHelper.loadFresco(frescoLoadParamsBuilder.build());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ban.nor1.nor2", "biavic", "java/lang/Throwable", ProfileManager.VERSION);
                InnerPushLog2.e(InnerPushModuleTag.ERROR, "bindAvatarIcon largeIcon url error", null, null);
            }
        } else if (normativeBannerBuildParams.getAvatarIconImgRes().getResID() != -1) {
            try {
                FrescoLoadParamsBuilder frescoLoadParamsBuilder2 = new FrescoLoadParamsBuilder(this.mAvatarIconIv);
                frescoLoadParamsBuilder2.setResId(normativeBannerBuildParams.getAvatarIconImgRes().getResID());
                ImFrescoHelper.loadFresco(frescoLoadParamsBuilder2.build());
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.inn.ban.nor1.nor2", "biavic", "java/lang/Throwable", ProfileManager.VERSION);
                InnerPushLog2.e(InnerPushModuleTag.ERROR, "bindAvatarIcon largeIcon resID error", null, null);
            }
        } else if (normativeBannerBuildParams.getAvatarIconImgRes().getUrlModel() != null) {
            try {
                FrescoLoadParamsBuilder frescoLoadParamsBuilder3 = new FrescoLoadParamsBuilder(this.mAvatarIconIv);
                frescoLoadParamsBuilder3.setUrlModel(normativeBannerBuildParams.getAvatarIconImgRes().getUrlModel());
                ImFrescoHelper.loadFresco(frescoLoadParamsBuilder3.build());
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.inn.ban.nor1.nor2", "biavic", "java/lang/Throwable", ProfileManager.VERSION);
                InnerPushLog2.e(InnerPushModuleTag.ERROR, "bindAvatarIcon largeIcon urlModel error", null, null);
            }
        } else {
            this.mAvatarIconIv.setVisibility(8);
        }
        if (this.mAvatarIconIv.getVisibility() == 0) {
            if (Intrinsics.areEqual(normativeBannerBuildParams.getAvatarStyle(), "rectangle")) {
                CircleImageView circleImageView4 = this.mAvatarIconIv;
                ViewGroup.LayoutParams layoutParams3 = circleImageView4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleImageView4, marginLayoutParams3);
            } else if (InnerPushOptExp.INSTANCE.optContentView()) {
                CircleImageView circleImageView5 = this.mAvatarIconIv;
                ViewGroup.LayoutParams layoutParams4 = circleImageView5.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams4.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleImageView5, marginLayoutParams4);
            }
        }
        if (this.mAvatarIconIv.getVisibility() != 0) {
            this.mAvatarSmallIconIv.setVisibility(0);
            ViewGroup.MarginLayoutParams marginLayoutParams5 = null;
            if (!TextUtils.isEmpty(normativeBannerBuildParams.getAvatarSmallIconImgRes().getUrl())) {
                try {
                    View realView2 = this.mAvatarSmallIconIv.getRealView();
                    if (realView2 instanceof CircleImageView) {
                        circleImageView = (CircleImageView) realView2;
                    } else {
                        circleImageView = null;
                    }
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder4 = new FrescoLoadParamsBuilder(circleImageView);
                    frescoLoadParamsBuilder4.setUrl(normativeBannerBuildParams.getAvatarSmallIconImgRes().getUrl());
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder4.build());
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.inn.ban.nor1.nor2", "biavic", "java/lang/Throwable", ProfileManager.VERSION);
                    InnerPushLog2.e(InnerPushModuleTag.ERROR, "bindAvatarIcon smallIcon url error", null, null);
                }
            } else if (normativeBannerBuildParams.getAvatarSmallIconImgRes().getResID() != -1) {
                try {
                    View realView3 = this.mAvatarSmallIconIv.getRealView();
                    if (realView3 instanceof CircleImageView) {
                        circleImageView2 = (CircleImageView) realView3;
                    } else {
                        circleImageView2 = null;
                    }
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder5 = new FrescoLoadParamsBuilder(circleImageView2);
                    frescoLoadParamsBuilder5.setResId(normativeBannerBuildParams.getAvatarSmallIconImgRes().getResID());
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder5.build());
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.inn.ban.nor1.nor2", "biavic", "java/lang/Throwable", ProfileManager.VERSION);
                    InnerPushLog2.e(InnerPushModuleTag.ERROR, "bindAvatarIcon smallIcon resID error", null, null);
                }
            } else if (normativeBannerBuildParams.getAvatarSmallIconImgRes().getUrlModel() != null) {
                try {
                    View realView4 = this.mAvatarSmallIconIv.getRealView();
                    if (realView4 instanceof CircleImageView) {
                        circleImageView3 = (CircleImageView) realView4;
                    } else {
                        circleImageView3 = null;
                    }
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder6 = new FrescoLoadParamsBuilder(circleImageView3);
                    frescoLoadParamsBuilder6.setUrlModel(normativeBannerBuildParams.getAvatarSmallIconImgRes().getUrlModel());
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder6.build());
                } catch (Throwable th6) {
                    CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.inn.ban.nor1.nor2", "biavic", "java/lang/Throwable", ProfileManager.VERSION);
                    InnerPushLog2.e(InnerPushModuleTag.ERROR, "bindAvatarIcon smallIcon urlModel error", null, null);
                }
            } else if (normativeBannerBuildParams.getAvatarSmallIconPaintGreen()) {
                View realView5 = this.mAvatarSmallIconIv.getRealView();
                if (realView5 != null) {
                    realView5.setBackgroundResource(R.drawable.__res_0x7f0840de);
                }
            } else {
                this.mAvatarSmallIconIv.setVisibility(8);
            }
            if (this.mAvatarSmallIconIv.getVisibility() == 0) {
                if (Intrinsics.areEqual(normativeBannerBuildParams.getAvatarStyle(), "rectangle")) {
                    View realView6 = this.mAvatarSmallIconIv.getRealView();
                    if (realView6 != null) {
                        View realView7 = this.mAvatarSmallIconIv.getRealView();
                        if (realView7 != null) {
                            layoutParams2 = realView7.getLayoutParams();
                        } else {
                            layoutParams2 = null;
                        }
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            float f = 52;
                            marginLayoutParams2.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                            marginLayoutParams5 = marginLayoutParams2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realView6, marginLayoutParams5);
                        return;
                    }
                    return;
                }
                if (!InnerPushOptExp.INSTANCE.optContentView() || (realView = this.mAvatarSmallIconIv.getRealView()) == null) {
                    return;
                }
                View realView8 = this.mAvatarSmallIconIv.getRealView();
                if (realView8 != null) {
                    layoutParams = realView8.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 49, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), marginLayoutParams.bottomMargin);
                    marginLayoutParams5 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(realView, marginLayoutParams5);
                return;
            }
            return;
        }
        this.mAvatarSmallIconIv.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x027e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindDescription(com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerBuildParams r24) {
        /*
            Method dump skipped, instructions count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner.bindDescription(com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerBuildParams):void");
    }

    private final void bindTail(final NormativeBannerBuildParams normativeBannerBuildParams) {
        boolean z;
        String groupTag;
        String typeTag;
        Long templateId;
        String businessType;
        ImageView imageView;
        ImageView imageView2;
        View realView;
        View realView2;
        InnerPushTemplateInfo templateInfo;
        InnerPushTemplateInfo templateInfo2;
        String groupTag2;
        String typeTag2;
        Long templateId2;
        String businessType2;
        DraweeView draweeView;
        View realView3;
        GenericDraweeHierarchy genericDraweeHierarchy;
        InnerPushTemplateInfo templateInfo3;
        InnerPushTemplateInfo templateInfo4;
        String groupTag3;
        String typeTag3;
        Long templateId3;
        InnerPushTemplateInfo templateInfo5;
        InnerPushTemplateInfo templateInfo6;
        String groupTag4;
        String typeTag4;
        Long templateId4;
        InnerPushTemplateInfo templateInfo7;
        InnerPushTemplateInfo templateInfo8;
        String groupTag5;
        String typeTag5;
        Long templateId5;
        String businessType3;
        InnerPushTemplateInfo templateInfo9;
        InnerPushTemplateInfo templateInfo10;
        this.mTailPlaceHolder.setVisibility(0);
        View view = this.mButtonLeftMarginHolder;
        if (view != null) {
            view.setVisibility(8);
        }
        this.mTailTextWrapper.setVisibility(8);
        getMTailTextTv().setVisibility(8);
        String businessType4 = null;
        if (TextUtils.isEmpty(normativeBannerBuildParams.getTailText()) && Intrinsics.areEqual(normativeBannerBuildParams.getTailArrow(), Boolean.FALSE) && !isBannerImgResAvailable(normativeBannerBuildParams.getTailLeftImgRes()) && !isBannerImgResAvailable(normativeBannerBuildParams.getTailCoverImgRes()) && !isBannerImgResAvailable(normativeBannerBuildParams.getTailCircleLayerImgRes())) {
            InnerPushBizMobUtils innerPushBizMobUtils = InnerPushBizMobUtils.INSTANCE;
            InnerPushMessage pushMessage = normativeBannerBuildParams.getPushMessage();
            if (pushMessage != null && (templateInfo10 = pushMessage.getTemplateInfo()) != null) {
                groupTag5 = templateInfo10.getGroupTag();
            } else {
                groupTag5 = null;
            }
            InnerPushMessage pushMessage2 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage2 != null && (templateInfo9 = pushMessage2.getTemplateInfo()) != null) {
                typeTag5 = templateInfo9.getTypeTag();
            } else {
                typeTag5 = null;
            }
            InnerPushMessage pushMessage3 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage3 != null) {
                templateId5 = pushMessage3.getTemplateId();
            } else {
                templateId5 = null;
            }
            InnerPushMessage pushMessage4 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage4 != null) {
                businessType3 = pushMessage4.getBusinessType();
            } else {
                businessType3 = null;
            }
            innerPushBizMobUtils.reportPushActionText("", "text", groupTag5, typeTag5, templateId5, businessType3);
            normativeBannerBuildParams.setTailText(InnerPushActionTextExperiment.INSTANCE.getDefaultText(normativeBannerBuildParams.getPushMessage()));
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(normativeBannerBuildParams.getTailText())) {
            this.mTailTextWrapper.setVisibility(0);
            getMTailTextTv().setVisibility(0);
            if (normativeBannerBuildParams.getCheckTailTextEmoji()) {
                getMTailTextTv().setText(EmojiViewHelper.LJIIIIZZ(AppContextManager.INSTANCE.getApplicationContext(), normativeBannerBuildParams.getTailText(), getMTailTextTv().getLineHeight(), 10, "NormativeBannerBuildParams.bindTail()", "inner_push"));
            } else {
                if (String.valueOf(normativeBannerBuildParams.getTailText()).length() > 4) {
                    DuxTextView mTailTextTv = getMTailTextTv();
                    String strSubstring = String.valueOf(normativeBannerBuildParams.getTailText()).substring(0, 4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    mTailTextTv.setText(strSubstring);
                } else {
                    getMTailTextTv().setText(normativeBannerBuildParams.getTailText());
                }
                AbsBaseNormativeBanner.Companion companion = AbsBaseNormativeBanner.Companion;
                if (companion.getBigFontOptOpen() && companion.getScaleRatio() > 1.0f) {
                    getMTailTextTv().setTextSize(1, companion.getTailFontSizeAddition() + 15.0f);
                }
            }
            appendTailTextImg(normativeBannerBuildParams.getTailTextImg());
            final FrameLayout mTailPlaceHolder = this.mTailPlaceHolder;
            Intrinsics.checkNotNullExpressionValue(mTailPlaceHolder, "mTailPlaceHolder");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mTailPlaceHolder, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner$bindTail$$inlined$setDebounceClickListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                }

                public final void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$1__onClick$___twin___(View view2) {
                    View line2ParentView;
                    if (NoDoubleClickUtils.isDoubleClick(mTailPlaceHolder)) {
                        return;
                    }
                    if (normativeBannerBuildParams.getAction1Listener() != null) {
                        Function3<View, View, View, Unit> action1Listener = normativeBannerBuildParams.getAction1Listener();
                        if (action1Listener != null) {
                            DuxTextView mTailTextTv2 = this.getMTailTextTv();
                            CircleImageView circleImageView = this.mAvatarCircleIv;
                            if (InnerPushFixQrCodeSetting.INSTANCE.isEnable()) {
                                FrameLayout line2ParentView2 = this.getLine2ParentView(ArraysKt___ArraysKt.indexOf(normativeBannerBuildParams.getSecondLineOrder(), 2));
                                if (line2ParentView2 != null) {
                                    line2ParentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(line2ParentView2, 0);
                                } else {
                                    line2ParentView = null;
                                }
                            } else {
                                line2ParentView = this.getLine2ParentView(ArraysKt___ArraysKt.indexOf(normativeBannerBuildParams.getSecondLineOrder(), 2));
                            }
                            action1Listener.invoke(mTailTextTv2, circleImageView, line2ParentView);
                        }
                    } else {
                        Function0<Unit> rootViewClickListener = normativeBannerBuildParams.getRootViewClickListener();
                        if (rootViewClickListener != null) {
                            rootViewClickListener.invoke();
                        }
                    }
                    this.logInnerPushEvent("click_detail");
                }

                public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$1 normativeBanner$bindTail$$inlined$setDebounceClickListener$1, View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$1, view2);
                    } else {
                        OperateMonitor.onClick(view2, normativeBanner$bindTail$$inlined$setDebounceClickListener$1.getClass().getName());
                        com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$1, view2);
                    }
                }

                public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$1 normativeBanner$bindTail$$inlined$setDebounceClickListener$1, View view2) {
                    String simpleName;
                    normativeBanner$bindTail$$inlined$setDebounceClickListener$1.com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$1__onClick$___twin___(view2);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(normativeBanner$bindTail$$inlined$setDebounceClickListener$1.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.nor1.NormativeBanner$bindTail$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            if (!z) {
                InnerPushBizMobUtils innerPushBizMobUtils2 = InnerPushBizMobUtils.INSTANCE;
                String strValueOf = String.valueOf(normativeBannerBuildParams.getTailText());
                InnerPushMessage pushMessage5 = normativeBannerBuildParams.getPushMessage();
                if (pushMessage5 != null && (templateInfo8 = pushMessage5.getTemplateInfo()) != null) {
                    groupTag4 = templateInfo8.getGroupTag();
                } else {
                    groupTag4 = null;
                }
                InnerPushMessage pushMessage6 = normativeBannerBuildParams.getPushMessage();
                if (pushMessage6 != null && (templateInfo7 = pushMessage6.getTemplateInfo()) != null) {
                    typeTag4 = templateInfo7.getTypeTag();
                } else {
                    typeTag4 = null;
                }
                InnerPushMessage pushMessage7 = normativeBannerBuildParams.getPushMessage();
                if (pushMessage7 != null) {
                    templateId4 = pushMessage7.getTemplateId();
                } else {
                    templateId4 = null;
                }
                InnerPushMessage pushMessage8 = normativeBannerBuildParams.getPushMessage();
                if (pushMessage8 != null) {
                    businessType4 = pushMessage8.getBusinessType();
                }
                innerPushBizMobUtils2.reportPushActionText(strValueOf, "text", groupTag4, typeTag4, templateId4, businessType4);
            }
        } else if (Intrinsics.areEqual(normativeBannerBuildParams.getTailArrow(), Boolean.TRUE)) {
            InnerPushBizMobUtils innerPushBizMobUtils3 = InnerPushBizMobUtils.INSTANCE;
            InnerPushMessage pushMessage9 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage9 != null && (templateInfo6 = pushMessage9.getTemplateInfo()) != null) {
                groupTag3 = templateInfo6.getGroupTag();
            } else {
                groupTag3 = null;
            }
            InnerPushMessage pushMessage10 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage10 != null && (templateInfo5 = pushMessage10.getTemplateInfo()) != null) {
                typeTag3 = templateInfo5.getTypeTag();
            } else {
                typeTag3 = null;
            }
            InnerPushMessage pushMessage11 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage11 != null) {
                templateId3 = pushMessage11.getTemplateId();
            } else {
                templateId3 = null;
            }
            InnerPushMessage pushMessage12 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage12 != null) {
                businessType4 = pushMessage12.getBusinessType();
            }
            innerPushBizMobUtils3.reportPushActionText("", "arrow", groupTag3, typeTag3, templateId3, businessType4);
            this.mTailArrowIv.setVisibility(0);
            final FrameLayout frameLayout = this.mTailPlaceHolder;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner$bindTail$$inlined$setDebounceClickListener$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                    }

                    public final void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$2__onClick$___twin___(View view2) {
                        if (NoDoubleClickUtils.isDoubleClick(frameLayout)) {
                            return;
                        }
                        if (normativeBannerBuildParams.getAction1Listener() != null) {
                            Function3<View, View, View, Unit> action1Listener = normativeBannerBuildParams.getAction1Listener();
                            if (action1Listener != null) {
                                View realView4 = this.mTailArrowIv.getRealView();
                                NormativeBanner normativeBanner = this;
                                action1Listener.invoke(realView4, normativeBanner.mAvatarCircleIv, normativeBanner.getLine2ParentView(ArraysKt___ArraysKt.indexOf(normativeBannerBuildParams.getSecondLineOrder(), 2)));
                            }
                        } else {
                            Function0<Unit> rootViewClickListener = normativeBannerBuildParams.getRootViewClickListener();
                            if (rootViewClickListener != null) {
                                rootViewClickListener.invoke();
                            }
                        }
                        this.logInnerPushEvent("click_detail");
                    }

                    public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$2 normativeBanner$bindTail$$inlined$setDebounceClickListener$2, View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$2, view2);
                        } else {
                            OperateMonitor.onClick(view2, normativeBanner$bindTail$$inlined$setDebounceClickListener$2.getClass().getName());
                            com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$2, view2);
                        }
                    }

                    public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$2 normativeBanner$bindTail$$inlined$setDebounceClickListener$2, View view2) {
                        String simpleName;
                        normativeBanner$bindTail$$inlined$setDebounceClickListener$2.com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$2__onClick$___twin___(view2);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(normativeBanner$bindTail$$inlined$setDebounceClickListener$2.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.nor1.NormativeBanner$bindTail$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        } else if (isBannerImgResAvailable(normativeBannerBuildParams.getTailCoverImgRes())) {
            InnerPushBizMobUtils innerPushBizMobUtils4 = InnerPushBizMobUtils.INSTANCE;
            InnerPushMessage pushMessage13 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage13 != null && (templateInfo4 = pushMessage13.getTemplateInfo()) != null) {
                groupTag2 = templateInfo4.getGroupTag();
            } else {
                groupTag2 = null;
            }
            InnerPushMessage pushMessage14 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage14 != null && (templateInfo3 = pushMessage14.getTemplateInfo()) != null) {
                typeTag2 = templateInfo3.getTypeTag();
            } else {
                typeTag2 = null;
            }
            InnerPushMessage pushMessage15 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage15 != null) {
                templateId2 = pushMessage15.getTemplateId();
            } else {
                templateId2 = null;
            }
            InnerPushMessage pushMessage16 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage16 != null) {
                businessType2 = pushMessage16.getBusinessType();
            } else {
                businessType2 = null;
            }
            innerPushBizMobUtils4.reportPushActionText("", "cover", groupTag2, typeTag2, templateId2, businessType2);
            this.mTailCoverIv.setVisibility(0);
            View realView4 = this.mTailCoverIv.getRealView();
            if (realView4 != null) {
                draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView4, R.id.z0h);
            } else {
                draweeView = null;
            }
            if (normativeBannerBuildParams.getTailCoverImgRes().getResID() != -1) {
                FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(draweeView);
                frescoLoadParamsBuilder.setResId(normativeBannerBuildParams.getTailCoverImgRes().getResID());
                ImFrescoHelper.loadFresco(frescoLoadParamsBuilder.build());
            } else if (!TextUtils.isEmpty(normativeBannerBuildParams.getTailCoverImgRes().getUrl())) {
                FrescoLoadParamsBuilder frescoLoadParamsBuilder2 = new FrescoLoadParamsBuilder(draweeView);
                frescoLoadParamsBuilder2.setUrl(normativeBannerBuildParams.getTailCoverImgRes().getUrl());
                ImFrescoHelper.loadFresco(frescoLoadParamsBuilder2.build());
            } else {
                this.mTailCoverIv.setVisibility(8);
            }
            if (this.mTailCoverIv.getVisibility() == 0) {
                if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                    RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(UnitUtils.dp2px(4.0d));
                    roundingParamsFromCornersRadius.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.white));
                    genericDraweeHierarchy.setRoundingParams(roundingParamsFromCornersRadius);
                }
                if (normativeBannerBuildParams.getAction1Listener() != null) {
                    final View realView5 = this.mTailCoverIv.getRealView();
                    if (realView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(realView5, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner$bindTail$$inlined$setDebounceClickListener$3
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ViewEventTracker.onViewClick(view2);
                                com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                            }

                            public final void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$3__onClick$___twin___(View view2) {
                                if (NoDoubleClickUtils.isDoubleClick(realView5)) {
                                    return;
                                }
                                Function3<View, View, View, Unit> action1Listener = normativeBannerBuildParams.getAction1Listener();
                                if (action1Listener != null) {
                                    View realView6 = this.mTailCoverIv.getRealView();
                                    NormativeBanner normativeBanner = this;
                                    action1Listener.invoke(realView6, normativeBanner.mAvatarCircleIv, normativeBanner.getLine2ParentView(ArraysKt___ArraysKt.indexOf(normativeBannerBuildParams.getSecondLineOrder(), 2)));
                                }
                                this.logInnerPushEvent("click_detail");
                            }

                            public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$3 normativeBanner$bindTail$$inlined$setDebounceClickListener$3, View view2) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$3, view2);
                                } else {
                                    OperateMonitor.onClick(view2, normativeBanner$bindTail$$inlined$setDebounceClickListener$3.getClass().getName());
                                    com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$3, view2);
                                }
                            }

                            public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$3 normativeBanner$bindTail$$inlined$setDebounceClickListener$3, View view2) {
                                String simpleName;
                                normativeBanner$bindTail$$inlined$setDebounceClickListener$3.com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$3__onClick$___twin___(view2);
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(normativeBanner$bindTail$$inlined$setDebounceClickListener$3.toString());
                                        sb.append(',');
                                        if (view2 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view2.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.nor1.NormativeBanner$bindTail$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                } else if (InnerPushOptExp.INSTANCE.optContentView() && (realView3 = this.mTailCoverIv.getRealView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(realView3, null);
                }
            }
        } else if (isBannerImgResAvailable(normativeBannerBuildParams.getTailCircleLayerImgRes())) {
            bindTailCircleLayerImg(normativeBannerBuildParams);
        } else if (isBannerImgResAvailable(normativeBannerBuildParams.getTailLeftImgRes())) {
            InnerPushBizMobUtils innerPushBizMobUtils5 = InnerPushBizMobUtils.INSTANCE;
            InnerPushMessage pushMessage17 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage17 != null && (templateInfo2 = pushMessage17.getTemplateInfo()) != null) {
                groupTag = templateInfo2.getGroupTag();
            } else {
                groupTag = null;
            }
            InnerPushMessage pushMessage18 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage18 != null && (templateInfo = pushMessage18.getTemplateInfo()) != null) {
                typeTag = templateInfo.getTypeTag();
            } else {
                typeTag = null;
            }
            InnerPushMessage pushMessage19 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage19 != null) {
                templateId = pushMessage19.getTemplateId();
            } else {
                templateId = null;
            }
            InnerPushMessage pushMessage20 = normativeBannerBuildParams.getPushMessage();
            if (pushMessage20 != null) {
                businessType = pushMessage20.getBusinessType();
            } else {
                businessType = null;
            }
            innerPushBizMobUtils5.reportPushActionText("", "button", groupTag, typeTag, templateId, businessType);
            View view2 = this.mButtonLeftMarginHolder;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            this.mTailLeftIv.setVisibility(0);
            View realView6 = this.mTailLeftIv.getRealView();
            if (realView6 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView6, R.id.z0l);
            } else {
                imageView = null;
            }
            if (normativeBannerBuildParams.getTailLeftImgRes().getResID() != -1) {
                FrescoLoadParamsBuilder frescoLoadParamsBuilder3 = new FrescoLoadParamsBuilder(imageView);
                frescoLoadParamsBuilder3.setResId(normativeBannerBuildParams.getTailLeftImgRes().getResID());
                ImFrescoHelper.loadFresco(frescoLoadParamsBuilder3.build());
            } else if (!TextUtils.isEmpty(normativeBannerBuildParams.getTailLeftImgRes().getUrl())) {
                FrescoLoadParamsBuilder frescoLoadParamsBuilder4 = new FrescoLoadParamsBuilder(imageView);
                frescoLoadParamsBuilder4.setUrl(normativeBannerBuildParams.getTailLeftImgRes().getUrl());
                ImFrescoHelper.loadFresco(frescoLoadParamsBuilder4.build());
            } else {
                this.mTailLeftIv.setVisibility(8);
            }
            if (this.mTailLeftIv.getVisibility() == 0) {
                if (normativeBannerBuildParams.getAction1Listener() != null) {
                    final View realView7 = this.mTailLeftIv.getRealView();
                    if (realView7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(realView7, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner$bindTail$$inlined$setDebounceClickListener$4
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                ViewEventTracker.onViewClick(view3);
                                com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view3);
                            }

                            public final void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$4__onClick$___twin___(View view3) {
                                if (NoDoubleClickUtils.isDoubleClick(realView7)) {
                                    return;
                                }
                                Function3<View, View, View, Unit> action1Listener = normativeBannerBuildParams.getAction1Listener();
                                if (action1Listener != null) {
                                    View realView8 = this.mTailLeftIv.getRealView();
                                    NormativeBanner normativeBanner = this;
                                    action1Listener.invoke(realView8, normativeBanner.mAvatarCircleIv, normativeBanner.getLine2ParentView(ArraysKt___ArraysKt.indexOf(normativeBannerBuildParams.getSecondLineOrder(), 2)));
                                }
                                this.logInnerPushEvent("click_detail");
                            }

                            public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$4 normativeBanner$bindTail$$inlined$setDebounceClickListener$4, View view3) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$4, view3);
                                } else {
                                    OperateMonitor.onClick(view3, normativeBanner$bindTail$$inlined$setDebounceClickListener$4.getClass().getName());
                                    com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$4, view3);
                                }
                            }

                            public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$4 normativeBanner$bindTail$$inlined$setDebounceClickListener$4, View view3) {
                                String simpleName;
                                normativeBanner$bindTail$$inlined$setDebounceClickListener$4.com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$4__onClick$___twin___(view3);
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(normativeBanner$bindTail$$inlined$setDebounceClickListener$4.toString());
                                        sb.append(',');
                                        if (view3 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view3.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.nor1.NormativeBanner$bindTail$$inlined$setDebounceClickListener$4", "com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                } else if (InnerPushOptExp.INSTANCE.optContentView() && (realView2 = this.mTailLeftIv.getRealView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(realView2, null);
                }
            }
            if (isBannerImgResAvailable(normativeBannerBuildParams.getTailRightImgRes())) {
                this.mTailRightIv.setVisibility(0);
                View realView8 = this.mTailRightIv.getRealView();
                if (realView8 != null) {
                    imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView8, R.id.z0o);
                } else {
                    imageView2 = null;
                }
                if (normativeBannerBuildParams.getTailRightImgRes().getResID() != -1) {
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder5 = new FrescoLoadParamsBuilder(imageView2);
                    frescoLoadParamsBuilder5.setResId(normativeBannerBuildParams.getTailRightImgRes().getResID());
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder5.build());
                } else if (!TextUtils.isEmpty(normativeBannerBuildParams.getTailRightImgRes().getUrl())) {
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder6 = new FrescoLoadParamsBuilder(imageView2);
                    frescoLoadParamsBuilder6.setUrl(normativeBannerBuildParams.getTailRightImgRes().getUrl());
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder6.build());
                } else {
                    this.mTailRightIv.setVisibility(8);
                }
                if (this.mTailRightIv.getVisibility() == 0) {
                    if (normativeBannerBuildParams.getAction2Listener() != null) {
                        final View realView9 = this.mTailRightIv.getRealView();
                        if (realView9 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(realView9, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner$bindTail$$inlined$setDebounceClickListener$5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    ViewEventTracker.onViewClick(view3);
                                    com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view3);
                                }

                                public final void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$5__onClick$___twin___(View view3) {
                                    if (NoDoubleClickUtils.isDoubleClick(realView9)) {
                                        return;
                                    }
                                    Function0<Unit> action2Listener = normativeBannerBuildParams.getAction2Listener();
                                    if (action2Listener != null) {
                                        action2Listener.invoke();
                                    }
                                    this.logInnerPushEvent("click_detail");
                                }

                                public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$5 normativeBanner$bindTail$$inlined$setDebounceClickListener$5, View view3) {
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$5, view3);
                                    } else {
                                        OperateMonitor.onClick(view3, normativeBanner$bindTail$$inlined$setDebounceClickListener$5.getClass().getName());
                                        com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(normativeBanner$bindTail$$inlined$setDebounceClickListener$5, view3);
                                    }
                                }

                                public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(NormativeBanner$bindTail$$inlined$setDebounceClickListener$5 normativeBanner$bindTail$$inlined$setDebounceClickListener$5, View view3) {
                                    String simpleName;
                                    normativeBanner$bindTail$$inlined$setDebounceClickListener$5.com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$5__onClick$___twin___(view3);
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(normativeBanner$bindTail$$inlined$setDebounceClickListener$5.toString());
                                            sb.append(',');
                                            if (view3 == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view3.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.nor1.NormativeBanner$bindTail$$inlined$setDebounceClickListener$5", "com_ss_android_ugc_aweme_innerpush_banner_normativeness_NormativeBanner$bindTail$$inlined$setDebounceClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    } else if (InnerPushOptExp.INSTANCE.optContentView() && (realView = this.mTailRightIv.getRealView()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(realView, null);
                    }
                }
            }
        } else {
            this.mTailPlaceHolder.setVisibility(8);
        }
        if (this.mTailPlaceHolder.getVisibility() != 0) {
            View view3 = this.mButtonLeftMarginHolder;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.mButtonLeftMarginHolder;
            if (view4 != null) {
                ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(UnitUtils.dp2px(4.0d), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
            }
        }
        try {
            modifyTailTextBg();
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.nor1.nor2", "bitai", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            InnerPushLog2.e(InnerPushModuleTag.ERROR, "parse tail failed", null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0417  */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [android.view.ViewGroup, kotlin.jvm.internal.DefaultConstructorMarker] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindTitle(com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerBuildParams r25) {
        /*
            Method dump skipped, instructions count: 1241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.banner.normativeness.NormativeBanner.bindTitle(com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerBuildParams):void");
    }

    private final View getElementView(int i, Context context) {
        if (InnerPushOptExp.INSTANCE.optNitaPreload()) {
            return InnerPushViewPreloader.INSTANCE.getElementPreloadView(PageUtil.INSTANCE.getCurrentActivity(), i, new ALambdaS173S0101000_29(context, i, 3));
        }
        View viewInflate = View.inflate(context, i, null);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                return savePosition(motionEvent);
            }
            if (numValueOf.intValue() == 2) {
                return moveBannerView(motionEvent);
            }
            if (numValueOf.intValue() == 1) {
                return resetOrHide(motionEvent);
            }
            return false;
        }
        return false;
    }

    private final void setSingleImg(SimpleDraweeView simpleDraweeView, BannerImgRes bannerImgRes, boolean z) {
        if (!bindAvatarView(bannerImgRes, simpleDraweeView, this.mAvatarIvLottie, z)) {
            this.mAvatarPlaceHolder.setVisibility(8);
            this.mAvatarIconIv.setVisibility(8);
        }
    }

    private final void setDoubleAvatarVisible(int i, BannerImgRes bannerImgRes, BannerImgRes bannerImgRes2) {
        this.mPushAvatarStubRight.setVisibility(8);
        this.mPushAvatarStubLeft.setVisibility(8);
        this.mAvatarPlaceHolder.setVisibility(8);
        if (i == 0 && isBannerImgResAvailable(bannerImgRes) && isBannerImgResAvailable(bannerImgRes2)) {
            this.mPushAvatarStubRight.setVisibility(0);
            this.mPushAvatarStubLeft.setVisibility(0);
            if ((this.mPushAvatarStubLeft.getRealView() instanceof CircleImageView) && (this.mPushAvatarStubRight.getRealView() instanceof CircleImageView)) {
                this.mAvatarPlaceHolder.setVisibility(0);
                View realView = this.mPushAvatarStubLeft.getRealView();
                Intrinsics.checkNotNull(realView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.CircleImageView");
                setSingleImg((SimpleDraweeView) realView, bannerImgRes, false);
                View realView2 = this.mPushAvatarStubRight.getRealView();
                Intrinsics.checkNotNull(realView2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.CircleImageView");
                setSingleImg((SimpleDraweeView) realView2, bannerImgRes2, false);
            }
        }
    }

    private final Pair<Integer, Integer> calculateMarginForBigFontMode(String str, int i, float f) {
        if (Intrinsics.areEqual(str, "rectangle")) {
            float f2 = i * f;
            return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((16 + (44 * f)) + 6) - f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((11 + (56 * f)) + 2) - f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        float f3 = 16 + (48 * f);
        float f4 = i * f;
        return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((4 * f) + f3) - f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (f3 + (2 * f)) - f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
    }

    private final void setSquareAvatar(BannerImgRes bannerImgRes, double d, double d2, double d3, double d4) {
        SimpleDraweeView simpleDraweeView;
        if (InnerPushOptExp.INSTANCE.optContentView()) {
            this.mAvatarIvLottie.setTag(null);
            View realView = this.mAvatarSquare.getRealView();
            if (realView != null) {
                realView.setTag(null);
            }
        }
        if (bannerImgRes.getType() == AvatarResType.LOTTIE) {
            resizeView(this.mAvatarIvLottie, d, d2, 0.0d);
            setSingleImg(null, bannerImgRes, false);
        } else {
            this.mAvatarSquare.setVisibility(0);
            View realView2 = this.mAvatarSquare.getRealView();
            if ((realView2 instanceof SimpleDraweeView) && (simpleDraweeView = (SimpleDraweeView) realView2) != null) {
                resizeView(simpleDraweeView, d, d2, 0.0d);
                setSingleImg(simpleDraweeView, bannerImgRes, false);
                if (d4 > 0.0d) {
                    GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                    RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(UnitUtils.dp2px(d4));
                    roundingParamsFromCornersRadius.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.white));
                    hierarchy.setRoundingParams(roundingParamsFromCornersRadius);
                }
            }
        }
        if (d3 > 0.0d) {
            FrameLayout frameLayout = this.mAvatarPlaceHolder;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(UnitUtils.dp2px(d3 - 1), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
        }
    }
}
