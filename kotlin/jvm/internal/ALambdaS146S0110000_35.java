package kotlin.jvm.internal;

import X.C394900FTp;
import X.C496360JRv;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.widget.ImageView;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.alligator.tools.now.camera.shoot.beauty.NowCameraBeautyComponent;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.minigame.merge.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImPublishView;
import com.tt.miniapp.business.extra.launchapp.util.LaunchAppEventUtil;
import com.tt.miniapp.debug.remote.RemoteDebugStatusView;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ALambdaS146S0110000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS146S0110000_35 aLambdaS146S0110000_35) {
        if (aLambdaS146S0110000_35.z1) {
            ((ImPublishView) aLambdaS146S0110000_35.l0).LJJIFFI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS146S0110000_35 aLambdaS146S0110000_35) {
        ((RemoteDebugStatusView) aLambdaS146S0110000_35.l0).setDisconnected(aLambdaS146S0110000_35.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS146S0110000_35 aLambdaS146S0110000_35) {
        int i;
        NowCameraBeautyComponent nowCameraBeautyComponent = (NowCameraBeautyComponent) aLambdaS146S0110000_35.l0;
        ImageView imageView = nowCameraBeautyComponent.LJI;
        if (imageView != null) {
            Context context = nowCameraBeautyComponent.LIZ;
            if (aLambdaS146S0110000_35.z1) {
                i = R.string.__res_0x7f11237a;
            } else {
                i = R.string.__res_0x7f112377;
            }
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C394900FTp.LIZ(imageView, string);
        }
        ImageView imageView2 = ((NowCameraBeautyComponent) aLambdaS146S0110000_35.l0).LJI;
        if (imageView2 != null) {
            imageView2.setFocusable(true);
        }
        ImageView imageView3 = ((NowCameraBeautyComponent) aLambdaS146S0110000_35.l0).LJI;
        if (imageView3 != null) {
            imageView3.setFocusableInTouchMode(true);
        }
        ImageView imageView4 = ((NowCameraBeautyComponent) aLambdaS146S0110000_35.l0).LJI;
        if (imageView4 != null) {
            imageView4.requestFocus();
        }
        ImageView imageView5 = ((NowCameraBeautyComponent) aLambdaS146S0110000_35.l0).LJI;
        if (imageView5 != null) {
            imageView5.setImportantForAccessibility(1);
        }
        ImageView imageView6 = ((NowCameraBeautyComponent) aLambdaS146S0110000_35.l0).LJI;
        if (imageView6 != null) {
            imageView6.performAccessibilityAction(64, null);
        }
        ImageView imageView7 = ((NowCameraBeautyComponent) aLambdaS146S0110000_35.l0).LJI;
        if (imageView7 != null) {
            imageView7.sendAccessibilityEvent(32768);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS146S0110000_35 aLambdaS146S0110000_35) {
        String str;
        String strLJIIJJI;
        String str2;
        if (aLambdaS146S0110000_35.z1) {
            String strLJIIJJI2 = C496360JRv.LJIIJJI(R.string.__res_0x7f115993);
            Intrinsics.checkNotNullExpressionValue(strLJIIJJI2, "getString(R.string.micro…ownload_launch_app_again)");
            str = String.format(strLJIIJJI2, Arrays.copyOf(new Object[]{((ObtainAppStrategy) aLambdaS146S0110000_35.l0).LIZLLL.appName}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            String strLJIIJJI3 = C496360JRv.LJIIJJI(R.string.__res_0x7f115996);
            Intrinsics.checkNotNullExpressionValue(strLJIIJJI3, "getString(R.string.micro…sure_download_launch_app)");
            str = String.format(strLJIIJJI3, Arrays.copyOf(new Object[]{((ObtainAppStrategy) aLambdaS146S0110000_35.l0).LIZLLL.appName}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        if (aLambdaS146S0110000_35.z1) {
            strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115992);
            str2 = "getString(R.string.microapp_m_download_again)";
        } else {
            strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115991);
            str2 = "getString(R.string.microapp_m_download)";
        }
        Intrinsics.checkNotNullExpressionValue(strLJIIJJI, str2);
        BdpGameHostBaseUIService bdpGameHostBaseUIService = (BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class);
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle("");
        builder.setContent(str);
        builder.showCancel(true);
        builder.setCancelText(C496360JRv.LJIIJJI(R.string.__res_0x7f115a1c));
        builder.setCancelColor("");
        builder.setConfirmText(strLJIIJJI);
        builder.setConfirmColor("");
        BdpModalConfig bdpModalConfigBuild = builder.build();
        Activity currentActivity = ((ObtainAppStrategy) aLambdaS146S0110000_35.l0).LIZJ.getCurrentActivity();
        if (currentActivity != null) {
            final boolean z = aLambdaS146S0110000_35.z1;
            final ObtainAppStrategy obtainAppStrategy = (ObtainAppStrategy) aLambdaS146S0110000_35.l0;
            bdpGameHostBaseUIService.showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: X.0wwJ
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final void onCancelClick() {
                    C1809200x4V.LIZ(obtainAppStrategy.LIZJ, "cancel");
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final void onConfirmClick() {
                    String str3;
                    if (z) {
                        final ObtainAppStrategy obtainAppStrategy2 = obtainAppStrategy;
                        obtainAppStrategy2.getClass();
                        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0x4X
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((DownloadService) obtainAppStrategy2.LIZJ.getService(DownloadService.class)).operateDownloadTask(obtainAppStrategy2.LIZJ(true), new C1809270x4c(obtainAppStrategy2));
                            }
                        });
                    } else {
                        final ObtainAppStrategy obtainAppStrategy3 = obtainAppStrategy;
                        Application applicationContext = obtainAppStrategy3.LIZJ.getApplicationContext();
                        int i = Build.VERSION.SDK_INT;
                        if (i < 33 && !((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().hasPermission(applicationContext, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                            AuthorizeManager authorizeManager = ((AuthorizationService) obtainAppStrategy3.LIZJ.getService(AuthorizationService.class)).getAuthorizeManager();
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            if (i < 33) {
                                linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
                            }
                            authorizeManager.requestSystemPermission(PrivacyTokenUtil.INSTANCE.getPermitToken("pe.sto.client"), linkedHashSet, new AbsPermitListener() { // from class: X.0wxk
                                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                                public final void onGranted() {
                                    final ObtainAppStrategy obtainAppStrategy4 = obtainAppStrategy3;
                                    BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0wxj
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            obtainAppStrategy4.LIZIZ();
                                        }
                                    });
                                }

                                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                                public final void onDenied(List<PermitResult> permissions) {
                                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                                    C1809200x4V.LIZIZ(obtainAppStrategy3.LIZJ, "fail", "system auth deny");
                                    InterfaceC1805020wxl interfaceC1805020wxl = obtainAppStrategy3.LJ;
                                    if (interfaceC1805020wxl != null) {
                                        interfaceC1805020wxl.LIZ(LaunchAppStrategyManager.ResultType.SYSTEM_AUTH_DENY, "system auth deny");
                                    }
                                }
                            });
                        } else {
                            BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0wwK
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    obtainAppStrategy3.LIZIZ();
                                }
                            });
                        }
                    }
                    BdpAppContext bdpAppContext = obtainAppStrategy.LIZJ;
                    if (z) {
                        str3 = "redownload";
                    } else {
                        str3 = "download";
                    }
                    C1809200x4V.LIZ(bdpAppContext, str3);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS146S0110000_35 aLambdaS146S0110000_35) {
        String str;
        String string;
        Activity currentActivity = ((com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy) aLambdaS146S0110000_35.l0).getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        if (aLambdaS146S0110000_35.z1) {
            String string2 = UIUtils.getString(currentActivity, R.string.__res_0x7f115993);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(activity, R.st…ownload_launch_app_again)");
            str = String.format(string2, Arrays.copyOf(new Object[]{((com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy) aLambdaS146S0110000_35.l0).getParam().LIZIZ}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            String string3 = UIUtils.getString(currentActivity, R.string.__res_0x7f115996);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(activity, R.st…sure_download_launch_app)");
            str = String.format(string3, Arrays.copyOf(new Object[]{((com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy) aLambdaS146S0110000_35.l0).getParam().LIZIZ}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        if (aLambdaS146S0110000_35.z1) {
            string = UIUtils.getString(currentActivity, R.string.__res_0x7f115992);
            Intrinsics.checkNotNullExpressionValue(string, "getString(activity, R.st…icroapp_m_download_again)");
        } else {
            string = UIUtils.getString(currentActivity, R.string.__res_0x7f115991);
            Intrinsics.checkNotNullExpressionValue(string, "getString(activity, R.string.microapp_m_download)");
        }
        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle("");
        builder.setContent(str);
        builder.showCancel(true);
        builder.setCancelText(UIUtils.getString(currentActivity, R.string.__res_0x7f115a1c));
        builder.setCancelColor("");
        builder.setConfirmText(string);
        builder.setConfirmColor("");
        BdpModalConfig bdpModalConfigBuild = builder.build();
        final boolean z = aLambdaS146S0110000_35.z1;
        final com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy obtainAppStrategy = (com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy) aLambdaS146S0110000_35.l0;
        bdpHostBaseUIService.showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy$action$1$1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onConfirmClickWithContent(String str2) {
                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str2);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onShow() {
                BdpShowModalCallback.CC.$default$onShow(this);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onCancelClick() {
                LaunchAppEventUtil.INSTANCE.reportDownloadPopUp(obtainAppStrategy.getAppContext(), "cancel");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onConfirmClick() {
                String str2;
                if (z) {
                    obtainAppStrategy.cancelDownloadTask();
                } else {
                    obtainAppStrategy.requestPermission();
                }
                LaunchAppEventUtil launchAppEventUtil = LaunchAppEventUtil.INSTANCE;
                BdpAppContext appContext = obtainAppStrategy.getAppContext();
                if (z) {
                    str2 = "redownload";
                } else {
                    str2 = "download";
                }
                launchAppEventUtil.reportDownloadPopUp(appContext, str2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S0110000_35(NowCameraBeautyComponent nowCameraBeautyComponent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = nowCameraBeautyComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S0110000_35(com.tt.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy obtainAppStrategy, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = obtainAppStrategy;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S0110000_35(RemoteDebugStatusView remoteDebugStatusView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = remoteDebugStatusView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S0110000_35(boolean z, ObtainAppStrategy obtainAppStrategy, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = obtainAppStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS146S0110000_35(boolean z, ImPublishView imPublishView, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = imPublishView;
    }
}
