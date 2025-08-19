package com.bytedance.ug.sdk.luckydog.task.tasktimer.executor;

import X.AbstractC20487214zL;
import X.AbstractC20490614zt;
import X.C20472114wu;
import X.C20484914yy;
import X.C20485414z3;
import X.C20486414zD;
import X.C20486514zE;
import X.C20486614zF;
import X.C20491114zy;
import X.InterfaceC20472414wx;
import X.InterfaceC20488114zU;
import X.RunnableC20486014z9;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt;
import com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.executor.NormalTimerTaskExecutor;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.LuckyCoinPendantView;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.LuckyCommonPendantView;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.TimerTaskPendantState;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS129S0201000_41;
import kotlin.jvm.internal.ALambdaS276S0300000_1;
import kotlin.jvm.internal.ALambdaS27S0401000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class NormalTimerTaskExecutor extends AbstractC20487214zL {
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public final AtomicInteger LIZJ = new AtomicInteger(1);
    public final ConcurrentHashMap<FrameLayout, AbstractC20490614zt> LIZLLL = new ConcurrentHashMap<>();
    public C20486614zF LJ;
    public final TransmitHandler LJFF;
    public RunnableC20486014z9 LJI;
    public C20485414z3 LJII;
    public IExecuteCallback LJIIIIZZ;
    public final ConcurrentHashMap<Integer, Pair<Integer, Long>> LJIIIZ;
    public final ConcurrentHashMap<String, String> LJIIJ;
    public final AtomicBoolean LJIIJJI;
    public final AtomicInteger LJIIL;
    public String LJIILIIL;
    public final AtomicBoolean LJIILJJIL;
    public final AtomicBoolean LJIILL;
    public final AtomicInteger LJIILLIIL;
    public final AtomicBoolean LJIIZILJ;

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final String getTaskType() {
        return "lucky_normal_timing_task";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean isUnique() {
        return true;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean needPersistence() {
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean stopOldWhenGlobalTaskIdConflict() {
        return true;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void stop() {
        LIZLLL();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void pause() {
        LuckyDogLogger.i("NormalTimerTaskExecutor", "pause");
    }

    public NormalTimerTaskExecutor() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NormalTimerTaskExecutor_<init>_mHandler");
        this.LJFF = transmitHandler;
        this.LJIIIZ = new ConcurrentHashMap<>();
        this.LJIIJ = new ConcurrentHashMap<>();
        this.LJIIJJI = new AtomicBoolean(false);
        this.LJIIL = new AtomicInteger(0);
        this.LJIILIIL = "";
        this.LJIILJJIL = new AtomicBoolean(false);
        this.LJIILL = new AtomicBoolean(false);
        this.LJIILLIIL = new AtomicInteger(0);
        this.LJIIZILJ = new AtomicBoolean(false);
    }

    public final void LIZLLL() {
        LuckyDogLogger.i("NormalTimerTaskExecutor", "finishTask call");
        this.LJI = null;
        this.LJIIIIZZ = null;
        C20484914yy c20484914yy = C20484914yy.B;
        synchronized (c20484914yy) {
            if (C20484914yy.f4153m.contains(this)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unRegisterTimerTask taskType = ");
                sb.append(getSelfActionModel().getTaskType());
                sb.append(" taskId = ");
                sb.append(getSelfActionModel().getGlobalTaskId());
                LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb));
                LJIIJJI();
                C20484914yy.a = false;
                c20484914yy.LJIJJ(this);
            }
        }
        C20486514zE.LIZJ.LJFF(2);
    }

    public final void LJIIJJI() {
        LuckyDogLogger.i("NormalTimerTaskExecutor", "hideAllTimerPendant");
        for (Map.Entry<FrameLayout, AbstractC20490614zt> entry : this.LIZLLL.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideAllTimerPendant root = ");
            sb.append(entry.getKey());
            sb.append(" view = ");
            sb.append(entry.getValue());
            LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
            LJI(entry.getKey());
        }
        this.LIZLLL.clear();
    }

    public final FrameLayout.LayoutParams LIZJ() {
        String strLJFF;
        List listSplit$default;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        C20486614zF c20486614zF = this.LJ;
        if (c20486614zF != null && (strLJFF = c20486614zF.LJFF()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJFF, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next()));
            }
            if (arrayList.size() == 4) {
                int i = 0;
                Integer num = (Integer) arrayList.get(0);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num2 = (Integer) arrayList.get(1);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num3 = (Integer) arrayList.get(2);
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                Integer num4 = (Integer) arrayList.get(3);
                if (num4 != null) {
                    iIntValue4 = num4.intValue();
                } else {
                    iIntValue4 = 0;
                }
                if (iIntValue != -1) {
                    layoutParams.gravity = 48;
                    iIntValue3 = 0;
                } else if (iIntValue3 != -1) {
                    layoutParams.gravity = 80;
                    iIntValue = 0;
                } else {
                    layoutParams.gravity = 48;
                    iIntValue = 0;
                    iIntValue3 = 0;
                }
                if (iIntValue4 != -1) {
                    layoutParams.gravity |= 3;
                    iIntValue2 = 0;
                    i = iIntValue4;
                } else if (iIntValue2 != -1) {
                    layoutParams.gravity |= 5;
                } else {
                    layoutParams.gravity |= 3;
                    iIntValue2 = 0;
                }
                Activity topActivity = LifecycleSDK.getTopActivity();
                layoutParams.setMargins((int) UIUtils.dip2Px(topActivity, i), (int) UIUtils.dip2Px(topActivity, iIntValue), (int) UIUtils.dip2Px(topActivity, iIntValue2), (int) UIUtils.dip2Px(topActivity, iIntValue3));
            }
        }
        return layoutParams;
    }

    public final void LJIILL() throws JSONException {
        this.LIZIZ.set(getSelfActionModel().LJII.optInt("total_report_count") - getSelfActionModel().LJII.optInt("remaining_report_count"));
        this.LIZJ.set(this.LIZIZ.get());
        String scenes = getSelfActionModel().LJII.optString("scenes");
        Intrinsics.checkExpressionValueIsNotNull(scenes, "scenes");
        if (scenes.length() == 0) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "scenes is null");
            getSelfActionModel().LJII.put("scenes", getSelfActionModel().getGlobalTaskId());
        }
        long jOptLong = getSelfActionModel().LJII.optLong("expire_time");
        if (jOptLong <= 0) {
            JSONObject jSONObject = getSelfActionModel().LJII;
            C20484914yy.B.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkExpressionValueIsNotNull(TimeZone.getDefault(), "TimeZone.getDefault()");
            AtomicLong atomicLong = C20484914yy.c;
            jSONObject.put("expire_time", (jCurrentTimeMillis - ((r1.getRawOffset() + jCurrentTimeMillis) % atomicLong.get())) + atomicLong.get());
            return;
        }
        getSelfActionModel().LJII.put("expire_time", jOptLong * 1000);
    }

    public static void LJIILJJIL(String str) {
        LuckyDogLogger.i("NormalTimerTaskExecutor", "timerFailToast call");
        Activity activityLJJI = C20484914yy.B.LJJI();
        if (activityLJJI == null) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "timerFailToast activity = null");
            return;
        }
        if (str == null) {
            str = "网络异常，请稍后重启任务";
        }
        ToastUtil.showToast(activityLJJI, str);
    }

    public final TimerTaskPendantState LJFF(int i) {
        if (LJII(i)) {
            return TimerTaskPendantState.FINISHED;
        }
        if (i == 0 && this.LIZIZ.get() == 0) {
            return TimerTaskPendantState.NOT_START;
        }
        return TimerTaskPendantState.COUNT_DOWN;
    }

    public final void LJI(FrameLayout frameLayout) {
        AbstractC20490614zt abstractC20490614zt;
        this.LJI = null;
        if (this.LIZLLL.get(frameLayout) != null && (abstractC20490614zt = this.LIZLLL.get(frameLayout)) != null) {
            abstractC20490614zt.setVisibility(8);
        }
        C20486514zE.LIZJ.LIZJ(2);
    }

    public final boolean LJII(int i) {
        int iOptInt = getSelfActionModel().LJII.optInt("report_interval");
        int iOptInt2 = getSelfActionModel().LJII.optInt("total_report_count");
        if (getSelfActionModel().LJII.optInt("remaining_report_count") != 0) {
            if (this.LIZIZ.get() >= iOptInt2 && i >= iOptInt2 * iOptInt) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void LJIILLIIL(String str) throws JSONException {
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateToken token = ");
            sb.append(str);
            LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
            getSelfActionModel().LIZLLL = str;
            getSelfActionModel().LJII.put("luckydog_task_token", str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.14z3] */
    public final void LJIIJ(FrameLayout frameLayout) {
        boolean z;
        String strOptString = getSelfActionModel().LJII.optString("scenes");
        Intrinsics.checkExpressionValueIsNotNull(strOptString, "selfActionModel.extraParams.optString(\"scenes\")");
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), getSelfActionModel().getGlobalTaskId())) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            LuckyDogLogger.d("NormalTimerTaskExecutor", "showTimerPendantForBridge 只监听前端相关页面销毁，不监听Native场景页面的销毁");
            return;
        }
        if (this.LJII == null) {
            Context context = frameLayout.getContext();
            if (!(context instanceof Activity)) {
                context = null;
            }
            final Activity activity = (Activity) context;
            if (activity != null) {
                LuckyDogLogger.i("NormalTimerTaskExecutor", "showTimerPendantForBridge is not native");
                this.LJII = new AppLifecycleCallback() { // from class: X.14z3
                    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
                    public final void onEnterActivityBackground(Activity activity2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showTimerPendantForBridge activity = ");
                        sb.append(activity2);
                        sb.append(" onEnterActivityBackground");
                        LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
                    public final void onEnterActivityForeground(Activity activity2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showTimerPendantForBridge activity = ");
                        sb.append(activity2);
                        sb.append(" onEnterActivityForeground");
                        LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
                    public final void onEnterBackground(Activity activity2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showTimerPendantForBridge activity = ");
                        sb.append(activity2);
                        sb.append(" onEnterBackground");
                        LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
                    public final void onEnterForeground(Activity activity2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showTimerPendantForBridge activity = ");
                        sb.append(activity2);
                        sb.append(" onEnterForeground");
                        LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
                    public final void onActivityDestroyed(Activity activity2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showTimerPendantForBridge activity = ");
                        sb.append(activity2);
                        sb.append(" onActivityDestroyed");
                        LuckyDogLogger.d("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
                        if (Intrinsics.areEqual(activity2, activity)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("showTimerPendantForBridge bridgeActivity = ");
                            sb2.append(activity);
                            sb2.append(" Destroyed stop task");
                            LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb2));
                            this.a.LIZLLL();
                            ActionTaskManager.INSTANCE.LJJIJL(this.a.getSelfActionModel().getGlobalTaskId());
                            C20484814yx.LJFF.LIZIZ(this.a.getSelfActionModel().getGlobalTaskId());
                        }
                        LifecycleSDK.unRegisterAppLifecycleCallback(this.a.LJII);
                        this.a.LJII = null;
                    }
                };
            } else {
                return;
            }
        }
        LifecycleSDK.registerAppLifecycleCallback(this.LJII);
    }

    public final boolean LIZ(IExecuteCallback iExecuteCallback) {
        long jOptLong = getSelfActionModel().LJII.optLong("expire_time") * 1000;
        if (jOptLong > 0 && jOptLong < C20484914yy.B.LJIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("abnormalParameter taskType = ");
            sb.append(getSelfActionModel().getTaskType());
            sb.append(" taskId = ");
            sb.append(getSelfActionModel().getGlobalTaskId());
            sb.append(" 任务过期，销毁任务");
            LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
            if (iExecuteCallback != null) {
                iExecuteCallback.onOpenResult(getSelfActionModel(), false, "task_expired", true);
            }
            LIZLLL();
            ActionTaskManager.INSTANCE.LJJIJL(getSelfActionModel().getGlobalTaskId());
            return true;
        }
        int iOptInt = getSelfActionModel().LJII.optInt("remaining_report_count", -1);
        int iOptInt2 = getSelfActionModel().LJII.optInt("total_report_count");
        int iOptInt3 = getSelfActionModel().LJII.optInt("report_interval");
        if (iOptInt > -1 && iOptInt2 > 0 && iOptInt2 >= iOptInt && iOptInt3 > 0) {
            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
            if (!luckyDogApiConfigManager.isTeenMode() && !luckyDogApiConfigManager.isBasicMode()) {
                return false;
            }
            LuckyDogLogger.i("NormalTimerTaskExecutor", "青少年/基础模式");
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("registerTimerTask remainingReportCount = ");
        sb2.append(iOptInt);
        sb2.append(" totalReportCount = ");
        sb2.append(iOptInt2);
        sb2.append(", reportInterval = ");
        sb2.append(iOptInt3);
        LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb2));
        LJIILJJIL("任务加载失败，请返回重试");
        if (iExecuteCallback != null) {
            iExecuteCallback.onOpenResult(getSelfActionModel(), false, "incorrect_countdown_task_parmas", true);
        }
        return true;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void beforeOpenTargetPage(ActionTaskModel actionTaskModel) {
        LuckyDogLogger.i("NormalTimerTaskExecutor", "beforeOpenTargetPage call");
        C20484914yy.B.getClass();
        C20484914yy.j.set(true);
        String targetPage = actionTaskModel.getTargetPage();
        int iOptInt = actionTaskModel.LJII.optInt("effect_interval", -1);
        Uri uriBuild = Uri.parse(targetPage);
        String str = "url";
        String queryParameter = uriBuild.getQueryParameter("url");
        if (queryParameter == null || queryParameter.length() == 0) {
            str = "surl";
            queryParameter = uriBuild.getQueryParameter("surl");
            if (queryParameter == null || queryParameter.length() == 0) {
                LuckyDogLogger.i("NormalTimerTaskExecutor", "beforeOpenTargetPage targetPage not have url and surl");
                return;
            }
        }
        Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
        builderBuildUpon.appendQueryParameter("task_id", actionTaskModel.getGlobalTaskId());
        if (iOptInt != -1) {
            builderBuildUpon.appendQueryParameter("timer_interval", String.valueOf(iOptInt));
        }
        if (uriBuild.isHierarchical()) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "removeQueryParameterSafely call");
            Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
            Intrinsics.checkExpressionValueIsNotNull(builderClearQuery, "this.buildUpon().clearQuery()");
            for (String str2 : uriBuild.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str2, str)) {
                    Iterator<String> it = uriBuild.getQueryParameters(str2).iterator();
                    while (it.hasNext()) {
                        builderClearQuery.appendQueryParameter(str2, it.next());
                    }
                }
            }
            uriBuild = builderClearQuery.build();
            Intrinsics.checkExpressionValueIsNotNull(uriBuild, "builder.build()");
        }
        String string = uriBuild.buildUpon().appendQueryParameter(str, builderBuildUpon.toString()).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "targetPageUri.buildUpon(…ri.toString()).toString()");
        actionTaskModel.LJ = string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beforeOpenTargetPage finished targetPage = ");
        sb.append(actionTaskModel.getTargetPage());
        sb.append(", target = ");
        sb.append(string);
        LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void resume(ActionTaskModel actionTaskModel, IExecuteCallback iExecuteCallback) throws JSONException {
        super.resume(actionTaskModel, iExecuteCallback);
        if (LIZ(iExecuteCallback)) {
            return;
        }
        if (iExecuteCallback != null) {
            this.LJIIIIZZ = iExecuteCallback;
        }
        LJIILL();
    }

    public final void LJIIIZ(TimerTaskPendantState timerTaskPendantState, int i) {
        Iterator<Map.Entry<FrameLayout, AbstractC20490614zt>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ(timerTaskPendantState, i, new ALambdaS129S0201000_41(this, timerTaskPendantState, i, 6), new ALambdaS129S0201000_41(this, timerTaskPendantState, i, 7));
        }
    }

    public final synchronized void LJIIL(InterfaceC20488114zU interfaceC20488114zU, ConcurrentHashMap<String, String> concurrentHashMap) {
        this.LJIIL.getAndAdd(1);
        if (this.LJIIL.get() == concurrentHashMap.size()) {
            this.LJIIL.set(0);
            if (this.LJIIJJI.get()) {
                interfaceC20488114zU.LIZ(this.LJIIJ);
            } else {
                interfaceC20488114zU.onFail();
            }
        }
    }

    public final boolean LJIIIIZZ(FrameLayout frameLayout, int i) {
        if (this.LIZLLL.get(frameLayout) == null) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "needReCreateView return true");
            return true;
        }
        int iIndexOfChild = frameLayout.indexOfChild(this.LIZLLL.get(frameLayout));
        if (i != -1 && iIndexOfChild != i - 1 && iIndexOfChild != i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needReCreateView return true, currIndex: ");
            sb.append(iIndexOfChild);
            sb.append(" viewIndex: ");
            sb.append(i);
            LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.14z2] */
    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void execute(ActionTaskModel actionTaskModel, IExecuteCallback iExecuteCallback) throws JSONException {
        boolean z;
        JSONObject jSONObject;
        super.execute(actionTaskModel, iExecuteCallback);
        LuckyDogLogger.i("NormalTimerTaskExecutor", "execute call");
        if (LIZ(iExecuteCallback)) {
            return;
        }
        String str = actionTaskModel.LJIILJJIL;
        if (str == null) {
            str = "";
        }
        this.LJIILIIL = str;
        this.LJIIIIZZ = iExecuteCallback;
        LJIILL();
        C20484914yy c20484914yy = C20484914yy.B;
        final ?? r2 = new InterfaceC20472414wx() { // from class: X.14z2
            @Override // X.InterfaceC20472414wx
            public final void LIZ(C20472314ww c20472314ww) throws JSONException {
                String strLIZJ;
                C20484914yy c20484914yy2 = C20484914yy.B;
                NormalTimerTaskExecutor normalTimerTaskExecutor = this.LIZ;
                synchronized (c20484914yy2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("registerTimerTask taskType = ");
                    sb.append(normalTimerTaskExecutor.getSelfActionModel().getTaskType());
                    sb.append(" taskId = ");
                    sb.append(normalTimerTaskExecutor.getSelfActionModel().getGlobalTaskId());
                    LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb));
                    Stack<AbstractC20487214zL> stack = C20484914yy.f4153m;
                    if (stack.search(normalTimerTaskExecutor) == -1) {
                        stack.push(normalTimerTaskExecutor);
                    } else {
                        stack.remove(normalTimerTaskExecutor);
                        stack.push(normalTimerTaskExecutor);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("registerTimerTask task is in use taskType = ");
                        sb2.append(normalTimerTaskExecutor.getSelfActionModel().getTaskType());
                        sb2.append(" taskId = ");
                        sb2.append(normalTimerTaskExecutor.getSelfActionModel().getGlobalTaskId());
                        LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb2));
                    }
                    C20484914yy.LJJIII(normalTimerTaskExecutor);
                    c20484914yy2.LJJIIJ();
                }
                C20484914yy.LJJIJIL(true);
                String globalTaskId = this.LIZ.getSelfActionModel().getGlobalTaskId();
                ConcurrentHashMap<String, String> concurrentHashMap = C20484914yy.o;
                String str2 = concurrentHashMap.get(globalTaskId);
                if (str2 != null && str2.length() != 0) {
                    NormalTimerTaskExecutor normalTimerTaskExecutor2 = this.LIZ;
                    normalTimerTaskExecutor2.LJIILLIIL(concurrentHashMap.get(normalTimerTaskExecutor2.getSelfActionModel().getGlobalTaskId()));
                } else {
                    NormalTimerTaskExecutor normalTimerTaskExecutor3 = this.LIZ;
                    if (c20472314ww != null) {
                        strLIZJ = c20472314ww.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    normalTimerTaskExecutor3.LJIILLIIL(strLIZJ);
                }
                C20486514zE.LIZJ.LJ(2);
                NormalTimerTaskExecutor normalTimerTaskExecutor4 = this.LIZ;
                IExecuteCallback iExecuteCallback2 = normalTimerTaskExecutor4.LJIIIIZZ;
                if (iExecuteCallback2 != null) {
                    iExecuteCallback2.onOpenResult(normalTimerTaskExecutor4.getSelfActionModel(), true, "", true);
                }
            }

            @Override // X.InterfaceC20472414wx
            public final void onFail(int i, String str2) {
                C20484914yy.B.getClass();
                C20484914yy.LJJIJIL(false);
                LuckyDogLogger.i("NormalTimerTaskExecutor", "request file stop");
                this.LIZ.getClass();
                NormalTimerTaskExecutor.LJIILJJIL("任务加载失败，请返回重试");
                NormalTimerTaskExecutor normalTimerTaskExecutor = this.LIZ;
                IExecuteCallback iExecuteCallback2 = normalTimerTaskExecutor.LJIIIIZZ;
                if (iExecuteCallback2 != null) {
                    iExecuteCallback2.onOpenResult(normalTimerTaskExecutor.getSelfActionModel(), false, "pendant_config_request_failed", true);
                }
            }
        };
        c20484914yy.getClass();
        String str2 = getSelfActionModel().LIZLLL;
        String str3 = getSelfActionModel().LJIILL;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                jSONObject = new JSONObject(str3);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tasktimer.TimerTaskManager", "fetchTimerPendant", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid JSON in reflowSchemaExtra: ");
                sb.append(str3);
                LuckyDogLogger.e("TimerTaskManager", StringBuilderCache.release(sb), e);
            }
        } else {
            jSONObject = null;
        }
        String strOptString = getSelfActionModel().LJII.optString("pendant_key");
        if (strOptString == null) {
            strOptString = "";
        }
        int iOptInt = getSelfActionModel().LJII.optInt("report_interval");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reportTimerTask taskType = ");
        sb2.append(str2);
        LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb2));
        C20472114wu.LIZ(str2, strOptString, iOptInt, jSONObject, new InterfaceC20472414wx() { // from class: X.14yz
            @Override // X.InterfaceC20472414wx
            public final void LIZ(C20472314ww c20472314ww) {
                C20486614zF c20486614zFLIZ;
                List<C523501uA> listLJIIJ;
                C20486614zF c20486614zFLIZ2;
                String globalTaskId;
                Integer numValueOf;
                ActionTaskModel selfActionModel;
                C20484914yy c20484914yy2 = C20484914yy.B;
                c20484914yy2.LJIJI();
                AbstractC20487214zL abstractC20487214zL = this;
                JSONObject jSONObjectLJJ = C20484914yy.LJJ();
                Iterator<String> itKeys = jSONObjectLJJ.keys();
                while (true) {
                    c20486614zFLIZ = null;
                    if (!itKeys.hasNext()) {
                        break;
                    }
                    String taskId = itKeys.next();
                    if (abstractC20487214zL != null && (selfActionModel = abstractC20487214zL.getSelfActionModel()) != null) {
                        globalTaskId = selfActionModel.getGlobalTaskId();
                    } else {
                        globalTaskId = null;
                    }
                    if (!(!Intrinsics.areEqual(taskId, globalTaskId))) {
                        String strOptString2 = jSONObjectLJJ.optString(taskId);
                        if (strOptString2 == null) {
                            strOptString2 = "";
                        }
                        C959830ayY c959830ayYLJIJJLI = C20484914yy.LJIJJLI(strOptString2);
                        if (c959830ayYLJIJJLI != null) {
                            if (c20484914yy2.LJIL() > c959830ayYLJIJJLI.LIZ()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getCacheProgress: task_id = ");
                                sb3.append(taskId);
                                sb3.append(" 过期了,将所有任务相关的数据全部清空");
                                LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb3));
                                c20484914yy2.LJJIIJZLJL(taskId);
                                c20484914yy2.LJIJJ(abstractC20487214zL);
                            }
                            ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
                            Intrinsics.checkExpressionValueIsNotNull(taskId, "taskId");
                            actionTaskManager.getClass();
                            BaseActionTaskExecutor baseActionTaskExecutorLJJIJLIJ = ActionTaskManager.LJJIJLIJ(taskId);
                            if ((baseActionTaskExecutorLJJIJLIJ instanceof AbstractC20487214zL) && baseActionTaskExecutorLJJIJLIJ != null) {
                                JSONObject jSONObject2 = baseActionTaskExecutorLJJIJLIJ.getSelfActionModel().LJII;
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.optInt("persistent_type"));
                                } else {
                                    numValueOf = null;
                                }
                                int iIntValue = numValueOf.intValue();
                                String globalTaskId2 = baseActionTaskExecutorLJJIJLIJ.getSelfActionModel().getGlobalTaskId();
                                ConcurrentHashMap<String, Integer> concurrentHashMap = C20484914yy.n;
                                if (!concurrentHashMap.contains(globalTaskId2) && iIntValue == 1) {
                                    concurrentHashMap.put(globalTaskId2, c959830ayYLJIJJLI.LIZJ());
                                    C20484914yy.o.put(globalTaskId2, c959830ayYLJIJJLI.LIZLLL());
                                }
                            } else {
                                C20484914yy.n.remove(taskId);
                                c20484914yy2.LJJIIJZLJL(taskId);
                                C20484914yy.o.remove(taskId);
                            }
                        }
                    }
                }
                C20484914yy c20484914yy3 = C20484914yy.B;
                if (c20472314ww != null && (c20486614zFLIZ2 = c20472314ww.LIZ()) != null) {
                    listLJIIJ = c20486614zFLIZ2.LJIIJ();
                } else {
                    listLJIIJ = null;
                }
                c20484914yy3.getClass();
                if (listLJIIJ != null) {
                    for (C523501uA c523501uA : listLJIIJ) {
                        int iLIZIZ = c523501uA.LIZIZ();
                        if (iLIZIZ != 0) {
                            if (iLIZIZ != 1) {
                                if (iLIZIZ != 2) {
                                    if (iLIZIZ == 3 && c523501uA.LIZJ() != null) {
                                        TimerTaskPendantState.FINISHED.setTipsContext(c523501uA.LIZJ());
                                    }
                                } else if (c523501uA.LIZJ() != null) {
                                    TimerTaskPendantState.PAUSE.setTipsContext(c523501uA.LIZJ());
                                }
                            } else if (c523501uA.LIZJ() != null) {
                                TimerTaskPendantState.COUNT_DOWN.setTipsContext(c523501uA.LIZJ());
                            }
                        } else if (c523501uA.LIZJ() != null) {
                            TimerTaskPendantState.NOT_START.setTipsContext(c523501uA.LIZJ());
                        }
                    }
                }
                AbstractC20487214zL abstractC20487214zL2 = this;
                if (c20472314ww != null) {
                    c20486614zFLIZ = c20472314ww.LIZ();
                }
                NormalTimerTaskExecutor normalTimerTaskExecutor = (NormalTimerTaskExecutor) abstractC20487214zL2;
                if (c20486614zFLIZ != null) {
                    normalTimerTaskExecutor.LJ = c20486614zFLIZ;
                    RunnableC20486014z9 runnableC20486014z9 = normalTimerTaskExecutor.LJI;
                    if (runnableC20486014z9 != null) {
                        LuckyDogLogger.i("NormalTimerTaskExecutor", "initPendant and show");
                        normalTimerTaskExecutor.LJFF.post(runnableC20486014z9);
                    }
                } else {
                    normalTimerTaskExecutor.getClass();
                }
                if (!C20484914yy.a) {
                    C20484914yy.a = true;
                    if (C20484914yy.q) {
                        C20484914yy.q = false;
                        C20484914yy.B.LIZIZ(C20484914yy.r, C20484914yy.s);
                    }
                }
                InterfaceC20472414wx interfaceC20472414wx = r2;
                if (interfaceC20472414wx != null) {
                    interfaceC20472414wx.LIZ(c20472314ww);
                }
            }

            @Override // X.InterfaceC20472414wx
            public final void onFail(int i, String str4) {
                InterfaceC20472414wx interfaceC20472414wx = r2;
                if (interfaceC20472414wx != null) {
                    interfaceC20472414wx.onFail(i, str4);
                }
                Activity topActivity = LifecycleSDK.getTopActivity();
                if (topActivity != null) {
                    ToastUtil.showToast(topActivity, "任务加载失败，请返回重试");
                }
                ActionTaskManager.INSTANCE.LJJIJL(getSelfActionModel().getGlobalTaskId());
            }
        }, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.14zJ, X.14zU] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.14z9] */
    public final void LJIILIIL(final FrameLayout frameLayout, final FrameLayout.LayoutParams layoutParams, final int i, final int i2) {
        String strLIZJ;
        if (this.LJIIZILJ.get()) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "挂件被用户关闭 下次任务触发之前不再展示");
            return;
        }
        if (this.LJ == null) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "pendant not init but show");
            this.LJI = new Runnable() { // from class: X.14z9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LuckyDogLogger.d("NormalTimerTaskExecutor", "pendant not init pending run");
                    this.a.LJIILIIL(frameLayout, layoutParams, i, i2);
                    this.a.LJI = null;
                }
            };
            return;
        }
        if (LJII(i2)) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "pendant is finished, releaseAllTimerPendant");
            return;
        }
        LuckyDogLogger.i("NormalTimerTaskExecutor", "showTimerPendant onCall");
        final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        C20486614zF c20486614zF = this.LJ;
        String strLIZLLL = null;
        if (c20486614zF != null) {
            strLIZJ = c20486614zF.LIZJ();
        } else {
            strLIZJ = null;
        }
        concurrentHashMap.put("iconUrlComplete", strLIZJ);
        C20486614zF c20486614zF2 = this.LJ;
        if (c20486614zF2 != null) {
            strLIZLLL = c20486614zF2.LIZLLL();
        }
        concurrentHashMap.put("iconUrlDoing", strLIZLLL);
        final ?? r12 = new InterfaceC20488114zU() { // from class: X.14zJ
            @Override // X.InterfaceC20488114zU
            public final void onFail() {
                LuckyDogLogger.d("NormalTimerTaskExecutor", "showTimerPendant fetchIconImage fail");
                if (C20475914xW.LIZIZ.get()) {
                    LuckyDogLogger.i("NormalTimerTaskExecutor", "showTimerPendant is daoliang, so return");
                } else {
                    this.LIZ.LIZIZ(frameLayout, layoutParams, i, i2, null);
                }
            }

            @Override // X.InterfaceC20488114zU
            public final void LIZ(ConcurrentHashMap<String, String> concurrentHashMap2) {
                if (C20475914xW.LIZIZ.get()) {
                    LuckyDogLogger.i("NormalTimerTaskExecutor", "showTimerPendant is daoliang, so return");
                } else {
                    this.LIZ.LIZIZ(frameLayout, layoutParams, i, i2, concurrentHashMap2);
                }
            }
        };
        for (final Map.Entry entry : concurrentHashMap.entrySet()) {
            if (TextUtils.isEmpty((CharSequence) entry.getValue())) {
                LJIIL(r12, concurrentHashMap);
            } else {
                ImagePreloadManager.getInstance().fetchImage((String) entry.getValue(), true, new ImagePreloadManager.Callback() { // from class: X.14zM
                    @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                    public final void onError() {
                        this.LJIIL(r12, concurrentHashMap);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                    public final void onSuccess(String str) {
                        if (str != null && str.length() != 0) {
                            this.LJIIJJI.set(true);
                            this.LJIIJ.put(entry.getKey(), str);
                        }
                        this.LJIIL(r12, concurrentHashMap);
                    }
                });
            }
        }
    }

    public final synchronized void LIZIZ(FrameLayout frameLayout, FrameLayout.LayoutParams layoutParams, int i, int i2, ConcurrentHashMap<String, String> concurrentHashMap) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2;
        FrameLayout.LayoutParams layoutParamsLIZJ = layoutParams;
        synchronized (this) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "addPendantView onCall");
            if (concurrentHashMap == null) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2 = null;
            } else {
                String str = concurrentHashMap.get("iconUrlComplete");
                if (str == null) {
                    str = "";
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                String str2 = concurrentHashMap.get("iconUrlDoing");
                if (str2 == null) {
                    str2 = "";
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str2);
            }
            C20486514zE c20486514zE = C20486514zE.LIZJ;
            if (!c20486514zE.LIZ(2)) {
                if (!this.LJIILJJIL.get()) {
                    this.LJIILJJIL.set(true);
                    C20486414zD.LIZIZ(getSelfActionModel(), "exclude_by_crossover");
                }
                return;
            }
            c20486514zE.LIZLLL(2);
            LJIIJ(frameLayout);
            if (layoutParamsLIZJ == null) {
                layoutParamsLIZJ = LIZJ();
            }
            LuckyDogLogger.i("NormalTimerTaskExecutor", "addPendantView inner");
            if (this.LIZLLL.get(frameLayout) != null && !LJIIIIZZ(frameLayout, i)) {
                LuckyDogLogger.i("NormalTimerTaskExecutor", "addView views[root] != null且不需要重新绘制挂件");
                UIExtKt.ensureMainThread(new ALambdaS276S0300000_1(this, frameLayout, layoutParamsLIZJ, 4));
            } else {
                int iOptInt = getSelfActionModel().LJII.optInt("total_report_count");
                int iOptInt2 = getSelfActionModel().LJII.optInt("report_interval");
                int iOptInt3 = getSelfActionModel().LJII.optInt("reward_amount");
                String pendantType = getSelfActionModel().LJII.optString("pendant_type");
                C20486614zF c20486614zF = this.LJ;
                Intrinsics.checkExpressionValueIsNotNull(pendantType, "pendantType");
                AbstractC20490614zt abstractC20490614ztLJ = LJ(iOptInt2 * iOptInt, i2, c20486614zF, layoutParamsLIZJ, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2, iOptInt3, pendantType);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addPendantView create new view = ");
                sb.append(abstractC20490614ztLJ);
                LuckyDogLogger.i("NormalTimerTaskExecutor", StringBuilderCache.release(sb));
                if (abstractC20490614ztLJ != null) {
                    abstractC20490614ztLJ.a = new NormalTimerTaskExecutor$addPendantView$2(this, frameLayout);
                }
                LuckyDogLogger.d("NormalTimerTaskExecutor", "addPendantView add new view");
                UIExtKt.ensureMainThread(new ALambdaS27S0401000_41(this, abstractC20490614ztLJ, frameLayout, i, layoutParamsLIZJ, 3));
                if (abstractC20490614ztLJ != null) {
                    this.LIZLLL.put(frameLayout, abstractC20490614ztLJ);
                }
                LuckyDogLogger.i("NormalTimerTaskExecutor", "addPendantView add success");
            }
            LJIIIZ(LJFF(i2), i2);
            if (!this.LJIILJJIL.get()) {
                this.LJIILJJIL.set(true);
                try {
                    C20486414zD.LIZJ(getSelfActionModel(), "luckydog_countdown_pendant_show_success", null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.LuckyTimerTaskEvent", "luckyDogCountdownPendantShowSuccessEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyTimerTaskEvent", ExtsKt.LIZ("luckyDogCountdownPendantShowSuccessEvent", th.getLocalizedMessage()), th);
                }
            }
        }
    }

    public final AbstractC20490614zt LJ(int i, int i2, C20486614zF c20486614zF, FrameLayout.LayoutParams layoutParams, Bitmap bitmap, Bitmap bitmap2, int i3, String str) {
        if (c20486614zF == null) {
            return null;
        }
        Activity topActivity = LifecycleSDK.getTopActivity();
        if (topActivity == null) {
            LuckyDogLogger.i("NormalTimerTaskExecutor", "getPendantView() activity == null");
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1354814997) {
            if (iHashCode == 951530617 && str.equals(MiPushMessage.KEY_CONTENT)) {
                return new LuckyCoinPendantView(topActivity, new C20491114zy(i, i2, i3, LJFF(i2), c20486614zF, bitmap, bitmap2, getSelfActionModel()));
            }
        } else if (str.equals("common")) {
            return new LuckyCommonPendantView(topActivity, new C20491114zy(i, i2, i3, LJFF(i2), c20486614zF, bitmap, bitmap2, getSelfActionModel()), layoutParams);
        }
        return new LuckyCommonPendantView(topActivity, new C20491114zy(i, i2, i3, LJFF(i2), c20486614zF, bitmap, bitmap2, getSelfActionModel()), layoutParams);
    }
}
