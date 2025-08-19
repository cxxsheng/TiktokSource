package com.ss.android.ugc.aweme.task.handler;

import X.C1104020ej7;
import X.C1104600ek3;
import X.C1104860ekT;
import X.C1104920ekZ;
import X.C1105160ekx;
import X.C1105170eky;
import X.C1105450elQ;
import X.C1110230et8;
import X.C1110240et9;
import X.C1110250etA;
import X.C1110350etK;
import X.C1110640etn;
import X.InterfaceC1103960ej1;
import X.InterfaceC1110430etS;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.android.ug.legacy.desktopactivitytask.incentivetask.IncentiveWidgetServiceImpl;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.awemepushapi.IRewardInnerPushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.push.permission_dialog.pushnotification.RewardInnerPushServiceImpl;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public class WidgetIncentiveTaskHandler extends BaseCompatTaskHandler<C1110640etn> implements InterfaceC1103960ej1 {
    public static final C1105160ekx Companion = new Object() { // from class: X.0ekx
    };
    public InterfaceC1110430etS listener;
    public final String taskType;

    public boolean isInstallTask() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public boolean needInitStartTask() {
        return false;
    }

    private final void initListener() {
        if (this.listener == null) {
            this.listener = new InterfaceC1110430etS() { // from class: com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandler.initListener.1
                @Override // X.InterfaceC1110430etS
                public final void LJIILIIL(C1110350etK sceneInfo) {
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                    Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                }

                @Override // X.InterfaceC1110430etS
                public final void LIZIZ(C1110350etK c1110350etK, String str) {
                    C1105450elQ.LJFF(c1110350etK, str);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                    C1105450elQ.LJ(c1110350etK, c1110230et8);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                    C1105450elQ.LIZJ(c1110350etK, c1110230et8);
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
                public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                    if ((DeviceUtils.isEmui() && Build.VERSION.SDK_INT >= 26) || (DeviceUtils.isOppo() && Build.VERSION.SDK_INT >= 29)) {
                        ThreadUtilsKt.runOnMainThread(new ALambdaS856S0100000_25(WidgetIncentiveTaskHandler.this, 364));
                    } else {
                        WidgetIncentiveTaskHandler.this.tryStartTask();
                    }
                }
            };
        }
    }

    @Override // X.InterfaceC1103960ej1
    public C1110640etn getWidgetIncentiveInfo() {
        if (isTaskValid()) {
            return getBizExtraData();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler, X.InterfaceC1103990ej4
    public void init() {
        super.init();
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0ekw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dealIncentiveWidgetLogic("init");
            }
        });
    }

    @Override // X.InterfaceC1103960ej1
    public boolean isCurrentTaskRunning() {
        if (getMTaskState() == getSTATE_RUNNING()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public boolean isTaskValid() {
        if (isInstallTask()) {
            return isInstallTaskTimeValid();
        }
        return isUnderTaskTimeValid();
    }

    private final boolean isInstallTaskTimeValid() {
        long jLIZ;
        boolean z;
        C1104860ekT c1104860ekTLIZ;
        C1104920ekZ mProvideTask = getMProvideTask();
        if (mProvideTask != null && (c1104860ekTLIZ = mProvideTask.LIZ()) != null) {
            jLIZ = c1104860ekTLIZ.LIZ();
        } else {
            jLIZ = -1;
        }
        long currentTime = getCurrentTime();
        if (getMProvideTask() != null && jLIZ >= 0 && currentTime <= jLIZ) {
            z = true;
        } else {
            z = false;
        }
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInstallTaskTimeValid endTime: ");
        sb.append(jLIZ);
        sb.append(", currentTime: ");
        sb.append(currentTime);
        sb.append(" endResult ");
        sb.append(z);
        ALog.i(tag, StringBuilderCache.release(sb));
        return z;
    }

    private final boolean isOnTaskPage() {
        Intent intent;
        Intent intent2;
        Uri data;
        String queryParameter;
        Activity topActivity = ActivityStack.getTopActivity();
        Uri data2 = null;
        boolean zContains$default = false;
        if (topActivity != null && (intent2 = topActivity.getIntent()) != null && (data = intent2.getData()) != null && (queryParameter = data.getQueryParameter("surl")) != null) {
            zContains$default = StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "aweme_gold/pages_v2/task", false, 2, (Object) null);
        }
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check current page ");
        sb.append(topActivity);
        sb.append(", current data ");
        if (topActivity != null && (intent = topActivity.getIntent()) != null) {
            data2 = intent.getData();
        }
        sb.append(data2);
        sb.append(" , result ");
        sb.append(zContains$default);
        ALog.d(tag, StringBuilderCache.release(sb));
        return zContains$default;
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
                IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
                String strLIZIZ = c1104020ej7.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                String strLIZ = c1104020ej7.LIZ();
                InterfaceC1110430etS interfaceC1110430etS = this.listener;
                Intrinsics.checkNotNull(interfaceC1110430etS);
                iDesktopAppServiceLJIIZILJ.LJIILIIL(strLIZIZ, strLIZ, interfaceC1110430etS);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isFromDeskWidgetOpen() {
        /*
            r6 = this;
            com.bytedance.ies.ugc.appcontext.AppMonitor r5 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r5.getCurrentActivity()
            r4 = 0
            if (r0 == 0) goto L80
            android.content.Intent r0 = r0.getIntent()
            if (r0 == 0) goto L80
            android.net.Uri r3 = r0.getData()
        L13:
            java.lang.String r2 = r6.getTAG()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "current page "
            r1.append(r0)
            android.app.Activity r0 = r5.getCurrentActivity()
            r1.append(r0)
            java.lang.String r0 = " , currentData: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            if (r3 == 0) goto L3e
            java.lang.String r0 = "is_from_widget"
            java.lang.String r4 = r3.getQueryParameter(r0)
        L3e:
            java.lang.String r0 = "true"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L7e
            com.bytedance.android.ug.legacy.api.desktopactivitytask.incentivetask.IIncentiveWidgetService r2 = com.bytedance.android.ug.legacy.desktopactivitytask.incentivetask.IncentiveWidgetServiceImpl.LJFF()
            java.lang.String r0 = "widget_type"
            java.lang.String r1 = r3.getQueryParameter(r0)
            if (r1 != 0) goto L54
            java.lang.String r1 = ""
        L54:
            java.lang.String r0 = r6.taskType
            boolean r0 = r2.LIZ(r1, r0)
            if (r0 == 0) goto L7e
            java.lang.String r1 = r6.getTAG()
            java.lang.String r0 = "parse uri is from widget"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            r3 = 1
        L66:
            java.lang.String r2 = r6.getTAG()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isFromDeskWidgetOpen "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r3
        L7e:
            r3 = 0
            goto L66
        L80:
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandler.isFromDeskWidgetOpen():boolean");
    }

    private final boolean isUnderTaskTimeValid() {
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
        sb.append("isUnderTaskTimeValid startTime: ");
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetIncentiveTaskHandler(String taskType) {
        super(taskType);
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        this.taskType = taskType;
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 205), 113));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public C1110640etn getImplData(String str) {
        if (str != null && str.length() != 0) {
            String tag = getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("extra string: ");
            sb.append(str);
            ALog.i(tag, StringBuilderCache.release(sb));
            C1110640etn c1110640etn = (C1110640etn) GsonProtectorUtils.fromJson(getMGson(), str, C1110640etn.class);
            String tag2 = getTAG();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("extra data:");
            sb2.append(c1110640etn);
            ALog.i(tag2, StringBuilderCache.release(sb2));
            return c1110640etn;
        }
        return null;
    }

    public final void dealIncentiveWidgetLogic(String str) {
        if (isInstallTask()) {
            if (getMTaskState() == getSTATE_RUNNING()) {
                if (IncentiveWidgetServiceImpl.LJFF().isWidgetInstalled(this.taskType)) {
                    notifyTaskFinish();
                    return;
                }
                setTaskState(getSTATE_IDLE(), true);
                String tag = getTAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("come back to foreground running but widget is installed ,state:");
                sb.append(getMTaskState());
                sb.append(", taskType:");
                sb.append(this.taskType);
                ALog.d(tag, StringBuilderCache.release(sb));
                return;
            }
            String tag2 = getTAG();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("come back to foreground is not running ,state:");
            sb2.append(getMTaskState());
            sb2.append(", taskType:");
            sb2.append(this.taskType);
            ALog.d(tag2, StringBuilderCache.release(sb2));
            return;
        }
        if (getMTaskState() == getSTATE_RUNNING()) {
            if (isFromDeskWidgetOpen()) {
                notifyTaskFinish();
                return;
            }
            String tag3 = getTAG();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("come back to foreground is not from widget ,state:");
            sb3.append(getMTaskState());
            sb3.append(", taskType:");
            sb3.append(this.taskType);
            ALog.d(tag3, StringBuilderCache.release(sb3));
            return;
        }
        if (getMTaskState() == getSTATE_IDLE() && isTaskValid()) {
            tryStartTask();
            if (isFromDeskWidgetOpen()) {
                ALog.i(getTAG(), "is come from verify ");
                notifyTaskFinish();
            }
        }
        String tag4 = getTAG();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("come back to foreground is not running ,state:");
        sb4.append(getMTaskState());
        sb4.append(", taskType:");
        sb4.append(this.taskType);
        ALog.d(tag4, StringBuilderCache.release(sb4));
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public void dealServerData(C1104600ek3 rsp) {
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealServerData ");
        sb.append(rsp);
        ALog.i(tag, StringBuilderCache.release(sb));
        String tag2 = getTAG();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dealServerData provideTask ");
        sb2.append(getBizExtraData());
        ALog.i(tag2, StringBuilderCache.release(sb2));
        if (isOnTaskPage()) {
            String tag3 = getTAG();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("task page refresh ");
            sb3.append(rsp);
            ALog.i(tag3, StringBuilderCache.release(sb3));
            EventCenter.enqueueEvent(new Event("task_page_home_refresh", System.currentTimeMillis(), null));
            return;
        }
        boolean userClose = true;
        if (rsp.LIZIZ != null && (!r0.isEmpty())) {
            String tag4 = getTAG();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("show Push ");
            sb4.append(rsp);
            ALog.i(tag4, StringBuilderCache.release(sb4));
            C1105170eky c1105170eky = rsp.LIZIZ.get(0);
            String strLIZLLL = c1105170eky.LIZLLL();
            if (StringExtKt.isNotNullOrEmpty(strLIZLLL)) {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), strLIZLLL).show();
                return;
            }
            if (CoinGlobalManager.LIZ().isCoinUsable()) {
                userClose = CoinGlobalManager.LIZ().setUserClose(false, false, true);
            } else {
                KproPopupRequestManager.LIZ().doAwemeSettingRequest(true, null, false, false, true, "", "", "", "", "", "", null, false, false);
            }
            String tag5 = getTAG();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("showIcon ");
            sb5.append(userClose);
            ALog.i(tag5, StringBuilderCache.release(sb5));
            IRewardInnerPushService iRewardInnerPushServiceLIZ = RewardInnerPushServiceImpl.LIZ();
            if (iRewardInnerPushServiceLIZ == null) {
                return;
            }
            iRewardInnerPushServiceLIZ.showPushNotification(c1105170eky, this.taskType, new ALambdaS498S0200000_25(this, c1105170eky, 58));
            return;
        }
        if (!(!rsp.LIZ.isEmpty())) {
            return;
        }
        String tag6 = getTAG();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("show dialog ");
        sb6.append(rsp);
        ALog.i(tag6, StringBuilderCache.release(sb6));
        SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), rsp.LIZ.get(0)).open();
    }

    @Override // com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public void dealCommonTask(C1104920ekZ c1104920ekZ, boolean z, boolean z2) {
        super.dealCommonTask(c1104920ekZ, z, z2);
        if (!needInitStartTask()) {
            registerTaskStartAction();
        }
    }
}
