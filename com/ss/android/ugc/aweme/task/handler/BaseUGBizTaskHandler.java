package com.ss.android.ugc.aweme.task.handler;

import X.C1103920eix;
import X.C1104680ekB;
import X.C1104750ekI;
import X.C1104770ekK;
import X.C1104860ekT;
import X.C1104920ekZ;
import X.C1104930eka;
import X.C1105170eky;
import X.InterfaceC1103990ej4;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.handler.BaseUGBizTaskHandler;
import com.ss.android.ugc.aweme.task.request.RefreshTaskApi;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.awemepushapi.IRewardInnerPushService;
import com.ss.android.ugc.push.permission_dialog.pushnotification.RewardInnerPushServiceImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS153S1200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public abstract class BaseUGBizTaskHandler<T> implements InterfaceC1103990ej4 {
    public final String FIRST_START_TASK_TIME_KEY;
    public final String HAS_SHOWN_LOGIN_PANEL_TIMES;
    public final String KEVA_NAME;
    public final String PROVIDE_TASK_CACHE_KEY;
    public final int STATE_FINISH;
    public final int STATE_IDLE;
    public final String STATE_KEY;
    public final int STATE_NONE;
    public final int STATE_RUNNING;
    public final int STATE_SUBMITTED;
    public final String TAG;
    public T mBizExtraData;
    public final Lazy mGson$delegate;
    public volatile boolean mHasLoadCache;
    public int mHasShownLoginPanelTimes;
    public final Keva mKeva;
    public final Object mLodeCacheLock;
    public C1104920ekZ mProvideTask;
    public volatile int mTaskState;
    public final Object mTaskStateLock;
    public TeenModeStatusListener mTeenModeChangeListener;
    public final String taskType;

    @Override // X.InterfaceC1103990ej4
    public void init() {
    }

    public abstract boolean isBizExtraDataUpdate(T t2, T t3);

    public abstract void onBizExtraDataUpdate(T t2);

    public abstract T parseBizExtraData(String str);

    public final T getMBizExtraData() {
        return this.mBizExtraData;
    }

    public final Keva getMKeva() {
        return this.mKeva;
    }

    public final C1104920ekZ getMProvideTask() {
        return this.mProvideTask;
    }

    public final int getMTaskState() {
        return this.mTaskState;
    }

    public final Object getMTaskStateLock() {
        return this.mTaskStateLock;
    }

    public final int getSTATE_FINISH() {
        return this.STATE_FINISH;
    }

    public final int getSTATE_IDLE() {
        return this.STATE_IDLE;
    }

    public final int getSTATE_NONE() {
        return this.STATE_NONE;
    }

    public final int getSTATE_RUNNING() {
        return this.STATE_RUNNING;
    }

    public final int getSTATE_SUBMITTED() {
        return this.STATE_SUBMITTED;
    }

    public final String getTAG() {
        return this.TAG;
    }

    private final void startObserverJsEventForRefreshTask() {
        EventCenter.registerJsEventSubscriber("ugNumeratorTaskDone", new JsEventSubscriber(this) { // from class: X.0ekr
            public final /* synthetic */ BaseUGBizTaskHandler<T> a;

            {
                this.a = this;
            }

            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "ugNumeratorTaskDone")) {
                    XReadableMap params = jsEvent.getParams();
                    String string2 = null;
                    if (params != null) {
                        string = params.getString("code");
                    } else {
                        string = null;
                    }
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null) {
                        string2 = params2.getString("taskId");
                    }
                    String tag = this.a.getTAG();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive js event, code: ");
                    sb.append(string);
                    sb.append(", taskId: ");
                    sb.append(string2);
                    ALog.i(tag, StringBuilderCache.release(sb));
                    RefreshTaskApi.LIZ("lottery");
                }
            }
        });
    }

    public final void doParamInvalid() {
        setTaskState$default(this, this.STATE_NONE, false, 2, null);
        this.mKeva.clear();
        this.mProvideTask = null;
    }

    public final Gson getMGson() {
        return (Gson) this.mGson$delegate.getValue();
    }

    private final void addTeenModeChangeListener() {
        if (this.mTeenModeChangeListener == null) {
            this.mTeenModeChangeListener = new TeenModeStatusListener(this) { // from class: X.0ekR
                public final /* synthetic */ BaseUGBizTaskHandler<T> a;

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onReceiveServerStatus(boolean z) {
                }

                {
                    this.a = this;
                }

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onTeenModeStatusChange(boolean z) throws JSONException {
                    if (!z && AccountProxyService.userService().isLogin()) {
                        ALog.i(this.a.getTAG(), "exit teen mode, upload task now");
                        this.a.doTaskFinishAction();
                    }
                }
            };
        }
        TeenModeStatusListener teenModeStatusListener = this.mTeenModeChangeListener;
        if (teenModeStatusListener != null) {
            ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(TeenModeServiceProxy.INSTANCE, teenModeStatusListener, false, 2, null);
        }
    }

    private final long getCurrentTime() {
        ISpecActUtil iSpecActUtilLIZIZ = SpecActUtilImpl.LIZIZ();
        if (iSpecActUtilLIZIZ != null) {
            return iSpecActUtilLIZIZ.getServerTime();
        }
        return System.currentTimeMillis() / 1000;
    }

    private final boolean isTeenMode() {
        if (!TeenModeServiceProxy.INSTANCE.isTeenModeON() && !AccountProxyService.userService().getCurUser().isMinorMode()) {
            return false;
        }
        return true;
    }

    public final void markHasShownOnce() {
        this.mHasShownLoginPanelTimes++;
        this.mKeva.storeInt(getFreqStoreKey(), this.mHasShownLoginPanelTimes);
    }

    private final String getFreqStoreKey() {
        String strLJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        C1104920ekZ c1104920ekZ = this.mProvideTask;
        if (c1104920ekZ == null || (strLJIIIIZZ = c1104920ekZ.LJIIIIZZ()) == null) {
            strLJIIIIZZ = "default";
        }
        sb.append(strLJIIIIZZ);
        sb.append('_');
        sb.append(this.HAS_SHOWN_LOGIN_PANEL_TIMES);
        return StringBuilderCache.release(sb);
    }

    private final void storeCache() {
        try {
            this.mKeva.storeString(this.PROVIDE_TASK_CACHE_KEY, getMGson().toJson(this.mProvideTask));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.bas31", "sto1ca", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e(this.TAG, "Exception when store cache " + e);
        }
    }

    private final void uploadTask() {
        String strLJIIJ;
        synchronized (this.mTaskStateLock) {
            if (this.mTaskState != this.STATE_FINISH) {
                ALog.i(this.TAG, "task no finish ,can't submit now");
                return;
            }
            ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
            if (iTaskServiceLJJII != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1104920ekZ c1104920ekZ = this.mProvideTask;
                if (c1104920ekZ != null) {
                    strLJIIJ = c1104920ekZ.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                linkedHashMap.put("token", strLJIIJ);
                iTaskServiceLJJII.LJJIFFI(linkedHashMap, new IUploadCallback(this) { // from class: X.0eje
                    public final /* synthetic */ BaseUGBizTaskHandler<T> LIZ;

                    {
                        this.LIZ = this;
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                    public final void LIZ(Integer num, List list, List list2, boolean z) {
                        String str;
                        String tag = this.LIZ.getTAG();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("task submit ");
                        if (z) {
                            str = "success";
                        } else {
                            str = "fail";
                        }
                        sb.append(str);
                        ALog.i(tag, StringBuilderCache.release(sb));
                        if (z && list2 != null && !list2.isEmpty()) {
                            C1105170eky c1105170eky = (C1105170eky) list2.get(0);
                            String strLIZLLL = c1105170eky.LIZLLL();
                            ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
                            ALambdaS153S1200000_25 aLambdaS153S1200000_25 = new ALambdaS153S1200000_25(strLIZLLL, (String) this.LIZ, (BaseUGBizTaskHandler<Object>) c1105170eky, (C1105170eky) 10);
                            threadPoolUtils.getClass();
                            ThreadPoolUtils.LJ(aLambdaS153S1200000_25);
                        }
                        this.LIZ.afterTaskFinished();
                        RefreshTaskApi.LIZ("do_action");
                    }

                    @Override // com.ss.android.ugc.aweme.task.core.api.IUploadCallback
                    public final void uploadTaskResult2(boolean z, List<String> list, List<C1105170eky> list2, Integer num, String str) {
                        IUploadCallback.DefaultImpls.uploadTaskResult2(this, z, list, list2, num, str);
                    }
                }, "https://activity-ag.awemeughun.com", "/aweme/ug/task/do_action");
            }
        }
    }

    public void afterTaskFinished() {
        setTaskState$default(this, this.STATE_SUBMITTED, false, 2, null);
        TeenModeStatusListener teenModeStatusListener = this.mTeenModeChangeListener;
        if (teenModeStatusListener != null) {
            TeenModeServiceProxy.INSTANCE.removeTeenModeStatusListener(teenModeStatusListener);
        }
        this.mTeenModeChangeListener = null;
        this.mProvideTask = null;
        this.mBizExtraData = null;
        this.mKeva.clear();
        ALog.i(this.TAG, "cache clear finish");
    }

    public T getBizExtraData() {
        T t2;
        synchronized (this.mLodeCacheLock) {
            t2 = null;
            if (this.mHasLoadCache) {
                if (isTaskValid() && !isTeenMode()) {
                    t2 = this.mBizExtraData;
                }
            } else {
                loadCache();
                if (isTaskValid() && !isTeenMode()) {
                    t2 = this.mBizExtraData;
                }
            }
        }
        return t2;
    }

    public boolean isTaskFreqValid() {
        int iLJ;
        boolean z;
        C1104930eka c1104930ekaLJ;
        int i = this.mHasShownLoginPanelTimes;
        C1104920ekZ c1104920ekZ = this.mProvideTask;
        if (c1104920ekZ != null && (c1104930ekaLJ = c1104920ekZ.LJ()) != null) {
            iLJ = c1104930ekaLJ.LJ();
        } else {
            iLJ = 3;
        }
        if (i < iLJ) {
            z = true;
        } else {
            z = false;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is freq valid ");
        sb.append(z);
        sb.append(", has show ");
        sb.append(this.mHasShownLoginPanelTimes);
        ALog.i(str, StringBuilderCache.release(sb));
        return z;
    }

    public final boolean isTaskValid() {
        boolean z;
        if (this.mProvideTask != null && isTaskTimeValid() && isTaskFreqValid()) {
            z = true;
        } else {
            z = false;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is task valid ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        return z;
    }

    public final void parseBizExtraData() {
        String strLIZIZ;
        try {
            C1104920ekZ c1104920ekZ = this.mProvideTask;
            if (c1104920ekZ != null) {
                strLIZIZ = c1104920ekZ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strLIZIZ)) {
                T bizExtraData = parseBizExtraData(strLIZIZ);
                if (isBizExtraDataUpdate(this.mBizExtraData, bizExtraData)) {
                    this.mBizExtraData = bizExtraData;
                    ALog.i(this.TAG, "extra data update");
                    onBizExtraDataUpdate(bizExtraData);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.bas31", "pabizexd", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e(this.TAG, "Exception when parse login data " + e);
        }
    }

    public final void setFirstStartTaskTime() throws JSONException {
        String strLJIIIIZZ;
        C1104860ekT c1104860ekTLIZ;
        long jLIZJ = 0;
        if (this.mKeva.getLong(this.FIRST_START_TASK_TIME_KEY, 0L) != 0) {
            return;
        }
        this.mKeva.storeLong(this.FIRST_START_TASK_TIME_KEY, getCurrentTime());
        C1104920ekZ c1104920ekZ = this.mProvideTask;
        if (c1104920ekZ == null || (strLJIIIIZZ = c1104920ekZ.LJIIIIZZ()) == null) {
            strLJIIIIZZ = "";
        }
        long currentTime = getCurrentTime();
        C1104920ekZ c1104920ekZ2 = this.mProvideTask;
        if (c1104920ekZ2 != null && (c1104860ekTLIZ = c1104920ekZ2.LIZ()) != null) {
            jLIZJ = c1104860ekTLIZ.LIZJ();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "start");
        jSONObject.put("taskId", strLJIIIIZZ);
        jSONObject.put("firstStartTime", currentTime);
        jSONObject.put("duration", jLIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_login_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "mobTaskStart", "(Ljava/lang/String;JJ)V", "0");
    }

    private final void loadCache() {
        synchronized (this.mLodeCacheLock) {
            if (this.mHasLoadCache) {
                ALog.i(this.TAG, "has load cache");
                return;
            }
            try {
                try {
                    String string = this.mKeva.getString(this.PROVIDE_TASK_CACHE_KEY, "");
                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(string)) {
                        this.mProvideTask = (C1104920ekZ) getMGson().fromJson(string, C1104920ekZ.class);
                        parseBizExtraData();
                    }
                    this.mHasShownLoginPanelTimes = this.mKeva.getInt(getFreqStoreKey(), 0);
                    setTaskState$default(this, this.mKeva.getInt(this.STATE_KEY, this.STATE_IDLE), false, 2, null);
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load cache success ");
                    sb.append(this.mTaskState);
                    ALog.i(str, StringBuilderCache.release(sb));
                    if (this.mTaskState == this.STATE_FINISH) {
                        ALog.i(this.TAG, "task state is finish, try submit");
                        notifyTaskFinish(null);
                    } else {
                        tryStartTask();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.bas31", "loca", "java/lang/Exception", ProfileManager.VERSION);
                    String str2 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Exception when load data cache ");
                    sb2.append(e);
                    ALog.e(str2, StringBuilderCache.release(sb2));
                }
            } finally {
                this.mHasLoadCache = true;
            }
        }
    }

    private final void openSchema() {
        Application application;
        C1104680ekB c1104680ekBLJI;
        C1104920ekZ c1104920ekZ = this.mProvideTask;
        String strLIZJ = null;
        if (c1104920ekZ != null && (c1104680ekBLJI = c1104920ekZ.LJI()) != null) {
            strLIZJ = c1104680ekBLJI.LIZJ();
        }
        try {
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            if (loaderUtil.isNotNullOrEmpty(strLIZJ)) {
                final String strOptString = new JSONObject(strLIZJ).optString("f_mole_schema", "");
                if (loaderUtil.isNotNullOrEmpty(strOptString)) {
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open schema ");
                    sb.append(strOptString);
                    ALog.i(str, StringBuilderCache.release(sb));
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (Intrinsics.areEqual(topActivity, ActivityStack.getMainActivity())) {
                        SmartRouter.buildRoute(topActivity, strOptString).open();
                        return;
                    }
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks(this) { // from class: X.0ejf
                            public final /* synthetic */ BaseUGBizTaskHandler<T> a;

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityDestroyed(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityPaused(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                Intrinsics.checkNotNullParameter(outState, "outState");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityStarted(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityStopped(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityResumed(Activity activity) {
                                Application application2;
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                if (Intrinsics.areEqual(activity, ActivityStack.getMainActivity())) {
                                    ALog.i(this.a.getTAG(), "is main activity, try show dialog");
                                    SmartRouter.buildRoute(activity, strOptString).open();
                                    Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                                    if ((applicationContext2 instanceof Application) && (application2 = (Application) applicationContext2) != null) {
                                        application2.unregisterActivityLifecycleCallbacks(this);
                                    }
                                }
                            }

                            {
                                this.a = this;
                            }
                        });
                        return;
                    }
                    return;
                }
                ALog.i(this.TAG, "schema is null or empty");
                return;
            }
            ALog.i(this.TAG, "schema is null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.bas31", "opsc", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception when open schema ");
            sb2.append(e);
            ALog.e(str2, StringBuilderCache.release(sb2));
        }
    }

    public final void doTaskFinishAction() throws JSONException {
        String strLJIIIIZZ;
        C1104680ekB c1104680ekBLJI;
        C1104920ekZ c1104920ekZ;
        C1104680ekB c1104680ekBLJI2;
        C1104680ekB c1104680ekBLJI3;
        C1104920ekZ c1104920ekZ2;
        C1104680ekB c1104680ekBLJI4;
        ALog.i(this.TAG, "task finish");
        C1104920ekZ c1104920ekZ3 = this.mProvideTask;
        if (c1104920ekZ3 == null || (strLJIIIIZZ = c1104920ekZ3.LJIIIIZZ()) == null) {
            strLJIIIIZZ = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "finish");
        jSONObject.put("taskId", strLJIIIIZZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_login_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "mobTaskFinish", "(Ljava/lang/String;)V", "0");
        C1104920ekZ c1104920ekZ4 = this.mProvideTask;
        if (c1104920ekZ4 != null && (c1104680ekBLJI3 = c1104920ekZ4.LJI()) != null && c1104680ekBLJI3.LIZIZ() == 1 && (c1104920ekZ2 = this.mProvideTask) != null && (c1104680ekBLJI4 = c1104920ekZ2.LJI()) != null && c1104680ekBLJI4.LIZLLL() == 0) {
            uploadTask();
            return;
        }
        C1104920ekZ c1104920ekZ5 = this.mProvideTask;
        if (c1104920ekZ5 != null && (c1104680ekBLJI = c1104920ekZ5.LJI()) != null && c1104680ekBLJI.LIZIZ() == 2 && (c1104920ekZ = this.mProvideTask) != null && (c1104680ekBLJI2 = c1104920ekZ.LJI()) != null && c1104680ekBLJI2.LIZLLL() == 1) {
            openSchema();
            afterTaskFinished();
        } else {
            afterTaskFinished();
        }
    }

    public boolean isTaskTimeValid() {
        Long lValueOf;
        C1104860ekT c1104860ekTLIZ;
        C1104860ekT c1104860ekTLIZ2;
        C1104920ekZ c1104920ekZ;
        long currentTime;
        C1104860ekT c1104860ekTLIZ3;
        C1104860ekT c1104860ekTLIZ4;
        C1104860ekT c1104860ekTLIZ5;
        C1104860ekT c1104860ekTLIZ6;
        C1104920ekZ c1104920ekZ2 = this.mProvideTask;
        Long lValueOf2 = null;
        if (c1104920ekZ2 != null && (c1104860ekTLIZ6 = c1104920ekZ2.LIZ()) != null) {
            lValueOf = Long.valueOf(c1104860ekTLIZ6.LIZ());
        } else {
            lValueOf = null;
        }
        long jLIZJ = 0;
        boolean z = true;
        if (lValueOf == null || ((c1104920ekZ = this.mProvideTask) != null && (c1104860ekTLIZ5 = c1104920ekZ.LIZ()) != null && c1104860ekTLIZ5.LIZ() == 0)) {
            long j = this.mKeva.getLong(this.FIRST_START_TASK_TIME_KEY, getCurrentTime());
            long currentTime2 = getCurrentTime();
            C1104920ekZ c1104920ekZ3 = this.mProvideTask;
            if (c1104920ekZ3 != null && (c1104860ekTLIZ2 = c1104920ekZ3.LIZ()) != null) {
                jLIZJ = c1104860ekTLIZ2.LIZJ();
            }
            if (currentTime2 > jLIZJ + j) {
                z = false;
            }
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current time ");
            sb.append(getCurrentTime());
            sb.append(" first launch time ");
            sb.append(j);
            sb.append(" relative duration ");
            C1104920ekZ c1104920ekZ4 = this.mProvideTask;
            if (c1104920ekZ4 != null && (c1104860ekTLIZ = c1104920ekZ4.LIZ()) != null) {
                lValueOf2 = Long.valueOf(c1104860ekTLIZ.LIZJ());
            }
            sb.append(lValueOf2);
            sb.append(" is time valid ");
            sb.append(z);
            ALog.i(str, StringBuilderCache.release(sb));
            return z;
        }
        long currentTime3 = getCurrentTime();
        C1104920ekZ c1104920ekZ5 = this.mProvideTask;
        if (c1104920ekZ5 != null && (c1104860ekTLIZ4 = c1104920ekZ5.LIZ()) != null) {
            currentTime = c1104860ekTLIZ4.LIZ();
        } else {
            currentTime = getCurrentTime();
        }
        if (currentTime3 > currentTime) {
            z = false;
        }
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("use abs time ,current time ");
        sb2.append(currentTime3);
        sb2.append(" abs time ");
        C1104920ekZ c1104920ekZ6 = this.mProvideTask;
        if (c1104920ekZ6 != null && (c1104860ekTLIZ3 = c1104920ekZ6.LIZ()) != null) {
            lValueOf2 = Long.valueOf(c1104860ekTLIZ3.LIZ());
        }
        sb2.append(lValueOf2);
        sb2.append(",is valid ");
        sb2.append(z);
        ALog.i(str2, StringBuilderCache.release(sb2));
        return z;
    }

    public void tryStartTask() throws JSONException {
        String strLJIIIIZZ;
        C1104860ekT c1104860ekTLIZ;
        String strLJIIIIZZ2;
        if (isTaskValid()) {
            setFirstStartTaskTime();
            synchronized (this.mTaskStateLock) {
                strLJIIIIZZ2 = null;
                if (this.mTaskState == this.STATE_IDLE || this.mTaskState == this.STATE_NONE) {
                    setTaskState$default(this, this.STATE_RUNNING, false, 2, null);
                }
            }
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start task ");
            C1104920ekZ c1104920ekZ = this.mProvideTask;
            if (c1104920ekZ != null) {
                strLJIIIIZZ2 = c1104920ekZ.LJIIIIZZ();
            }
            sb.append(strLJIIIIZZ2);
            ALog.i(str, StringBuilderCache.release(sb));
            return;
        }
        ALog.i(this.TAG, "task is not valid");
        C1104920ekZ c1104920ekZ2 = this.mProvideTask;
        if (c1104920ekZ2 == null || (strLJIIIIZZ = c1104920ekZ2.LJIIIIZZ()) == null) {
            strLJIIIIZZ = "";
        }
        long jLIZJ = 0;
        long j = this.mKeva.getLong(this.FIRST_START_TASK_TIME_KEY, 0L);
        C1104920ekZ c1104920ekZ3 = this.mProvideTask;
        if (c1104920ekZ3 != null && (c1104860ekTLIZ = c1104920ekZ3.LIZ()) != null) {
            jLIZJ = c1104860ekTLIZ.LIZJ();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "expired");
        jSONObject.put("taskId", strLJIIIIZZ);
        jSONObject.put("firstStartTime", j);
        jSONObject.put("duration", jLIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_login_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "mobTaskExpired", "(Ljava/lang/String;JJ)V", "0");
    }

    public final void setMBizExtraData(T t2) {
        this.mBizExtraData = t2;
    }

    public final void setMProvideTask(C1104920ekZ c1104920ekZ) {
        this.mProvideTask = c1104920ekZ;
    }

    public final void setMTaskState(int i) {
        this.mTaskState = i;
    }

    @Override // X.InterfaceC1103990ej4
    public void handleCoinTask(C1104920ekZ coinTask) {
        Intrinsics.checkNotNullParameter(coinTask, "coinTask");
    }

    public final void showInnerPushPopup(C1105170eky c1105170eky) {
        if (c1105170eky == null) {
            ALog.w(this.TAG, "popup data is null");
            return;
        }
        ALog.i(this.TAG, "show inner reward push");
        IRewardInnerPushService iRewardInnerPushServiceLIZ = RewardInnerPushServiceImpl.LIZ();
        if (iRewardInnerPushServiceLIZ != null) {
            iRewardInnerPushServiceLIZ.showPushNotification(c1105170eky, "login", null);
        }
    }

    public void notifyTaskFinish(Map<Object, ? extends Object> map) {
        synchronized (this.mTaskStateLock) {
            setTaskState$default(this, this.STATE_FINISH, false, 2, null);
            if (!isTeenMode()) {
                doTaskFinishAction();
            } else {
                ALog.i(this.TAG, "is teen mode ,add teen mode change listener");
                addTeenModeChangeListener();
            }
        }
    }

    public BaseUGBizTaskHandler(String taskType) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        this.taskType = taskType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UGBizTaskHandler_");
        sb.append(taskType);
        this.TAG = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(taskType);
        sb2.append("_task_handler_key");
        String strRelease = StringBuilderCache.release(sb2);
        this.KEVA_NAME = strRelease;
        this.PROVIDE_TASK_CACHE_KEY = "provide_task_cache_key";
        this.FIRST_START_TASK_TIME_KEY = "first_start_time";
        this.HAS_SHOWN_LOGIN_PANEL_TIMES = "has_show_panel_tims";
        this.STATE_KEY = "task_state";
        this.STATE_IDLE = 1;
        this.STATE_RUNNING = 2;
        this.STATE_FINISH = 3;
        this.STATE_SUBMITTED = 4;
        this.mGson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(512));
        this.mKeva = Keva.getRepo(strRelease);
        this.mTaskState = this.STATE_NONE;
        this.mTaskStateLock = new Object();
        this.mLodeCacheLock = new Object();
        loadCache();
        startObserverJsEventForRefreshTask();
    }

    public void parseParams(C1103920eix params) throws JSONException {
        List<C1104920ekZ> listLJ;
        T next;
        Intrinsics.checkNotNullParameter(params, "params");
        Object objLJII = params.LJII();
        boolean z = true;
        if (objLJII != null) {
            if (objLJII instanceof List) {
                for (Object obj : (List) objLJII) {
                    if (obj instanceof C1104770ekK) {
                        C1104750ekI c1104750ekILIZJ = ((C1104770ekK) obj).LIZJ();
                        if (c1104750ekILIZJ != null && (listLJ = c1104750ekILIZJ.LJ()) != null) {
                            Iterator<T> it = listLJ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((C1104920ekZ) next).LJIIIIZZ(), this.taskType)) {
                                        break;
                                    }
                                } else {
                                    next = (T) null;
                                    break;
                                }
                            }
                            C1104920ekZ c1104920ekZ = next;
                            if (c1104920ekZ != null) {
                                this.mProvideTask = c1104920ekZ;
                                parseBizExtraData();
                                z = false;
                            } else {
                                String str = this.TAG;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("can't find task type ");
                                sb.append(this.taskType);
                                ALog.i(str, StringBuilderCache.release(sb));
                            }
                        }
                    } else {
                        ALog.w(this.TAG, "params type error, not SingleUndertakeBizInitData");
                    }
                }
            } else {
                ALog.w(this.TAG, "param type error, not a list");
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "handle_task");
        jSONObject.put("has_task", !z);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_login_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "com.ss.android.ugc.aweme.task.utils.LoginTaskMonitor", "mobHandleTask", "(Z)V", "0");
        if (z) {
            ALog.i(this.TAG, "current no task to run, and clear all task");
            doParamInvalid();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0009, B:9:0x000d, B:10:0x002d), top: B:16:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTaskState(int r5, boolean r6) {
        /*
            r4 = this;
            java.lang.Object r3 = r4.mTaskStateLock
            monitor-enter(r3)
            if (r6 != 0) goto L2d
            int r0 = r4.STATE_NONE     // Catch: java.lang.Throwable -> L57
            if (r5 == r0) goto L2d
            int r0 = r4.mTaskState     // Catch: java.lang.Throwable -> L57
            if (r0 <= r5) goto L2d
            java.lang.String r2 = r4.TAG     // Catch: java.lang.Throwable -> L57
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "illegal state from "
            r1.append(r0)     // Catch: java.lang.Throwable -> L57
            int r0 = r4.mTaskState     // Catch: java.lang.Throwable -> L57
            r1.append(r0)     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = " to "
            r1.append(r0)     // Catch: java.lang.Throwable -> L57
            r1.append(r5)     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L57
            com.ss.android.agilelogger.ALog.w(r2, r0)     // Catch: java.lang.Throwable -> L57
            goto L55
        L2d:
            java.lang.String r2 = r4.TAG     // Catch: java.lang.Throwable -> L57
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "start change from "
            r1.append(r0)     // Catch: java.lang.Throwable -> L57
            int r0 = r4.mTaskState     // Catch: java.lang.Throwable -> L57
            r1.append(r0)     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = " to "
            r1.append(r0)     // Catch: java.lang.Throwable -> L57
            r1.append(r5)     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L57
            com.ss.android.agilelogger.ALog.i(r2, r0)     // Catch: java.lang.Throwable -> L57
            r4.mTaskState = r5     // Catch: java.lang.Throwable -> L57
            com.bytedance.keva.Keva r1 = r4.mKeva     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = r4.STATE_KEY     // Catch: java.lang.Throwable -> L57
            r1.storeInt(r0, r5)     // Catch: java.lang.Throwable -> L57
        L55:
            monitor-exit(r3)
            return
        L57:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.handler.BaseUGBizTaskHandler.setTaskState(int, boolean):void");
    }

    public static /* synthetic */ void setTaskState$default(BaseUGBizTaskHandler baseUGBizTaskHandler, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                z = false;
            }
            baseUGBizTaskHandler.setTaskState(i, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTaskState");
    }

    @Override // X.InterfaceC1103990ej4
    public void handleTask(String activityId, String taskId, String token, C1103920eix params, Function1<? super ITask, Unit> function1, Function0<Unit> function0) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(params, "params");
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start handle task ");
        sb.append(taskId);
        ALog.i(str2, StringBuilderCache.release(sb));
        parseParams(params);
        String str3 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get task ");
        if (this.mProvideTask != null) {
            str = "success";
        } else {
            str = "fail";
        }
        sb2.append(str);
        ALog.i(str3, StringBuilderCache.release(sb2));
        storeCache();
        setTaskState(this.STATE_IDLE, true);
        tryStartTask();
    }
}
