package com.bytedance.minigame.merge.app.minigame.basic.titlebar;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomColorConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomDrawableConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.exit.popup.ExitPopupCtxService;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.secrecy.ui.SecrecyUIHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameTitleBarKt {

    /* renamed from: com.bytedance.minigame.merge.app.minigame.basic.titlebar.MiniGameTitleBarKt$getTitleBarConfig$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<AbsBdpTitleBar.DrawableStyle, Unit> {
        public final /* synthetic */ AbsBdpTitleBar $this_getTitleBarConfig;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AbsBdpTitleBar absBdpTitleBar) {
            super(1, Intrinsics.Kotlin.class, "nativize", "getTitleBarConfig$nativize(Lcom/bytedance/minigame/merge/appbase/titlebar/AbsBdpTitleBar;Lcom/bytedance/minigame/merge/appbase/titlebar/AbsBdpTitleBar$DrawableStyle;)V", 0);
            this.$this_getTitleBarConfig = absBdpTitleBar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbsBdpTitleBar.DrawableStyle drawableStyle) {
            invoke2(drawableStyle);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(AbsBdpTitleBar.DrawableStyle p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            MiniGameTitleBarKt.getTitleBarConfig$nativize(this.$this_getTitleBarConfig, p0);
        }
    }

    public static final void getTitleBarConfig$nativize(AbsBdpTitleBar absBdpTitleBar, AbsBdpTitleBar.DrawableStyle drawableStyle) {
        BdpCustomColorConfig bdpCustomColorConfig;
        BdpTitleBarHelper bdpTitleBarHelper = BdpTitleBarHelper.INSTANCE;
        BdpCustomUiConfig hostCustomUiConfig = bdpTitleBarHelper.getHostCustomUiConfig();
        BdpCustomDrawableConfig bdpCustomDrawableConfig = null;
        if (hostCustomUiConfig != null) {
            bdpCustomColorConfig = hostCustomUiConfig.getBdpCustomColorConfig();
        } else {
            bdpCustomColorConfig = null;
        }
        BdpCustomUiConfig hostCustomUiConfig2 = bdpTitleBarHelper.getHostCustomUiConfig();
        if (hostCustomUiConfig2 != null) {
            bdpCustomDrawableConfig = hostCustomUiConfig2.getBdpCustomDrawableConfig();
        }
        if (bdpCustomColorConfig != null && bdpCustomDrawableConfig != null) {
            drawableStyle.setIconColorFilter(bdpCustomColorConfig.getGameCapsuleIconColor());
            drawableStyle.setCloseIconDrawable(bdpCustomDrawableConfig.getGameCloseIconDrawable());
            Drawable gameCapsuleDrawable = bdpCustomDrawableConfig.getGameCapsuleDrawable();
            if (gameCapsuleDrawable != null) {
                drawableStyle.setRightViewBackground(gameCapsuleDrawable);
                absBdpTitleBar.setDividerVisibility(false);
            }
        }
    }

    public static final boolean getTitleBarConfig$dispatchBackPress(BdpAppContext bdpAppContext, int i) {
        if (bdpAppContext.getAppInfo().isPlayableGame()) {
            return false;
        }
        if (((GameAdManagerService) bdpAppContext.getService(GameAdManagerService.class)).onBackPressed()) {
            BdpLogger.i("TTAppbrandGameActivity", "GameAdManagerService interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (((ModalWebViewControl) bdpAppContext.getService(ModalWebViewControl.class)).onBackPressed(i)) {
            BdpLogger.i("TTAppbrandGameActivity", "ModalWebViewControl interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (((ApiPermissionManager) bdpAppContext.getService(ApiPermissionManager.class)).onBackPressed(i)) {
            BdpLogger.i("TTAppbrandGameActivity", "ApiPermissionManager interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (((ExitPopupCtxService) bdpAppContext.getService(ExitPopupCtxService.class)).onBackPressed(i)) {
            BdpLogger.i("TTAppbrandGameActivity", "ExitPopupHelper interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (!((MoreGameManager) bdpAppContext.getService(MoreGameManager.class)).onBackPressed(i)) {
            return false;
        }
        BdpLogger.i("TTAppbrandGameActivity", "MoreGameManager interceptBackPress exitType:", Integer.valueOf(i));
        return true;
    }

    public static final BdpTitleBarV2 initTitleBarNew(BdpAppContext bdpAppContext, ViewGroup viewGroup, Function0<Boolean> function0) {
        BdpTitleBarV2 bdpTitleBarV2Create = BdpTitleBarV2.Companion.create(bdpAppContext.getApplicationContext(), bdpAppContext, new ALambdaS234S0300000_11(bdpAppContext, (BdpAppContext) viewGroup, (ViewGroup) function0, (Function0<Boolean>) 5));
        afterTitleBarCreate(bdpTitleBarV2Create, viewGroup, bdpAppContext);
        return bdpTitleBarV2Create;
    }

    public static final AbsBdpTitleBar initTitleBarV2(BdpAppContext appContext, ViewGroup containerView, Function0<Boolean> isMenuBtnEnable) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(isMenuBtnEnable, "isMenuBtnEnable");
        return initTitleBarNew(appContext, containerView, isMenuBtnEnable);
    }

    public static final void afterTitleBarCreate(final AbsBdpTitleBar absBdpTitleBar, final ViewGroup viewGroup, BdpAppContext bdpAppContext) {
        AbsBdpTitleBar.LeftViewState leftViewState;
        BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(viewGroup.getContext(), absBdpTitleBar.getRootView(), true);
        absBdpTitleBar.getRootView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.minigame.merge.app.minigame.basic.titlebar.MiniGameTitleBarKt.afterTitleBarCreate.1
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets insets) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(insets, "insets");
                BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(viewGroup.getContext(), absBdpTitleBar.getRootView(), true);
                return view.onApplyWindowInsets(insets);
            }
        });
        int toolbarStyle = MiniAppSchemaParseHelper.INSTANCE.getToolbarStyle(bdpAppContext.getAppInfo().getSchemeInfo());
        BdpTitleBarService.Companion companion = BdpTitleBarService.Companion;
        boolean zIsGame = bdpAppContext.getAppInfo().isGame();
        companion.getClass();
        if (toolbarStyle == 1 && zIsGame) {
            leftViewState = AbsBdpTitleBar.LeftViewState.BACK2;
        } else {
            leftViewState = AbsBdpTitleBar.LeftViewState.NONE;
        }
        absBdpTitleBar.setLeftViewState(leftViewState);
        absBdpTitleBar.setRightViewVisibility(true);
        if (bdpAppContext.getAppInfo().isPlayableGame()) {
            absBdpTitleBar.setMoreIconVisibility(false);
            return;
        }
        MoreGameManager moreGameManager = (MoreGameManager) bdpAppContext.getService(MoreGameManager.class);
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.widget.FrameLayout");
        moreGameManager.initFixedView((FrameLayout) viewGroup, absBdpTitleBar.getGcContainer(), absBdpTitleBar.getGameCenter());
        ((SecrecyUIHelper) bdpAppContext.getService(SecrecyUIHelper.class)).registerView(absBdpTitleBar.getMoreIcon(), null);
        FeedBackRedDotTipsHelper feedBackRedDotTipsHelper = (FeedBackRedDotTipsHelper) bdpAppContext.getService(FeedBackRedDotTipsHelper.class);
        View msgTips = absBdpTitleBar.getMsgTips();
        Intrinsics.checkNotNullExpressionValue(msgTips, "msgTips");
        feedBackRedDotTipsHelper.initMoreMenuRedDotView(msgTips);
    }

    public static final AbsBdpTitleBar.TitleBarConfig getTitleBarConfig(AbsBdpTitleBar absBdpTitleBar, BdpAppContext bdpAppContext, ViewGroup viewGroup, Function0<Boolean> function0) {
        ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(bdpAppContext, 43);
        ALambdaS895S0100000_11 aLambdaS895S0100000_112 = new ALambdaS895S0100000_11(bdpAppContext, 44);
        return new AbsBdpTitleBar.TitleBarConfig(AFLambdaS364S0000000_11.get$arr$(37), aLambdaS895S0100000_11, new ALambdaS484S0200000_11((Function0) function0, (Function0<Boolean>) bdpAppContext, (BdpAppContext) 7), aLambdaS895S0100000_11, aLambdaS895S0100000_112, AFLambdaS364S0000000_11.get$arr$(42), AFLambdaS364S0000000_11.get$arr$(43), new AnonymousClass2(absBdpTitleBar), new ALambdaS895S0100000_11(bdpAppContext, 42));
    }
}
