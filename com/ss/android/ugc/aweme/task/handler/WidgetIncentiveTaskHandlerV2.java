package com.ss.android.ugc.aweme.task.handler;

import O.O;
import X.C01S4;
import X.C01VX;
import X.C1027220cjF;
import X.C1104020ej7;
import X.C1104600ek3;
import X.C1104920ekZ;
import X.C1105410elM;
import X.C1105450elQ;
import X.C1106240emh;
import X.C1110230et8;
import X.C1110240et9;
import X.C1110250etA;
import X.C1110350etK;
import X.C1110640etn;
import X.C1111090euW;
import X.C20121713hU;
import X.InterfaceC1103960ej1;
import X.InterfaceC1110430etS;
import X.InterfaceC20076613aD;
import Y.AConsumerS112S0100000_25;
import Y.AContinuationS673S0100000_25;
import bolts.Task;
import com.bytedance.android.ug.legacy.api.desktopactivitytask.incentivetask.IIncentiveWidgetService;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.android.ug.legacy.desktopactivitytask.incentivetask.IncentiveWidgetServiceImpl;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.aweme.task.core.model.ButtonInfo;
import com.ss.android.ugc.aweme.task.core.model.IncentivePopupConfig;
import com.ss.android.ugc.aweme.task.core.model.InstallData;
import com.ss.android.ugc.aweme.task.core.model.RewardInfo;
import com.ss.android.ugc.aweme.task.core.model.WidgetIncentiveInfo;
import com.ss.android.ugc.aweme.task.utils.ToastUtils;
import com.ss.android.ugc.aweme.task.widgettask.IWidgetIncentiveTaskService;
import com.ss.android.ugc.aweme.task.widgettask.IncentiveWidgetRequest;
import com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveTaskServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.playerkit.model.MediaType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public class WidgetIncentiveTaskHandlerV2 extends BaseCompatTaskHandler<C1110640etn> implements InterfaceC1103960ej1 {
    public final String KEY_GUIDE_ENTER_FROM;
    public final String KEY_HAS_COIN_TASK;
    public final String KEY_INSTALL_FROM_TASK_PAGE;
    public String guideAmountStr;
    public String guideEnterFrom;
    public WidgetIncentiveInfo incentiveInfo;
    public volatile boolean increaseDialogShow;
    public boolean isShowingTabPanel;
    public InterfaceC1110430etS listener;
    public boolean needCancel;
    public String retainAmountStr;
    public final String taskType;

    public boolean isAccessTask() {
        return true;
    }

    public final boolean isDeviceValid() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public boolean needInitStartTask() {
        return false;
    }

    public final WidgetIncentiveInfo getIncentiveInfo() {
        return this.incentiveInfo;
    }

    public final boolean getIncreaseDialogShow() {
        return this.increaseDialogShow;
    }

    private final void initListener() {
        if (this.listener == null) {
            this.listener = new InterfaceC1110430etS() { // from class: com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandlerV2.initListener.1
                @Override // X.InterfaceC1110430etS
                public final void LJIILIIL(C1110350etK sceneInfo) {
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                    String strLIZIZ;
                    Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                    String str = desktopAppStatusChangeInfo.LJIIIIZZ;
                    if (str == null) {
                        str = "";
                    }
                    if (WidgetIncentiveTaskHandlerV2.this.isDeviceValid() && WidgetIncentiveTaskHandlerV2.this.isTaskValid() && WidgetIncentiveTaskHandlerV2.this.isAccessTask()) {
                        if (WidgetIncentiveTaskHandlerV2.this.isCurrentTaskRunning() || Intrinsics.areEqual(str, "ecom_lucky_add_task")) {
                            String str2 = desktopAppStatusChangeInfo.LIZ;
                            String str3 = desktopAppStatusChangeInfo.LIZIZ;
                            String str4 = desktopAppStatusChangeInfo.LIZJ;
                            String str5 = desktopAppStatusChangeInfo.LIZLLL;
                            IIncentiveWidgetService iIncentiveWidgetServiceLJFF = IncentiveWidgetServiceImpl.LJFF();
                            if (iIncentiveWidgetServiceLJFF != null) {
                                strLIZIZ = iIncentiveWidgetServiceLJFF.LIZIZ(WidgetIncentiveTaskHandlerV2.this.taskType);
                            } else {
                                strLIZIZ = null;
                            }
                            String tag = WidgetIncentiveTaskHandlerV2.this.getTAG();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onDesktopAppStatusChange, installType:");
                            sb.append(str2);
                            sb.append(" installName:");
                            sb.append(str3);
                            sb.append("eventType:");
                            sb.append(str4);
                            sb.append(" triggerType:");
                            sb.append(str5);
                            sb.append(" targetWidget:");
                            sb.append(strLIZIZ);
                            sb.append(" guideEnterFrom:");
                            sb.append(WidgetIncentiveTaskHandlerV2.this.guideEnterFrom);
                            ALog.i(tag, StringBuilderCache.release(sb));
                            if (Intrinsics.areEqual(str2, "widget") && Intrinsics.areEqual(str3, strLIZIZ) && Intrinsics.areEqual(str4, "install") && Intrinsics.areEqual(str5, "user_operation")) {
                                WidgetIncentiveTaskHandlerV2.this.tryStartTask();
                                WidgetIncentiveTaskHandlerV2.this.guideEnterFrom = str;
                                if (Intrinsics.areEqual(str, "ecom_lucky_add_task")) {
                                    WidgetIncentiveTaskHandlerV2.this.getMKeva().storeBoolean(WidgetIncentiveTaskHandlerV2.this.KEY_INSTALL_FROM_TASK_PAGE, true);
                                    WidgetIncentiveTaskHandlerV2.this.needCancel = true;
                                }
                                Keva mKeva = WidgetIncentiveTaskHandlerV2.this.getMKeva();
                                WidgetIncentiveTaskHandlerV2 widgetIncentiveTaskHandlerV2 = WidgetIncentiveTaskHandlerV2.this;
                                mKeva.storeString(widgetIncentiveTaskHandlerV2.KEY_GUIDE_ENTER_FROM, widgetIncentiveTaskHandlerV2.guideEnterFrom);
                                if (Intrinsics.areEqual(WidgetIncentiveTaskHandlerV2.this.guideEnterFrom, "ecom_live_room")) {
                                    Task.delay(1000L).continueWith(new AContinuationS673S0100000_25(WidgetIncentiveTaskHandlerV2.this, 2), Task.UI_THREAD_EXECUTOR);
                                    return;
                                }
                                IWidgetIncentiveTaskService iWidgetIncentiveTaskServiceLJ = WidgetIncentiveTaskServiceImpl.LJ();
                                if (iWidgetIncentiveTaskServiceLJ == null) {
                                    return;
                                }
                                WidgetIncentiveTaskHandlerV2 widgetIncentiveTaskHandlerV22 = WidgetIncentiveTaskHandlerV2.this;
                                iWidgetIncentiveTaskServiceLJ.LIZLLL(widgetIncentiveTaskHandlerV22.taskType, widgetIncentiveTaskHandlerV22.guideEnterFrom, null, false, true, false, true);
                            }
                        }
                    }
                }

                @Override // X.InterfaceC1110430etS
                public final void LIZIZ(C1110350etK c1110350etK, String str) {
                    C1105450elQ.LJFF(c1110350etK, str);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                    C1105450elQ.LIZ(c1110350etK, c1110250etA);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                    C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                    if (WidgetIncentiveTaskHandlerV2.this.isDeviceValid() && WidgetIncentiveTaskHandlerV2.this.isTaskValid()) {
                        String strLIZIZ = sceneInfo.LIZIZ.LIZIZ();
                        if (Intrinsics.areEqual(strLIZIZ, "incentive_reward_screen") || Intrinsics.areEqual(strLIZIZ, "incentive_reward_popup")) {
                            String tag = WidgetIncentiveTaskHandlerV2.this.getTAG();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(WidgetIncentiveTaskHandlerV2.this.taskType);
                            sb.append(" startTask when DesktopAppGuide");
                            ALog.i(tag, StringBuilderCache.release(sb));
                            WidgetIncentiveTaskHandlerV2.this.tryStartTask();
                        }
                    }
                }

                @Override // X.InterfaceC1110430etS
                public final void LJ(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                    Observable<C01S4<Object>> observableReportIncreaseOutCoin;
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                    if (WidgetIncentiveTaskHandlerV2.this.isDeviceValid() && WidgetIncentiveTaskHandlerV2.this.isTaskValid() && Intrinsics.areEqual(desktopAppStrategyInfo.LIZLLL, "add_pop_with_other_2")) {
                        String strLIZIZ = sceneInfo.LIZIZ.LIZIZ();
                        String str = desktopAppStrategyInfo.LJFF;
                        if (Intrinsics.areEqual(strLIZIZ, "incentive_reward_screen") || Intrinsics.areEqual(strLIZIZ, "incentive_reward_popup") || Intrinsics.areEqual(str, "ecom_lucky_add_task")) {
                            String tag = WidgetIncentiveTaskHandlerV2.this.getTAG();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(WidgetIncentiveTaskHandlerV2.this.taskType);
                            sb.append(" report when DesktopAppInstallShow");
                            ALog.i(tag, StringBuilderCache.release(sb));
                            if (!WidgetIncentiveTaskHandlerV2.this.increaseDialogShow) {
                                IncentiveWidgetRequest incentiveWidgetRequest = C1105410elM.LIZ;
                                if (WidgetIncentiveTaskHandlerV2.this.isFromCoinApi()) {
                                    observableReportIncreaseOutCoin = C1105410elM.LIZ.reportIncreaseInCoin();
                                } else {
                                    observableReportIncreaseOutCoin = C1105410elM.LIZ.reportIncreaseOutCoin();
                                }
                                observableReportIncreaseOutCoin.observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(WidgetIncentiveTaskHandlerV2.this, 207), 114), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(WidgetIncentiveTaskHandlerV2.this, 208), 114));
                                HashMap map = new HashMap();
                                map.put("before_amount", WidgetIncentiveTaskHandlerV2.this.guideAmountStr);
                                map.put("after_amount", WidgetIncentiveTaskHandlerV2.this.retainAmountStr);
                                C1106240emh.LIZIZ("reward_update", str, null, map);
                            }
                            WidgetIncentiveTaskHandlerV2.this.increaseDialogShow = true;
                        }
                    }
                }

                @Override // X.InterfaceC1110430etS
                public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                    String str;
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                    if (WidgetIncentiveTaskHandlerV2.this.isDeviceValid() && WidgetIncentiveTaskHandlerV2.this.isTaskValid()) {
                        String str2 = desktopAppGuideClickInfo.LJ;
                        String str3 = desktopAppGuideClickInfo.LIZJ;
                        String str4 = desktopAppGuideClickInfo.LJI;
                        String tag = WidgetIncentiveTaskHandlerV2.this.getTAG();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onDesktopAppInstallClick, guideMidType:");
                        sb.append(str2);
                        sb.append(" clickTarget:");
                        sb.append(str3);
                        sb.append(" enterFrom:");
                        sb.append(str4);
                        ALog.i(tag, StringBuilderCache.release(sb));
                        if (Intrinsics.areEqual(str2, "add_pop_with_other_2")) {
                            IDesktopInstallListener.WidgetAuthClickType widgetAuthClickType = IDesktopInstallListener.WidgetAuthClickType.CLICK_INSTALL_TYPE;
                            if (Intrinsics.areEqual(str3, widgetAuthClickType.getType()) || Intrinsics.areEqual(str3, IDesktopInstallListener.WidgetAuthClickType.CLICK_CANCEL_TYPE.getType())) {
                                if (Intrinsics.areEqual(str3, widgetAuthClickType.getType())) {
                                    str = "re_try";
                                } else {
                                    str = "cancel";
                                }
                                HashMap map = new HashMap();
                                map.put("before_amount", WidgetIncentiveTaskHandlerV2.this.guideAmountStr);
                                map.put("after_amount", WidgetIncentiveTaskHandlerV2.this.retainAmountStr);
                                C1106240emh.LIZ("reward_update", str4, str, map);
                            }
                        }
                    }
                }
            };
        }
    }

    @Override // X.InterfaceC1103960ej1
    public boolean isCurrentTaskRunning() {
        if (getMTaskState() == getSTATE_RUNNING()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1103960ej1
    public C1110640etn getWidgetIncentiveInfo() {
        WidgetIncentiveInfo widgetIncentiveInfo;
        if (isTaskValid()) {
            if (this.increaseDialogShow && (widgetIncentiveInfo = this.incentiveInfo) != null) {
                return parseIncentiveData(widgetIncentiveInfo);
            }
            return getBizExtraData();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public void onSubmitFail() {
        String strLIZJ;
        IWidgetIncentiveTaskService iWidgetIncentiveTaskServiceLJ = WidgetIncentiveTaskServiceImpl.LJ();
        if (iWidgetIncentiveTaskServiceLJ == null || (strLIZJ = iWidgetIncentiveTaskServiceLJ.LIZJ()) == null) {
            strLIZJ = "";
        }
        C1027220cjF.LIZIZ().notifyMallBlockPopups(false, strLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public void afterTaskFinished() {
        super.afterTaskFinished();
        this.incentiveInfo = null;
        getMKeva().storeBoolean(this.KEY_INSTALL_FROM_TASK_PAGE, false);
        getMKeva().storeString(this.KEY_GUIDE_ENTER_FROM, "");
        if (isFromCoinApi() && !isAccessTask()) {
            getPublicKeva().storeBoolean(this.KEY_HAS_COIN_TASK, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler, X.InterfaceC1103990ej4
    public void init() {
        if (!isDeviceValid()) {
            return;
        }
        super.init();
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0el9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dealIncentiveWidgetLogic("init");
            }
        });
        this.needCancel = getMKeva().getBoolean(this.KEY_INSTALL_FROM_TASK_PAGE, false);
        String string = getMKeva().getString(this.KEY_GUIDE_ENTER_FROM, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.guideEnterFrom = string;
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public boolean isTaskValid() {
        if (!isFromCoinApi() && isAccessTask() && getPublicKeva().getBoolean(this.KEY_HAS_COIN_TASK, false)) {
            ALog.i(getTAG(), "out coin Access task is not valid: has coin access task");
            return false;
        }
        if (isAccessTask()) {
            return isAccessTaskTimeValid();
        }
        return isUnderTaskTaskTimeValid();
    }

    private final void registerTaskStartAction() {
        List<C1104020ej7> listLIZLLL;
        initListener();
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerTaskStartAction ");
        sb.append(getWidgetIncentiveInfo());
        ALog.i(tag, StringBuilderCache.release(sb));
        C1110640etn widgetIncentiveInfo = getWidgetIncentiveInfo();
        if (widgetIncentiveInfo != null && (listLIZLLL = widgetIncentiveInfo.LIZLLL()) != null) {
            for (C1104020ej7 c1104020ej7 : listLIZLLL) {
                InterfaceC1110430etS interfaceC1110430etS = this.listener;
                if (interfaceC1110430etS != null) {
                    IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
                    String strLIZIZ = c1104020ej7.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    iDesktopAppServiceLJIIZILJ.LJIILIIL(strLIZIZ, c1104020ej7.LIZ(), interfaceC1110430etS);
                }
            }
        }
    }

    private final boolean isAccessTaskTimeValid() {
        long jLongValue;
        boolean z;
        boolean z2;
        Long lLJ;
        Long lLJIIL;
        C1110640etn bizExtraData = getBizExtraData();
        long jLongValue2 = -1;
        if (bizExtraData != null && (lLJIIL = bizExtraData.LJIIL()) != null) {
            jLongValue = lLJIIL.longValue();
        } else {
            jLongValue = -1;
        }
        C1110640etn bizExtraData2 = getBizExtraData();
        if (bizExtraData2 != null && (lLJ = bizExtraData2.LJ()) != null) {
            jLongValue2 = lLJ.longValue();
        }
        long currentTime = getCurrentTime();
        if (getMProvideTask() != null && 0 <= jLongValue && jLongValue <= currentTime) {
            z = true;
        } else {
            z = false;
        }
        if (getMProvideTask() != null && jLongValue2 >= 0 && currentTime <= jLongValue2) {
            z2 = true;
        } else {
            z2 = false;
        }
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAccessTaskTimeValid startTime: ");
        sb.append(jLongValue);
        sb.append(", endTime: ");
        sb.append(jLongValue2);
        sb.append(" ,currentTime: ");
        sb.append(currentTime);
        sb.append(" startResult ");
        sb.append(z);
        sb.append(" endResult ");
        sb.append(z2);
        ALog.i(tag, StringBuilderCache.release(sb));
        if (z && z2) {
            return true;
        }
        return false;
    }

    private final boolean isUnderTaskTaskTimeValid() {
        long jLongValue;
        boolean z;
        boolean z2;
        Long lLJ;
        Long lLJIIL;
        C1110640etn bizExtraData = getBizExtraData();
        long jLongValue2 = -1;
        if (bizExtraData != null && (lLJIIL = bizExtraData.LJIIL()) != null) {
            jLongValue = lLJIIL.longValue();
        } else {
            jLongValue = -1;
        }
        C1110640etn bizExtraData2 = getBizExtraData();
        if (bizExtraData2 != null && (lLJ = bizExtraData2.LJ()) != null) {
            jLongValue2 = lLJ.longValue();
        }
        long currentTime = getCurrentTime();
        if (getMProvideTask() != null && 0 <= jLongValue && jLongValue <= currentTime) {
            z = true;
        } else {
            z = false;
        }
        if (getMProvideTask() != null && jLongValue2 >= 0 && currentTime <= jLongValue2) {
            z2 = true;
        } else {
            z2 = false;
        }
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUnderTaskTaskTimeValid startTime: ");
        sb.append(jLongValue);
        sb.append(", endTime: ");
        sb.append(jLongValue2);
        sb.append(" ,currentTime: ");
        sb.append(currentTime);
        sb.append(" startResult ");
        sb.append(z);
        sb.append(" endResult ");
        sb.append(z2);
        ALog.i(tag, StringBuilderCache.release(sb));
        if (z && z2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[Catch: Exception -> 0x00fd, TRY_ENTER, TryCatch #0 {Exception -> 0x00fd, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x0010, B:9:0x0018, B:17:0x0035, B:20:0x0048, B:38:0x00da, B:41:0x00e1, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:21:0x007a, B:23:0x0080, B:25:0x0086, B:27:0x008c, B:28:0x0090, B:30:0x0098, B:36:0x00a7), top: B:51:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a A[Catch: Exception -> 0x00fd, TryCatch #0 {Exception -> 0x00fd, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x0010, B:9:0x0018, B:17:0x0035, B:20:0x0048, B:38:0x00da, B:41:0x00e1, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:21:0x007a, B:23:0x0080, B:25:0x0086, B:27:0x008c, B:28:0x0090, B:30:0x0098, B:36:0x00a7), top: B:51:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098 A[Catch: Exception -> 0x00fd, TryCatch #0 {Exception -> 0x00fd, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x0010, B:9:0x0018, B:17:0x0035, B:20:0x0048, B:38:0x00da, B:41:0x00e1, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:21:0x007a, B:23:0x0080, B:25:0x0086, B:27:0x008c, B:28:0x0090, B:30:0x0098, B:36:0x00a7), top: B:51:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6 A[PHI: r8
      0x00a6: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:29:0x0096, B:32:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00da A[Catch: Exception -> 0x00fd, TryCatch #0 {Exception -> 0x00fd, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x0010, B:9:0x0018, B:17:0x0035, B:20:0x0048, B:38:0x00da, B:41:0x00e1, B:43:0x00e9, B:45:0x00ef, B:46:0x00f2, B:21:0x007a, B:23:0x0080, B:25:0x0086, B:27:0x008c, B:28:0x0090, B:30:0x0098, B:36:0x00a7), top: B:51:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isFromDeskWidgetOpen() {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandlerV2.isFromDeskWidgetOpen():boolean");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public C1110640etn getImplData(String str) {
        if (str != null && str.length() != 0) {
            if (this.incentiveInfo == null) {
                this.incentiveInfo = parseIncentiveInfo(str);
            }
            return parseIncentiveData(this.incentiveInfo);
        }
        return null;
    }

    private final InterfaceC20076613aD getPlayRequest(String str) {
        SimDataBuilder simDataBuilder = new SimDataBuilder();
        simDataBuilder.setSourceID(str);
        C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
        c20121713hUCreatePlayItem.LIZIZ(str);
        c20121713hUCreatePlayItem.LIZJ = 0;
        PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
        playerOptionsBuilderPlayerOptions.setMediaType(MediaType.VIDEO);
        return playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildIPlayRequest();
    }

    private final WidgetIncentiveInfo parseIncentiveInfo(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (WidgetIncentiveInfo) getMGson().fromJson(str, WidgetIncentiveInfo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.wid3", "painci", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i(getTAG(), O.C("parse incentiveInfo error: ", e.getMessage()));
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetIncentiveTaskHandlerV2(String taskType) {
        super(taskType);
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        this.taskType = taskType;
        if (isDeviceValid()) {
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 206), 114));
            ThreadUtilsKt.runOnMainThread(new ALambdaS856S0100000_25(this, 365));
        }
        this.guideEnterFrom = "";
        this.guideAmountStr = "";
        this.retainAmountStr = "";
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskType);
        sb.append("_install_from_task_page");
        this.KEY_INSTALL_FROM_TASK_PAGE = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(taskType);
        sb2.append("_guide_enter_from");
        this.KEY_GUIDE_ENTER_FROM = StringBuilderCache.release(sb2);
        this.KEY_HAS_COIN_TASK = "has_coin_task";
    }

    private final String getInstallDataStr(IncentivePopupConfig incentivePopupConfig) {
        int iIntValue;
        boolean z;
        Integer rewardType;
        String cancelText;
        String confirmText;
        String icon;
        Integer rewardType2;
        Integer rewardAmount;
        String json = null;
        if (incentivePopupConfig == null) {
            return null;
        }
        try {
            RewardInfo rewardInfo = incentivePopupConfig.getRewardInfo();
            if (rewardInfo != null && (rewardAmount = rewardInfo.getRewardAmount()) != null) {
                iIntValue = rewardAmount.intValue();
            } else {
                iIntValue = 0;
            }
            String strValueOf = String.valueOf(iIntValue);
            RewardInfo rewardInfo2 = incentivePopupConfig.getRewardInfo();
            if (rewardInfo2 != null && (rewardType2 = rewardInfo2.getRewardType()) != null && rewardType2.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                strValueOf = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((iIntValue * 1.0f) / 100)}, 1));
                Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
            }
            String title = incentivePopupConfig.getTitle();
            String subTitle = incentivePopupConfig.getSubTitle();
            String pic = incentivePopupConfig.getPic();
            RewardInfo rewardInfo3 = incentivePopupConfig.getRewardInfo();
            if (rewardInfo3 != null) {
                rewardType = rewardInfo3.getRewardType();
            } else {
                rewardType = null;
            }
            ButtonInfo buttonInfo = incentivePopupConfig.getButtonInfo();
            if (buttonInfo != null) {
                cancelText = buttonInfo.getCancelText();
            } else {
                cancelText = null;
            }
            ButtonInfo buttonInfo2 = incentivePopupConfig.getButtonInfo();
            if (buttonInfo2 != null) {
                confirmText = buttonInfo2.getConfirmText();
            } else {
                confirmText = null;
            }
            RewardInfo rewardInfo4 = incentivePopupConfig.getRewardInfo();
            if (rewardInfo4 != null) {
                icon = rewardInfo4.getIcon();
            } else {
                icon = null;
            }
            json = getMGson().toJson(new InstallData(strValueOf, title, subTitle, pic, rewardType, cancelText, confirmText, icon));
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.wid3", "gins2dstr2", "java/lang/Exception", ProfileManager.VERSION);
            String tag = getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getInstallDataStr error: ");
            sb.append(e.getMessage());
            ALog.i(tag, StringBuilderCache.release(sb));
            return json;
        }
    }

    public final void dealIncentiveWidgetLogic(String str) {
        if (isCurrentTaskRunning()) {
            if (isFromDeskWidgetOpen()) {
                notifyTaskFinish();
                return;
            }
            String tag = getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("come back to foreground is not from widget ,state:");
            sb.append(getMTaskState());
            sb.append(", taskType:");
            sb.append(this.taskType);
            sb.append(" from:");
            sb.append(str);
            ALog.d(tag, StringBuilderCache.release(sb));
            return;
        }
        if (!isAccessTask() && getMTaskState() == getSTATE_IDLE() && isTaskValid()) {
            tryStartTask();
            if (isFromDeskWidgetOpen()) {
                String tag2 = getTAG();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("task finish come from verify, from:");
                sb2.append(str);
                ALog.i(tag2, StringBuilderCache.release(sb2));
                notifyTaskFinish();
            }
        }
        String tag3 = getTAG();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("come back to foreground, task is not running ,state:");
        sb3.append(getMTaskState());
        sb3.append(", taskType:");
        sb3.append(this.taskType);
        sb3.append(" from:");
        sb3.append(str);
        ALog.d(tag3, StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0187: INVOKE (r2 I:java.lang.String) = (r1 I:com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler) VIRTUAL call: com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler.getTAG():java.lang.String A[MD:():java.lang.String (m)] (LINE:17236359), block:B:91:0x017c */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df A[Catch: Exception -> 0x017b, TryCatch #0 {Exception -> 0x017b, blocks: (B:6:0x000d, B:8:0x0016, B:12:0x0022, B:14:0x0028, B:17:0x0033, B:19:0x0039, B:21:0x003f, B:26:0x004a, B:28:0x0050, B:30:0x0056, B:31:0x005a, B:33:0x0068, B:35:0x006e, B:37:0x0074, B:39:0x007a, B:40:0x00af, B:42:0x00b3, B:44:0x00c7, B:46:0x00d5, B:47:0x00d9, B:49:0x00df, B:50:0x00e3, B:52:0x00e7, B:54:0x00f1, B:55:0x00f5, B:64:0x0110, B:66:0x0116, B:67:0x0118, B:69:0x0126, B:71:0x0134, B:72:0x0138, B:74:0x013e, B:75:0x0142, B:77:0x0146, B:79:0x0150, B:80:0x0154, B:88:0x0177), top: B:93:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7 A[Catch: Exception -> 0x017b, TryCatch #0 {Exception -> 0x017b, blocks: (B:6:0x000d, B:8:0x0016, B:12:0x0022, B:14:0x0028, B:17:0x0033, B:19:0x0039, B:21:0x003f, B:26:0x004a, B:28:0x0050, B:30:0x0056, B:31:0x005a, B:33:0x0068, B:35:0x006e, B:37:0x0074, B:39:0x007a, B:40:0x00af, B:42:0x00b3, B:44:0x00c7, B:46:0x00d5, B:47:0x00d9, B:49:0x00df, B:50:0x00e3, B:52:0x00e7, B:54:0x00f1, B:55:0x00f5, B:64:0x0110, B:66:0x0116, B:67:0x0118, B:69:0x0126, B:71:0x0134, B:72:0x0138, B:74:0x013e, B:75:0x0142, B:77:0x0146, B:79:0x0150, B:80:0x0154, B:88:0x0177), top: B:93:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013e A[Catch: Exception -> 0x017b, TryCatch #0 {Exception -> 0x017b, blocks: (B:6:0x000d, B:8:0x0016, B:12:0x0022, B:14:0x0028, B:17:0x0033, B:19:0x0039, B:21:0x003f, B:26:0x004a, B:28:0x0050, B:30:0x0056, B:31:0x005a, B:33:0x0068, B:35:0x006e, B:37:0x0074, B:39:0x007a, B:40:0x00af, B:42:0x00b3, B:44:0x00c7, B:46:0x00d5, B:47:0x00d9, B:49:0x00df, B:50:0x00e3, B:52:0x00e7, B:54:0x00f1, B:55:0x00f5, B:64:0x0110, B:66:0x0116, B:67:0x0118, B:69:0x0126, B:71:0x0134, B:72:0x0138, B:74:0x013e, B:75:0x0142, B:77:0x0146, B:79:0x0150, B:80:0x0154, B:88:0x0177), top: B:93:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0146 A[Catch: Exception -> 0x017b, TryCatch #0 {Exception -> 0x017b, blocks: (B:6:0x000d, B:8:0x0016, B:12:0x0022, B:14:0x0028, B:17:0x0033, B:19:0x0039, B:21:0x003f, B:26:0x004a, B:28:0x0050, B:30:0x0056, B:31:0x005a, B:33:0x0068, B:35:0x006e, B:37:0x0074, B:39:0x007a, B:40:0x00af, B:42:0x00b3, B:44:0x00c7, B:46:0x00d5, B:47:0x00d9, B:49:0x00df, B:50:0x00e3, B:52:0x00e7, B:54:0x00f1, B:55:0x00f5, B:64:0x0110, B:66:0x0116, B:67:0x0118, B:69:0x0126, B:71:0x0134, B:72:0x0138, B:74:0x013e, B:75:0x0142, B:77:0x0146, B:79:0x0150, B:80:0x0154, B:88:0x0177), top: B:93:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0166  */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.C1110640etn parseIncentiveData(com.ss.android.ugc.aweme.task.core.model.WidgetIncentiveInfo r34) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandlerV2.parseIncentiveData(com.ss.android.ugc.aweme.task.core.model.WidgetIncentiveInfo):X.0etn");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public void dealServerData(final C1104600ek3 rsp) {
        IncentivePopupConfig followPopup;
        RewardInfo rewardInfo;
        int iIntValue;
        String str;
        int iIntValue2;
        String rewardDesc;
        T tValueOf;
        List<IncentivePopupConfig> guidePopups;
        IncentivePopupConfig incentivePopupConfig;
        RewardInfo rewardInfo2;
        Integer rewardAmount;
        Integer rewardAmount2;
        Integer rewardType;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        WidgetIncentiveInfo incentiveInfo = getIncentiveInfo();
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealServerData ");
        sb.append(rsp);
        ALog.i(tag, StringBuilderCache.release(sb));
        String tag2 = getTAG();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dealServerData incentiveInfo ");
        sb2.append(incentiveInfo);
        ALog.i(tag2, StringBuilderCache.release(sb2));
        if (incentiveInfo != null) {
            if (!isAccessTask() ? (followPopup = incentiveInfo.getFollowPopup()) != null : (followPopup = incentiveInfo.getClickPopup()) != null) {
                rewardInfo = followPopup.getRewardInfo();
            } else {
                rewardInfo = null;
            }
            if (rewardInfo != null && (rewardType = rewardInfo.getRewardType()) != null) {
                iIntValue = rewardType.intValue();
            } else {
                iIntValue = 0;
            }
            boolean userClose = true;
            if (iIntValue == 1) {
                str = "元";
            } else {
                str = "金币";
            }
            if (rewardInfo != null && (rewardAmount2 = rewardInfo.getRewardAmount()) != null) {
                iIntValue2 = rewardAmount2.intValue();
            } else {
                iIntValue2 = 0;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = String.valueOf(iIntValue2);
            try {
                if (this.increaseDialogShow && (guidePopups = incentiveInfo.getGuidePopups()) != null && (incentivePopupConfig = guidePopups.get(1)) != null && (rewardInfo2 = incentivePopupConfig.getRewardInfo()) != null && (rewardAmount = rewardInfo2.getRewardAmount()) != null) {
                    iIntValue2 = rewardAmount.intValue();
                }
                if (iIntValue != 1) {
                    tValueOf = String.valueOf(iIntValue2);
                } else {
                    String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((iIntValue2 * 1.0f) / 100)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    tValueOf = str2;
                }
                objectRef.element = tValueOf;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.wid3", "deaser1d", "java/lang/Exception", ProfileManager.VERSION);
                String tag3 = getTAG();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("get rewardAmount error:");
                sb3.append(e.getMessage());
                ALog.e(tag3, StringBuilderCache.release(sb3));
            }
            final String str3 = "+" + ((String) objectRef.element) + str;
            if (rewardInfo == null || (rewardDesc = rewardInfo.getRewardDesc()) == null) {
                rewardDesc = "";
            }
            String tag4 = getTAG();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("try to handle rsp, rewardType:");
            sb4.append(iIntValue);
            sb4.append(" rewardContent:");
            sb4.append(str3);
            sb4.append(" rewardDesc:");
            sb4.append(rewardDesc);
            ALog.i(tag4, StringBuilderCache.release(sb4));
            final int i = iIntValue;
            final String str4 = rewardDesc;
            ThreadUtilsKt.runOnMainThread(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandlerV2$dealServerData$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    String strLJIIIIZZ;
                    boolean z;
                    WidgetIncentiveTaskHandlerV2 widgetIncentiveTaskHandlerV2 = this.this$0;
                    if (!widgetIncentiveTaskHandlerV2.isShowingTabPanel) {
                        if (widgetIncentiveTaskHandlerV2.isAccessTask()) {
                            C1104920ekZ c1104920ekZ = rsp.LJFF;
                            if (c1104920ekZ != null) {
                                strLJIIIIZZ = c1104920ekZ.LJIIIIZZ();
                                if (strLJIIIIZZ != null) {
                                    WidgetIncentiveTaskHandlerV2 widgetIncentiveTaskHandlerV22 = this.this$0;
                                    Ref.ObjectRef<String> objectRef2 = objectRef;
                                    IWidgetIncentiveTaskService iWidgetIncentiveTaskServiceLJ = WidgetIncentiveTaskServiceImpl.LJ();
                                    if (iWidgetIncentiveTaskServiceLJ != null) {
                                        if (!widgetIncentiveTaskHandlerV22.needCancel && widgetIncentiveTaskHandlerV22.isFromCoinApi()) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        iWidgetIncentiveTaskServiceLJ.LIZLLL(strLJIIIIZZ, widgetIncentiveTaskHandlerV22.guideEnterFrom, objectRef2.element, z, false, false, true);
                                    }
                                }
                            } else {
                                strLJIIIIZZ = null;
                            }
                            String tag5 = this.this$0.getTAG();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("underTakeTaskType: ");
                            sb5.append(strLJIIIIZZ);
                            ALog.i(tag5, StringBuilderCache.release(sb5));
                        } else {
                            String tag6 = this.this$0.getTAG();
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("showAwardToast, rewardType:");
                            sb6.append(i);
                            sb6.append(" rewardContent:");
                            sb6.append(str3);
                            sb6.append(" rewardDesc:");
                            sb6.append(str4);
                            ALog.i(tag6, StringBuilderCache.release(sb6));
                            ToastUtils.LIZ(i, str3, str4, new ALambdaS856S0100000_25(this.this$0, 366));
                            String enterFrom = this.this$0.guideEnterFrom;
                            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_reward_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveMobHelper", "com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveMobHelper", "mobWidgetIncentiveToastShow", "(Ljava/lang/String;)V", "0");
                        }
                    } else {
                        ALog.i(widgetIncentiveTaskHandlerV2.getTAG(), "tab panel is showing, can not show reward");
                    }
                    return Unit.INSTANCE;
                }
            });
            if (CoinGlobalManager.LIZ().isCoinUsable()) {
                userClose = CoinGlobalManager.LIZ().setUserClose(false, false, true);
            } else {
                KproPopupRequestManager.LIZ().doAwemeSettingRequest(true, null, false, false, true, "", "", "", "", "", "", null, false, false);
            }
            String tag5 = getTAG();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("after dealServerData, show coin pendant: ");
            sb5.append(userClose);
            ALog.i(tag5, StringBuilderCache.release(sb5));
        }
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public void dealCommonTask(C1104920ekZ c1104920ekZ, boolean z, boolean z2) {
        String strLIZIZ;
        String guideResource;
        IncentivePopupConfig followPopup;
        String pic;
        IncentivePopupConfig clickPopup;
        String pic2;
        if (!isDeviceValid()) {
            return;
        }
        super.dealCommonTask(c1104920ekZ, z, z2);
        C1104920ekZ mProvideTask = getMProvideTask();
        if (mProvideTask != null) {
            strLIZIZ = mProvideTask.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        WidgetIncentiveInfo incentiveInfo = parseIncentiveInfo(strLIZIZ);
        this.incentiveInfo = incentiveInfo;
        if (incentiveInfo != null && (guideResource = incentiveInfo.getGuideResource()) != null) {
            C01VX.LIZ().getPreLoader().preload(CollectionsKt__CollectionsJVMKt.listOf(getPlayRequest(guideResource)), 1024);
            WidgetIncentiveInfo widgetIncentiveInfo = this.incentiveInfo;
            if (widgetIncentiveInfo != null && (clickPopup = widgetIncentiveInfo.getClickPopup()) != null && (pic2 = clickPopup.getPic()) != null) {
                C1111090euW.LIZIZ(pic2);
            }
            WidgetIncentiveInfo widgetIncentiveInfo2 = this.incentiveInfo;
            if (widgetIncentiveInfo2 != null && (followPopup = widgetIncentiveInfo2.getFollowPopup()) != null && (pic = followPopup.getPic()) != null) {
                C1111090euW.LIZIZ(pic);
            }
        }
        if (!needInitStartTask()) {
            registerTaskStartAction();
        }
        tryStartTask();
        if (isAccessTask()) {
            if (z) {
                ALog.i(getTAG(), "dealCommonTask set KEY_HAS_COIN_TASK: true");
                getPublicKeva().storeBoolean(this.KEY_HAS_COIN_TASK, true);
            } else {
                if (!getPublicKeva().getBoolean(this.KEY_HAS_COIN_TASK, false)) {
                    return;
                }
                ALog.i(getTAG(), "has coin access task : clear mole task");
                clearTask();
            }
        }
    }
}
