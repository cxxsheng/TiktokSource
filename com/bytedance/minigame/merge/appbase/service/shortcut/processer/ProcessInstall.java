package com.bytedance.minigame.merge.appbase.service.shortcut.processer;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutEntity;
import com.bytedance.minigame.merge.appbase.service.shortcut.ShortcutToastView;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.ProcessChainInstall;
import com.bytedance.minigame.merge.appbase.service.shortcut.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutInfoCompat;
import com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ProcessInstall extends AbstractProcess {
    public final int CALLBACK_CODE;
    public final String CALLBACK_INTENT_FILTER;
    public final String KEY_REQUEST_ID;
    public BroadcastReceiver mResultReceiver;
    public final long sDialogCheckDuration;
    public final long sSleepTime;
    public final String sTAG;

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess
    public void onRelease() {
        unregisterIntentCallback();
    }

    public final void unregisterIntentCallback() {
        if (this.mResultReceiver != null) {
            Application applicationContext = getChain().getContext().getApplicationContext();
            if (applicationContext instanceof Application) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(applicationContext, this.mResultReceiver);
            }
            this.mResultReceiver = null;
        }
    }

    public final boolean doubleCheckOver25() {
        if (Build.VERSION.SDK_INT > 25) {
            return CustomShortcutManagerCompat.getShortcutStatusOver25(getChain().getContext().getApplicationContext(), getChain().getRequest().getShortcutEntity()).exist;
        }
        return true;
    }

    private final void registerIntentCallback() throws Exception {
        if (this.mResultReceiver == null) {
            this.mResultReceiver = new BDPShortcutReceiver();
            IntentFilter intentFilter = new IntentFilter();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.CALLBACK_INTENT_FILTER);
            sb.append(getChain().getId());
            intentFilter.addAction(StringBuilderCache.release(sb));
            Application applicationContext = getChain().getContext().getApplicationContext();
            if (applicationContext instanceof Application) {
                if (Build.VERSION.SDK_INT > 33) {
                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, this.mResultReceiver, intentFilter, null, getChain().getHandler$minigame_basic_release(), 2);
                } else {
                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, this.mResultReceiver, intentFilter, null, getChain().getHandler$minigame_basic_release());
                }
            }
        }
    }

    public final class BDPShortcutReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;
        public final String sTAG = "BDPShortcutReceiver";

        public void com_bytedance_minigame_merge_appbase_service_shortcut_processer_ProcessInstall$BDPShortcutReceiver_fork_by_transmit_onReceive(Context context, Intent intent) throws InterruptedException {
            com_bytedance_minigame_merge_appbase_service_shortcut_processer_ProcessInstall$BDPShortcutReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_minigame_merge_appbase_service_shortcut_processer_ProcessInstall$BDPShortcutReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public BDPShortcutReceiver() {
        }

        public void com_bytedance_minigame_merge_appbase_service_shortcut_processer_ProcessInstall$BDPShortcutReceiver__onReceive$___twin___(Context context, Intent intent) throws InterruptedException {
            String str = this.sTAG;
            boolean z = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shortcut result callback and thread is:");
            sb.append(ThreadMethodProxy.currentThread().getName());
            AppBrandLogger.e(str, StringBuilderCache.release(sb));
            AbstractProcessChain chain = ProcessInstall.this.getChain();
            Intrinsics.checkNotNull(chain, "null cannot be cast to non-null type com.bytedance.minigame.merge.appbase.service.shortcut.chain.ProcessChainInstall");
            ((ProcessChainInstall) chain).setStatus(2);
            ProcessInstall.this.getChain().removeMessage(1001);
            Thread.sleep(ProcessInstall.this.sSleepTime);
            if (ProcessInstall.this.doubleCheckOver25()) {
                ProcessInstall.this.onProcessChainCompleted$minigame_basic_release(ResultType.INSTALL_SUCCESS, null);
                ShortcutToastView.Companion.showAddDesktopSuccessToast(ProcessInstall.this.getChain().getContext());
                ProcessInstall.this.getChain().removeMessage(1002);
            } else {
                ProcessInstall processInstall = ProcessInstall.this;
                ResultType resultType = ResultType.INSTALL_FAIL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doubleCheckOver25 failed, Build.VERSION.SDK_INT > Build.VERSION_CODES.N_MR1: ");
                if (Build.VERSION.SDK_INT <= 25) {
                    z = false;
                }
                sb2.append(z);
                processInstall.onProcessChainCompleted$minigame_basic_release(resultType, StringBuilderCache.release(sb2));
            }
            ProcessInstall.this.unregisterIntentCallback();
        }

        public static void com_bytedance_minigame_merge_appbase_service_shortcut_processer_ProcessInstall$BDPShortcutReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(BDPShortcutReceiver bDPShortcutReceiver, Context context, Intent intent) throws InterruptedException {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_minigame_merge_appbase_service_shortcut_processer_ProcessInstall$BDPShortcutReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(bDPShortcutReceiver, context, intent);
        }

        public static void com_bytedance_minigame_merge_appbase_service_shortcut_processer_ProcessInstall$BDPShortcutReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(BDPShortcutReceiver bDPShortcutReceiver, Context context, Intent intent) throws InterruptedException {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            bDPShortcutReceiver.com_bytedance_minigame_merge_appbase_service_shortcut_processer_ProcessInstall$BDPShortcutReceiver__onReceive$___twin___(context, intent);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess
    public void proceed(AbstractProcess.Action action) {
        if (action != null && action == AbstractProcess.Action.UPDATE_ONLY) {
            Application applicationContext = getChain().getContext().getApplicationContext();
            ShortcutEntity shortcutEntity = getChain().getRequest().getShortcutEntity();
            Intrinsics.checkNotNullExpressionValue(shortcutEntity, "chain.request.shortcutEntity");
            boolean zUpdateShortcut = CustomShortcutManagerCompat.updateShortcut(applicationContext, convert2ShortcutInfo(applicationContext, shortcutEntity), getChain().getRequest().getShortcutEntity().getLaunchClassName());
            String str = this.sTAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update shortcut result:");
            sb.append(zUpdateShortcut);
            AppBrandLogger.d(str, StringBuilderCache.release(sb));
            onProcessChainCompleted$minigame_basic_release(ResultType.NEED_UPDATE, null);
            return;
        }
        if (getChain().getContext().getCurrentActivity() == null) {
            onProcessChainCompleted$minigame_basic_release(ResultType.INSTALL_FAIL, "chain.context.getCurrentActivity() is null");
            return;
        }
        Activity currentActivity = getChain().getContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        ShortcutEntity shortcutEntity2 = getChain().getRequest().getShortcutEntity();
        Intrinsics.checkNotNullExpressionValue(shortcutEntity2, "chain.request.shortcutEntity");
        if (!install(currentActivity, shortcutEntity2)) {
            onProcessChainCompleted$minigame_basic_release(ResultType.INSTALL_FAIL, "install shortcut return fail");
        } else {
            if (!getChain().getRequest().isShowGuideDialog()) {
                return;
            }
            getChain().sendMessage(1002, this.sDialogCheckDuration);
        }
    }

    private final CustomShortcutInfoCompat convert2ShortcutInfo(Context context, ShortcutEntity shortcutEntity) {
        CustomShortcutInfoCompat customShortcutInfoCompatBuildShortcutInfo = CustomShortcutManagerCompat.buildShortcutInfo(context, shortcutEntity);
        Intrinsics.checkNotNullExpressionValue(customShortcutInfoCompatBuildShortcutInfo, "buildShortcutInfo(context, entity)");
        return customShortcutInfoCompatBuildShortcutInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessInstall(AbstractProcessChain chain, AbstractProcess abstractProcess) {
        super(chain, abstractProcess);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.sTAG = "ProcessInstall";
        this.KEY_REQUEST_ID = "key_request_id";
        this.CALLBACK_INTENT_FILTER = "com.minigame.appbrand.shorcut.";
        this.CALLBACK_CODE = 1000;
        this.sSleepTime = 300L;
        this.sDialogCheckDuration = 1000L;
    }

    private final boolean install(Activity activity, ShortcutEntity shortcutEntity) throws Exception {
        CustomShortcutInfoCompat customShortcutInfoCompatConvert2ShortcutInfo = convert2ShortcutInfo(activity, shortcutEntity);
        Intent intent = new Intent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.CALLBACK_INTENT_FILTER);
        sb.append(getChain().getId());
        intent.setAction(StringBuilderCache.release(sb));
        intent.putExtra(this.KEY_REQUEST_ID, getChain().getId());
        PendingIntent broadcast = PendingIntent.getBroadcast(activity, this.CALLBACK_CODE, intent, 201326592);
        registerIntentCallback();
        boolean zRequestPinShortcut = CustomShortcutManagerCompat.requestPinShortcut(activity, customShortcutInfoCompatConvert2ShortcutInfo, broadcast.getIntentSender());
        AppBrandLogger.d(this.sTAG, "addShortCut result", Boolean.valueOf(zRequestPinShortcut));
        return zRequestPinShortcut;
    }
}
