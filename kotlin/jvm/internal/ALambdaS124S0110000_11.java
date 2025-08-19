package kotlin.jvm.internal;

import X.C0IZ9;
import X.C0J5K;
import X.C473260IaP;
import X.C496360JRv;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import android.view.View;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveUIHelper;
import com.bytedance.minigame.webglgame.service.exit.ScGameEventServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.net.contextservice.CpRequestServiceImpl;
import com.minigame.merge.miniapp.page.MiniAnchorView;
import com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorPlugin;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.business.ui.BdpTitleBarState;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.event.CommonEventHelper;
import com.tt.miniapp.kernel.WebKernelSwitcherComponent;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.page.MiniAppViewHelper;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ALambdaS124S0110000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(MiniGameView miniGameView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(boolean z, ScGameEventServiceImpl scGameEventServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = scGameEventServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(boolean z, MiniAnchorView miniAnchorView, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = miniAnchorView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(boolean z, MoreMenuHelperService moreMenuHelperService, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = moreMenuHelperService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(boolean z, MiniAppContext miniAppContext, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = miniAppContext;
    }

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        ((MiniAppView) aLambdaS124S0110000_11.l0).showViewWindowPage(aLambdaS124S0110000_11.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        if (!aLambdaS124S0110000_11.z1) {
            ((MiniAnchorView) aLambdaS124S0110000_11.l0).setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        MiniAppLocalCacheManager.INSTANCE.cleanAllMiniAppStorageInternal((Context) aLambdaS124S0110000_11.l0, aLambdaS124S0110000_11.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        ((FavoriteService) ((MiniAppViewHelper) aLambdaS124S0110000_11.l0).getAppContext().getService(FavoriteService.class)).refreshFavoriteList(aLambdaS124S0110000_11.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_fs_open_with_dir", null, (SchemaInfo) aLambdaS124S0110000_11.l0, null);
        c473260IaPLIZ.LIZ.kv("mp_fs_transfer_result", "micro_game");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new_");
        sb.append(aLambdaS124S0110000_11.z1);
        c473260IaPLIZ.LIZ.kv("user_dir", StringBuilderCache.release(sb));
        c473260IaPLIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        if (((MiniGameLiveCastService) aLambdaS124S0110000_11.l0).getAppContext().getCurrentActivity() != null) {
            if (aLambdaS124S0110000_11.z1) {
                ((MiniGameLiveCastService) aLambdaS124S0110000_11.l0).createCameraPreviewWidget();
            } else {
                C496360JRv.LJIIZILJ(((MiniGameLiveCastService) aLambdaS124S0110000_11.l0).cameraDisplayView);
                ((MiniGameLiveCastService) aLambdaS124S0110000_11.l0).cameraDisplayView = null;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        String appId = ((CpRequestServiceImpl) aLambdaS124S0110000_11.l0).getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        CommonEventHelper.mpCookieStore(((CpRequestServiceImpl) aLambdaS124S0110000_11.l0).getAppContext(), aLambdaS124S0110000_11.z1, appId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        if (aLambdaS124S0110000_11.z1) {
            ToastManager.Companion.getGlobalInstance().showToast(((MoreMenuHelperService) aLambdaS124S0110000_11.l0).getAppContext().getApplicationContext(), "关注成功", 2500L);
        } else {
            ToastManager.Companion.getGlobalInstance().showToast(((MoreMenuHelperService) aLambdaS124S0110000_11.l0).getAppContext().getApplicationContext(), "关注失败", 2500L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        ((MoreGameManager) ((GLiveUIHelper) aLambdaS124S0110000_11.l0).getService().getAppContext().getService(MoreGameManager.class)).updateFixedEntrance(false);
        ((GLiveUIHelper) aLambdaS124S0110000_11.l0).addLiveUI();
        if (aLambdaS124S0110000_11.z1) {
            ((GLiveUIHelper) aLambdaS124S0110000_11.l0).getService().getMGuideIntoHelper$minigame_ext_live_stream_release().showLiveGrantDialog(((GLiveUIHelper) aLambdaS124S0110000_11.l0).getService().getMActivity$minigame_ext_live_stream_release(), "", null, null, AFLambdaS364S0000000_11.get$arr$(35));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        View view = ((MiniGameView) aLambdaS124S0110000_11.l0).d;
        if (view == null || view.getVisibility() != 4) {
            if (aLambdaS124S0110000_11.z1) {
                View view2 = ((MiniGameView) aLambdaS124S0110000_11.l0).d;
                if (view2 != null) {
                    view2.setVisibility(4);
                }
                View view3 = ((MiniGameView) aLambdaS124S0110000_11.l0).d;
                if (view3 != null) {
                    view3.setBackground(null);
                }
            } else {
                C0J5K rootLayout = ((MiniGameView) aLambdaS124S0110000_11.l0).getRootLayout();
                final MiniGameView miniGameView = (MiniGameView) aLambdaS124S0110000_11.l0;
                TimonTransmit.android_view_View_postDelayed(rootLayout, new Runnable() { // from class: X.0J2x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view4 = miniGameView.d;
                        if (view4 != null) {
                            view4.setVisibility(4);
                        }
                        View view5 = miniGameView.d;
                        if (view5 != null) {
                            view5.setBackground(null);
                        }
                    }
                }, 100L);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        AppbrandSinglePage currentPage;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) ((LiveAnchorPlugin) aLambdaS124S0110000_11.l0).LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            currentPage.getTitleBar().setCapsuleContainerVisibility(aLambdaS124S0110000_11.z1);
            currentPage.getTitleBar().setFeedbackIconVisibility(aLambdaS124S0110000_11.z1);
            BdpTitleBarService bdpTitleBarService = (BdpTitleBarService) ((LiveAnchorPlugin) aLambdaS124S0110000_11.l0).LIZ.getService(BdpTitleBarService.class);
            BdpTitleBarState state = ((BdpTitleBarService) ((LiveAnchorPlugin) aLambdaS124S0110000_11.l0).LIZ.getService(BdpTitleBarService.class)).getState();
            bdpTitleBarService.setState(state.copy(state.isShowStatusBar, aLambdaS124S0110000_11.z1, state.isForceWhiteResourceStatusBar, state.isRadius, state.canAutoRestore));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        boolean z;
        try {
            JSONObject jSONObjectObtainJsonCreateComponent = WebKernelSwitcherComponent.Companion.obtainJsonCreateComponent(aLambdaS124S0110000_11.z1);
            NativeComponentService nativeComponentService = (NativeComponentService) ((MiniAppContext) aLambdaS124S0110000_11.l0).getService(NativeComponentService.class);
            NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.KERNEL_SWITCHER;
            nativeComponentService.setComponentExperiment(nativeComponent, jSONObjectObtainJsonCreateComponent);
            int currentWebViewId = ((MiniAppStatusService) ((MiniAppContext) aLambdaS124S0110000_11.l0).getService(MiniAppStatusService.class)).getCurrentWebViewId();
            if (!nativeComponentService.hasComponentV1("WebKernelSwitcherComponentId")) {
                ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponentV1 = nativeComponentService.createComponentV1("WebKernelSwitcherComponentId", currentWebViewId, nativeComponent, ParamsProvider.Companion.from(jSONObjectObtainJsonCreateComponent));
                BaseAppComponent data = extendDataFetchResultCreateComponentV1.getData();
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createWebKernelSwitcherComponent, ");
                sb.append(extendDataFetchResultCreateComponentV1.isSuccess());
                sb.append(", ");
                if (data != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(", ");
                sb.append(extendDataFetchResultCreateComponentV1.getErrMsg());
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("WebKernelSwitcherComponent", objArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.kernel.WebKernelSwitcherComponent$Companion$createWebKernelSwitcherComponent$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createWebKernelSwitcherComponent, ");
            sb2.append(Log.getStackTraceString(e));
            DebugUtil.logOrThrow("WebKernelSwitcherComponent", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS124S0110000_11 aLambdaS124S0110000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCapsuleCloseEvent being called, exitDirectly: ");
        sb.append(aLambdaS124S0110000_11.z1);
        BdpLogger.i("ScGameEventServiceImpl", StringBuilderCache.release(sb));
        if (aLambdaS124S0110000_11.z1) {
            ((ScGameEventServiceImpl) aLambdaS124S0110000_11.l0).getExitGame().invoke();
        } else {
            Application applicationContext = ((ScGameEventServiceImpl) aLambdaS124S0110000_11.l0).getBdpAppContext().getApplicationContext();
            BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
            builder.cancelable(true);
            builder.showCancel(true);
            builder.setCancelText(applicationContext.getString(R.string.__res_0x7f115cf9));
            builder.setConfirmText(applicationContext.getString(R.string.__res_0x7f115cfa));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('\n');
            sb2.append(applicationContext.getString(R.string.__res_0x7f115cfb));
            builder.setContent(StringBuilderCache.release(sb2));
            builder.setTitle("");
            BdpModalConfig bdpModalConfigBuild = builder.build();
            Activity currentActivity = ((ScGameEventServiceImpl) aLambdaS124S0110000_11.l0).getBdpAppContext().getCurrentActivity();
            if (currentActivity != null) {
                final ScGameEventServiceImpl scGameEventServiceImpl = (ScGameEventServiceImpl) aLambdaS124S0110000_11.l0;
                ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: com.bytedance.minigame.webglgame.service.exit.ScGameEventServiceImpl$showExitGameDialog$1$1$1
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onCancelClick() {
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public void onConfirmClick() {
                        scGameEventServiceImpl.getExitGame().invoke();
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(MiniAppViewHelper miniAppViewHelper, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppViewHelper;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(MiniAppView miniAppView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(CpRequestServiceImpl cpRequestServiceImpl, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = cpRequestServiceImpl;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(MiniGameLiveCastService miniGameLiveCastService, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniGameLiveCastService;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(GLiveUIHelper gLiveUIHelper, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = gLiveUIHelper;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(SchemaInfo schemaInfo, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = schemaInfo;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(Context context, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS124S0110000_11(LiveAnchorPlugin liveAnchorPlugin, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveAnchorPlugin;
        this.z1 = z;
    }
}
