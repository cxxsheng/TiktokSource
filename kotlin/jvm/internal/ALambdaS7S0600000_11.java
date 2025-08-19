package kotlin.jvm.internal;

import X.C483360Iqh;
import X.C484670Iso;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.core.container.IBdpAppView;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.minigame.merge.miniapp.game.directplay.ExternalAccessService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.tt.SafeBundle;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.VerticalPosition;
import com.tt.miniapp.page.AppbrandHomePageViewWindow;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.AppbrandViewWindowRoot$addBulletContainers$addAction$1$WhenMappings;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.lift.LiftLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS7S0600000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0600000_11 aLambdaS7S0600000_11) {
        ((FeedDirectPlayCardService) aLambdaS7S0600000_11.l5).getFeedGameEngineService().bindSurface((Surface) aLambdaS7S0600000_11.l1, (Integer) aLambdaS7S0600000_11.l2, (Integer) aLambdaS7S0600000_11.l0, (Integer) aLambdaS7S0600000_11.l3, (Integer) aLambdaS7S0600000_11.l4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0600000_11 aLambdaS7S0600000_11) throws Exception {
        MiniAppViewService miniAppViewService = (MiniAppViewService) ((MiniAppContext) aLambdaS7S0600000_11.l0).getService(MiniAppViewService.class);
        ViewGroup appRootView = ((BdpAppContainer) aLambdaS7S0600000_11.l1).getAppRootView();
        Intrinsics.checkNotNullExpressionValue(appRootView, "container.appRootView");
        miniAppViewService.addMiniAppViewToContainer(appRootView, new ViewGroup.LayoutParams(-1, -1));
        FragmentActivity activity = ((BdpAppContainer) aLambdaS7S0600000_11.l1).getActivity();
        Intrinsics.checkNotNull(activity);
        miniAppViewService.bindActivity(activity, (BdpAppStatusListener) aLambdaS7S0600000_11.l5);
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS7S0600000_11.l3;
        LaunchData.Companion companion = LaunchData.Companion;
        SafeBundle safeBundleBuildIPCBundle = ((MiniAppLaunchConfig) aLambdaS7S0600000_11.l2).buildIPCBundle();
        Intrinsics.checkNotNullExpressionValue(safeBundleBuildIPCBundle, "launchConfig.buildIPCBundle()");
        miniAppViewService.startLaunch(schemaInfo, companion.createLaunchData(false, safeBundleBuildIPCBundle));
        final String appId = ((SchemaInfo) aLambdaS7S0600000_11.l3).getAppId();
        final SchemaInfo schemaInfo2 = (SchemaInfo) aLambdaS7S0600000_11.l3;
        final BdpStartUpParam bdpStartUpParam = (BdpStartUpParam) aLambdaS7S0600000_11.l4;
        final MiniAppViewService.BdpAppViewImpl bdpAppView = miniAppViewService.getBdpAppView();
        C483360Iqh c483360Iqh = new C483360Iqh(appId, schemaInfo2, bdpStartUpParam, bdpAppView) { // from class: X.0Irg
            public final IBdpAppView LIZJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appId, schemaInfo2, bdpStartUpParam);
                Intrinsics.checkNotNullParameter(appId, "launchId");
                Intrinsics.checkNotNullParameter(schemaInfo2, "schemaInfo");
                Intrinsics.checkNotNullParameter(bdpStartUpParam, "startUpParam");
                Intrinsics.checkNotNullParameter(bdpAppView, "miniAppView");
                this.LIZJ = bdpAppView;
            }
        };
        BdpAppStatusListener bdpAppStatusListener = (BdpAppStatusListener) aLambdaS7S0600000_11.l5;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppCreate(c483360Iqh);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0600000_11 aLambdaS7S0600000_11) throws Exception {
        MiniGameViewService miniGameViewService = (MiniGameViewService) ((C484670Iso) aLambdaS7S0600000_11.l0).getService(MiniGameViewService.class);
        miniGameViewService.addMiniGameViewToContainer((BdpAppContainer) aLambdaS7S0600000_11.l2, new ViewGroup.LayoutParams(-1, -1));
        FragmentActivity activity = ((BdpAppContainer) aLambdaS7S0600000_11.l2).getActivity();
        if (activity != null) {
            miniGameViewService.bindActivity(activity);
        }
        ((ExternalAccessService) ((C484670Iso) aLambdaS7S0600000_11.l0).getService(ExternalAccessService.class)).start((SchemaInfo) aLambdaS7S0600000_11.l4, (BdpStartUpParam) aLambdaS7S0600000_11.l5, (BdpAppStatusListener) aLambdaS7S0600000_11.l1);
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS7S0600000_11.l4;
        LaunchData.Companion companion = LaunchData.Companion;
        SafeBundle safeBundleBuildIPCBundle = ((MiniAppLaunchConfig) aLambdaS7S0600000_11.l3).buildIPCBundle();
        Intrinsics.checkNotNullExpressionValue(safeBundleBuildIPCBundle, "launchConfig.buildIPCBundle()");
        miniGameViewService.startLaunch(schemaInfo, companion.createLaunchData(false, safeBundleBuildIPCBundle), "MiniGameView");
        ((BdpAppContainer) aLambdaS7S0600000_11.l2).dispatchResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0600000_11 aLambdaS7S0600000_11) {
        int height;
        int iIntValue;
        LiftLayout mContentView;
        ((BulletLocation) aLambdaS7S0600000_11.l2).getHeight();
        AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS7S0600000_11.l0;
        if (appbrandSinglePage != null && (mContentView = appbrandSinglePage.getMContentView()) != null) {
            ((Ref.FloatRef) aLambdaS7S0600000_11.l3).element = mContentView.getSpecialOffset(mContentView.getTargetOffset());
        }
        if (((BulletLocation) aLambdaS7S0600000_11.l2).getVerticalPosition() != VerticalPosition.TOP_BOTTOM) {
            height = ((BulletLocation) aLambdaS7S0600000_11.l2).getHeight();
        } else {
            height = -1;
        }
        View view = (View) aLambdaS7S0600000_11.l4;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((BulletLocation) aLambdaS7S0600000_11.l2).getWidth(), height);
        BulletLocation bulletLocation = (BulletLocation) aLambdaS7S0600000_11.l2;
        View view2 = (View) aLambdaS7S0600000_11.l4;
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS7S0600000_11.l3;
        layoutParams.leftMargin = bulletLocation.getLeft();
        int i = AppbrandViewWindowRoot$addBulletContainers$addAction$1$WhenMappings.$EnumSwitchMapping$0[bulletLocation.getVerticalPosition().ordinal()];
        int iIntValue2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Integer top = bulletLocation.getTop();
                    if (top != null) {
                        iIntValue = top.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    layoutParams.topMargin = (int) (iIntValue + floatRef.element);
                    Integer bottom = bulletLocation.getBottom();
                    if (bottom != null) {
                        iIntValue2 = bottom.intValue();
                    }
                    layoutParams.bottomMargin = iIntValue2;
                    layoutParams.gravity = 80;
                }
            } else {
                Integer bottom2 = bulletLocation.getBottom();
                if (bottom2 != null) {
                    iIntValue2 = bottom2.intValue();
                }
                layoutParams.bottomMargin = iIntValue2;
                layoutParams.gravity = 80;
            }
        } else {
            Integer top2 = bulletLocation.getTop();
            if (top2 != null) {
                iIntValue2 = top2.intValue();
            }
            layoutParams.topMargin = iIntValue2;
            view2.setTranslationY(floatRef.element);
            layoutParams.gravity = 48;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        BdpPool.runOnMain(new ALambdaS536S0200000_11((AppbrandViewWindowRoot) aLambdaS7S0600000_11.l5, (View) aLambdaS7S0600000_11.l4, 136));
        ((AppbrandHomePageViewWindow) aLambdaS7S0600000_11.l1).getMBulletContainers().put((View) aLambdaS7S0600000_11.l4, (BulletLocation) aLambdaS7S0600000_11.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0600000_11(BulletLocation bulletLocation, AppbrandSinglePage appbrandSinglePage, View view, AppbrandHomePageViewWindow appbrandHomePageViewWindow, Ref.FloatRef floatRef, AppbrandViewWindowRoot appbrandViewWindowRoot, int i) {
        super(0);
        this.$t = i;
        this.l2 = bulletLocation;
        this.l0 = appbrandSinglePage;
        this.l4 = view;
        this.l1 = appbrandHomePageViewWindow;
        this.l3 = floatRef;
        this.l5 = appbrandViewWindowRoot;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0600000_11(FeedDirectPlayCardService feedDirectPlayCardService, Surface surface, Integer num, Integer num2, Integer num3, Integer num4, int i) {
        super(0);
        this.$t = i;
        this.l5 = feedDirectPlayCardService;
        this.l1 = surface;
        this.l2 = num;
        this.l0 = num2;
        this.l3 = num3;
        this.l4 = num4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0600000_11(MiniAppContext miniAppContext, BdpAppContainer bdpAppContainer, BdpAppStatusListener bdpAppStatusListener, SchemaInfo schemaInfo, MiniAppLaunchConfig miniAppLaunchConfig, BdpStartUpParam bdpStartUpParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppContext;
        this.l1 = bdpAppContainer;
        this.l5 = bdpAppStatusListener;
        this.l3 = schemaInfo;
        this.l2 = miniAppLaunchConfig;
        this.l4 = bdpStartUpParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0600000_11(C484670Iso c484670Iso, BdpAppContainer bdpAppContainer, SchemaInfo schemaInfo, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener, MiniAppLaunchConfig miniAppLaunchConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = c484670Iso;
        this.l2 = bdpAppContainer;
        this.l4 = schemaInfo;
        this.l5 = bdpStartUpParam;
        this.l1 = bdpAppStatusListener;
        this.l3 = miniAppLaunchConfig;
    }
}
