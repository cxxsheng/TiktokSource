package com.bytedance.bdp.app.miniapp.basebundle;

import X.C0IYO;
import X.C0IYQ;
import X.C473130IaC;
import X.C593302Cy;
import X.C593402Cz;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BaseBundleUpdateRecord;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleCallback;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppBaseBundleManager {
    public static Function0<Unit> LIZ;
    public static volatile BaseBundleModel LIZJ;
    public static long LJ;
    public static volatile boolean LJFF;
    public static final MiniAppBaseBundleManager INSTANCE = new MiniAppBaseBundleManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(47));
    public static final Object LIZLLL = new Object();
    public static final Object LJI = new Object();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(48));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy((MiniAppBaseBundleManager$usePreloadDefault$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager$usePreloadDefault$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_basebundle_version_config");
            boolean zOptBoolean = false;
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("use_preload_default", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final ArrayList<C0IYQ> LJIIIZ = new ArrayList<>();

    public enum OptType {
        FIX_VERSION,
        FIX_VERSION_AFTER_START,
        MULTI_VERSION
    }

    public static final long getInitDuration() {
        return LJ;
    }

    public static UnisusBaseBundleManager LJFF() {
        return (UnisusBaseBundleManager) LIZIZ.getValue();
    }

    public final IBaseBundleVersionInfo getCurrentVersionInfo() throws NumberFormatException {
        if (!LJFF) {
            C593402Cz c593402CzLIZ = C593302Cy.LIZ("03770007");
            String strRelease = "03820000";
            int size = StringsKt__StringsKt.split$default((CharSequence) "03820000", new char[]{'.'}, false, 0, 6, (Object) null).size();
            if (size != 1) {
                if (size != 4) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Illegal annie versionStr: ");
                    sb.append("03820000");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                long j = Long.parseLong("03820000");
                if (j >= 1000000) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(j / 1000000);
                    sb2.append('.');
                    long j2 = 100;
                    sb2.append((j / 10000) % j2);
                    sb2.append('.');
                    sb2.append((j / j2) % j2);
                    sb2.append('.');
                    sb2.append(j % j2);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Illegal versionInt: ");
                    sb3.append(j);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                }
            }
            c593402CzLIZ.LIZLLL = strRelease;
            return c593402CzLIZ;
        }
        synchronized (LIZLLL) {
            BaseBundleModel baseBundleModel = LIZJ;
            if (baseBundleModel != null) {
                return baseBundleModel.getBaseBundleModel().getVersionInfo();
            }
            IBaseBundleVersionInfo currentVersionInfo = LJFF().getCurrentVersionInfo();
            Intrinsics.checkNotNullExpressionValue(currentVersionInfo, "impl.currentVersionInfo");
            return currentVersionInfo;
        }
    }

    public static void LIZIZ(BaseBundleModel newModel) {
        Intrinsics.checkNotNullParameter(newModel, "newModel");
        synchronized (LIZLLL) {
            LIZJ = null;
        }
    }

    public static BaseBundleModel LJ(Context context) {
        BaseBundleModel baseBundleModelSelectBestBaseBundle = LJFF().selectBestBaseBundle(context);
        Intrinsics.checkNotNullExpressionValue(baseBundleModelSelectBestBaseBundle, "impl.selectBestBaseBundle(context)");
        return baseBundleModelSelectBestBaseBundle;
    }

    public static boolean LJI(BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        return baseBundle.getBaseBundleModel().getVersionInfo().isUrgent();
    }

    public final void clearAllBaseBundle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BdpLogger.i("MiniAppBaseBundleManager", "clearAllBaseBundle");
        IOUtils.delete(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "bdp/basebundle"));
    }

    public static void LIZ(UnisusBaseBundleManager unisusBaseBundleManager) {
        synchronized (LJI) {
            if (LJFF) {
                return;
            }
            final Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            boolean zIsMainProcess = ProcessUtil.isMainProcess(application);
            long jCurrentTimeMillis = System.currentTimeMillis();
            unisusBaseBundleManager.init(BdpBaseApp.getApplication(), zIsMainProcess);
            if (zIsMainProcess) {
                unisusBaseBundleManager.registerListener(new IBaseBundleCallback() { // from class: X.0IYP
                    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleCallback
                    public final void onUpdated(boolean z) {
                        if (z) {
                            MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
                            Application application2 = application;
                            miniAppBaseBundleManager.getClass();
                            BaseBundleModel baseBundleModelLJ = MiniAppBaseBundleManager.LJ(application2);
                            BaseBundleUpdateRecord baseBundleUpdateRecord = BaseBundleUpdateRecord.INSTANCE;
                            baseBundleUpdateRecord.setSendBundleUpdateTime(System.currentTimeMillis());
                            String updateVersionStr = baseBundleModelLJ.getBaseBundleModel().getVersionInfo().getUpdateVersionStr();
                            Intrinsics.checkNotNullExpressionValue(updateVersionStr, "baseBundle.getVersionInfo().updateVersionStr");
                            baseBundleUpdateRecord.setSendBundleUpdateVersion(updateVersionStr);
                            Application application3 = application;
                            MiniAppCloudSync.INSTANCE.getClass();
                            long jLIZJ = MiniAppCloudSync.LIZJ();
                            Intent intent = new Intent();
                            intent.setPackage(application3.getPackageName());
                            intent.setAction("action_base_bundle_update");
                            intent.putExtra("cloud_timestamp", jLIZJ);
                            application3.sendBroadcast(intent);
                            Iterator<C0IYQ> it = MiniAppBaseBundleManager.LJIIIZ.iterator();
                            while (it.hasNext()) {
                                it.next().onBaseBundleUpdated(baseBundleModelLJ);
                            }
                        }
                    }
                }, true);
            } else {
                INSTANCE.getClass();
                LJIIIZ(application);
            }
            LJ = System.currentTimeMillis() - jCurrentTimeMillis;
            LJFF = true;
        }
    }

    public static void LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(LJFF());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCloudSyncUpdate, duration=");
        sb.append(LJ);
        sb.append(" version: ");
        sb.append(LJFF().getCurrentVersionInfo().getUpdateVersionInt());
        BdpLogger.i("MiniAppBaseBundleManager", StringBuilderCache.release(sb));
        BdpPool.postIOQuickly(new ALambdaS842S0100000_11(context, 28));
    }

    public static void LJIIIZ(final Context context) {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager$registerUpdateBroadcastReceiver$receiver$1
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.content.Intent r4) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r4)
                    com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r4)
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    boolean r0 = r0.isAppBackground()
                    if (r0 != 0) goto L44
                    if (r4 == 0) goto L47
                    java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
                    java.lang.String r0 = r4.getAction()
                    boolean r0 = r1.contains(r0)
                    if (r0 != 0) goto L27
                    java.lang.String r0 = "onBroadcastReceiverReceive"
                    boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
                    if (r0 == 0) goto L27
                    com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
                L27:
                    java.lang.String r1 = r4.getPackage()
                    android.content.Context r0 = r1
                    java.lang.String r0 = r0.getPackageName()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L47
                    kotlin.jvm.internal.ALambdaS536S0200000_11 r2 = new kotlin.jvm.internal.ALambdaS536S0200000_11
                    android.content.Context r1 = r1
                    r0 = 14
                    r2.<init>(r4, r1, r0)
                    com.bytedance.bdp.appbase.base.bdptask.BdpPool.executeQuickly(r2)
                    return
                L44:
                    if (r4 == 0) goto L47
                    goto L27
                L47:
                    r0 = 1
                    java.lang.Object[] r2 = new java.lang.Object[r0]
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "receive wrong package "
                    r1.append(r0)
                    if (r4 == 0) goto L6a
                    java.lang.String r0 = r4.getPackage()
                L5a:
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r0 = 0
                    r2[r0] = r1
                    java.lang.String r0 = "MiniAppBaseBundleManager"
                    com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
                    return
                L6a:
                    r0 = 0
                    goto L5a
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager$registerUpdateBroadcastReceiver$receiver$1.LIZ(android.content.Intent):void");
            }
        };
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, new IntentFilter("action_base_bundle_update"), null, null, 4);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, new IntentFilter("action_base_bundle_update"), null, null);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.bas3.min93", "regubro1rec4", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniAppBaseBundleManager", "registerUpdateBroadcastReceiver failed", th);
        }
    }

    public final void init(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ(LJFF());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseBundle init success, duration=");
        sb.append(LJ);
        sb.append(" version: ");
        sb.append(LJFF().getCurrentVersionInfo().getUpdateVersionInt());
        BdpLogger.i("MiniAppBaseBundleManager", StringBuilderCache.release(sb));
    }

    public static BaseBundleModel LIZJ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C0IYO.LIZ[((OptType) LJII.getValue()).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return LJ(context);
                }
                throw new NoWhenBranchMatchedException();
            }
            BaseBundleModel baseBundleModel = LIZJ;
            if (baseBundleModel != null) {
                return baseBundleModel;
            }
            synchronized (LIZLLL) {
                BaseBundleModel baseBundleModel2 = LIZJ;
                if (baseBundleModel2 != null) {
                    return baseBundleModel2;
                }
                INSTANCE.getClass();
                BaseBundleModel baseBundleModelLJ = LJ(context);
                if (z) {
                    LIZJ = baseBundleModelLJ;
                }
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("selected version: ");
                    sb.append(C473130IaC.LIZ(baseBundleModelLJ));
                    sb.append(", annie=");
                    sb.append(C473130IaC.LIZ(baseBundleModelLJ));
                    BdpLogger.d("MiniAppBaseBundleManager", StringBuilderCache.release(sb));
                }
                return baseBundleModelLJ;
            }
        }
        BaseBundleModel baseBundleModel3 = LIZJ;
        if (baseBundleModel3 != null) {
            return baseBundleModel3;
        }
        synchronized (LIZLLL) {
            BaseBundleModel baseBundleModel4 = LIZJ;
            if (baseBundleModel4 != null) {
                return baseBundleModel4;
            }
            INSTANCE.getClass();
            BaseBundleModel baseBundleModelSelectBestBaseBundle = LJFF().selectBestBaseBundle(context);
            Intrinsics.checkNotNullExpressionValue(baseBundleModelSelectBestBaseBundle, "impl.selectBestBaseBundle(context)");
            LIZJ = baseBundleModelSelectBestBaseBundle;
            if (DebugUtil.DEBUG) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("selected version: ");
                sb2.append(C473130IaC.LIZ(baseBundleModelSelectBestBaseBundle));
                sb2.append(", annie=");
                sb2.append(C473130IaC.LIZ(baseBundleModelSelectBestBaseBundle));
                BdpLogger.d("MiniAppBaseBundleManager", StringBuilderCache.release(sb2));
            }
            return baseBundleModelSelectBestBaseBundle;
        }
    }

    public static boolean LJII(Context context, BaseBundleModel baseBundleModel, BaseBundleModel baseBundleModel2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (baseBundleModel == null) {
            return false;
        }
        if (baseBundleModel2 == null) {
            baseBundleModel2 = LIZJ(context, false);
        }
        if (baseBundleModel.getBaseBundleModel().getVersionInfo().getUpdateVersionInt() == baseBundleModel2.getBaseBundleModel().getVersionInfo().getUpdateVersionInt()) {
            return false;
        }
        return LJI(baseBundleModel2);
    }
}
