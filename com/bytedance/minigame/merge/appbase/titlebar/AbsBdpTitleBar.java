package com.bytedance.minigame.merge.appbase.titlebar;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsBdpTitleBar extends RelativeLayout implements BdpTitleBarCommonInterface {
    public static final Companion Companion = new Companion();
    public int autoTransparentModeOffset;
    public final Lazy backIcon$delegate;
    public int backgroundAlpha;
    public final View capsuleContainer;
    public final View capsuleDivider;
    public final View capsuleDividerContainer;
    public final ImageView closeIcon;
    public boolean closeIconVisibility;
    public TitleBarConfig config;
    public boolean dividerVisibility;
    public DrawableStyle drawableStyle;
    public boolean forceWhiteResStatusBar;
    public final ImageView gameCenter;
    public boolean gameCenterIconVisibility;
    public final FrameLayout gcContainer;
    public final Lazy homeIcon$delegate;
    public final int iconBlackColor;
    public boolean isLightBackground;
    public final FrameLayout leftContainer;
    public LeftViewState leftViewState;
    public final AnimatedRotateDrawable loadingDrawable;
    public String markedTitle;
    public final ImageView moreIcon;
    public boolean moreIconVisibility;
    public final View msgTips;
    public boolean redDotIconVisibility;
    public boolean reparentTitleBarForCustom;
    public boolean rightViewVisibility;
    public final AbsBdpTitleBar rootView;
    public Style style;
    public final TextView title;
    public int titleBarBackGroundColor;
    public TransparentMode transparentMode;
    public final FrameLayout xScreenSlideContainer;
    public final ImageView xScreenSlideIcon;
    public boolean xScreenSlideIconVisibility;

    public static final class Companion {
    }

    public enum LeftViewState {
        NONE,
        BACK,
        HOME,
        BACK2
    }

    public static final class TitleBarConfig {
        public static final Companion Companion = new Companion();
        public static final TitleBarConfig EMPTY = new TitleBarConfig(AFLambdaS364S0000000_11.get$arr$(37), AFLambdaS364S0000000_11.get$arr$(38), AFLambdaS364S0000000_11.get$arr$(39), AFLambdaS364S0000000_11.get$arr$(40), AFLambdaS364S0000000_11.get$arr$(41), AFLambdaS364S0000000_11.get$arr$(42), AFLambdaS364S0000000_11.get$arr$(43), AFLambdaS364S0000000_11.get$arr$(44), AFLambdaS356S0000000_4.get$arr$(154));
        public final Function1<DrawableStyle, Unit> nativizeTitleBar;
        public final Function1<View, Unit> onClickBack;
        public final Function1<View, Unit> onClickClose;
        public final Function1<View, Unit> onClickHome;
        public final Function1<View, Unit> onClickMore;
        public final Function1<View, Unit> onClickXScreenSlide;
        public final Function1<Boolean, Unit> onLightStatusBar;
        public final Function1<Boolean, Pair<Boolean, Boolean>> onRightViewVisibilityChanged;
        public final Function1<View, Unit> reparentForCustom;

        private Object[] getObjects() {
            return new Object[]{this.onClickHome, this.onClickBack, this.onClickMore, this.onClickClose, this.onClickXScreenSlide, this.onLightStatusBar, this.reparentForCustom, this.nativizeTitleBar, this.onRightViewVisibilityChanged};
        }

        public final TitleBarConfig copy(Function1<? super View, Unit> onClickHome, Function1<? super View, Unit> onClickBack, Function1<? super View, Unit> onClickMore, Function1<? super View, Unit> onClickClose, Function1<? super View, Unit> onClickXScreenSlide, Function1<? super Boolean, Unit> onLightStatusBar, Function1<? super View, Unit> reparentForCustom, Function1<? super DrawableStyle, Unit> nativizeTitleBar, Function1<? super Boolean, Pair<Boolean, Boolean>> onRightViewVisibilityChanged) {
            Intrinsics.checkNotNullParameter(onClickHome, "onClickHome");
            Intrinsics.checkNotNullParameter(onClickBack, "onClickBack");
            Intrinsics.checkNotNullParameter(onClickMore, "onClickMore");
            Intrinsics.checkNotNullParameter(onClickClose, "onClickClose");
            Intrinsics.checkNotNullParameter(onClickXScreenSlide, "onClickXScreenSlide");
            Intrinsics.checkNotNullParameter(onLightStatusBar, "onLightStatusBar");
            Intrinsics.checkNotNullParameter(reparentForCustom, "reparentForCustom");
            Intrinsics.checkNotNullParameter(nativizeTitleBar, "nativizeTitleBar");
            Intrinsics.checkNotNullParameter(onRightViewVisibilityChanged, "onRightViewVisibilityChanged");
            return new TitleBarConfig(onClickHome, onClickBack, onClickMore, onClickClose, onClickXScreenSlide, onLightStatusBar, reparentForCustom, nativizeTitleBar, onRightViewVisibilityChanged);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TitleBarConfig) {
                return CheckNpe.checkEqual(((TitleBarConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AbsBdpTitleBar$TitleBarConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public static final class Companion {
            public final TitleBarConfig getEMPTY() {
                return TitleBarConfig.EMPTY;
            }
        }

        public final Function1<DrawableStyle, Unit> getNativizeTitleBar() {
            return this.nativizeTitleBar;
        }

        public final Function1<View, Unit> getOnClickBack() {
            return this.onClickBack;
        }

        public final Function1<View, Unit> getOnClickClose() {
            return this.onClickClose;
        }

        public final Function1<View, Unit> getOnClickHome() {
            return this.onClickHome;
        }

        public final Function1<View, Unit> getOnClickMore() {
            return this.onClickMore;
        }

        public final Function1<View, Unit> getOnClickXScreenSlide() {
            return this.onClickXScreenSlide;
        }

        public final Function1<Boolean, Unit> getOnLightStatusBar() {
            return this.onLightStatusBar;
        }

        public final Function1<Boolean, Pair<Boolean, Boolean>> getOnRightViewVisibilityChanged() {
            return this.onRightViewVisibilityChanged;
        }

        public final Function1<View, Unit> getReparentForCustom() {
            return this.reparentForCustom;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TitleBarConfig(Function1<? super View, Unit> onClickHome, Function1<? super View, Unit> onClickBack, Function1<? super View, Unit> onClickMore, Function1<? super View, Unit> onClickClose, Function1<? super View, Unit> onClickXScreenSlide, Function1<? super Boolean, Unit> onLightStatusBar, Function1<? super View, Unit> reparentForCustom, Function1<? super DrawableStyle, Unit> nativizeTitleBar, Function1<? super Boolean, Pair<Boolean, Boolean>> onRightViewVisibilityChanged) {
            Intrinsics.checkNotNullParameter(onClickHome, "onClickHome");
            Intrinsics.checkNotNullParameter(onClickBack, "onClickBack");
            Intrinsics.checkNotNullParameter(onClickMore, "onClickMore");
            Intrinsics.checkNotNullParameter(onClickClose, "onClickClose");
            Intrinsics.checkNotNullParameter(onClickXScreenSlide, "onClickXScreenSlide");
            Intrinsics.checkNotNullParameter(onLightStatusBar, "onLightStatusBar");
            Intrinsics.checkNotNullParameter(reparentForCustom, "reparentForCustom");
            Intrinsics.checkNotNullParameter(nativizeTitleBar, "nativizeTitleBar");
            Intrinsics.checkNotNullParameter(onRightViewVisibilityChanged, "onRightViewVisibilityChanged");
            this.onClickHome = onClickHome;
            this.onClickBack = onClickBack;
            this.onClickMore = onClickMore;
            this.onClickClose = onClickClose;
            this.onClickXScreenSlide = onClickXScreenSlide;
            this.onLightStatusBar = onLightStatusBar;
            this.reparentForCustom = reparentForCustom;
            this.nativizeTitleBar = nativizeTitleBar;
            this.onRightViewVisibilityChanged = onRightViewVisibilityChanged;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LeftViewState.values().length];
            try {
                iArr[LeftViewState.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.AbsBdpTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[LeftViewState.BACK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.tit.AbsBdpTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[LeftViewState.BACK2.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.app.tit.AbsBdpTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[LeftViewState.HOME.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.app.tit.AbsBdpTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Style.values().length];
            try {
                iArr2[Style.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.app.tit.AbsBdpTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[Style.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.app.tit.AbsBdpTitleBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static void android_widget_FrameLayout_fork_by_sceneContext_setId(FrameLayout frameLayout, int i) {
        frameLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar.inflateViewHierarchy()");
    }

    public static void android_widget_ImageView_fork_by_sceneContext_setId(ImageView imageView, int i) {
        imageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar.inflateViewHierarchy()");
    }

    public static void android_widget_TextView_fork_by_sceneContext_setId(TextView textView, int i) {
        textView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar.inflateViewHierarchy()");
    }

    public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar_fork_by_sceneContext_setId(AbsBdpTitleBar absBdpTitleBar, int i) {
        absBdpTitleBar.setId(i);
        SceneContextHookUtil.setViewInvokePoint(absBdpTitleBar, "com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar.inflateViewHierarchy()");
    }

    public boolean com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public final void destroy() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final class DrawableStyle {
        public Drawable backIconDrawable;
        public Drawable closeIconDrawable;
        public Integer dividerColor;
        public Drawable homeIconDrawable;
        public Drawable moreIconDrawable;
        public Drawable rightViewBackground;
        public boolean _backIconDrawable = true;
        public boolean _homeIconDrawable = true;
        public boolean _rightViewBackground = true;
        public boolean _moreIconDrawable = true;
        public boolean _closeIconDrawable = true;
        public boolean _dividerColor = true;

        public final Drawable getBackIconDrawable() {
            return this.backIconDrawable;
        }

        public final Drawable getCloseIconDrawable() {
            return this.closeIconDrawable;
        }

        public final Integer getDividerColor() {
            return this.dividerColor;
        }

        public final Drawable getHomeIconDrawable() {
            return this.homeIconDrawable;
        }

        public final Drawable getMoreIconDrawable() {
            return this.moreIconDrawable;
        }

        public final Drawable getRightViewBackground() {
            return this.rightViewBackground;
        }

        public final void setBackIconDrawable(Drawable drawable) {
            if (!Intrinsics.areEqual(this.backIconDrawable, drawable)) {
                this.backIconDrawable = drawable;
                this._backIconDrawable = true;
            }
        }

        public final void setCloseIconDrawable(Drawable drawable) {
            if (!Intrinsics.areEqual(this.closeIconDrawable, drawable)) {
                this.closeIconDrawable = drawable;
                this._closeIconDrawable = true;
            }
        }

        public final void setDividerColor(Integer num) {
            if (!Intrinsics.areEqual(this.dividerColor, num)) {
                this.dividerColor = num;
                this._dividerColor = true;
            }
        }

        public final void setHomeIconDrawable(Drawable drawable) {
            if (!Intrinsics.areEqual(this.homeIconDrawable, drawable)) {
                this.homeIconDrawable = drawable;
                this._homeIconDrawable = true;
            }
        }

        public final void setMoreIconDrawable(Drawable drawable) {
            if (!Intrinsics.areEqual(this.moreIconDrawable, drawable)) {
                this.moreIconDrawable = drawable;
                this._moreIconDrawable = true;
            }
        }

        public final void setRightViewBackground(Drawable drawable) {
            if (!Intrinsics.areEqual(this.rightViewBackground, drawable)) {
                this.rightViewBackground = drawable;
            }
        }

        public DrawableStyle() {
        }

        public final void setIconColorFilter(int i) {
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new ImageView[]{AbsBdpTitleBar.this.getBackIcon(), AbsBdpTitleBar.this.getHomeIcon(), AbsBdpTitleBar.this.getMoreIcon(), AbsBdpTitleBar.this.getCloseIcon(), AbsBdpTitleBar.this.getGameCenter(), AbsBdpTitleBar.this.getXScreenSlideIcon()}).iterator();
            while (it.hasNext()) {
                ((ImageView) it.next()).setColorFilter(i);
            }
        }

        public final void commit(boolean z) {
            int iconBlackColor;
            int dividerLineColor;
            if (this._rightViewBackground) {
                this._rightViewBackground = false;
                AbsBdpTitleBar absBdpTitleBar = AbsBdpTitleBar.this;
                Drawable buttonBackground = this.rightViewBackground;
                if (buttonBackground == null) {
                    buttonBackground = absBdpTitleBar.getButtonBackground();
                }
                absBdpTitleBar.setCapsuleContainerBackground(buttonBackground);
                FrameLayout gcContainer = AbsBdpTitleBar.this.getGcContainer();
                Drawable buttonBackground2 = this.rightViewBackground;
                if (buttonBackground2 == null) {
                    buttonBackground2 = AbsBdpTitleBar.this.getButtonBackground();
                }
                gcContainer.setBackground(buttonBackground2);
                FrameLayout xScreenSlideContainer = AbsBdpTitleBar.this.getXScreenSlideContainer();
                Drawable buttonBackground3 = this.rightViewBackground;
                if (buttonBackground3 == null) {
                    buttonBackground3 = AbsBdpTitleBar.this.getButtonBackground();
                }
                xScreenSlideContainer.setBackground(buttonBackground3);
                this._rightViewBackground = true;
            }
            if (this._moreIconDrawable) {
                this._moreIconDrawable = false;
                ImageView moreIcon = AbsBdpTitleBar.this.getMoreIcon();
                Drawable drawable = this.moreIconDrawable;
                if (drawable == null) {
                    drawable = AbsBdpTitleBar.this.getContext().getDrawable(R.drawable.__res_0x7f084874);
                }
                moreIcon.setImageDrawable(drawable);
            }
            AbsBdpTitleBar.this.getMsgTips().setBackgroundResource(R.drawable.__res_0x7f0845e5);
            if (this._closeIconDrawable) {
                this._closeIconDrawable = false;
                ImageView closeIcon = AbsBdpTitleBar.this.getCloseIcon();
                Drawable closeIconDrawable = this.closeIconDrawable;
                if (closeIconDrawable == null) {
                    closeIconDrawable = AbsBdpTitleBar.this.getCloseIconDrawable();
                }
                closeIcon.setImageDrawable(closeIconDrawable);
            }
            if (this._dividerColor) {
                this._dividerColor = false;
                AbsBdpTitleBar absBdpTitleBar2 = AbsBdpTitleBar.this;
                View view = absBdpTitleBar2.capsuleDivider;
                Integer num = this.dividerColor;
                if (num != null) {
                    dividerLineColor = num.intValue();
                } else {
                    dividerLineColor = absBdpTitleBar2.getDividerLineColor();
                }
                view.setBackgroundColor(dividerLineColor);
            }
            if (z) {
                if (AbsBdpTitleBar.this.isLightBackground()) {
                    iconBlackColor = AbsBdpTitleBar.this.getIconBlackColor();
                } else {
                    iconBlackColor = -1;
                }
                setIconColorFilter(iconBlackColor);
            }
        }
    }

    public enum Style {
        DEFAULT("default"),
        CUSTOM("custom");

        public static final Companion Companion = new Companion();
        public final String style;

        public final String getStyle() {
            return this.style;
        }

        public static final class Companion {
            public final Style create(String style) {
                Intrinsics.checkNotNullParameter(style, "style");
                for (Style style2 : Style.values()) {
                    if (Intrinsics.areEqual(style2.getStyle(), style)) {
                        return style2;
                    }
                }
                return Style.DEFAULT;
            }
        }

        Style(String str) {
            this.style = str;
        }
    }

    public enum TransparentMode {
        ALWAYS("always"),
        AUTO("auto"),
        NONE("none");

        public static final Companion Companion = new Companion();
        public final String mode;

        public final String getMode() {
            return this.mode;
        }

        public static final class Companion {
            public final TransparentMode create(String mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
                for (TransparentMode transparentMode : TransparentMode.values()) {
                    if (Intrinsics.areEqual(transparentMode.getMode(), mode)) {
                        return transparentMode;
                    }
                }
                return TransparentMode.NONE;
            }
        }

        TransparentMode(String str) {
            this.mode = str;
        }
    }

    public final int getAutoTransparentModeOffset() {
        return this.autoTransparentModeOffset;
    }

    public final View getCapsuleContainer() {
        return this.capsuleContainer;
    }

    public final View getCapsuleDividerContainer() {
        return this.capsuleDividerContainer;
    }

    public final ImageView getCloseIcon() {
        return this.closeIcon;
    }

    public final boolean getCloseIconVisibility() {
        return this.closeIconVisibility;
    }

    public final TitleBarConfig getConfig() {
        return this.config;
    }

    public final boolean getDividerVisibility() {
        return this.dividerVisibility;
    }

    public final DrawableStyle getDrawableStyle() {
        return this.drawableStyle;
    }

    public final boolean getForceWhiteResStatusBar() {
        return this.forceWhiteResStatusBar;
    }

    public final ImageView getGameCenter() {
        return this.gameCenter;
    }

    public final boolean getGameCenterIconVisibility() {
        return this.gameCenterIconVisibility;
    }

    public final FrameLayout getGcContainer() {
        return this.gcContainer;
    }

    public final int getIconBlackColor() {
        return this.iconBlackColor;
    }

    public final LeftViewState getLeftViewState() {
        return this.leftViewState;
    }

    public final AnimatedRotateDrawable getLoadingDrawable() {
        return this.loadingDrawable;
    }

    public final ImageView getMoreIcon() {
        return this.moreIcon;
    }

    public final boolean getMoreIconVisibility() {
        return this.moreIconVisibility;
    }

    public final View getMsgTips() {
        return this.msgTips;
    }

    public final boolean getRedDotIconVisibility() {
        return this.redDotIconVisibility;
    }

    public final boolean getRightViewVisibility() {
        return this.rightViewVisibility;
    }

    @Override // android.view.View
    public final AbsBdpTitleBar getRootView() {
        return this.rootView;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final TextView getTitle() {
        return this.title;
    }

    public final int getTitleBarBackGroundColor() {
        return this.titleBarBackGroundColor;
    }

    public final TransparentMode getTransparentMode() {
        return this.transparentMode;
    }

    public final FrameLayout getXScreenSlideContainer() {
        return this.xScreenSlideContainer;
    }

    public final ImageView getXScreenSlideIcon() {
        return this.xScreenSlideIcon;
    }

    public final boolean getXScreenSlideIconVisibility() {
        return this.xScreenSlideIconVisibility;
    }

    public final boolean isLightBackground() {
        return this.isLightBackground;
    }

    public final ImageView getBackIcon() {
        return (ImageView) this.backIcon$delegate.getValue();
    }

    public final ImageView getHomeIcon() {
        return (ImageView) this.homeIcon$delegate.getValue();
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public int getSingleButtonHeight() {
        return DensityUtil.dip2px(getContext(), 32.0f);
    }

    @Override // com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarCommonInterface
    public int getSingleButtonWidth() {
        return DensityUtil.dip2px(getContext(), 42.0f);
    }

    public final boolean isVisible() {
        if (this.rootView.getParent() == null) {
            return true;
        }
        return false;
    }

    public final void showTitleBarNormal() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 338));
    }

    public final void showTitleBarRadius() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 339));
    }

    public final void setStatusBar() {
        boolean z;
        Function1<Boolean, Unit> onLightStatusBar = this.config.getOnLightStatusBar();
        if (this.forceWhiteResStatusBar) {
            z = false;
        } else {
            z = this.isLightBackground;
        }
        onLightStatusBar.invoke(Boolean.valueOf(z));
    }

    private final void inflateViewHierarchy() {
        com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar_fork_by_sceneContext_setId(this.rootView, R.id.bt0);
        AbsBdpTitleBar absBdpTitleBar = this.rootView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(absBdpTitleBar, new ViewGroup.MarginLayoutParams(-1, DensityUtil.dip2px(absBdpTitleBar.getContext(), 44.0f)));
        absBdpTitleBar.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        absBdpTitleBar.setLayoutDirection(0);
        FrameLayout frameLayout = this.leftContainer;
        android_widget_FrameLayout_fork_by_sceneContext_setId(frameLayout, R.id.awu);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, DensityUtil.dip2px(frameLayout.getContext(), 44.0f));
        layoutParams.addRule(12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        frameLayout.setMinimumWidth(DensityUtil.dip2px(frameLayout.getContext(), 16.0f));
        TextView textView = this.title;
        android_widget_TextView_fork_by_sceneContext_setId(textView, R.id.awv);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, DensityUtil.dip2px(textView.getContext(), 44.0f));
        layoutParams2.setMarginStart(DensityUtil.dip2px(textView.getContext(), 8.0f));
        layoutParams2.setMarginEnd(DensityUtil.dip2px(textView.getContext(), 8.0f));
        textView.setGravity(16);
        layoutParams2.setMarginEnd(DensityUtil.dip2px(textView.getContext(), 100.0f));
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#222222"));
        textView.setSingleLine(true);
        textView.setTextSize(17.0f);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setCompoundDrawablePadding(DensityUtil.dip2px(textView.getContext(), 8.0f));
        textView.setCompoundDrawablesRelative(this.loadingDrawable, null, null, null);
        textView.setPaddingRelative(0, 0, (this.loadingDrawable.getBounds().right - this.loadingDrawable.getBounds().left) + textView.getCompoundDrawablePadding(), 0);
        View view = this.capsuleContainer;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, DensityUtil.dip2px(view.getContext(), 32.0f));
        layoutParams3.setMarginEnd(DensityUtil.dip2px(view.getContext(), 8.0f));
        layoutParams3.bottomMargin = DensityUtil.dip2px(view.getContext(), 6.0f);
        view.setLayerType(2, null);
        layoutParams3.addRule(12);
        layoutParams3.addRule(21);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
        FrameLayout frameLayout2 = this.gcContainer;
        android_widget_FrameLayout_fork_by_sceneContext_setId(frameLayout2, R.id.bt2);
        frameLayout2.setBackground(getButtonBackground());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, DensityUtil.dip2px(frameLayout2.getContext(), 32.0f));
        layoutParams4.setMarginEnd(DensityUtil.dip2px(frameLayout2.getContext(), 6.0f));
        layoutParams4.addRule(16, this.capsuleContainer.getId());
        layoutParams4.addRule(8, this.capsuleContainer.getId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams4);
        frameLayout2.setVisibility(8);
        ImageView imageView = this.gameCenter;
        android_widget_ImageView_fork_by_sceneContext_setId(imageView, R.id.bt1);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(getGameCenterButtonWidth(), getGameCenterButtonHeight());
        layoutParams5.gravity = 17;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        layoutParams5.setMarginStart(DensityUtil.dip2px(imageView.getContext(), 4.0f));
        layoutParams5.setMarginEnd(DensityUtil.dip2px(imageView.getContext(), 4.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams5);
        imageView.setVisibility(8);
        imageView.setContentDescription(imageView.getContext().getString(R.string.__res_0x7f115cde));
        FrameLayout frameLayout3 = this.xScreenSlideContainer;
        android_widget_FrameLayout_fork_by_sceneContext_setId(frameLayout3, R.id.bt_);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, DensityUtil.dip2px(frameLayout3.getContext(), 32.0f));
        layoutParams6.setMarginEnd(DensityUtil.dip2px(frameLayout3.getContext(), 6.0f));
        layoutParams6.addRule(16, this.capsuleContainer.getId());
        layoutParams6.addRule(8, this.capsuleContainer.getId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams6);
        frameLayout3.setVisibility(8);
        ImageView imageView2 = this.xScreenSlideIcon;
        android_widget_ImageView_fork_by_sceneContext_setId(imageView2, R.id.bt__res_0x7f0a1016);
        int iDip2px = DensityUtil.dip2px(imageView2.getContext(), 24.0f);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(iDip2px, iDip2px);
        layoutParams7.gravity = 17;
        imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        layoutParams7.setMarginStart(DensityUtil.dip2px(imageView2.getContext(), 4.0f));
        layoutParams7.setMarginEnd(DensityUtil.dip2px(imageView2.getContext(), 4.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams7);
        imageView2.setVisibility(8);
        ImageView imageView3 = this.moreIcon;
        imageView3.getLayoutParams().width = getCapsuleContainerHalfWidth();
        imageView3.requestLayout();
        ImageView imageView4 = this.closeIcon;
        imageView4.getLayoutParams().width = getCapsuleContainerHalfWidth();
        imageView4.requestLayout();
        AbsBdpTitleBar absBdpTitleBar2 = this.rootView;
        absBdpTitleBar2.addView(absBdpTitleBar2.leftContainer);
        absBdpTitleBar2.addView(absBdpTitleBar2.title);
        FrameLayout frameLayout4 = absBdpTitleBar2.gcContainer;
        frameLayout4.addView(absBdpTitleBar2.gameCenter);
        absBdpTitleBar2.addView(frameLayout4);
        FrameLayout frameLayout5 = absBdpTitleBar2.xScreenSlideContainer;
        frameLayout5.addView(absBdpTitleBar2.xScreenSlideIcon);
        absBdpTitleBar2.addView(frameLayout5);
        absBdpTitleBar2.addView(absBdpTitleBar2.capsuleContainer);
    }

    public void setLightBackground(boolean z) {
        this.isLightBackground = z;
    }

    public final void setDrawableStyle(DrawableStyle drawableStyle) {
        Intrinsics.checkNotNullParameter(drawableStyle, "<set-?>");
        this.drawableStyle = drawableStyle;
    }

    private final void setBackgroundAlpha(int i) {
        this.backgroundAlpha = i;
        this.rootView.getBackground().setAlpha(i);
    }

    public final String getTitle(boolean z) {
        if (z) {
            return this.markedTitle;
        }
        return this.title.getText().toString();
    }

    public final void setDividerVisibility(boolean z) {
        this.dividerVisibility = z;
        View capsuleDivider = this.capsuleDivider;
        Intrinsics.checkNotNullExpressionValue(capsuleDivider, "capsuleDivider");
        setVisibility(capsuleDivider, this.dividerVisibility);
    }

    public final void setForceWhiteResStatusBar(boolean z) {
        if (z != this.forceWhiteResStatusBar) {
            this.forceWhiteResStatusBar = z;
            setStatusBar();
        }
    }

    public final void setGameCenterIconVisibility(boolean z) {
        this.gameCenterIconVisibility = z;
        setVisibility(this.gameCenter, z);
        setVisibility(this.gcContainer, z);
    }

    public final void setRedDotIconVisibility(boolean z) {
        this.redDotIconVisibility = z;
        View msgTips = this.msgTips;
        Intrinsics.checkNotNullExpressionValue(msgTips, "msgTips");
        setVisibility(msgTips, z);
    }

    public final void setXScreenSlideIconVisibility(boolean z) {
        this.xScreenSlideIconVisibility = z;
        setVisibility(this.xScreenSlideContainer, z);
        setVisibility(this.xScreenSlideIcon, z);
    }

    public final Drawable getLoadingImageDrawable(Context context) throws Resources.NotFoundException {
        Drawable drawable;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (resources != null) {
            if (this.isLightBackground) {
                i = R.drawable.__res_0x7f084870;
            } else {
                i = R.drawable.__res_0x7f084871;
            }
            drawable = resources.getDrawable(i);
        } else {
            drawable = null;
        }
        Intrinsics.checkNotNull(drawable);
        return drawable;
    }

    public final void setAutoTransparentModeOffset(int i) {
        int measuredHeight = this.rootView.getMeasuredHeight();
        if (this.transparentMode == TransparentMode.AUTO && measuredHeight > 0) {
            this.autoTransparentModeOffset = i;
            int i2 = 255;
            if (i < measuredHeight) {
                i2 = (i * 255) / measuredHeight;
            }
            setBackgroundAlpha(i2);
        }
    }

    public final void setCloseIconVisibility(boolean z) {
        this.closeIconVisibility = z;
        ImageView closeIcon = this.closeIcon;
        Intrinsics.checkNotNullExpressionValue(closeIcon, "closeIcon");
        setVisibility(closeIcon, z);
        View capsuleDivider = this.capsuleDivider;
        Intrinsics.checkNotNullExpressionValue(capsuleDivider, "capsuleDivider");
        setVisibility(capsuleDivider, z);
    }

    public final boolean isTouchPointInTitleBar(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.reparentTitleBarForCustom) {
            Object parent = this.rootView.getParent();
            Intrinsics.checkNotNullExpressionValue(parent, "rootView.parent");
            if (parent instanceof View) {
                return BdpTitleBarHelper.INSTANCE.isTouchPointInView((View) parent, event);
            }
        }
        return BdpTitleBarHelper.INSTANCE.isTouchPointInView(this.rootView, event);
    }

    public final void setMoreIconVisibility(boolean z) {
        this.moreIconVisibility = z;
        ImageView moreIcon = this.moreIcon;
        Intrinsics.checkNotNullExpressionValue(moreIcon, "moreIcon");
        setVisibility(moreIcon, z);
        View capsuleDividerContainer = this.capsuleDividerContainer;
        Intrinsics.checkNotNullExpressionValue(capsuleDividerContainer, "capsuleDividerContainer");
        setVisibility(capsuleDividerContainer, z);
        View capsuleDivider = this.capsuleDivider;
        Intrinsics.checkNotNullExpressionValue(capsuleDivider, "capsuleDivider");
        setVisibility(capsuleDivider, z);
    }

    public final void setRightViewVisibility(boolean z) {
        this.rightViewVisibility = z;
        Pair<Boolean, Boolean> pairInvoke = this.config.getOnRightViewVisibilityChanged().invoke(Boolean.valueOf(this.rightViewVisibility));
        View capsuleContainer = this.capsuleContainer;
        Intrinsics.checkNotNullExpressionValue(capsuleContainer, "capsuleContainer");
        setVisibility(capsuleContainer, pairInvoke.getFirst().booleanValue());
        setVisibility(this.gcContainer, pairInvoke.getSecond().booleanValue());
    }

    public final void setStyle(Style value) {
        int i;
        Intrinsics.checkNotNullParameter(value, "value");
        this.style = value;
        int i2 = WhenMappings.$EnumSwitchMapping$1[value.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.rootView, this.leftContainer);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.rootView, this.title);
                this.config.getReparentForCustom().invoke(this.rootView);
                i = 0;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = this.titleBarBackGroundColor;
        }
        setTitleBarBackGroundColor(i);
    }

    public final void setTitleBarBackGroundColor(int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$1[this.style.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                this.rootView.setBackgroundColor(0);
            }
        } else {
            this.titleBarBackGroundColor = i;
            this.rootView.setBackgroundColor(i);
        }
        setBackgroundAlpha(this.backgroundAlpha);
    }

    public final void setTitleBarLoading(boolean z) {
        if (this.style == Style.CUSTOM) {
            return;
        }
        if (z) {
            AnimatedRotateDrawable animatedRotateDrawable = this.loadingDrawable;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            animatedRotateDrawable.setDrawable(getLoadingImageDrawable(context));
            this.loadingDrawable.startRotate(0.0f, 360.0f, 1000L, 1, -1);
            return;
        }
        this.loadingDrawable.stop();
        this.loadingDrawable.setDrawable(new ColorDrawable(0));
        this.loadingDrawable.invalidateSelf();
    }

    public final void setTransparentMode(TransparentMode value) {
        int i;
        Intrinsics.checkNotNullParameter(value, "value");
        this.transparentMode = value;
        if (this.style != Style.CUSTOM) {
            if (value == TransparentMode.NONE) {
                i = 255;
            } else {
                this.config.getReparentForCustom().invoke(this.rootView);
                i = 0;
            }
            setBackgroundAlpha(i);
        }
    }

    public final void updateStatusBarVisible(boolean z) {
        if (z) {
            BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(getContext(), this.rootView, true);
            this.rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar.updateStatusBarVisible.1
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(AbsBdpTitleBar.this.getContext(), AbsBdpTitleBar.this.getRootView(), true);
                    return v.onApplyWindowInsets(insets);
                }
            });
        } else {
            BdpTitleBarHelper.INSTANCE.configTitleBarWithOriHeight(getContext(), this.rootView);
            this.rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar.updateStatusBarVisible.2
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    BdpTitleBarHelper.INSTANCE.configTitleBarWithOriHeight(AbsBdpTitleBar.this.getContext(), AbsBdpTitleBar.this.getRootView());
                    return v.onApplyWindowInsets(insets);
                }
            });
        }
    }

    public final void setConfig(TitleBarConfig value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.config = value;
        ImageView homeIcon = getHomeIcon();
        final Function1<View, Unit> onClickHome = value.getOnClickHome();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(homeIcon, new View.OnClickListener(onClickHome) { // from class: com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(onClickHome, "function");
                this.function = onClickHome;
            }

            public final /* synthetic */ void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(View view) {
                this.function.invoke(view);
            }

            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                } else {
                    OperateMonitor.onClick(view, absBdpTitleBar$sam$android_view_View_OnClickListener$0.getClass().getName());
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                String simpleName;
                absBdpTitleBar$sam$android_view_View_OnClickListener$0.com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(absBdpTitleBar$sam$android_view_View_OnClickListener$0.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0", "com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ImageView backIcon = getBackIcon();
        final Function1<View, Unit> onClickBack = value.getOnClickBack();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backIcon, new View.OnClickListener(onClickBack) { // from class: com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(onClickBack, "function");
                this.function = onClickBack;
            }

            public final /* synthetic */ void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(View view) {
                this.function.invoke(view);
            }

            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                } else {
                    OperateMonitor.onClick(view, absBdpTitleBar$sam$android_view_View_OnClickListener$0.getClass().getName());
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                String simpleName;
                absBdpTitleBar$sam$android_view_View_OnClickListener$0.com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(absBdpTitleBar$sam$android_view_View_OnClickListener$0.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0", "com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ImageView imageView = this.moreIcon;
        final Function1<View, Unit> onClickMore = value.getOnClickMore();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener(onClickMore) { // from class: com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(onClickMore, "function");
                this.function = onClickMore;
            }

            public final /* synthetic */ void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(View view) {
                this.function.invoke(view);
            }

            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                } else {
                    OperateMonitor.onClick(view, absBdpTitleBar$sam$android_view_View_OnClickListener$0.getClass().getName());
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                String simpleName;
                absBdpTitleBar$sam$android_view_View_OnClickListener$0.com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(absBdpTitleBar$sam$android_view_View_OnClickListener$0.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0", "com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ImageView imageView2 = this.closeIcon;
        final Function1<View, Unit> onClickClose = value.getOnClickClose();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener(onClickClose) { // from class: com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(onClickClose, "function");
                this.function = onClickClose;
            }

            public final /* synthetic */ void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(View view) {
                this.function.invoke(view);
            }

            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                } else {
                    OperateMonitor.onClick(view, absBdpTitleBar$sam$android_view_View_OnClickListener$0.getClass().getName());
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                String simpleName;
                absBdpTitleBar$sam$android_view_View_OnClickListener$0.com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(absBdpTitleBar$sam$android_view_View_OnClickListener$0.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0", "com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ImageView imageView3 = this.xScreenSlideIcon;
        final Function1<View, Unit> onClickXScreenSlide = value.getOnClickXScreenSlide();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new View.OnClickListener(onClickXScreenSlide) { // from class: com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(onClickXScreenSlide, "function");
                this.function = onClickXScreenSlide;
            }

            public final /* synthetic */ void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(View view) {
                this.function.invoke(view);
            }

            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                } else {
                    OperateMonitor.onClick(view, absBdpTitleBar$sam$android_view_View_OnClickListener$0.getClass().getName());
                    com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(absBdpTitleBar$sam$android_view_View_OnClickListener$0, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AbsBdpTitleBar$sam$android_view_View_OnClickListener$0 absBdpTitleBar$sam$android_view_View_OnClickListener$0, View view) {
                String simpleName;
                absBdpTitleBar$sam$android_view_View_OnClickListener$0.com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(absBdpTitleBar$sam$android_view_View_OnClickListener$0.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.AbsBdpTitleBar$sam$android_view_View_OnClickListener$0", "com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar$sam$android_view_View_OnClickListener$0_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsBdpTitleBar(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.config = TitleBarConfig.Companion.getEMPTY();
        this.drawableStyle = new DrawableStyle();
        this.rootView = this;
        this.leftContainer = new FrameLayout(context);
        this.backIcon$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.homeIcon$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(context, this, 67));
        this.leftViewState = LeftViewState.NONE;
        TextView textView = new TextView(context);
        this.title = textView;
        AnimatedRotateDrawable animatedRotateDrawable = new AnimatedRotateDrawable(textView, new ColorDrawable(0));
        int iDip2px = DensityUtil.dip2px(context, 16.0f);
        animatedRotateDrawable.setBounds(0, 0, iDip2px, iDip2px);
        this.loadingDrawable = animatedRotateDrawable;
        this.markedTitle = "";
        this.gcContainer = new FrameLayout(context);
        this.gameCenter = new ImageView(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d05a1, this, false);
        this.capsuleContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.moreIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ax7);
        this.msgTips = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qx4);
        this.capsuleDividerContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bu1);
        this.capsuleDivider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ax6);
        this.closeIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ax4);
        this.xScreenSlideContainer = new FrameLayout(context);
        this.xScreenSlideIcon = new ImageView(context);
        this.moreIconVisibility = true;
        this.closeIconVisibility = true;
        this.rightViewVisibility = true;
        this.dividerVisibility = true;
        this.iconBlackColor = ResUtils.getColor(R.color.__res_0x7f0604ef);
        this.backgroundAlpha = 255;
        this.style = Style.DEFAULT;
        this.transparentMode = TransparentMode.NONE;
        inflateViewHierarchy();
    }

    public final void setLeftViewState(LeftViewState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.leftViewState == value) {
            return;
        }
        this.leftViewState = value;
        if (this.leftContainer.getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.leftContainer);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    Drawable homeIconDrawable = this.drawableStyle.getHomeIconDrawable();
                    if (homeIconDrawable != null || (homeIconDrawable = getContext().getDrawable(R.drawable.__res_0x7f08486f)) != null) {
                        getHomeIcon().setImageDrawable(homeIconDrawable);
                    }
                    this.leftContainer.addView(getHomeIcon());
                    return;
                }
                return;
            }
            Drawable drawable = getContext().getDrawable(R.drawable.__res_0x7f084838);
            if (drawable != null) {
                drawable.setAutoMirrored(true);
                getBackIcon().setImageDrawable(drawable);
            }
            ViewGroup.LayoutParams layoutParams = getBackIcon().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(DensityUtil.dip2px(getContext(), 12.0f));
            this.leftContainer.addView(getBackIcon());
            return;
        }
        Drawable backIconDrawable = this.drawableStyle.getBackIconDrawable();
        if (backIconDrawable != null || (backIconDrawable = getContext().getDrawable(R.drawable.__res_0x7f08486c)) != null) {
            backIconDrawable.setAutoMirrored(true);
            getBackIcon().setImageDrawable(backIconDrawable);
        }
        ViewGroup.LayoutParams layoutParams2 = getBackIcon().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginStart(DensityUtil.dip2px(getContext(), 0.0f));
        this.leftContainer.addView(getBackIcon());
    }

    public final void setVisibility(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void setTitle(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.style != Style.CUSTOM) {
            this.title.setVisibility(0);
        }
        if (z) {
            this.markedTitle = text;
        }
        this.title.setText(text);
    }

    public static boolean com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbsBdpTitleBar absBdpTitleBar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(absBdpTitleBar.com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, absBdpTitleBar);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.tit.AbsBdpTitleBar", "com_bytedance_minigame_merge_appbase_titlebar_AbsBdpTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTitleBarRadius(float f, float f2, float f3, float f4) {
        GradientDrawable gradientDrawable;
        Drawable background = this.rootView.getBackground();
        if (background instanceof ColorDrawable) {
            gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(((ColorDrawable) background).getColor());
        } else if (background instanceof GradientDrawable) {
            gradientDrawable = (GradientDrawable) background;
        } else {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
        this.rootView.setBackground(gradientDrawable);
    }
}
