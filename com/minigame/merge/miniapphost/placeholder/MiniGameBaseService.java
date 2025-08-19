package com.minigame.merge.miniapphost.placeholder;

import X.C482810Ipo;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameInitMgr;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGamePluginInner;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.tt.SafeBundle;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.miniapphost.BaseHostService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class MiniGameBaseService extends BaseHostService {
    public final String a = "MiniGameBaseService";

    public abstract PreloadEntryType.OuterInit LIZIZ();

    @Override // com.tt.miniapphost.BaseHostService
    public final void binderCreated(BdpIPCBinder binder) {
        Intrinsics.checkNotNullParameter(binder, "binder");
        binder.registerObject(new MiniAppInnerIpcProviderImpl());
    }

    @Override // com.tt.miniapphost.BaseHostService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // com.tt.miniapphost.BaseHostService
    public final void initSDK(Intent intent) {
        PreloadEntryType preloadEntryTypeLIZIZ;
        Bundle extras;
        String stringExtra;
        if (C482810Ipo.LJI()) {
            if (intent == null || (stringExtra = intent.getStringExtra(StartProcessKey.EntryType.key)) == null || (preloadEntryTypeLIZIZ = PreloadEntryType.Companion.from(stringExtra)) == null) {
                preloadEntryTypeLIZIZ = LIZIZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append('_');
            sb.append(preloadEntryTypeLIZIZ.name);
            String strRelease = StringBuilderCache.release(sb);
            if (intent != null) {
                extras = intent.getExtras();
            } else {
                extras = null;
            }
            MiniGamePluginInner.loadPluginAsync(this, strRelease, new SafeBundle(extras), new IBdpPluginInstallListener() { // from class: X.0J92
                @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
                public final void onDownloadProgressUpdate(long j, long j2) {
                }

                @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
                public final /* synthetic */ void onFailedWithMessage(String str, boolean z, int i, Throwable th) {
                    IBdpPluginInstallListener.CC.$default$onFailedWithMessage(this, str, z, i, th);
                }

                @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
                public final void onSuccess(String str, boolean z) {
                    String str2 = this.LIZ.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("plugin: ");
                    sb2.append(str);
                    sb2.append(" install success");
                    BdpLogger.i(str2, StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
                public final void onFailed(String str, boolean z, int i) {
                    String str2 = this.LIZ.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("plugin: ");
                    sb2.append(str);
                    sb2.append(" install failed");
                    BdpLogger.i(str2, StringBuilderCache.release(sb2));
                }
            });
            return;
        }
        if (intent == null) {
            return;
        }
        MiniGameInitMgr miniGameInitMgr = MiniGameInitMgr.INSTANCE;
        PreloadEntryType.OuterInit outerInitLIZIZ = LIZIZ();
        Class<?> service = getClass();
        Object obj = MiniGameLaunchInfoPool.LIZ;
        Intrinsics.checkNotNullParameter(service, "service");
        String name = service.getName();
        Intrinsics.checkNotNullExpressionValue(name, "service.name");
        miniGameInitMgr.sdkInitFromService(intent, outerInitLIZIZ, MiniGameLaunchInfoPool.LJIIIZ(name));
    }

    @Override // com.tt.miniapphost.BaseHostService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
