package com.tt.miniapp.stoploss;

import android.content.Intent;
import android.os.Build;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.media.AudioService;
import com.bytedance.bdp.appbase.service.protocol.media.BackgroundAudioService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.stoploss.AbsStopLossStrategyModel;
import com.tt.miniapp.stoploss.StopLossEventReport;
import com.tt.miniapp.stoploss.block.BlockConfigModel;
import com.tt.miniapp.stoploss.block.BlockStrategyModel;
import com.tt.miniapp.stoploss.lineupnew.LineUpNewConfigModel;
import com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel;
import com.tt.miniapp.stoploss.view.StopLossViewPage;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS167S1200000_41;
import kotlin.jvm.internal.ALambdaS18S2400000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StopLossService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public static final Lazy<Boolean> allowNewStopLoss$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(619));
    public final AtomicBoolean isAlreadyLineUpInOnceLaunch;
    public final Lazy mPageStopLossMap$delegate;

    public enum TriggerType {
        COLD,
        ROUTE_OTHER,
        ROUTE_NAVIGATE_TO,
        HOT
    }

    public enum StopLossType {
        LINEUP("lineup"),
        BLOCK("block"),
        NONE("none");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        StopLossType(String str) {
            this.value = str;
        }
    }

    public static final class StopLossWaiter {
        public boolean inWait;
        public long lineUpStartTime;
        public StopLossViewPage stopLossPage;
        public StopLossType stopLossType;
        public AbsStopLossStrategyModel strategy;
        public TriggerType triggerType;
        public final Object lock = new Object();
        public AbsentValue<Integer> absentValue = new AbsentValue<>();

        public final StopLossViewPage getStopLossPage() {
            return this.stopLossPage;
        }

        public final StopLossType getStopLossType() {
            return this.stopLossType;
        }

        public final AbsStopLossStrategyModel getStrategy() {
            return this.strategy;
        }

        public final TriggerType getTriggerType() {
            return this.triggerType;
        }

        public final void setStopLossPage(StopLossViewPage stopLossViewPage) {
            this.stopLossPage = stopLossViewPage;
        }

        public final void setStopLossType(StopLossType stopLossType) {
            this.stopLossType = stopLossType;
        }

        public final void setStrategy(AbsStopLossStrategyModel absStopLossStrategyModel) {
            this.strategy = absStopLossStrategyModel;
        }

        public final void setTriggerType(TriggerType triggerType) {
            this.triggerType = triggerType;
        }
    }

    public final boolean alreadyLineUpInOnceLaunch() {
        return this.isAlreadyLineUpInOnceLaunch.get();
    }

    public static final class Companion {
        public final boolean getAllowNewStopLoss() {
            return StopLossService.allowNewStopLoss$delegate.getValue().booleanValue();
        }

        public final boolean isDefaultOrStopLossSuccess(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isDefaultOrStopLossSuccess status:");
            sb.append(i);
            BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
            if (i == 0 || i == -1) {
                return true;
            }
            return false;
        }

        public final boolean needLineUpOrBlockWhenHotLaunch(SchemaInfo schemaInfo) {
            String startPage;
            String pagePath;
            Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
            if (getAllowNewStopLoss() && schemaInfo.getVersionType() == SchemaInfo.VersionType.current && schemaInfo.getStartPage() != null && (startPage = schemaInfo.getStartPage()) != null && (pagePath = AppConfigParser.getPagePath(startPage)) != null) {
                String launchFrom = schemaInfo.getLaunchFrom();
                String entranceForm = schemaInfo.getEntranceForm();
                String appId = schemaInfo.getAppId();
                CommonConfigRepository commonConfigRepository = CommonConfigRepository.INSTANCE;
                if (new BlockConfigModel(null, appId, commonConfigRepository.fetch(appId)).hitBlockStrategy(launchFrom, entranceForm) != null) {
                    return true;
                }
                String appId2 = schemaInfo.getAppId();
                if (new LineUpNewConfigModel(null, appId2, commonConfigRepository.fetch(appId2)).hitLineUpStrategy(pagePath, true, launchFrom, entranceForm, TriggerType.HOT) != null) {
                    return true;
                }
            }
            return false;
        }
    }

    private final ConcurrentHashMap<String, StopLossWaiter> getMPageStopLossMap() {
        return (ConcurrentHashMap) this.mPageStopLossMap$delegate.getValue();
    }

    private final BlockConfigModel getBlockConfig() {
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null) {
            return new BlockConfigModel(getAppContext(), appId, CommonConfigRepository.INSTANCE.fetch(appId));
        }
        return null;
    }

    private final LineUpNewConfigModel getLineUpNewConfig() {
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null) {
            return new LineUpNewConfigModel(getAppContext(), appId, CommonConfigRepository.INSTANCE.fetch(appId));
        }
        return null;
    }

    public final boolean allowStopLoss() {
        if (Companion.getAllowNewStopLoss() && getAppContext().getAppInfo().getVersionType() == SchemaInfo.VersionType.current) {
            return true;
        }
        return false;
    }

    private final void doWhenPageEnterBackground() {
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(getAppContext().getApplicationContext());
        Intent intent = new Intent("action_stop_loss");
        intent.setPackage(getAppContext().getApplicationContext().getPackageName());
        intent.putExtra("stop", true);
        localBroadcastManager.sendBroadcast(intent);
        ((AudioService) getAppContext().getService(AudioService.class)).onEnterBackground();
        ((BackgroundAudioService) getAppContext().getService(BackgroundAudioService.class)).pauseBgAudio();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StopLossService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.isAlreadyLineUpInOnceLaunch = new AtomicBoolean(false);
        this.mPageStopLossMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(620));
    }

    private final StopLossWaiter getPageWaiter(String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            StopLossWaiter stopLossWaiterComputeIfAbsent = getMPageStopLossMap().computeIfAbsent(str, new Function() { // from class: com.tt.miniapp.stoploss.StopLossService.getPageWaiter.1
                @Override // java.util.function.Function
                public final StopLossWaiter apply(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new StopLossWaiter();
                }
            });
            Intrinsics.checkNotNullExpressionValue(stopLossWaiterComputeIfAbsent, "{\n            mPageStopL…pLossWaiter() }\n        }");
            return stopLossWaiterComputeIfAbsent;
        }
        StopLossWaiter stopLossWaiter = getMPageStopLossMap().get(str);
        if (stopLossWaiter != null) {
            return stopLossWaiter;
        }
        StopLossWaiter stopLossWaiter2 = new StopLossWaiter();
        StopLossWaiter stopLossWaiterPutIfAbsent = getMPageStopLossMap().putIfAbsent(str, stopLossWaiter2);
        if (stopLossWaiterPutIfAbsent == null) {
            return stopLossWaiter2;
        }
        return stopLossWaiterPutIfAbsent;
    }

    public final boolean isStopLossByTriggerType(TriggerType triggerType) {
        if (!allowStopLoss()) {
            return false;
        }
        Set of = SetsKt__SetsKt.setOf((Object[]) new TriggerType[]{TriggerType.ROUTE_OTHER, TriggerType.ROUTE_NAVIGATE_TO});
        if (CollectionsKt___CollectionsKt.contains(of, triggerType)) {
            for (Map.Entry<String, StopLossWaiter> entry : getMPageStopLossMap().entrySet()) {
                if (CollectionsKt___CollectionsKt.contains(of, entry.getValue().getTriggerType()) && entry.getValue().inWait) {
                    return true;
                }
            }
        } else if (triggerType == null) {
            Iterator<Map.Entry<String, StopLossWaiter>> it = getMPageStopLossMap().entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().inWait) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void notifyCancelOfLineUp(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (!allowStopLoss()) {
            return;
        }
        BdpLogger.i("StopLossService", "notifyCancelOfLine page:", page);
        String pagePath = AppConfigParser.getPagePath(page);
        StopLossWaiter stopLossWaiter = getMPageStopLossMap().get(pagePath);
        if (stopLossWaiter == null) {
            return;
        }
        synchronized (stopLossWaiter) {
            if (stopLossWaiter.inWait && stopLossWaiter.getStopLossType() == StopLossType.LINEUP) {
                stopLossWaiter.absentValue.setValueIfAbsent(1);
                doReportLineUpStay(stopLossWaiter, page, StopLossEventReport.ExitType.USER_OUT);
            }
        }
        getMPageStopLossMap().remove(pagePath);
    }

    public final void notifyEndOfLineUp(String page) {
        LineUpNewStrategyModel lineUpNewStrategyModel;
        Intrinsics.checkNotNullParameter(page, "page");
        if (!allowStopLoss()) {
            return;
        }
        BdpLogger.i("StopLossService", "notifyEndOfLine page:", page);
        String pagePath = AppConfigParser.getPagePath(page);
        StopLossWaiter stopLossWaiter = getMPageStopLossMap().get(pagePath);
        if (stopLossWaiter == null) {
            return;
        }
        synchronized (stopLossWaiter) {
            if (stopLossWaiter.getStopLossType() == StopLossType.LINEUP) {
                AbsStopLossStrategyModel strategy = stopLossWaiter.getStrategy();
                if ((strategy instanceof LineUpNewStrategyModel) && (lineUpNewStrategyModel = (LineUpNewStrategyModel) strategy) != null) {
                    lineUpNewStrategyModel.setLineUpStatus(true);
                    this.isAlreadyLineUpInOnceLaunch.getAndSet(true);
                }
                doReportLineUpStay(stopLossWaiter, page, StopLossEventReport.ExitType.QUEUE_OVER);
                stopLossWaiter.absentValue.setValueIfAbsent(0);
            }
        }
        getMPageStopLossMap().remove(pagePath);
    }

    private final void doReportStopLossEnter(AbsStopLossStrategyModel absStopLossStrategyModel, String str) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(new ALambdaS167S1200000_41(absStopLossStrategyModel, this, str, 10));
        builder.start();
    }

    private final String getPagePath(String str, TriggerType triggerType) {
        String pagePath;
        String entryPath;
        if (str == null || (pagePath = AppConfigParser.getPagePath(str)) == null) {
            pagePath = "";
        }
        if (pagePath.length() == 0 && 1 != 0) {
            if (triggerType != TriggerType.COLD) {
                return null;
            }
            AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
            if (appConfigCache != null && (entryPath = appConfigCache.getEntryPath()) != null) {
                return entryPath;
            }
            return pagePath;
        }
        return pagePath;
    }

    public final void doReportLineUpStay(String page, StopLossEventReport.ExitType exitType) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        if (!allowStopLoss()) {
            return;
        }
        StopLossWaiter stopLossWaiter = getMPageStopLossMap().get(AppConfigParser.getPagePath(page));
        if (stopLossWaiter != null) {
            doReportLineUpStay(stopLossWaiter, page, exitType);
        }
    }

    private final void doReportLineUpStay(final StopLossWaiter stopLossWaiter, final String str, final StopLossEventReport.ExitType exitType) {
        final AbsStopLossStrategyModel strategy = stopLossWaiter.getStrategy();
        if (strategy instanceof LineUpNewStrategyModel) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.nonCancel();
            builder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.stoploss.StopLossService.doReportLineUpStay.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
                    BdpAppContext appContext = StopLossService.this.getAppContext();
                    String issueId = ((LineUpNewStrategyModel) strategy).getIssueId();
                    String strategyId = ((LineUpNewStrategyModel) strategy).getStrategyId();
                    String pushSource = ((LineUpNewStrategyModel) strategy).getPushSource();
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    stopLossEventReport.reportLineUpStay(appContext, new StopLossEventReport.ReportParams("", issueId, strategyId, str2, pushSource, "", System.currentTimeMillis() - stopLossWaiter.lineUpStartTime, exitType));
                    return Unit.INSTANCE;
                }
            });
            builder.start();
        }
    }

    public final boolean onBackPressed(int i, ExitReason exitReason, String str) {
        StopLossViewPage stopLossPage;
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        if (!allowStopLoss()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onBackPressed exitType:");
        sb.append(i);
        sb.append(", exitReason:");
        sb.append(exitReason);
        sb.append(", exitReasonDesc:");
        sb.append(str);
        BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
        boolean z = false;
        for (Map.Entry<String, StopLossWaiter> entry : getMPageStopLossMap().entrySet()) {
            if (entry.getValue().inWait && (stopLossPage = entry.getValue().getStopLossPage()) != null && stopLossPage.isShowing()) {
                if (entry.getValue().getTriggerType() != TriggerType.ROUTE_NAVIGATE_TO) {
                    doReportLineUpStay(entry.getValue(), entry.getKey(), StopLossEventReport.ExitType.USER_OUT);
                    ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(202);
                } else {
                    notifyCancelOfLineUp(entry.getKey());
                    StopLossViewPage stopLossPage2 = entry.getValue().getStopLossPage();
                    if (stopLossPage2 != null) {
                        stopLossPage2.dismiss();
                    }
                    z = true;
                }
            }
        }
        return z;
    }

    public final Chain<Integer> waitIfNeedShowStopLossPage(String str, boolean z, TriggerType triggerType) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (!allowStopLoss()) {
            return Chain.Companion.simple(-1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#waitIfNeedShowStopLossPage page:");
        sb.append(str);
        sb.append(", isBoot:");
        sb.append(z);
        sb.append(", triggerType:");
        sb.append(triggerType);
        BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
        String pagePath = getPagePath(str, triggerType);
        if (pagePath == null) {
            return Chain.Companion.simple(-1);
        }
        AbsStopLossStrategyModel absStopLossStrategyModelStopLossStrategyExecute = stopLossStrategyExecute(pagePath, z, triggerType, null);
        if (absStopLossStrategyModelStopLossStrategyExecute instanceof AbsStopLossStrategyModel.Companion.DefaultStopLossStrategyModel) {
            return Chain.Companion.simple(-1);
        }
        StopLossWaiter pageWaiter = getPageWaiter(pagePath);
        doWhenPageEnterBackground();
        doReportStopLossEnter(absStopLossStrategyModelStopLossStrategyExecute, str);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(pageWaiter.lock);
        Chain<Integer> chainWaitIfAbsent = chainCreate.map(new ALambdaS18S2400000_11(pageWaiter, triggerType, absStopLossStrategyModelStopLossStrategyExecute, this, pagePath, str, 1)).waitIfAbsent(pageWaiter.absentValue);
        chainWaitIfAbsent.unlock(pageWaiter.lock);
        return chainWaitIfAbsent;
    }

    public final boolean needStopLoss(SchemaInfo schemaInfo, String str, boolean z, TriggerType triggerType) {
        String pagePath;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        if (!allowStopLoss() || (pagePath = getPagePath(str, triggerType)) == null) {
            return false;
        }
        return !(stopLossStrategyExecute(pagePath, z, triggerType, schemaInfo) instanceof AbsStopLossStrategyModel.Companion.DefaultStopLossStrategyModel);
    }

    private final AbsStopLossStrategyModel stopLossStrategyExecute(String str, boolean z, TriggerType triggerType, SchemaInfo schemaInfo) {
        BlockConfigModel blockConfig;
        BlockStrategyModel blockStrategyModelHitBlockStrategy;
        LineUpNewStrategyModel lineUpNewStrategyModelHitLineUpStrategy;
        String launchFrom = getAppContext().getAppInfo().getLaunchFrom();
        String entranceForm = getAppContext().getAppInfo().getEntranceForm();
        if (schemaInfo != null) {
            launchFrom = schemaInfo.getLaunchFrom();
            entranceForm = schemaInfo.getEntranceForm();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#stopLossStrategyExecute page:");
        sb.append(str);
        sb.append(", isBoot:");
        sb.append(z);
        sb.append(", triggerType:");
        sb.append(triggerType);
        sb.append(", launchFrom:");
        sb.append(launchFrom);
        sb.append(", entranceForm:");
        sb.append(entranceForm);
        BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
        if ((triggerType == TriggerType.COLD || triggerType == TriggerType.HOT) && (blockConfig = getBlockConfig()) != null && (blockStrategyModelHitBlockStrategy = blockConfig.hitBlockStrategy(launchFrom, entranceForm)) != null) {
            return blockStrategyModelHitBlockStrategy;
        }
        LineUpNewConfigModel lineUpNewConfig = getLineUpNewConfig();
        if (lineUpNewConfig != null && (lineUpNewStrategyModelHitLineUpStrategy = lineUpNewConfig.hitLineUpStrategy(str, z, launchFrom, entranceForm, triggerType)) != null) {
            return lineUpNewStrategyModelHitLineUpStrategy;
        }
        return new AbsStopLossStrategyModel.Companion.DefaultStopLossStrategyModel();
    }
}
