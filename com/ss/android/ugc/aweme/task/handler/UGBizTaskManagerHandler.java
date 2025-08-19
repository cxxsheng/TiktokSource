package com.ss.android.ugc.aweme.task.handler;

import X.C1103920eix;
import X.C1104420ejl;
import X.C1104430ejm;
import X.C1104680ekB;
import X.C1104750ekI;
import X.C1104770ekK;
import X.C1104860ekT;
import X.C1104890ekW;
import X.C1104920ekZ;
import X.C1104930eka;
import X.C1104980ekf;
import X.C1105020ekj;
import X.C1105090ekq;
import X.C2123708Do;
import X.InterfaceC1103990ej4;
import X.InterfaceC1104900ekX;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.core.api.IEventTask;
import com.ss.android.ugc.aweme.task.request.RefreshTaskApi;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS138S0110000_25;
import kotlin.jvm.internal.ALambdaS81S0100100_25;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class UGBizTaskManagerHandler implements InterfaceC1103990ej4 {
    public static final C2123708Do Companion = new C2123708Do();
    public final HashMap<String, C1104920ekZ> mAllProvideTaskList;
    public String mCoinStyle;
    public final HashMap<String, Integer> mFinishedDailyFreqMap;
    public final Gson mGson;
    public boolean mHasIncentiveContactTask;
    public final Lazy mHasShownFreqMap$delegate;
    public boolean mHasStartPollingTask;
    public boolean mIsInFreeTime;
    public Keva mKeva;
    public int mPollingInterval;
    public final HashMap<String, C1104920ekZ> mPreviousProvideTaskList;
    public String mShareButtonTittle;

    @Override // X.InterfaceC1103990ej4
    public void init() {
    }

    public final boolean hasIncentiveContactTask() {
        return this.mHasIncentiveContactTask;
    }

    private final HashMap<String, Boolean> getMHasShownFreqMap() {
        return (HashMap) this.mHasShownFreqMap$delegate.getValue();
    }

    private final void startListenLoginStatus() {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0ekk
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "UGBizTaskManagerHandler";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                this.a.doActionWhenLoginStatusChange(true);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                this.a.doActionWhenLoginStatusChange(false);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                this.a.doActionWhenLoginStatusChange(true);
            }
        });
    }

    private final void startObserverJsEventForRefreshTask() {
        EventCenter.registerJsEventSubscriber("ugNumeratorTaskDone", new JsEventSubscriber() { // from class: X.0eks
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
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive js event, code: ");
                    sb.append(string);
                    sb.append(", taskId: ");
                    sb.append(string2);
                    ALog.i("UGBizTaskManagerHandler", StringBuilderCache.release(sb));
                    RefreshTaskApi.LIZ("lottery");
                }
            }
        });
    }

    private final long getCurrentTime() {
        ISpecActUtil iSpecActUtilLIZIZ = SpecActUtilImpl.LIZIZ();
        if (iSpecActUtilLIZIZ != null) {
            return iSpecActUtilLIZIZ.getServerTime();
        }
        return System.currentTimeMillis() / 1000;
    }

    private final void tryUpdateHasIncentiveContactStatus() {
        boolean z;
        if (!this.mHasIncentiveContactTask) {
            if (!this.mAllProvideTaskList.containsKey("mole_open_address_book") && !this.mAllProvideTaskList.containsKey("atom_open_address_book")) {
                z = false;
            } else {
                z = true;
            }
            this.mHasIncentiveContactTask = z;
        }
    }

    public final void reloadCache() {
        Companion.getClass();
        this.mKeva = C2123708Do.LIZ();
        stopPreviousTask();
        loadCache();
        tryStartTask();
    }

    private final String getDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(getCurrentTime() * 1000);
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(i2);
        sb.append(i3);
        return StringBuilderCache.release(sb);
    }

    private final void stopPreviousTask() {
        for (Map.Entry<String, C1104920ekZ> entry : this.mAllProvideTaskList.entrySet()) {
            HashMap<String, ArrayList<IEventTask>> map = C1104890ekW.LIZ;
            C1104890ekW.LIZLLL(entry.getValue(), "UGBizTaskManagerHandler");
        }
        ALog.i("UGBizTaskManagerHandler", "clear all running task success");
    }

    public UGBizTaskManagerHandler() throws JSONException {
        Companion.getClass();
        this.mKeva = C2123708Do.LIZ();
        this.mAllProvideTaskList = new HashMap<>();
        this.mPreviousProvideTaskList = new HashMap<>();
        this.mGson = new Gson();
        this.mPollingInterval = 60;
        this.mCoinStyle = "";
        this.mShareButtonTittle = "";
        this.mFinishedDailyFreqMap = new HashMap<>();
        this.mHasShownFreqMap$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 586));
        loadCache();
        tryStartTask();
        startObserverJsEventForRefreshTask();
        startListenLoginStatus();
    }

    private final void loadCache() throws JSONException {
        try {
            this.mAllProvideTaskList.clear();
            String string = this.mKeva.getString("all_task", "");
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(string)) {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    C1104920ekZ c1104920ekZ = (C1104920ekZ) this.mGson.fromJson(jSONArray.get(i).toString(), C1104920ekZ.class);
                    if (c1104920ekZ != null) {
                        HashMap<String, C1104920ekZ> map = this.mAllProvideTaskList;
                        String strLJIIIIZZ = c1104920ekZ.LJIIIIZZ();
                        if (strLJIIIIZZ == null) {
                            strLJIIIIZZ = "";
                        }
                        map.put(strLJIIIIZZ, c1104920ekZ);
                        setFinishedDailyFreq(c1104920ekZ);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.ugb", "loca", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("UGBizTaskManagerHandler", "exception when load cache");
        }
    }

    public final void storeCache() {
        try {
            JSONArray jSONArray = new JSONArray();
            for (C1104920ekZ c1104920ekZ : this.mAllProvideTaskList.values()) {
                Intrinsics.checkNotNullExpressionValue(c1104920ekZ, "next(...)");
                C1104920ekZ c1104920ekZ2 = c1104920ekZ;
                c1104920ekZ2.LJIIL();
                if (isTaskTimeValid(c1104920ekZ2)) {
                    jSONArray.put(this.mGson.toJson(c1104920ekZ2));
                }
            }
            ALog.i("UGBizTaskManagerHandler", "store cache success, size:" + jSONArray.length());
            this.mKeva.clear();
            this.mKeva.storeString("all_task", jSONArray.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.ugb", "sto1ca", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("UGBizTaskManagerHandler", "Exception when store cache" + e);
        }
    }

    private final void syncTaskState() {
        C1104930eka c1104930ekaLJFF;
        C1105020ekj c1105020ekjLIZLLL;
        C1104860ekT c1104860ekTLIZ;
        Long lLIZIZ;
        for (Map.Entry<String, C1104920ekZ> entry : this.mAllProvideTaskList.entrySet()) {
            String key = entry.getKey();
            C1104920ekZ value = entry.getValue();
            C1104920ekZ c1104920ekZ = this.mPreviousProvideTaskList.get(key);
            if (c1104920ekZ != null && (c1104860ekTLIZ = c1104920ekZ.LIZ()) != null && (lLIZIZ = c1104860ekTLIZ.LIZIZ()) != null) {
                long jLongValue = lLIZIZ.longValue();
                C1104860ekT c1104860ekTLIZ2 = value.LIZ();
                if (c1104860ekTLIZ2 != null) {
                    c1104860ekTLIZ2.LIZLLL(Long.valueOf(jLongValue));
                }
            }
            if (Intrinsics.areEqual(key, "mole_share_video") && (c1105020ekjLIZLLL = value.LIZLLL()) != null && c1105020ekjLIZLLL.LIZJ() >= 1) {
                C1104680ekB c1104680ekBLJI = value.LJI();
                if (c1104680ekBLJI != null) {
                    c1104680ekBLJI.LJ();
                }
                C1104680ekB c1104680ekBLJI2 = value.LJI();
                if (c1104680ekBLJI2 != null) {
                    c1104680ekBLJI2.LJFF();
                }
            }
            C1104920ekZ c1104920ekZ2 = this.mPreviousProvideTaskList.get(key);
            if (c1104920ekZ2 != null && (c1104930ekaLJFF = c1104920ekZ2.LJFF()) != null) {
                value.LJIIJJI(c1104930ekaLJFF);
            }
            setFinishedDailyFreq(value);
            sendTaskDataUpdateEvent(key);
        }
    }

    private final void tryStartTask() throws JSONException {
        tryUpdateHasIncentiveContactStatus();
        boolean z = false;
        for (C1104920ekZ c1104920ekZ : this.mAllProvideTaskList.values()) {
            Intrinsics.checkNotNullExpressionValue(c1104920ekZ, "next(...)");
            final C1104920ekZ c1104920ekZ2 = c1104920ekZ;
            String str = "";
            if (isTaskTimeValid(c1104920ekZ2)) {
                if (isTaskTotalFreqValid(c1104920ekZ2)) {
                    String strLJIIIIZZ = c1104920ekZ2.LJIIIIZZ();
                    if (strLJIIIIZZ == null) {
                        strLJIIIIZZ = "";
                    }
                    String strLJIIJ = c1104920ekZ2.LJIIJ();
                    if (strLJIIJ != null) {
                        str = strLJIIJ;
                    }
                    C1105090ekq.LIZIZ(0, -1, "log", strLJIIIIZZ, str);
                    tryUpdateHasShownInfo(c1104920ekZ2);
                    C1104890ekW.LIZJ(c1104920ekZ2, "UGBizTaskManagerHandler", new InterfaceC1104900ekX() { // from class: X.0eki
                        @Override // X.InterfaceC1104900ekX
                        public final boolean LIZIZ(IEventTask eventTask, String eventName, Map<String, ? extends Object> map) {
                            Intrinsics.checkNotNullParameter(eventTask, "eventTask");
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            return false;
                        }

                        @Override // X.InterfaceC1104900ekX
                        public final boolean LIZLLL(IEventTask eventTask) {
                            Intrinsics.checkNotNullParameter(eventTask, "eventTask");
                            return false;
                        }

                        @Override // X.InterfaceC1104900ekX
                        public final boolean LJ() {
                            return false;
                        }

                        @Override // X.InterfaceC1104900ekX
                        public final void LIZ() throws JSONException {
                            HashMap<String, C1104920ekZ> map = this.LIZ.mAllProvideTaskList;
                            TypeIntrinsics.asMutableMap(map).remove(c1104920ekZ2.LJIIIIZZ());
                            this.LIZ.storeCache();
                            String strLJIIIIZZ2 = c1104920ekZ2.LJIIIIZZ();
                            String str2 = "";
                            if (strLJIIIIZZ2 == null) {
                                strLJIIIIZZ2 = "";
                            }
                            String strLJIIJ2 = c1104920ekZ2.LJIIJ();
                            if (strLJIIJ2 != null) {
                                str2 = strLJIIJ2;
                            }
                            C1105090ekq.LIZIZ(1, 0, "log", strLJIIIIZZ2, str2);
                        }

                        @Override // X.InterfaceC1104900ekX
                        public final boolean LIZJ(IEventTask eventTask) {
                            Intrinsics.checkNotNullParameter(eventTask, "eventTask");
                            C1104920ekZ mModel = eventTask.getMModel();
                            if (mModel == null || !this.LIZ.isTaskTimeValid(mModel) || !this.LIZ.isTaskFreqValid(mModel)) {
                                return false;
                            }
                            return true;
                        }
                    }).start();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start task ");
                    sb.append(c1104920ekZ2.LJIIIIZZ());
                    ALog.i("UGBizTaskManagerHandler", StringBuilderCache.release(sb));
                    z = true;
                }
            } else {
                String strLJIIIIZZ2 = c1104920ekZ2.LJIIIIZZ();
                if (strLJIIIIZZ2 != null) {
                    str = strLJIIIIZZ2;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("taskId", str);
                jSONObject.put("event_type", "expired");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("biz_undertaking_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "mobTaskExpired", "(Ljava/lang/String;)V", "0");
            }
        }
        if (!z) {
            ALog.i("UGBizTaskManagerHandler", "no valid task");
        }
    }

    @Override // X.InterfaceC1103990ej4
    public void handleCoinTask(C1104920ekZ coinTask) {
        Intrinsics.checkNotNullParameter(coinTask, "coinTask");
    }

    public final void setCoinStyle(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.mCoinStyle = style;
    }

    public final void setShareButtonTittle(String tittle) {
        Intrinsics.checkNotNullParameter(tittle, "tittle");
        this.mShareButtonTittle = tittle;
    }

    private final void sendTaskDataUpdateEvent(final String str) {
        EventBusWrapper.post(new Object(str) { // from class: X.0ekn
            {
                Intrinsics.checkNotNullParameter(str, "taskId");
            }
        });
    }

    public final void doActionWhenLoginStatusChange(boolean z) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS138S0110000_25 aLambdaS138S0110000_25 = new ALambdaS138S0110000_25(this, z, 2);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS138S0110000_25);
    }

    public final boolean isTaskFreqValid(C1104920ekZ c1104920ekZ) {
        if (isTaskDailyFreqValid(c1104920ekZ) && isTaskTotalFreqValid(c1104920ekZ)) {
            return true;
        }
        return false;
    }

    public final void startPollingTask(long j) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS81S0100100_25 aLambdaS81S0100100_25 = new ALambdaS81S0100100_25(this, j, 2);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZ(j, timeUnit, aLambdaS81S0100100_25);
    }

    private final int getFinishedDailyFreq(C1104920ekZ c1104920ekZ) {
        HashMap<String, Integer> map = this.mFinishedDailyFreqMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1104920ekZ.LJIIIIZZ());
        sb.append(getDate());
        Integer num = map.get(StringBuilderCache.release(sb));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final boolean isTaskDailyFreqValid(C1104920ekZ c1104920ekZ) {
        int iLIZ;
        int finishedDailyFreq = getFinishedDailyFreq(c1104920ekZ);
        C1105020ekj c1105020ekjLIZJ = c1104920ekZ.LIZJ();
        boolean z = false;
        if (c1105020ekjLIZJ != null) {
            iLIZ = c1105020ekjLIZJ.LIZ();
        } else {
            iLIZ = 0;
        }
        if (finishedDailyFreq < iLIZ) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("daily freq valid ");
        sb.append(z);
        ALog.d("UGBizTaskManagerHandler", StringBuilderCache.release(sb));
        return z;
    }

    private final boolean isTaskTotalFreqValid(C1104920ekZ c1104920ekZ) {
        int iLIZJ;
        int iLIZJ2;
        C1105020ekj c1105020ekjLIZLLL = c1104920ekZ.LIZLLL();
        boolean z = false;
        if (c1105020ekjLIZLLL != null) {
            iLIZJ = c1105020ekjLIZLLL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        C1105020ekj c1105020ekjLIZJ = c1104920ekZ.LIZJ();
        if (c1105020ekjLIZJ != null) {
            iLIZJ2 = c1105020ekjLIZJ.LIZJ();
        } else {
            iLIZJ2 = 0;
        }
        if (iLIZJ < iLIZJ2) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("total freq valid ");
        sb.append(z);
        ALog.i("UGBizTaskManagerHandler", StringBuilderCache.release(sb));
        return z;
    }

    private final void setFinishedDailyFreq(C1104920ekZ c1104920ekZ) {
        int iLIZ;
        String strLJIIIIZZ = c1104920ekZ.LJIIIIZZ();
        if (strLJIIIIZZ != null) {
            HashMap<String, Integer> map = this.mFinishedDailyFreqMap;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIIIIZZ);
            sb.append(getDate());
            String strRelease = StringBuilderCache.release(sb);
            C1105020ekj c1105020ekjLIZLLL = c1104920ekZ.LIZLLL();
            if (c1105020ekjLIZLLL != null) {
                iLIZ = c1105020ekjLIZLLL.LIZ();
            } else {
                iLIZ = 0;
            }
            map.put(strRelease, Integer.valueOf(iLIZ));
        }
    }

    private final void tryUpdateHasShownInfo(C1104920ekZ c1104920ekZ) {
        HashMap<String, Boolean> mHasShownFreqMap = getMHasShownFreqMap();
        String strLJIIIIZZ = c1104920ekZ.LJIIIIZZ();
        String str = "";
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        if (!mHasShownFreqMap.containsKey(strLJIIIIZZ)) {
            HashMap<String, Boolean> mHasShownFreqMap2 = getMHasShownFreqMap();
            String strLJIIIIZZ2 = c1104920ekZ.LJIIIIZZ();
            if (strLJIIIIZZ2 != null) {
                str = strLJIIIIZZ2;
            }
            mHasShownFreqMap2.put(str, Boolean.valueOf(isTaskShowIncentiveFreqValid(c1104920ekZ)));
        }
    }

    public final boolean isTaskTimeValid(C1104920ekZ c1104920ekZ) {
        Long lValueOf;
        long jLIZJ;
        boolean z;
        C1104860ekT c1104860ekTLIZ = c1104920ekZ.LIZ();
        if (c1104860ekTLIZ != null) {
            lValueOf = c1104860ekTLIZ.LIZIZ();
        } else {
            lValueOf = null;
        }
        long jLIZ = 0;
        if (lValueOf == null || lValueOf.longValue() == 0) {
            lValueOf = Long.valueOf(getCurrentTime());
        }
        long currentTime = getCurrentTime();
        long jLongValue = lValueOf.longValue();
        C1104860ekT c1104860ekTLIZ2 = c1104920ekZ.LIZ();
        if (c1104860ekTLIZ2 != null) {
            jLIZJ = c1104860ekTLIZ2.LIZJ();
        } else {
            jLIZJ = 0;
        }
        if (currentTime <= jLongValue + jLIZJ) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task ");
        sb.append(c1104920ekZ.LJIIIIZZ());
        sb.append(" is time valid ");
        sb.append(z);
        ALog.d("UGBizTaskManagerHandler", StringBuilderCache.release(sb));
        if (z) {
            long currentTime2 = getCurrentTime();
            C1104860ekT c1104860ekTLIZ3 = c1104920ekZ.LIZ();
            if (c1104860ekTLIZ3 != null) {
                jLIZ = c1104860ekTLIZ3.LIZ();
            }
            if (currentTime2 < jLIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void notifyShowThemeOnce(String taskId) {
        C1104930eka c1104930ekaLJFF;
        int iLJ;
        C1104930eka c1104930ekaLJFF2;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(taskId);
        sb.append(" show incentive theme once");
        ALog.i("UGBizTaskManagerHandler", StringBuilderCache.release(sb));
        C1104920ekZ c1104920ekZ = this.mAllProvideTaskList.get(taskId);
        if (c1104920ekZ != null && (c1104930ekaLJFF = c1104920ekZ.LJFF()) != null) {
            C1104920ekZ c1104920ekZ2 = this.mAllProvideTaskList.get(taskId);
            if (c1104920ekZ2 != null && (c1104930ekaLJFF2 = c1104920ekZ2.LJFF()) != null) {
                iLJ = c1104930ekaLJFF2.LJ();
            } else {
                iLJ = 0;
            }
            c1104930ekaLJFF.LJFF(iLJ + 1);
        }
        storeCache();
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isTaskShowIncentiveFreqValid(X.C1104920ekZ r7) {
        /*
            r6 = this;
            X.0eka r0 = r7.LJ()
            r2 = 0
            if (r0 == 0) goto Lf
            int r0 = r0.LJ()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        Lf:
            r3 = -1
            r5 = 0
            if (r2 == 0) goto Le2
            int r0 = r2.intValue()
            if (r0 == r3) goto Le2
            int r0 = r2.intValue()
            if (r0 == 0) goto Le2
            X.0eka r0 = r7.LJFF()
            if (r0 == 0) goto Ldf
            int r1 = r0.LJ()
        L29:
            int r0 = r2.intValue()
            if (r1 < r0) goto Le2
            r4 = 0
        L30:
            X.0eka r0 = r7.LJ()
            if (r0 == 0) goto L5f
            int r0 = r0.LIZIZ()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L5f
            int r0 = r2.intValue()
            if (r0 == r3) goto L5f
            int r0 = r2.intValue()
            if (r0 == 0) goto L5f
            if (r4 == 0) goto Ldd
            X.0eka r0 = r7.LJFF()
            if (r0 == 0) goto Lda
            int r1 = r0.LIZIZ()
        L58:
            int r0 = r2.intValue()
            if (r1 >= r0) goto Ldd
            r4 = 1
        L5f:
            X.0eka r0 = r7.LJ()
            if (r0 == 0) goto L8e
            int r0 = r0.LIZJ()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L8e
            int r0 = r2.intValue()
            if (r0 == r3) goto L8e
            int r0 = r2.intValue()
            if (r0 == 0) goto L8e
            if (r4 == 0) goto Ld8
            X.0eka r0 = r7.LJFF()
            if (r0 == 0) goto Ld6
            int r1 = r0.LIZJ()
        L87:
            int r0 = r2.intValue()
            if (r1 >= r0) goto Ld8
            r4 = 1
        L8e:
            X.0eka r0 = r7.LJ()
            if (r0 == 0) goto Lbe
            int r0 = r0.LIZLLL()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto Lbe
            int r0 = r2.intValue()
            if (r0 == r3) goto Lbe
            int r0 = r2.intValue()
            if (r0 == 0) goto Lbe
            if (r4 == 0) goto Lbd
            X.0eka r0 = r7.LJFF()
            if (r0 == 0) goto Ld4
            int r1 = r0.LIZLLL()
        Lb6:
            int r0 = r2.intValue()
            if (r1 >= r0) goto Lbd
            r5 = 1
        Lbd:
            r4 = r5
        Lbe:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "is task shown incentive freq valid "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "UGBizTaskManagerHandler"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return r4
        Ld4:
            r1 = 0
            goto Lb6
        Ld6:
            r1 = 0
            goto L87
        Ld8:
            r4 = 0
            goto L8e
        Lda:
            r1 = 0
            goto L58
        Ldd:
            r4 = 0
            goto L5f
        Ldf:
            r1 = 0
            goto L29
        Le2:
            r4 = 1
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.handler.UGBizTaskManagerHandler.isTaskShowIncentiveFreqValid(X.0ekZ):boolean");
    }

    private final void parseSchemaForOriginShareTask(String str) throws NumberFormatException {
        boolean z;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ALog.i("UGBizTaskManagerHandler", "schema is null");
            return;
        }
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("style");
            String str2 = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            this.mCoinStyle = queryParameter;
            String queryParameter2 = uri.getQueryParameter("share_button_title");
            if (queryParameter2 != null) {
                str2 = queryParameter2;
            }
            this.mShareButtonTittle = str2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.get().userService().getCurSecUserId());
            sb.append(getCurrentTime() * 1000);
            String strRelease = StringBuilderCache.release(sb);
            String strValueOf = String.valueOf(getCurrentTime());
            String queryParameter3 = uri.getQueryParameter("task_id");
            String queryParameter4 = uri.getQueryParameter("campaign_task_token");
            String queryParameter5 = uri.getQueryParameter("feed_icon_url");
            String queryParameter6 = uri.getQueryParameter("share_icon_url");
            String queryParameter7 = uri.getQueryParameter("share_icon_text");
            String queryParameter8 = uri.getQueryParameter("activity_id");
            String str3 = this.mCoinStyle;
            String queryParameter9 = uri.getQueryParameter("task_status");
            if (queryParameter9 != null) {
                i = Integer.parseInt(queryParameter9);
            }
            CoinReplaceTaskData coinReplaceTaskData = new CoinReplaceTaskData(strValueOf, new C1104980ekf(strRelease, queryParameter3, queryParameter4, queryParameter5, queryParameter6, queryParameter7, null, null, queryParameter8, str3, i, uri.getQueryParameter("dark_share_icon_url"), null, "{\"enter_from\":\"schema_ug_fcoin\"}"), null, null, null, null, null, 124, null);
            C1104980ekf c1104980ekfLJ = coinReplaceTaskData.LJ();
            if (c1104980ekfLJ != null) {
                String queryParameter10 = uri.getQueryParameter("share_capsule");
                if (queryParameter10 != null) {
                    c1104980ekfLJ.LJIILJJIL((C1104430ejm) this.mGson.fromJson(queryParameter10, C1104430ejm.class));
                }
                String queryParameter11 = uri.getQueryParameter("count_down_rule");
                if (queryParameter11 != null) {
                    c1104980ekfLJ.LJIIL = (C1104420ejl) this.mGson.fromJson(queryParameter11, C1104420ejl.class);
                }
            }
            ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
            if (iCoinShareManagerServiceLJJIJLIJ != null) {
                iCoinShareManagerServiceLJJIJLIJ.LJII(coinReplaceTaskData);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ha.ugb", "pascfoorishta", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception when parser schema ");
            sb2.append(e);
            ALog.e("UGBizTaskManagerHandler", StringBuilderCache.release(sb2));
        }
    }

    private final void parseSingleUndertakeBizInitData(C1104770ekK c1104770ekK, C1103920eix c1103920eix) {
        int iLIZLLL;
        List<C1104920ekZ> listLJ;
        C1104750ekI c1104750ekILIZJ = c1104770ekK.LIZJ();
        if (c1104750ekILIZJ != null) {
            iLIZLLL = c1104750ekILIZJ.LIZLLL();
        } else {
            iLIZLLL = 60;
        }
        this.mPollingInterval = iLIZLLL;
        C1104750ekI c1104750ekILIZJ2 = c1104770ekK.LIZJ();
        if (c1104750ekILIZJ2 != null && (listLJ = c1104750ekILIZJ2.LJ()) != null) {
            parseProvideTaskList(listLJ, c1103920eix);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void parseFromList(List<?> list, C1103920eix c1103920eix) {
        for (Object obj : list) {
            if (obj instanceof C1104770ekK) {
                ALog.i("UGBizTaskManagerHandler", "is SingleUndertakeBizInitData");
                parseSingleUndertakeBizInitData((C1104770ekK) obj, c1103920eix);
            } else if (obj instanceof C1104920ekZ) {
                HashMap<String, C1104920ekZ> map = this.mAllProvideTaskList;
                C1104920ekZ c1104920ekZ = (C1104920ekZ) obj;
                String strLJIIIIZZ = c1104920ekZ.LJIIIIZZ();
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = "";
                }
                map.put(strLJIIIIZZ, obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("is ProvideTask, add task ");
                sb.append(c1104920ekZ.LJIIIIZZ());
                ALog.i("UGBizTaskManagerHandler", StringBuilderCache.release(sb));
            } else {
                ALog.w("UGBizTaskManagerHandler", "unknown type");
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0082. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0006 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00d9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void parseProvideTaskList(java.util.List<X.C1104920ekZ> r22, X.C1103920eix r23) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.handler.UGBizTaskManagerHandler.parseProvideTaskList(java.util.List, X.0eix):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0125  */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v7, types: [T] */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, X.0erf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T getBusinessExtraData(java.lang.Class<T> r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.handler.UGBizTaskManagerHandler.getBusinessExtraData(java.lang.Class, boolean):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    @Override // X.InterfaceC1103990ej4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleTask(java.lang.String r9, java.lang.String r10, java.lang.String r11, X.C1103920eix r12, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.task.core.api.ITask, kotlin.Unit> r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.handler.UGBizTaskManagerHandler.handleTask(java.lang.String, java.lang.String, java.lang.String, X.0eix, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):void");
    }
}
