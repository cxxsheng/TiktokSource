package com.tt.miniapp.business.extra.launchapp.strategy;

import X.C1809170x4S;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.activity.ActivityServiceInterface;
import com.tt.miniapp.business.extra.launchapp.LaunchAppMiddleActivity;
import com.tt.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.tt.miniapp.business.extra.launchapp.util.LaunchAppEventUtil;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class LaunchAppStrategy extends BaseStrategy {
    public static final Companion Companion = new Companion();
    public ActivityServiceInterface.AbsActivityLifecycleCallbacks mActivityLifecycleListener;
    public boolean mLaunchSuccess;

    public static final class Companion {
    }

    public String generateRealSchema() {
        return getParam().LIZJ;
    }

    private final void registerActivityLifecycleCallbacks() {
        ActivityServiceInterface activityServiceInterface = (ActivityServiceInterface) getAppContext().getService(ActivityServiceInterface.class);
        if (this.mActivityLifecycleListener == null) {
            ActivityServiceInterface.AbsActivityLifecycleCallbacks absActivityLifecycleCallbacks = new ActivityServiceInterface.AbsActivityLifecycleCallbacks() { // from class: com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy.registerActivityLifecycleCallbacks.1
                @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.AbsActivityLifecycleCallbacks, com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    if (Intrinsics.areEqual(activity, LaunchAppStrategy.this.getAppContext().getCurrentActivity())) {
                        LaunchAppStrategy.this.mLaunchSuccess = true;
                    }
                }
            };
            this.mActivityLifecycleListener = absActivityLifecycleCallbacks;
            activityServiceInterface.registerActivityLifecycleCallbacks(absActivityLifecycleCallbacks);
        }
    }

    public final void unregisterActivityLifecycleCallbacks() {
        ActivityServiceInterface activityServiceInterface = (ActivityServiceInterface) getAppContext().getService(ActivityServiceInterface.class);
        ActivityServiceInterface.AbsActivityLifecycleCallbacks absActivityLifecycleCallbacks = this.mActivityLifecycleListener;
        if (absActivityLifecycleCallbacks != null) {
            activityServiceInterface.unregisterActivityLifecycleCallbacks(absActivityLifecycleCallbacks);
        }
    }

    @Override // com.tt.miniapp.business.extra.launchapp.strategy.BaseStrategy
    public void action(LaunchAppStrategyManager.ResultCallback resultCallback) {
        if (getParam().LJFF) {
            BdpPool.runOnMain(new ALambdaS560S0200000_35(this, resultCallback, 67));
        } else {
            launchAppInMainProcess(resultCallback, generateRealSchema());
        }
    }

    public void showDialog(final LaunchAppStrategyManager.ResultCallback resultCallback) {
        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
        Activity currentActivity = getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle("");
        String string = UIUtils.getString(currentActivity, R.string.__res_0x7f1159e3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(activity, R.st…microapp_m_launch_to_app)");
        String str = String.format(string, Arrays.copyOf(new Object[]{getParam().LIZIZ}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        builder.setContent(str);
        builder.showCancel(true);
        builder.setCancelText(UIUtils.getString(currentActivity, R.string.__res_0x7f115a1c));
        builder.setCancelColor("");
        builder.setConfirmText(UIUtils.getString(currentActivity, R.string.__res_0x7f115958));
        builder.setConfirmColor(null);
        bdpHostBaseUIService.showModal(currentActivity, builder.build(), new BdpShowModalCallback() { // from class: com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy.showDialog.1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onConfirmClickWithContent(String str2) {
                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str2);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onShow() {
                BdpShowModalCallback.CC.$default$onShow(this);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onConfirmClick() {
                LaunchAppEventUtil.INSTANCE.reportLaunchPopUp(LaunchAppStrategy.this.getAppContext(), "yes");
                LaunchAppStrategy launchAppStrategy = LaunchAppStrategy.this;
                launchAppStrategy.launchAppInMainProcess(resultCallback, launchAppStrategy.generateRealSchema());
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onCancelClick() {
                LaunchAppStrategyManager.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onResult(LaunchAppStrategyManager.ResultType.USER_CANCEL, "user canceled");
                }
                LaunchAppEventUtil launchAppEventUtil = LaunchAppEventUtil.INSTANCE;
                launchAppEventUtil.reportLaunchPopUp(LaunchAppStrategy.this.getAppContext(), "no");
                launchAppEventUtil.reportLaunchResult(LaunchAppStrategy.this.getAppContext(), "fail", "user canceled");
            }
        });
    }

    public final void launchAppInMainProcess(final LaunchAppStrategyManager.ResultCallback resultCallback, String launchSchema) {
        Intrinsics.checkNotNullParameter(launchSchema, "launchSchema");
        Uri.Builder builderBuildUpon = Uri.parse(launchSchema).buildUpon();
        ProcessIpcUtil.fillCrossProcessCallbackUri(builderBuildUpon, new IpcCallback() { // from class: com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy.launchAppInMainProcess.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public void onIpcConnectError() {
                BdpLogger.e("LaunchAppStrategy", "onIpcConnectError");
                this.unregisterActivityLifecycleCallbacks();
                LaunchAppStrategyManager.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onResult(LaunchAppStrategyManager.ResultType.NATIVE_ERROR, "ipc error");
                }
                LaunchAppEventUtil.INSTANCE.reportLaunchResult(this.getAppContext(), "fail", "ipc error");
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public void onIpcCallback(Bundle bundle) {
                if (bundle == null) {
                    LaunchAppStrategyManager.ResultCallback resultCallback2 = resultCallback;
                    if (resultCallback2 != null) {
                        resultCallback2.onResult(LaunchAppStrategyManager.ResultType.NATIVE_ERROR, "ipc callback data null");
                    }
                    LaunchAppEventUtil.INSTANCE.reportLaunchResult(this.getAppContext(), "fail", "ipc error");
                    this.unregisterActivityLifecycleCallbacks();
                } else {
                    int i = bundle.getInt("result");
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                BdpPool.postMain(400L, new ALambdaS560S0200000_35(this, resultCallback, 68));
                            } else {
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("LaunchAppStrategy", "launchApp exception");
                                }
                                this.unregisterActivityLifecycleCallbacks();
                                String string = bundle.getString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                                LaunchAppStrategyManager.ResultCallback resultCallback3 = resultCallback;
                                if (resultCallback3 != null) {
                                    resultCallback3.onResult(LaunchAppStrategyManager.ResultType.NATIVE_ERROR, string);
                                }
                                LaunchAppEventUtil launchAppEventUtil = LaunchAppEventUtil.INSTANCE;
                                BdpAppContext appContext = this.getAppContext();
                                if (string == null) {
                                    string = "launch error";
                                }
                                launchAppEventUtil.reportLaunchResult(appContext, "fail", string);
                            }
                        } else {
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("LaunchAppStrategy", "launchApp exception");
                            }
                            this.unregisterActivityLifecycleCallbacks();
                            String string2 = bundle.getString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                            LaunchAppStrategyManager.ResultCallback resultCallback4 = resultCallback;
                            if (resultCallback4 != null) {
                                resultCallback4.onResult(LaunchAppStrategyManager.ResultType.EXCEPTION_OCCURRED, string2);
                            }
                            LaunchAppEventUtil launchAppEventUtil2 = LaunchAppEventUtil.INSTANCE;
                            BdpAppContext appContext2 = this.getAppContext();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("exception occurred:");
                            sb.append(string2);
                            launchAppEventUtil2.reportLaunchResult(appContext2, "fail", StringBuilderCache.release(sb));
                        }
                    } else {
                        this.unregisterActivityLifecycleCallbacks();
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("LaunchAppStrategy", "launchApp no such app");
                        }
                        BaseStrategy next = this.next();
                        if (next == null) {
                            if (this.getInstalled()) {
                                LaunchAppStrategyManager.ResultCallback resultCallback5 = resultCallback;
                                if (resultCallback5 != null) {
                                    resultCallback5.onResult(LaunchAppStrategyManager.ResultType.NEED_UPDATE, "need update");
                                }
                                LaunchAppEventUtil.INSTANCE.reportLaunchResult(this.getAppContext(), "fail", "need update");
                            } else {
                                LaunchAppStrategyManager.ResultCallback resultCallback6 = resultCallback;
                                if (resultCallback6 != null) {
                                    resultCallback6.onResult(LaunchAppStrategyManager.ResultType.NOT_INSTALL, "app not install");
                                }
                                LaunchAppEventUtil.INSTANCE.reportLaunchResult(this.getAppContext(), "fail", "app not install");
                            }
                        } else {
                            next.action(resultCallback);
                        }
                    }
                }
                finishListenIpcCallback();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("hostProcess");
            }
        });
        try {
            registerActivityLifecycleCallbacks();
            Activity currentActivity = getAppContext().getCurrentActivity();
            Intent intent = new Intent(currentActivity, (Class<?>) LaunchAppMiddleActivity.class);
            intent.putExtra("bdp_launch_app_scheme", builderBuildUpon.toString());
            if (!TextUtils.isEmpty(getParam().LIZ)) {
                intent.putExtra("bdp_launch_app_package_ame", getParam().LIZ);
            }
            intent.putExtra("bdp_miniapp_schema", String.valueOf(getAppContext().getAppInfo().getSchemeInfo()));
            Intrinsics.checkNotNull(currentActivity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.bu.ext15.lau6.str.lau26", "lauappinmaipr", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LaunchAppStrategy", e);
            String stackInfoFromThrowable = StackUtil.getStackInfoFromThrowable(e, 0, 5);
            if (resultCallback != null) {
                resultCallback.onResult(LaunchAppStrategyManager.ResultType.EXCEPTION_OCCURRED, stackInfoFromThrowable);
            }
            LaunchAppEventUtil launchAppEventUtil = LaunchAppEventUtil.INSTANCE;
            BdpAppContext appContext = getAppContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception occurred:");
            sb.append(stackInfoFromThrowable);
            launchAppEventUtil.reportLaunchResult(appContext, "fail", StringBuilderCache.release(sb));
            unregisterActivityLifecycleCallbacks();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchAppStrategy(BdpAppContext appContext, C1809170x4S param, boolean z) {
        super(appContext, param, z);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
