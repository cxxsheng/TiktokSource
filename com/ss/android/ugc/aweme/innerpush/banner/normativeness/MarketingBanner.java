package com.ss.android.ugc.aweme.innerpush.banner.normativeness;

import X.C0XNL;
import android.graphics.drawable.NinePatchDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.innerpush.api.model.BaseBannerBuildParam;
import com.ss.android.ugc.aweme.innerpush.api.model.MarketingBannerBuildParams;
import com.ss.android.ugc.aweme.innerpush.banner.normativeness.AbsBaseNormativeBanner;
import com.ss.android.ugc.aweme.innerpush.banner.widget.PaddingGradientDrawable;
import com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper;
import com.ss.android.ugc.aweme.innerpush.tools.NinePatchDrawableCallback;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class MarketingBanner extends AbsBaseNormativeBanner {
    public static final Companion Companion = new Companion();
    public final View contentView;
    public final SimpleDraweeView mContentLeftBgIv;
    public final SimpleDraweeView mContentRightBgIv;
    public final DuxTextView mFrontDescTv;
    public final DuxTextView mFrontTitleLeftTv;
    public final DuxTextView mFrontTitleRightTv;
    public final SimpleDraweeView mFullBgIv;
    public final SimpleDraweeView mHeaderIconIv;
    public final DuxTextView mHeaderTv;
    public final LinearLayout mHeaderWrapper;
    public final SimpleDraweeView mMainDescIconIv;
    public final DuxTextView mMainDescTv;
    public final SimpleDraweeView mMainTitleIconIv;
    public final DuxTextView mMainTitleTv;
    public MarketingBannerBuildParams mParams;
    public final TextView mTailTextTv;
    public final LinearLayout mTailTextWrapper;

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner
    public View getContentView() {
        return this.contentView;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner
    public TextView getMTailTextTv() {
        return this.mTailTextTv;
    }

    private final void adaptBigFontMode() {
        String marketingStyle;
        MarketingBannerBuildParams marketingBannerBuildParams = this.mParams;
        if (marketingBannerBuildParams != null) {
            marketingStyle = marketingBannerBuildParams.getMarketingStyle();
        } else {
            marketingStyle = null;
        }
        if (Intrinsics.areEqual(marketingStyle, "coupon")) {
            AbsBaseNormativeBanner.Companion companion = AbsBaseNormativeBanner.Companion;
            if (companion.getScaleRatio() > 1.15f) {
                resizeView(this.mHeaderIconIv, 22.999999523162842d, 22.999999523162842d, -1.0d);
                float f = 14;
                this.mHeaderTv.setTextSize((f / companion.getScaleRatio()) * 1.15f);
                this.mFrontTitleLeftTv.setTextSize((26 / companion.getScaleRatio()) * 1.15f);
                float f2 = 11;
                this.mFrontTitleRightTv.setTextSize((f2 / companion.getScaleRatio()) * 1.15f);
                this.mFrontDescTv.setTextSize((f2 / companion.getScaleRatio()) * 1.15f);
                this.mMainTitleTv.setTextSize((f / companion.getScaleRatio()) * 1.15f);
                resizeView(this.mMainTitleIconIv, 22.999999523162842d, 22.999999523162842d, -1.0d);
                this.mMainDescTv.setTextSize((10 / companion.getScaleRatio()) * 1.15f);
                resizeView(this.mMainDescIconIv, 13.799999713897705d, 13.799999713897705d, -1.0d);
                getMTailTextTv().setTextSize((12 / companion.getScaleRatio()) * 1.15f);
            }
        }
    }

    public MarketingBanner() {
        View viewInflate = LayoutInflater.from(AppContextManager.INSTANCE.getApplicationContext()).inflate(R.layout.__res_0x7f0d1d48, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.contentView = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.jm8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mFullBgIv = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.e4v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mContentLeftBgIv = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.e5j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mContentRightBgIv = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.kms);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mHeaderWrapper = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.kmq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mHeaderTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.klv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mHeaderIconIv = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.jmy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.mFrontTitleLeftTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.jmz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.mFrontTitleRightTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.jmu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.mFrontDescTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.qfj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.mMainTitleIconIv = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.qfk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.mMainTitleTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.qeb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.mMainDescIconIv = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.qec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.mMainDescTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.z0t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.mTailTextWrapper = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.zz__res_0x7f0aa93a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.mTailTextTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner
    public View bindLayout(BaseBannerBuildParam params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MarketingBannerBuildParams)) {
            return null;
        }
        MarketingBannerBuildParams marketingBannerBuildParams = (MarketingBannerBuildParams) params;
        this.mParams = marketingBannerBuildParams;
        bindHeader(marketingBannerBuildParams);
        bindBg(marketingBannerBuildParams);
        bindFront(marketingBannerBuildParams);
        bindMain(marketingBannerBuildParams);
        bindTail(marketingBannerBuildParams);
        adaptBigFontMode();
        return getContentView();
    }

    private final void bindFront(MarketingBannerBuildParams marketingBannerBuildParams) {
        this.mFrontTitleLeftTv.setVisibility(8);
        this.mFrontTitleRightTv.setVisibility(8);
        this.mFrontDescTv.setVisibility(8);
        if (marketingBannerBuildParams.getFrontTitleLeft().length() > 0) {
            DuxTextView duxTextView = this.mFrontTitleLeftTv;
            duxTextView.setVisibility(0);
            duxTextView.setText(marketingBannerBuildParams.getFrontTitleLeft());
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(marketingBannerBuildParams.getThemeColor()));
        }
        if (marketingBannerBuildParams.getFrontTitleRight().length() > 0) {
            DuxTextView duxTextView2 = this.mFrontTitleRightTv;
            duxTextView2.setVisibility(0);
            duxTextView2.setText(marketingBannerBuildParams.getFrontTitleRight());
            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(marketingBannerBuildParams.getThemeColor()));
        }
        if (marketingBannerBuildParams.getFrontDesc().length() > 0) {
            DuxTextView duxTextView3 = this.mFrontDescTv;
            duxTextView3.setVisibility(0);
            duxTextView3.setText(marketingBannerBuildParams.getFrontDesc());
            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(marketingBannerBuildParams.getThemeColor()));
        }
    }

    private final void bindHeader(MarketingBannerBuildParams marketingBannerBuildParams) {
        this.mHeaderWrapper.setVisibility(8);
        this.mHeaderTv.setVisibility(8);
        this.mHeaderIconIv.setVisibility(8);
        if (marketingBannerBuildParams.getHeader().length() == 0) {
            return;
        }
        this.mHeaderWrapper.setVisibility(0);
        this.mHeaderTv.setVisibility(0);
        this.mHeaderTv.setText(marketingBannerBuildParams.getHeader());
        if (marketingBannerBuildParams.getHeaderIcon().isAvailable()) {
            AbsBaseNormativeBanner.bindAvatarView$default(this, marketingBannerBuildParams.getHeaderIcon(), this.mHeaderIconIv, null, false, 8, null);
        }
    }

    private final void bindBg(final MarketingBannerBuildParams marketingBannerBuildParams) {
        if (marketingBannerBuildParams.getFullBg().isAvailable()) {
            AbsBaseNormativeBanner.bindAvatarView$default(this, marketingBannerBuildParams.getFullBg(), this.mFullBgIv, null, false, 8, null);
        }
        if (marketingBannerBuildParams.getContentLeftBg().isAvailable()) {
            AbsBaseNormativeBanner.bindAvatarView$default(this, marketingBannerBuildParams.getContentLeftBg(), this.mContentLeftBgIv, null, false, 8, null);
        }
        if (marketingBannerBuildParams.getContentRightBg().isAvailable()) {
            if (marketingBannerBuildParams.getContentRightBg().getUrl() != null) {
                this.mContentRightBgIv.setVisibility(0);
                String url = marketingBannerBuildParams.getContentRightBg().getUrl();
                if (url != null) {
                    ImFrescoHelper.INSTANCE.loadStretchNinePatchDrawable(this.mContentRightBgIv, url, "MarketingBanner_middle_right_bg", MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), new NinePatchDrawableCallback() { // from class: com.ss.android.ugc.aweme.innerpush.banner.normativeness.MarketingBanner$bindBg$1$1
                        @Override // com.ss.android.ugc.aweme.innerpush.tools.NinePatchDrawableCallback
                        public void onNewResult(NinePatchDrawable drawable) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                        }

                        @Override // com.ss.android.ugc.aweme.innerpush.tools.NinePatchDrawableCallback
                        public void onFail(String error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            AbsBaseNormativeBanner.bindAvatarView$default(this.this$0, marketingBannerBuildParams.getContentRightBg(), this.this$0.mContentRightBgIv, null, false, 8, null);
                        }
                    });
                    return;
                }
                return;
            }
            AbsBaseNormativeBanner.bindAvatarView$default(this, marketingBannerBuildParams.getContentRightBg(), this.mContentRightBgIv, null, false, 8, null);
        }
    }

    private final void bindMain(MarketingBannerBuildParams marketingBannerBuildParams) {
        this.mMainTitleIconIv.setVisibility(8);
        this.mMainTitleTv.setVisibility(8);
        this.mMainDescIconIv.setVisibility(8);
        this.mMainDescTv.setVisibility(8);
        if (marketingBannerBuildParams.getMainTitleIcon().isAvailable()) {
            AbsBaseNormativeBanner.bindAvatarView$default(this, marketingBannerBuildParams.getMainTitleIcon(), this.mMainTitleIconIv, null, false, 8, null);
        }
        if (marketingBannerBuildParams.getMainTitle().length() > 0) {
            this.mMainTitleTv.setVisibility(0);
            this.mMainTitleTv.setText(marketingBannerBuildParams.getMainTitle());
            this.mMainTitleTv.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(marketingBannerBuildParams.getThemeColor()));
        }
        if (marketingBannerBuildParams.getMainDescIcon().isAvailable()) {
            AbsBaseNormativeBanner.bindAvatarView$default(this, marketingBannerBuildParams.getMainDescIcon(), this.mMainDescIconIv, null, false, 8, null);
        }
        if (marketingBannerBuildParams.getMainDesc().length() > 0) {
            this.mMainDescTv.setVisibility(0);
            this.mMainDescTv.setText(marketingBannerBuildParams.getMainDesc());
        }
    }

    private final void bindTail(final MarketingBannerBuildParams marketingBannerBuildParams) {
        String tailAction;
        this.mTailTextWrapper.setVisibility(8);
        if (marketingBannerBuildParams.getTailAction().length() > 0) {
            this.mTailTextWrapper.setVisibility(0);
            TextView mTailTextTv = getMTailTextTv();
            if (marketingBannerBuildParams.getTailAction().length() > 4) {
                tailAction = marketingBannerBuildParams.getTailAction().substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(tailAction, "substring(...)");
            } else {
                tailAction = marketingBannerBuildParams.getTailAction();
            }
            mTailTextTv.setText(tailAction);
            getMTailTextTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(marketingBannerBuildParams.getThemeColor()));
            PaddingGradientDrawable paddingGradientDrawable = new PaddingGradientDrawable();
            paddingGradientDrawable.setShape(0);
            paddingGradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(marketingBannerBuildParams.getThemeColor()));
            paddingGradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            paddingGradientDrawable.setColor(0);
            float f = 8;
            paddingGradientDrawable.setPaddingCompat(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            this.mTailTextWrapper.setBackground(paddingGradientDrawable);
            final LinearLayout linearLayout = this.mTailTextWrapper;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.banner.normativeness.MarketingBanner$bindTail$$inlined$setDebounceClickListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_ss_android_ugc_aweme_innerpush_banner_normativeness_MarketingBanner$bindTail$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_ss_android_ugc_aweme_innerpush_banner_normativeness_MarketingBanner$bindTail$$inlined$setDebounceClickListener$1__onClick$___twin___(View view) {
                    if (NoDoubleClickUtils.isDoubleClick(linearLayout)) {
                        return;
                    }
                    if (marketingBannerBuildParams.getTailActionClickListener() != null) {
                        Function0<Unit> tailActionClickListener = marketingBannerBuildParams.getTailActionClickListener();
                        if (tailActionClickListener != null) {
                            tailActionClickListener.invoke();
                            return;
                        }
                        return;
                    }
                    Function1<Boolean, Unit> rootViewClickListener = marketingBannerBuildParams.getRootViewClickListener();
                    if (rootViewClickListener == null) {
                        return;
                    }
                    rootViewClickListener.invoke(Boolean.TRUE);
                }

                public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_MarketingBanner$bindTail$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(MarketingBanner$bindTail$$inlined$setDebounceClickListener$1 marketingBanner$bindTail$$inlined$setDebounceClickListener$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_ss_android_ugc_aweme_innerpush_banner_normativeness_MarketingBanner$bindTail$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(marketingBanner$bindTail$$inlined$setDebounceClickListener$1, view);
                    } else {
                        OperateMonitor.onClick(view, marketingBanner$bindTail$$inlined$setDebounceClickListener$1.getClass().getName());
                        com_ss_android_ugc_aweme_innerpush_banner_normativeness_MarketingBanner$bindTail$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(marketingBanner$bindTail$$inlined$setDebounceClickListener$1, view);
                    }
                }

                public static void com_ss_android_ugc_aweme_innerpush_banner_normativeness_MarketingBanner$bindTail$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(MarketingBanner$bindTail$$inlined$setDebounceClickListener$1 marketingBanner$bindTail$$inlined$setDebounceClickListener$1, View view) {
                    String simpleName;
                    marketingBanner$bindTail$$inlined$setDebounceClickListener$1.com_ss_android_ugc_aweme_innerpush_banner_normativeness_MarketingBanner$bindTail$$inlined$setDebounceClickListener$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(marketingBanner$bindTail$$inlined$setDebounceClickListener$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.nor1.MarketingBanner$bindTail$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_innerpush_banner_normativeness_MarketingBanner$bindTail$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
