package com.minigame.merge.miniapp.business.extra.launchapp.strategy;

import X.AbstractC1809240x4Z;
import X.AbstractC1809260x4b;
import X.C1809200x4V;
import X.C1809250x4a;
import X.InterfaceC1805020wxl;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.external.entity.LaunchExternalAppParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.activity.ActivityServiceInterface;
import com.minigame.merge.miniapp.business.extra.launchapp.LaunchAppMiddleActivity;
import com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.minigame.merge.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LaunchAppStrategy extends AbstractC1809240x4Z {
    public final BdpAppContext LIZJ;
    public final LaunchExternalAppParam LIZLLL;
    public C1809250x4a LJ;
    public boolean LJFF;

    public final void LIZJ() {
        ActivityServiceInterface activityServiceInterface = (ActivityServiceInterface) this.LIZJ.getService(ActivityServiceInterface.class);
        C1809250x4a c1809250x4a = this.LJ;
        if (c1809250x4a != null) {
            activityServiceInterface.unregisterActivityLifecycleCallbacks(c1809250x4a);
        }
    }

    @Override // X.AbstractC1809240x4Z
    public final void LIZ(InterfaceC1805020wxl interfaceC1805020wxl) {
        if (this.LIZLLL.showDialog) {
            BdpPool.runOnMain(new ALambdaS309S0300000_35(this, (LaunchAppStrategy) new ALambdaS560S0200000_35(interfaceC1805020wxl, this, 39), (Function0<Unit>) new ALambdaS560S0200000_35(this, interfaceC1805020wxl, 38), (Function0<Unit>) 12));
        } else {
            LIZIZ(interfaceC1805020wxl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0x4a, X.0x4g] */
    public final void LIZIZ(final InterfaceC1805020wxl interfaceC1805020wxl) {
        Uri.Builder builderBuildUpon = Uri.parse(this.LIZLLL.launchScheme).buildUpon();
        ProcessIpcUtil.fillCrossProcessCallbackUri(builderBuildUpon, new IpcCallback() { // from class: X.0x4Q
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                AppBrandLogger.e("LaunchAppStrategy", "onIpcConnectError");
                this.LIZJ();
                InterfaceC1805020wxl interfaceC1805020wxl2 = interfaceC1805020wxl;
                if (interfaceC1805020wxl2 != null) {
                    interfaceC1805020wxl2.LIZ(LaunchAppStrategyManager.ResultType.LAUNCH_FAIL, "ipc error");
                }
                C1809200x4V.LIZLLL(this.LIZJ, "fail", "ipc error");
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                AbstractC1809240x4Z abstractC1809240x4ZPollFirst;
                if (bundle == null) {
                    InterfaceC1805020wxl interfaceC1805020wxl2 = interfaceC1805020wxl;
                    if (interfaceC1805020wxl2 != null) {
                        interfaceC1805020wxl2.LIZ(LaunchAppStrategyManager.ResultType.LAUNCH_FAIL, "ipc callback data null");
                    }
                    C1809200x4V.LIZLLL(this.LIZJ, "fail", "ipc error");
                    this.LIZJ();
                } else {
                    int i = bundle.getInt("result");
                    if (i != 2) {
                        if (i != 3) {
                            final LaunchAppStrategy launchAppStrategy = this;
                            final InterfaceC1805020wxl interfaceC1805020wxl3 = interfaceC1805020wxl;
                            C0J9U.LIZJ(new Runnable() { // from class: X.0x4R
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("launchApp check");
                                    sb.append(launchAppStrategy.LJFF);
                                    AppBrandLogger.d("LaunchAppStrategy", StringBuilderCache.release(sb));
                                    if (launchAppStrategy.LJFF) {
                                        AppBrandLogger.d("LaunchAppStrategy", "launchApp success");
                                        InterfaceC1805020wxl interfaceC1805020wxl4 = interfaceC1805020wxl3;
                                        if (interfaceC1805020wxl4 != null) {
                                            interfaceC1805020wxl4.LIZ(LaunchAppStrategyManager.ResultType.LAUNCH_OK, "launchApp success");
                                        }
                                        C1809200x4V.LIZLLL(launchAppStrategy.LIZJ, "success", "");
                                    } else {
                                        InterfaceC1805020wxl interfaceC1805020wxl5 = interfaceC1805020wxl3;
                                        if (interfaceC1805020wxl5 != null) {
                                            interfaceC1805020wxl5.LIZ(LaunchAppStrategyManager.ResultType.LAUNCH_FAIL, "launch error");
                                        }
                                        C1809200x4V.LIZLLL(launchAppStrategy.LIZJ, "fail", "launch error");
                                    }
                                    launchAppStrategy.LIZJ();
                                }
                            }, 400L);
                        } else {
                            AppBrandLogger.d("LaunchAppStrategy", "launchApp exception");
                            this.LIZJ();
                            String string = bundle.getString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                            InterfaceC1805020wxl interfaceC1805020wxl4 = interfaceC1805020wxl;
                            if (interfaceC1805020wxl4 != null) {
                                interfaceC1805020wxl4.LIZ(LaunchAppStrategyManager.ResultType.LAUNCH_FAIL, string);
                            }
                            BdpAppContext bdpAppContext = this.LIZJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("exception occurred:");
                            sb.append(string);
                            C1809200x4V.LIZLLL(bdpAppContext, "fail", StringBuilderCache.release(sb));
                        }
                    } else {
                        this.LIZJ();
                        AppBrandLogger.d("LaunchAppStrategy", "launchApp no such app");
                        ConcurrentLinkedDeque<AbstractC1809240x4Z> concurrentLinkedDeque = this.LIZIZ;
                        if (concurrentLinkedDeque != null && (abstractC1809240x4ZPollFirst = concurrentLinkedDeque.pollFirst()) != null) {
                            abstractC1809240x4ZPollFirst.LIZ(interfaceC1805020wxl);
                        } else if (this.LIZ) {
                            InterfaceC1805020wxl interfaceC1805020wxl5 = interfaceC1805020wxl;
                            if (interfaceC1805020wxl5 != null) {
                                interfaceC1805020wxl5.LIZ(LaunchAppStrategyManager.ResultType.NEED_UPDATE, "need update");
                            }
                            C1809200x4V.LIZLLL(this.LIZJ, "fail", "need update");
                        } else {
                            InterfaceC1805020wxl interfaceC1805020wxl6 = interfaceC1805020wxl;
                            if (interfaceC1805020wxl6 != null) {
                                interfaceC1805020wxl6.LIZ(LaunchAppStrategyManager.ResultType.NOT_INSTALL, "app not install");
                            }
                            C1809200x4V.LIZLLL(this.LIZJ, "fail", "app not install");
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
            ActivityServiceInterface activityServiceInterface = (ActivityServiceInterface) this.LIZJ.getService(ActivityServiceInterface.class);
            if (this.LJ == null) {
                ?? r0 = new AbstractC1809260x4b() { // from class: X.0x4a
                    @Override // X.AbstractC1809260x4b, X.InterfaceC1809310x4g
                    public final void onActivityPaused(Activity activity) {
                        Activity currentActivity = this.LIZ.LIZJ.getCurrentActivity();
                        if (currentActivity != null && Intrinsics.areEqual(activity, currentActivity)) {
                            this.LIZ.LJFF = true;
                        }
                    }
                };
                this.LJ = r0;
                activityServiceInterface.registerActivityLifecycleCallbacks(r0);
            }
            Activity currentActivity = this.LIZJ.getCurrentActivity();
            if (currentActivity == null) {
                return;
            }
            Intent intent = new Intent(currentActivity, (Class<?>) LaunchAppMiddleActivity.class);
            intent.putExtra("bdp_launch_app_scheme", builderBuildUpon.toString());
            if (!TextUtils.isEmpty(this.LIZLLL.packageName)) {
                intent.putExtra("bdp_launch_app_package_ame", this.LIZLLL.packageName);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ext15.lau6.str.lau26", "lauappinmaipr", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("LaunchAppStrategy", e);
            String stackInfoFromThrowable = StackUtil.getStackInfoFromThrowable(e, 0, 5);
            if (interfaceC1805020wxl != null) {
                interfaceC1805020wxl.LIZ(LaunchAppStrategyManager.ResultType.EXCEPTION_OCCURRED, stackInfoFromThrowable);
            }
            BdpAppContext bdpAppContext = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception occurred:");
            sb.append(stackInfoFromThrowable);
            C1809200x4V.LIZLLL(bdpAppContext, "fail", StringBuilderCache.release(sb));
            LIZJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchAppStrategy(BdpAppContext baseAppContext, LaunchExternalAppParam param, boolean z) {
        super(baseAppContext, param, z);
        Intrinsics.checkNotNullParameter(baseAppContext, "baseAppContext");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZJ = baseAppContext;
        this.LIZLLL = param;
    }
}
