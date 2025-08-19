package com.tt.miniapphost.placeholder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.tt.miniapp.MiniAppPreload;
import com.tt.miniapp.process.bdpipc.mini.MiniAppInnerIpcProviderImpl;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.miniapphost.BaseHostService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppChildProcessMultiInsService extends BaseHostService {
    @Override // com.tt.miniapphost.BaseHostService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.tt.miniapphost.BaseHostService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.tt.miniapphost.BaseHostService
    public void binderCreated(BdpIPCBinder binder) {
        Intrinsics.checkNotNullParameter(binder, "binder");
        binder.registerObject(new MiniAppInnerIpcProviderImpl());
    }

    @Override // com.tt.miniapphost.BaseHostService
    public void initSDK(Intent intent) {
        PreloadEntryType outerInit;
        String stringExtra;
        int intExtra;
        String stringExtra2;
        DebugUtil.debug();
        if (intent == null || (stringExtra2 = intent.getStringExtra(StartProcessKey.EntryType.key)) == null || (outerInit = PreloadEntryType.Companion.from(stringExtra2)) == null) {
            outerInit = new PreloadEntryType.OuterInit("miniappX_init");
        }
        ExtraParams extraParamsCreate = null;
        if (intent == null || (stringExtra = intent.getStringExtra(StartProcessKey.PreloadId.key)) == null) {
            stringExtra = "";
        }
        long longExtra = 0;
        if (intent != null) {
            longExtra = intent.getLongExtra(StartProcessKey.StartTime.key, 0L);
            Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, StartProcessKey.ExtraParams.key);
            if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
                extraParamsCreate = ExtraParams.Companion.create(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
            }
        }
        if (intent != null) {
            intExtra = intent.getIntExtra(StartProcessKey.TriggerProcessId.key, 0);
        } else {
            intExtra = 0;
        }
        MiniAppPreload.childServiceCreated(outerInit, stringExtra, longExtra, extraParamsCreate, intExtra);
    }

    public static void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(MiniAppChildProcessMultiInsService miniAppChildProcessMultiInsService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        miniAppChildProcessMultiInsService.com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService__attachBaseContext$___twin___(context);
    }

    public static int com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(MiniAppChildProcessMultiInsService miniAppChildProcessMultiInsService, Intent intent, int i, int i2) {
        int iCom_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService__onStartCommand$___twin___ = miniAppChildProcessMultiInsService.com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(MiniAppChildProcessMultiInsService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(MiniAppChildProcessMultiInsService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(MiniAppChildProcessMultiInsService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsService__onStartCommand$___twin___;
    }
}
