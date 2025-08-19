package com.ss.android.ugc.aweme.task.handler;

import X.C1103920eix;
import X.C1104370ejg;
import X.C1104600ek3;
import X.C1104750ekI;
import X.C1104770ekK;
import X.C1104920ekZ;
import X.C993503nm;
import X.C993603nn;
import X.InterfaceC1103990ej4;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class BaseCompatTaskHandler<T> implements InterfaceC1103990ej4 {
    public final String HAS_SHOWN_LOGIN_PANEL_TIMES;
    public final String IS_FROM_COIN;
    public final String KEVA_NAME;
    public final String PROVIDE_TASK_CACHE_KEY;
    public final String PUBLIC_KEVA_NAME;
    public final int STATE_IDLE;
    public final String STATE_KEY;
    public final int STATE_RUNNING;
    public final String TAG;
    public String host;
    public boolean isFromCoinApi;
    public volatile boolean isRequesting;
    public T mBizExtraData;
    public final Lazy mGson$delegate;
    public volatile boolean mHasLoadCache;
    public final Keva mKeva;
    public final Object mLodeCacheLock;
    public C1104920ekZ mProvideTask;
    public volatile int mTaskState;
    public final Object mTaskStateLock;
    public TeenModeStatusListener mTeenModeChangeListener;
    public String path;
    public final Keva publicKeva;
    public final String taskType;

    public abstract void dealServerData(C1104600ek3 c1104600ek3);

    public abstract T getImplData(String str);

    public boolean isTaskValid() {
        return true;
    }

    public boolean needInitStartTask() {
        return true;
    }

    public void onSubmitFail() {
    }

    public final boolean getFromCoinApi() {
        return this.isFromCoinApi;
    }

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

    public final Keva getPublicKeva() {
        return this.publicKeva;
    }

    public final int getSTATE_IDLE() {
        return this.STATE_IDLE;
    }

    public final int getSTATE_RUNNING() {
        return this.STATE_RUNNING;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // X.InterfaceC1103990ej4
    public void init() {
        loadCache();
    }

    public final boolean isFromCoinApi() {
        return this.isFromCoinApi;
    }

    public final void doTaskFinishAction() {
        ALog.i(this.TAG, "task finish");
        uploadTask();
    }

    public final Gson getMGson() {
        return (Gson) this.mGson$delegate.getValue();
    }

    private final void addTeenModeChangeListener() {
        if (this.mTeenModeChangeListener == null) {
            this.mTeenModeChangeListener = new TeenModeStatusListener(this) { // from class: X.0ekQ
                public final /* synthetic */ BaseCompatTaskHandler<T> a;

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onReceiveServerStatus(boolean z) {
                }

                {
                    this.a = this;
                }

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onTeenModeStatusChange(boolean z) {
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

    private final boolean isTeenMode() {
        if (!TeenModeServiceProxy.INSTANCE.isTeenModeON() && !AccountProxyService.userService().getCurUser().isMinorMode()) {
            return false;
        }
        return true;
    }

    public void clearTask() {
        ALog.i(this.TAG, "clear all task");
        setTaskState$default(this, this.STATE_IDLE, false, 2, null);
        this.mKeva.clear();
        this.mProvideTask = null;
        this.mBizExtraData = null;
        this.isFromCoinApi = false;
    }

    public final long getCurrentTime() {
        ISpecActUtil iSpecActUtilLIZIZ = SpecActUtilImpl.LIZIZ();
        if (iSpecActUtilLIZIZ != null) {
            return iSpecActUtilLIZIZ.getServerTime();
        }
        return System.currentTimeMillis() / 1000;
    }

    public void notifyTaskFinish() {
        synchronized (this.mTaskStateLock) {
            if (!isTeenMode()) {
                doTaskFinishAction();
            } else {
                ALog.i(this.TAG, "is teen mode ,add teen mode change listener");
                addTeenModeChangeListener();
            }
        }
    }

    public void afterTaskFinished() {
        setTaskState(this.STATE_IDLE, true);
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

    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [T] */
    public T getBizExtraData() {
        ?? r1;
        synchronized (this.mLodeCacheLock) {
            String str = (T) null;
            if (this.mHasLoadCache) {
                r1 = str;
                if (!isTeenMode()) {
                    if (this.mBizExtraData == null) {
                        C1104920ekZ c1104920ekZ = this.mProvideTask;
                        String str2 = str;
                        if (c1104920ekZ != null) {
                            str2 = (T) c1104920ekZ.LIZIZ();
                        }
                        this.mBizExtraData = getImplData(str2);
                    }
                    r1 = this.mBizExtraData;
                }
            } else {
                loadCache();
                r1 = str;
                if (!isTeenMode()) {
                    r1 = this.mBizExtraData;
                }
            }
        }
        return (T) r1;
    }

    public final void storeCache() {
        try {
            this.mKeva.storeString(this.PROVIDE_TASK_CACHE_KEY, getMGson().toJson(this.mProvideTask));
            this.mKeva.storeBoolean(this.IS_FROM_COIN, this.isFromCoinApi);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.bas101", "sto1ca", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e(this.TAG, "Exception when store cache " + e);
        }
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
                    if (StringExtKt.isNotNullOrEmpty(string)) {
                        dealCommonTask((C1104920ekZ) getMGson().fromJson(string, C1104920ekZ.class), this.mKeva.getBoolean(this.IS_FROM_COIN, false), true);
                    }
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load cache success ");
                    sb.append(this.mTaskState);
                    ALog.i(str, StringBuilderCache.release(sb));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.bas101", "loca", "java/lang/Exception", ProfileManager.VERSION);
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

    public void tryStartTask() {
        String strLJIIIIZZ;
        if (!isTaskValid()) {
            ALog.i(this.TAG, "tryStartTask task is not valid");
            return;
        }
        synchronized (this.mTaskStateLock) {
            strLJIIIIZZ = null;
            if (this.mTaskState == this.STATE_IDLE) {
                setTaskState$default(this, this.STATE_RUNNING, false, 2, null);
            }
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start task ");
        C1104920ekZ c1104920ekZ = this.mProvideTask;
        if (c1104920ekZ != null) {
            strLJIIIIZZ = c1104920ekZ.LJIIIIZZ();
        }
        sb.append(strLJIIIIZZ);
        ALog.i(str, StringBuilderCache.release(sb));
    }

    private final void uploadTask() {
        synchronized (this.mTaskStateLock) {
            if (this.mTaskState == this.STATE_RUNNING && !this.isRequesting) {
                TaskSubmitter taskSubmitter = new TaskSubmitter();
                String strLJIIJ = null;
                C1104370ejg c1104370ejg = new C1104370ejg(this.host, this.path, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AccountProxyService.userService().getCurUserId());
                sb.append(':');
                sb.append(SpecActUtilImpl.LIZIZ().getServerTime() * 1000);
                String uniqueId = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                taskSubmitter.LJ = uniqueId;
                this.isRequesting = true;
                String str = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadTask host ");
                sb2.append(this.host);
                sb2.append(", path ");
                sb2.append(this.path);
                sb2.append(" , isFromCoin ");
                sb2.append(this.isFromCoinApi);
                sb2.append(" , throw :");
                sb2.append(Log.getStackTraceString(new Throwable()));
                ALog.i(str, StringBuilderCache.release(sb2));
                taskSubmitter.LIZ(c1104370ejg);
                ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(this, 204);
                ALambdaS962S0100000_25 aLambdaS962S0100000_25 = new ALambdaS962S0100000_25(this, 21);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1104920ekZ c1104920ekZ = this.mProvideTask;
                if (c1104920ekZ != null) {
                    strLJIIJ = c1104920ekZ.LJIIJ();
                }
                linkedHashMap.put("token", strLJIIJ);
                linkedHashMap.put("req_from", "incentive_widget");
                taskSubmitter.LIZLLL(aLambdaS909S0100000_25, aLambdaS962S0100000_25, linkedHashMap, true);
                return;
            }
            ALog.i(this.TAG, "task no finish ,can't submit now");
        }
    }

    public final void setFromCoinApi(boolean z) {
        this.isFromCoinApi = z;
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
        dealCommonTask$default(this, coinTask, true, false, 4, null);
    }

    public BaseCompatTaskHandler(String taskType) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        this.taskType = taskType;
        String str = C993603nn.LIZ;
        this.host = C993603nn.LIZ;
        this.path = "aweme/ughun/incentive/popup/task_lottery/";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseCompatTaskHandler");
        sb.append(taskType);
        this.TAG = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(taskType);
        sb2.append("_task_handler_key");
        String strRelease = StringBuilderCache.release(sb2);
        this.KEVA_NAME = strRelease;
        this.PUBLIC_KEVA_NAME = "public_task_handler_key";
        this.PROVIDE_TASK_CACHE_KEY = "provide_task_cache_key";
        this.IS_FROM_COIN = "is_from_coin";
        this.HAS_SHOWN_LOGIN_PANEL_TIMES = "has_show_panel_tims";
        this.STATE_KEY = "task_state";
        this.STATE_IDLE = 1;
        this.STATE_RUNNING = 2;
        this.mGson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.mKeva = Keva.getRepo(strRelease);
        this.publicKeva = Keva.getRepo("public_task_handler_key");
        this.mTaskState = 1;
        this.mTaskStateLock = new Object();
        this.mLodeCacheLock = new Object();
    }

    public C1104920ekZ parseParams(C1103920eix params) {
        List<C1104920ekZ> listLJ;
        T next;
        Intrinsics.checkNotNullParameter(params, "params");
        Object objLJII = params.LJII();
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
                                return c1104920ekZ;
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
        return null;
    }

    public final void setTaskState(int i, boolean z) {
        synchronized (this.mTaskStateLock) {
            if (this.mTaskState == i) {
                return;
            }
            if (!z && this.mTaskState >= i) {
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("illegal state from ");
                sb.append(this.mTaskState);
                sb.append(" to ");
                sb.append(i);
                ALog.w(str, StringBuilderCache.release(sb));
            } else {
                String str2 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start change from ");
                sb2.append(this.mTaskState);
                sb2.append(" to ");
                sb2.append(i);
                ALog.i(str2, StringBuilderCache.release(sb2));
                this.mTaskState = i;
                this.mKeva.storeInt(this.STATE_KEY, i);
            }
        }
    }

    public void dealCommonTask(C1104920ekZ c1104920ekZ, boolean z, boolean z2) {
        this.mProvideTask = c1104920ekZ;
        this.mBizExtraData = null;
        if (z) {
            String str = C993503nm.LIZ;
            this.host = C993503nm.LIZ;
            this.path = "aweme/ughun/incentive/widget/do_action/";
        } else {
            String str2 = C993603nn.LIZ;
            this.host = C993603nn.LIZ;
            this.path = "aweme/ughun/incentive/popup/task_lottery/";
        }
        this.isFromCoinApi = z;
        storeCache();
        int i = this.mKeva.getInt(this.STATE_KEY, this.STATE_IDLE);
        if (!z2 && i != this.STATE_RUNNING) {
            setTaskState(this.STATE_IDLE, true);
        } else {
            setTaskState$default(this, i, false, 2, null);
        }
        String str3 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealCommonTask coinTask : ");
        sb.append(c1104920ekZ);
        sb.append(", isFromCoinApi: ");
        sb.append(z);
        sb.append(" , isFromCache ");
        sb.append(z2);
        ALog.i(str3, StringBuilderCache.release(sb));
        if (needInitStartTask()) {
            tryStartTask();
        }
    }

    public static /* synthetic */ void setTaskState$default(BaseCompatTaskHandler baseCompatTaskHandler, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                z = false;
            }
            baseCompatTaskHandler.setTaskState(i, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTaskState");
    }

    public static /* synthetic */ void dealCommonTask$default(BaseCompatTaskHandler baseCompatTaskHandler, C1104920ekZ c1104920ekZ, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            baseCompatTaskHandler.dealCommonTask(c1104920ekZ, z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dealCommonTask");
    }

    @Override // X.InterfaceC1103990ej4
    public void handleTask(String activityId, String taskId, String token, C1103920eix params, Function1<? super ITask, Unit> function1, Function0<Unit> function0) {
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
        dealCommonTask$default(this, parseParams(params), false, false, 4, null);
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
    }
}
