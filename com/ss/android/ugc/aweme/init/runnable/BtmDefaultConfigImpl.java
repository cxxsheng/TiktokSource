package com.ss.android.ugc.aweme.init.runnable;

import X.C1DST;
import X.C21420518lU;
import X.C21717819sL;
import X.C2272071Dpi;
import X.C2304031F0k;
import X.C2304041F0l;
import X.C2306021F8b;
import X.C418701dG;
import X.C418901dI;
import android.app.Application;
import android.content.Context;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.btm.api.depend.IALogDepend;
import com.bytedance.android.btm.api.depend.IAppLaunchDepend;
import com.bytedance.android.btm.api.depend.IAppLogDepend;
import com.bytedance.android.btm.api.depend.IExecutorDepend;
import com.bytedance.android.btm.api.depend.ILogDepend;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.provider.IBtmDefaultConfig;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.experiment.BtmSdkLazyInitOpt;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes47.dex */
public final class BtmDefaultConfigImpl implements IBtmDefaultConfig {
    public static final BtmDefaultConfigImpl LIZ = new BtmDefaultConfigImpl();

    public static BtmDefaultConfigImpl LIZ() {
        return new BtmDefaultConfigImpl();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final String getColdStartBPage() {
        return "b30506";
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final String getDefaultA() {
        return "a1128";
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final boolean getEnableBtmPageAnnotation() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final boolean getEnableDebugCrash() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final boolean getHasLancet() {
        return true;
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final boolean getDebug() {
        return false;
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final ISettingDepend getLocalTestSettingDepend() {
        return null;
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final IALogDepend getALogDepend() {
        return new C21717819sL();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final int getAppId() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final IAppLaunchDepend getAppLaunchDepend() {
        return new C2304041F0l();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final IAppLogDepend getAppLogDepend() {
        return new C2272071Dpi();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final ISettingDepend getClientDataTrackerConfig() {
        return new C418701dG();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final IExecutorDepend getExecutorDepend() {
        return new C2306021F8b();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final ILogDepend getLogDepend() {
        return new C2304031F0k();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final IMonitorDepend getMonitorDepend() {
        return new C21420518lU();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final ISettingDepend getSchemaSettingDepend() {
        return new C1DST();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final ISettingDepend getSettingDepend() {
        return new C418901dI();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final Function3<Long, Long, String, Object> getUploadALog() {
        return new AnonymousClass1();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final String getVersionName() {
        return AppContextManager.INSTANCE.getVersionName();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final Application getApplication() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return (Application) applicationContext;
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final String getDeviceId() {
        String serverDeviceId = AppLog.getServerDeviceId();
        if (serverDeviceId == null) {
            return "";
        }
        return serverDeviceId;
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final CopyOnWriteArraySet<String> getUnknownWhiteSet() {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        copyOnWriteArraySet.add("com.ss.android.ugc.aweme.splash.SplashActivity");
        copyOnWriteArraySet.add("com.ss.android.ugc.aweme.main.MainActivity");
        return copyOnWriteArraySet;
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final String getUpdateVersionCode() {
        return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final boolean isLazyOpt() {
        return ((Boolean) BtmSdkLazyInitOpt.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final String[] getAppIds() {
        return new String[]{String.valueOf(AppContextManager.INSTANCE.getAppId()), "1729", "2985", "3910", "4532", "8426"};
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final Map<String, String> getShareNodeCD() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("clipboard_token", "c547960"), TuplesKt.to("clipboard_link", "c48444"), TuplesKt.to("qr_code", "c286238"), TuplesKt.to("push", "c681339"), TuplesKt.to("inner_push", "c96940"), TuplesKt.to("deep_link", "c845046"));
    }

    @Override // com.bytedance.android.btm.api.provider.IBtmDefaultConfig
    public final CopyOnWriteArraySet<HybridContainerClass> getHybridContainers() {
        CopyOnWriteArraySet<HybridContainerClass> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.live.LiveDummyActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.android.annie.container.dialog.AnnieDialog"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.android.ttlivesdk.live.LiveWebViewActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.crossplatform.activity.CrossPlatformActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.poi.bullet.MultiPoiPopupFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.ies.android.rifle.container.RifleContainerActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.ug.sdk.luckycat.impl.browser.LuckyCatBrowserActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.wallet.ui.WalletActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.android.ttcjpaysdk.base.h5.ui.LynxActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.android.ttcjpaysdk.thirdparty.front.counter.dypay.activity.DyPayETActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.android.ttcjpaysdk.thirdparty.front.counter.dypay.activity.DyPayStandardActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.android.ttcjpaysdk.integrated.counter.activity.IntegratedCounterActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.caijing.sdk.biz.ccm.home.CcmHomeActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostActivity0"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostStackActivity0"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostFloatStyleActivity0"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostActivity1"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostStackActivity1"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostFloatStyleActivity1"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostActivity2"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostStackActivity2"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostFloatStyleActivity2"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostActivity3"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostStackActivity3"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.tt.miniapphost.placeholder.MiniAppHostFloatStyleActivity3"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.ies.android.rifle.views.popup.RiflePopupFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.excitingvideo.sdk.ExcitingVideoFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.excitingvideo.ExcitingVideoActivity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.android.ttcjpaysdk.base.h5.CJPayH5Activity"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.bizmodule.common.halfdialog.NearbyBottomDialogFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateListLynxFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.locallife.rate.LifeServiceRateListLynxFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.poi.anchor.poi.publish.lynx.SelectPoiFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.legou.biz.goldbooster.taskpage.LegouTaskPageFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.android.annie.business.container.AnnieXLiveDialog"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.android.anniex.lite.AnnieXLiteFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.android.anniex.container.ui.AnnieXFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.ies.android.rifle.container.RifleContainerFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.android.sif.container.SifContainerFragment"));
        copyOnWriteArraySet.add(new HybridContainerClass(null, "com.bytedance.android.sif.container.SifContainerActivity"));
        return copyOnWriteArraySet;
    }

    /* renamed from: com.ss.android.ugc.aweme.init.runnable.BtmDefaultConfigImpl$getUploadALog$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends Lambda implements Function3<Long, Long, String, Object> {
        public AnonymousClass1() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Long l, Long l2, String str) {
            String logDirPath;
            Object objCreateFailure;
            long jLongValue = l.longValue();
            long jLongValue2 = l2.longValue();
            String tag = str;
            Intrinsics.checkNotNullParameter(tag, "tag");
            ALogConfig aLogConfig = ALog.sConfig;
            if (aLogConfig != null && (logDirPath = aLogConfig.getLogDirPath()) != null) {
                final BtmDefaultConfigImpl btmDefaultConfigImpl = BtmDefaultConfigImpl.this;
                try {
                    ApmAgent.activeUploadAlog(logDirPath, jLongValue, jLongValue2, tag, new IALogActiveUploadObserver(btmDefaultConfigImpl) { // from class: X.02bo
                        @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
                        public final void flushAlogDataToFile() {
                            try {
                                ALog.syncFlush();
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ini.run.BtmDefaultConfigImpl$getUploadALog$1$1$1$1", "flushAlogDataToFile", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    });
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ini.run.BtmDefaultConfigImpl$getUploadALog$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                return Result.m1865boximpl(objCreateFailure);
            }
            return "fail";
        }
    }
}
