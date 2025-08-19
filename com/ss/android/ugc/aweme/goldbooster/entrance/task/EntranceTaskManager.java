package com.ss.android.ugc.aweme.goldbooster.entrance.task;

import X.C1143910flS;
import X.C1143920flT;
import X.C1143930flU;
import X.C1143960flX;
import X.C1143970flY;
import X.C1144020fld;
import X.C779860Ubl;
import X.InterfaceC1143770flE;
import X.InterfaceC1143900flR;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster.entrance.IncomeEntrance;
import com.ss.android.ugc.aweme.goldbooster.utils.AlignTimeUtils;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import com.ss.android.ugc.aweme.homepage_lite.HomePageDLiteTabServiceDummy;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class EntranceTaskManager implements IEntranceTaskManager, InterfaceC1143900flR {
    public static final C1143960flX Companion = new Object() { // from class: X.0flX
    };
    public C1143910flS onCountDownShowTask;
    public C1143910flS onTipsShowTask;
    public C1143920flT todoTask;
    public final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy((EntranceTaskManager$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.goldbooster.entrance.task.EntranceTaskManager$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "EntranceTaskManager$handler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy pageAnchorHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(289));
    public final Lazy callBackNextRequest$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(288));
    public final Lazy callBackTaskStart$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 188));
    public final Lazy callBackTipsShowTaskNull$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 189));

    private final Runnable getCallBackNextRequest() {
        return (Runnable) this.callBackNextRequest$delegate.getValue();
    }

    private final Runnable getCallBackTaskStart() {
        return (Runnable) this.callBackTaskStart$delegate.getValue();
    }

    private final Runnable getCallBackTipsShowTaskNull() {
        return (Runnable) this.callBackTipsShowTaskNull$delegate.getValue();
    }

    private final Handler getHandler() {
        return (Handler) this.handler$delegate.getValue();
    }

    private final C1143970flY getPageAnchorHelper() {
        return (C1143970flY) this.pageAnchorHelper$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager
    public String getTipsActivityName() {
        C1143910flS c1143910flS = this.onTipsShowTask;
        if (c1143910flS != null) {
            return c1143910flS.LIZLLL();
        }
        return null;
    }

    @Override // X.InterfaceC1143900flR
    public void onCountDownEnd() {
        C779860Ubl.LIZJ("EntranceTaskManager", "onCountDownEnd");
        this.onCountDownShowTask = null;
    }

    private final void clear() {
        this.todoTask = null;
        QmiHandler.removeCallbacksAndMessages2(getHandler(), null);
        IOperator.Companion companion = IOperator.Companion;
        OperateLevel.Companion.getClass();
        companion.from(OperateLevel.LIZJ).recoverDefault(EntranceComponents.Tips);
        IncomeEntrance.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager
    public String getTipsBubbleName() {
        C1143930flU c1143930flULIZJ;
        Long lLIZIZ;
        C1143910flS c1143910flS = this.onTipsShowTask;
        if (c1143910flS == null || (c1143930flULIZJ = c1143910flS.LIZJ()) == null || (lLIZIZ = c1143930flULIZJ.LIZIZ()) == null) {
            return null;
        }
        return String.valueOf(lLIZIZ.longValue());
    }

    @Override // X.InterfaceC1143900flR
    public void onTipsHide() {
        C779860Ubl.LIZJ("EntranceTaskManager", "onTipsHide");
        getHandler().postDelayed(getCallBackTipsShowTaskNull(), 1000L);
    }

    @Override // X.InterfaceC1143900flR
    public void onCountDownStart(C1143910flS taskInfo) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCountDownStart taskInfo:");
        sb.append(taskInfo);
        C779860Ubl.LIZJ("EntranceTaskManager", StringBuilderCache.release(sb));
        this.onCountDownShowTask = taskInfo;
    }

    @Override // X.InterfaceC1143900flR
    public void onTipsShow(C1143910flS taskInfo) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTipsShow taskInfo:");
        sb.append(taskInfo);
        C779860Ubl.LIZJ("EntranceTaskManager", StringBuilderCache.release(sb));
        QmiHandler.removeCallbacks2(getHandler(), getCallBackTipsShowTaskNull());
        this.onTipsShowTask = taskInfo;
    }

    private final void updateNextRequest(C1143920flT c1143920flT) {
        long jLongValue;
        QmiHandler.removeCallbacks2(getHandler(), getCallBackNextRequest());
        Long lLIZIZ = c1143920flT.LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long jLIZ = jLongValue - AlignTimeUtils.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateNextRequest timeDiff:");
        sb.append(jLIZ);
        C779860Ubl.LIZJ("EntranceTaskManager", StringBuilderCache.release(sb));
        if (jLIZ > 0) {
            getHandler().postDelayed(getCallBackNextRequest(), jLIZ * 1000);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean needClearScene(java.lang.String r7) {
        /*
            r6 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            r2 = 0
            if (r0 == 0) goto L8
            return r2
        L8:
            X.0flS r5 = r6.onCountDownShowTask
            if (r5 != 0) goto Le
            X.0flS r5 = r6.onTipsShowTask
        Le:
            r4 = 0
            if (r5 == 0) goto L80
            X.0flU r0 = r5.LIZJ()
            if (r0 == 0) goto L80
            java.lang.String r3 = r0.LIZJ()
        L1b:
            java.lang.String r1 = "treasure_task"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 == 0) goto L58
            java.lang.String r0 = "openTreasureBox"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L39
            java.lang.String r0 = "openTreasurebox"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L39
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r0 == 0) goto L3a
        L39:
            r2 = 1
        L3a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "needClearScene scene:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " needClear:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "EntranceTaskManager"
            X.C779860Ubl.LIZJ(r0, r1)
            return r2
        L58:
            java.lang.String r1 = "sign_in"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r0 == 0) goto L6f
            java.lang.String r0 = "signIn"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L39
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r0 == 0) goto L3a
            goto L39
        L6f:
            if (r5 == 0) goto L7b
            X.0flU r0 = r5.LIZJ()
            if (r0 == 0) goto L7b
            java.lang.String r4 = r0.LIZJ()
        L7b:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            goto L3a
        L80:
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.entrance.task.EntranceTaskManager.needClearScene(java.lang.String):boolean");
    }

    private final boolean taskCanStartNow(C1143910flS c1143910flS) {
        long jLongValue;
        long jLongValue2;
        if (c1143910flS == null) {
            return false;
        }
        Long lLIZIZ = c1143910flS.LIZIZ();
        long jLongValue3 = 0;
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        Long lLJ = c1143910flS.LJ();
        if (lLJ != null) {
            jLongValue2 = lLJ.longValue();
        } else {
            jLongValue2 = 0;
        }
        Long lLIZ = c1143910flS.LIZ();
        if (lLIZ != null) {
            jLongValue3 = lLIZ.longValue();
        }
        if (jLongValue <= jLongValue2 && jLongValue2 <= jLongValue3) {
            long jLIZ = AlignTimeUtils.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("taskCanStartNow:startTime");
            sb.append(jLongValue);
            sb.append(" tipsShowTime:");
            sb.append(jLongValue2);
            sb.append(" endTime:");
            sb.append(jLongValue3);
            sb.append(" alignTime:");
            sb.append(jLIZ);
            C779860Ubl.LIZJ("EntranceTaskManager", StringBuilderCache.release(sb));
            if (jLongValue > jLIZ || jLongValue3 < jLIZ) {
                return false;
            }
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("task can't StartNow startTime:");
        sb2.append(jLongValue);
        sb2.append(" tipsShowTime:");
        sb2.append(jLongValue2);
        sb2.append(" endTime:");
        sb2.append(jLongValue3);
        C779860Ubl.LIZJ("EntranceTaskManager", StringBuilderCache.release(sb2));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0flC] */
    public final void taskStart(C1143920flT c1143920flT) {
        long jLongValue;
        if (!Intrinsics.areEqual(c1143920flT.LIZJ(), Boolean.FALSE) && c1143920flT.LIZ() != null) {
            C1143910flS c1143910flSLIZ = c1143920flT.LIZ();
            if (c1143910flSLIZ != null && !checkDoTaskNeedDelay(c1143910flSLIZ, c1143920flT)) {
                if (taskCanStartNow(c1143910flSLIZ)) {
                    QmiHandler.removeCallbacks2(getHandler(), getCallBackTaskStart());
                    this.todoTask = c1143920flT;
                    Long lLJ = c1143910flSLIZ.LJ();
                    if (lLJ != null) {
                        jLongValue = lLJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    long jLIZ = jLongValue - AlignTimeUtils.LIZ();
                    if (!C1144020fld.LIZ) {
                        C1144020fld.LIZ = true;
                        OperateLevel.Companion.getClass();
                        ExtKt.LIZJ(OperateLevel.LIZLLL).LIZJ(new InterfaceC1143770flE() { // from class: X.0flC
                            @Override // X.InterfaceC1143770flE
                            public final boolean LIZ(EntranceComponents components) {
                                Intrinsics.checkNotNullParameter(components, "components");
                                return false;
                            }
                        });
                    }
                    IncomeEntrance.LIZIZ = this;
                    IncomeEntrance.LIZLLL(c1143910flSLIZ, jLIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("任务开始执行 timeDiff:");
                    sb.append(jLIZ);
                    C779860Ubl.LIZJ("EntranceTaskManager", StringBuilderCache.release(sb));
                    return;
                }
                C779860Ubl.LIZJ("EntranceTaskManager", "不在任务时间内");
                clear();
                return;
            }
            return;
        }
        clear();
    }

    private final boolean taskInfoEquals(C1143920flT c1143920flT, C1143920flT c1143920flT2) {
        if (c1143920flT == null) {
            if (c1143920flT2 == null) {
                return true;
            }
            return false;
        }
        if (c1143920flT2 != null) {
            return Intrinsics.areEqual(c1143920flT.toString(), c1143920flT2.toString());
        }
        return false;
    }

    private final boolean taskJustNextRequestChange(C1143920flT c1143920flT, C1143920flT c1143920flT2) {
        String string;
        if (c1143920flT == null || c1143920flT2 == null || !Intrinsics.areEqual(c1143920flT.LIZJ(), c1143920flT2.LIZJ())) {
            return false;
        }
        C1143910flS c1143910flSLIZ = c1143920flT.LIZ();
        String string2 = null;
        if (c1143910flSLIZ != null) {
            string = c1143910flSLIZ.toString();
        } else {
            string = null;
        }
        C1143910flS c1143910flSLIZ2 = c1143920flT2.LIZ();
        if (c1143910flSLIZ2 != null) {
            string2 = c1143910flSLIZ2.toString();
        }
        if (!Intrinsics.areEqual(string, string2) || Intrinsics.areEqual(c1143920flT.LIZIZ(), c1143920flT2.LIZIZ())) {
            return false;
        }
        return true;
    }

    private final boolean checkDoTaskNeedDelay(C1143910flS c1143910flS, C1143920flT c1143920flT) {
        long jLongValue;
        Long lLIZIZ;
        if (c1143910flS != null && (lLIZIZ = c1143910flS.LIZIZ()) != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long jLIZ = AlignTimeUtils.LIZ();
        if (jLongValue > jLIZ) {
            long j = jLongValue - jLIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("taskCanStartNow need delay startTime:");
            sb.append(jLongValue);
            sb.append(" alignTime:");
            sb.append(jLIZ);
            sb.append(" needDelayTime:");
            sb.append(j);
            sb.append(' ');
            C779860Ubl.LIZJ("EntranceTaskManager", StringBuilderCache.release(sb));
            QmiHandler.removeCallbacks2(getHandler(), getCallBackTaskStart());
            this.todoTask = c1143920flT;
            getHandler().postDelayed(getCallBackTaskStart(), j * 1000);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager
    public void updateTask(C1143920flT c1143920flT, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTask data:");
        sb.append(c1143920flT);
        sb.append(" currentDoingTask:");
        sb.append(this.todoTask);
        C779860Ubl.LIZJ("EntranceTaskManager", StringBuilderCache.release(sb));
        if (taskInfoEquals(c1143920flT, this.todoTask)) {
            return;
        }
        if (taskJustNextRequestChange(c1143920flT, this.todoTask)) {
            C779860Ubl.LIZJ("EntranceTaskManager", "task just next request time change");
            if (c1143920flT != null) {
                updateNextRequest(c1143920flT);
                return;
            }
            return;
        }
        if (c1143920flT == null) {
            clear();
            return;
        }
        if (needClearScene(str)) {
            clear();
        }
        taskStart(c1143920flT);
        updateNextRequest(c1143920flT);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster.entrance.task.IEntranceTaskManager
    public boolean anchorBySelf(String str, String str2, JSONObject originEvent, Function2<? super String, ? super JSONObject, Unit> callback) throws JSONException {
        C1143910flS c1143910flS;
        IHomePageDLiteTabService iHomePageDLiteTabServiceLIZ;
        JSONObject jSONObject;
        String strLIZ;
        String strLIZJ;
        String strRelease = str2;
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Intrinsics.areEqual(str, "entrance") || (c1143910flS = this.onTipsShowTask) == null || (iHomePageDLiteTabServiceLIZ = HomePageDLiteTabServiceDummy.LIZ()) == null || iHomePageDLiteTabServiceLIZ.isLuckyBagRightFirstEntrance()) {
            return false;
        }
        getPageAnchorHelper().getClass();
        C1143930flU c1143930flULIZJ = c1143910flS.LIZJ();
        String strLIZ2 = null;
        if (c1143930flULIZJ != null) {
            strLIZ2 = c1143930flULIZJ.LIZ();
        }
        if (strLIZ2 != null && !Intrinsics.areEqual(strLIZ2, "")) {
            try {
                jSONObject = new JSONObject(strLIZ2);
                Iterator<String> itKeys = originEvent.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, originEvent.opt(next));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.ent.ta.tas16", "str8json", "java/lang/Throwable", ProfileManager.VERSION);
                C779860Ubl.LIZIZ("TaskPageAnchorHelper", "str2JSON: parse json, e=" + th);
            }
        } else {
            jSONObject = originEvent;
        }
        if (!jSONObject.has("positions")) {
            C1143930flU c1143930flULIZJ2 = c1143910flS.LIZJ();
            if (c1143930flULIZJ2 == null || (strLIZJ = c1143930flULIZJ2.LIZJ()) == null) {
                strLIZJ = "treasure_task";
            }
            jSONObject.put("positions", strLIZJ);
        }
        if (!jSONObject.has("targetPosition")) {
            jSONObject.put("targetPosition", 1);
        }
        jSONObject.put("mobile_entrance_task_type", c1143910flS.LIZLLL());
        jSONObject.put("entrance_task_stage", "2");
        getPageAnchorHelper().getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLIZLLL = c1143910flS.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put("mobile_entrance_task_type", strLIZLLL);
        linkedHashMap.put("entrance_task_stage", "2");
        C1143930flU c1143930flULIZJ3 = c1143910flS.LIZJ();
        if (c1143930flULIZJ3 != null && (strLIZ = c1143930flULIZJ3.LIZ()) != null && !Intrinsics.areEqual(strLIZ, "")) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            try {
                JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(strLIZ, JsonObject.class);
                Set<String> setKeySet = jsonObject.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                for (String str3 : setKeySet) {
                    String asString = jsonObject.get(str3).getAsString();
                    if (StringUtilsKt.isNonNullOrEmpty(str3) && StringUtilsKt.isNonNullOrEmpty(asString)) {
                        linkedHashMap2.put(str3, asString);
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.go.ent.ta.tas16", "str8ma", "java/lang/Throwable", ProfileManager.VERSION);
                C779860Ubl.LIZIZ("TaskPageAnchorHelper", "str2Map, e=" + th2);
            }
            linkedHashMap.putAll(linkedHashMap2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append('&');
            sb.append((String) entry.getKey());
            sb.append('=');
            sb.append((String) entry.getValue());
            strRelease = StringBuilderCache.release(sb);
        }
        callback.invoke(strRelease, jSONObject);
        return true;
    }
}
