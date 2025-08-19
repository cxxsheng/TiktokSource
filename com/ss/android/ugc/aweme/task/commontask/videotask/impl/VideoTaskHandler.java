package com.ss.android.ugc.aweme.task.commontask.videotask.impl;

import O.O;
import X.C1103550eiM;
import X.C1103580eiP;
import X.C1103610eiS;
import X.C1103640eiV;
import X.C1103890eiu;
import X.C1103900eiv;
import X.C1103920eix;
import X.C1104030ej8;
import X.C1104920ekZ;
import X.InterfaceC1102410egW;
import X.InterfaceC1103710eic;
import android.net.Uri;
import android.view.View;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerComponent;
import com.ss.android.ugc.aweme.task.commontask.videotask.api.IVideoTaskHandler;
import com.ss.android.ugc.aweme.task.commontask.videotask.setting.VideoTaskSystemNewCache;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class VideoTaskHandler implements IVideoTaskHandler {
    public static final C1103640eiV Companion = new Object() { // from class: X.0eiV
    };
    public volatile boolean mHasLoadCache;
    public final HashMap<String, WeakReference<CountDownTimerComponent>> mViewMap = new HashMap<>();
    public final Lazy mTaskCacheHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(502));

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.api.IVideoTaskHandler, X.InterfaceC1103990ej4
    public void handleTask(String activityId, String taskId, String token, C1103920eix params, Function1<? super ITask, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.api.IVideoTaskHandler, X.InterfaceC1103990ej4
    public void init() {
    }

    public final HashMap<String, WeakReference<CountDownTimerComponent>> getMViewMap() {
        return this.mViewMap;
    }

    private final VideoTaskCacheImpl getMTaskCacheHelper() {
        return (VideoTaskCacheImpl) this.mTaskCacheHelper$delegate.getValue();
    }

    public VideoTaskHandler() {
        if (!NewUserFirstLaunchOptAB.LIZIZ()) {
            ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 342);
            threadPoolUtils.getClass();
            ThreadPoolUtils.LIZJ(aLambdaS856S0100000_25);
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    public final void loadCache() {
        ArrayList arrayList;
        C1103580eiP c1103580eiP;
        String curUserId;
        Long lLJ;
        getMTaskCacheHelper().getClass();
        ALog.i("VideoTaskCacheImpl", "start getTasks");
        try {
            arrayList = new ArrayList();
            Map<String, ?> all = VideoTaskCacheImpl.LIZJ.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                ALog.i("VideoTaskCacheImpl", "getTask for:" + key);
                if (value instanceof String) {
                    C1103580eiP c1103580eiP2 = (C1103580eiP) VideoTaskCacheImpl.LJ.fromJson((String) value, C1103580eiP.class);
                    C1103550eiM c1103550eiM = c1103580eiP2.LIZJ;
                    if (c1103550eiM != null && (lLJ = c1103550eiM.LJ()) != null && lLJ.longValue() > VideoTaskCacheImpl.LIZJ()) {
                        ALog.i("VideoTaskCacheImpl", "getTasks: " + c1103580eiP2.getTaskKey() + ",lt:" + c1103580eiP2.LJII);
                        arrayList.add(c1103580eiP2);
                        c1103580eiP2.LIZLLL = true;
                    } else {
                        C1103890eiu.LJFF(C1103890eiu.LIZLLL(c1103580eiP2), "time_limit");
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.im.vid50", "gtas", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("VideoTaskCacheImpl", "getTask error:" + e);
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle task ");
            sb.append(interfaceC1102410egW);
            ALog.d("VideoTaskHandler", StringBuilderCache.release(sb));
            if ((interfaceC1102410egW instanceof C1103580eiP) && (c1103580eiP = (C1103580eiP) interfaceC1102410egW) != null) {
                ((C1103580eiP) interfaceC1102410egW).LIZIZ(ITask.State.INIT);
                C1103890eiu.LJI(C1103890eiu.LIZLLL(c1103580eiP));
                if (VideoTaskSystemNewCache.LIZ()) {
                    Gson gson = C1103610eiS.LIZ;
                    VideoTaskCacheImpl videoTaskCacheImpl = VideoTaskCacheImpl.LIZ;
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
                        curUserId = "";
                    }
                    videoTaskCacheImpl.getClass();
                    LuckyDogSDK.executeTask(C1103610eiS.LIZ(VideoTaskCacheImpl.LIZLLL(c1103580eiP, curUserId)), new ITaskDispatchCallback() { // from class: X.0eiU
                        @Override // com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback
                        public final void onDispatchFail(String failMsg) {
                            Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkTaskForCoinAndHandle onDispatchFail:");
                            sb2.append(failMsg);
                            ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb2));
                        }
                    });
                } else {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        CallResult callResult = callScope.getCallResult();
                        new VideoTaskHelper().LIZJ(c1103580eiP);
                        callResult.value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                }
            }
        }
        this.mHasLoadCache = true;
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.api.IVideoTaskHandler, X.InterfaceC1103990ej4
    public void handleCoinTask(C1104920ekZ coinTask) {
        Intrinsics.checkNotNullParameter(coinTask, "coinTask");
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.api.IVideoTaskHandler
    public View getCurrentView(ITask task) {
        WeakReference<CountDownTimerComponent> weakReference;
        CountDownTimerComponent countDownTimerComponent;
        InterfaceC1103710eic interfaceC1103710eic;
        Intrinsics.checkNotNullParameter(task, "task");
        String taskKey = task.getTaskKey();
        if (taskKey == null || !this.mViewMap.containsKey(taskKey) || (weakReference = this.mViewMap.get(taskKey)) == null || (countDownTimerComponent = weakReference.get()) == null || (interfaceC1103710eic = countDownTimerComponent.LJI) == null) {
            return null;
        }
        return interfaceC1103710eic.getView();
    }

    private final C1103550eiM convertToVideoTaskData(Object obj) {
        try {
            if (obj instanceof C1103550eiM) {
                return (C1103550eiM) obj;
            }
            if (obj instanceof JsonElement) {
                return (C1103550eiM) new Gson().fromJson(((JsonElement) obj).toString(), C1103550eiM.class);
            }
            if (obj instanceof Map) {
                return (C1103550eiM) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) obj)), C1103550eiM.class);
            }
            if (!(obj instanceof String)) {
                return null;
            }
            return (C1103550eiM) new Gson().fromJson((String) obj, C1103550eiM.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.im.vid91", "con1tvitad", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("VideoTaskHandler", O.C("convertToVideoTaskData error:", e.getMessage()));
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.api.IVideoTaskHandler
    public void handleTask(final C1103920eix params, final Function1<? super ITask, Unit> function1, Function0<Unit> function0) {
        long jLongValue;
        long jLongValue2;
        String curUserId;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.mHasLoadCache) {
            loadCache();
        }
        final C1103550eiM c1103550eiMConvertToVideoTaskData = convertToVideoTaskData(params.LJII());
        ALog.d("VideoTaskHandler", "start handle task");
        String str = "";
        if (c1103550eiMConvertToVideoTaskData == null) {
            if (function0 != null) {
                function0.invoke();
            }
            String strLIZLLL = params.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            String strLJI = params.LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            String strLJIIIZ = params.LJIIIZ();
            if (strLJIIIZ != null) {
                str = strLJIIIZ;
            }
            C1103890eiu.LJFF(new C1103900eiv(strLIZLLL, strLJI, str, false), "params_lack");
            ALog.d("VideoTaskHandler", "video task data is null, return");
            return;
        }
        try {
            Uri uri = Uri.parse(params.LJFF());
            C1104030ej8 c1104030ej8LJI = c1103550eiMConvertToVideoTaskData.LJI();
            if (c1104030ej8LJI != null) {
                c1104030ej8LJI.LJIIIIZZ(uri.getQueryParameter("campaign_incomplete_popup"));
            }
            C1104030ej8 c1104030ej8LJI2 = c1103550eiMConvertToVideoTaskData.LJI();
            if (c1104030ej8LJI2 != null) {
                c1104030ej8LJI2.LJIIIZ(uri.getQueryParameter("campaign_incomplete_subtitle"));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ta.com20.vid4.im.vid91", "hta", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.d("VideoTaskHandler", "parse uri error");
        }
        if (VideoTaskSystemNewCache.LIZ()) {
            ALog.i("VideoTaskHandler", "VideoTaskSystemUseLuckyDog open");
            HashMap<String, Function1<ITask, Unit>> map = VideoTaskExecutor.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(params.LIZLLL());
            sb.append('_');
            sb.append(params.LJI());
            map.put(StringBuilderCache.release(sb), new ALambdaS909S0100000_25(function1, (Function1<? super RemoteViews, Unit>) CameraPositionSearchWaitTime.DEFAULT));
            final C1103580eiP c1103580eiP = new C1103580eiP(params, c1103550eiMConvertToVideoTaskData, 0L, 12);
            Gson gson = C1103610eiS.LIZ;
            VideoTaskCacheImpl videoTaskCacheImpl = VideoTaskCacheImpl.LIZ;
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null && (curUserId = iAccountUserServiceUserService.getCurUserId()) != null) {
                str = curUserId;
            }
            videoTaskCacheImpl.getClass();
            LuckyDogSDK.executeTask(C1103610eiS.LIZ(VideoTaskCacheImpl.LIZLLL(c1103580eiP, str)), new ITaskDispatchCallback() { // from class: com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHandler.handleTask.2
                @Override // com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback
                public final void onDispatchFail(String failMsg) {
                    long jLongValue3;
                    Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("VideoTaskSystemUseLuckyDog onDispatchFail:");
                    sb2.append(failMsg);
                    ALog.i("VideoTaskHandler", StringBuilderCache.release(sb2));
                    try {
                        HashMap<String, Function1<ITask, Unit>> map2 = VideoTaskExecutor.LIZLLL;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(params.LIZLLL());
                        sb3.append('_');
                        sb3.append(params.LJI());
                        map2.remove(StringBuilderCache.release(sb3));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.im.VideoTaskHandler$handleTask$2", "onDispatchFail", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("VideoTaskSystemUseLuckyDog remove error:");
                        sb4.append(e.getMessage());
                        ALog.i("VideoTaskHandler", StringBuilderCache.release(sb4));
                    }
                    VideoTaskHelper videoTaskHelper = new VideoTaskHelper();
                    C1103920eix c1103920eix = params;
                    C1103550eiM c1103550eiM = c1103550eiMConvertToVideoTaskData;
                    C1103580eiP c1103580eiP2 = c1103580eiP;
                    ALambdaS248S0300000_25 aLambdaS248S0300000_25 = new ALambdaS248S0300000_25(this, (VideoTaskHandler) videoTaskHelper, (VideoTaskHelper) function1, (Function1<? super ITask, Unit>) 15);
                    Long lLIZJ = c1103580eiP2.LIZJ.LIZJ();
                    if (lLIZJ != null) {
                        jLongValue3 = lLIZJ.longValue();
                    } else {
                        jLongValue3 = 300;
                    }
                    videoTaskHelper.LIZLLL(c1103920eix, c1103550eiM, aLambdaS248S0300000_25, null, jLongValue3 * 1000);
                }
            });
            return;
        }
        ALog.i("VideoTaskHandler", "VideoTaskSystemUseLuckyDog not open");
        VideoTaskHelper videoTaskHelper = new VideoTaskHelper();
        Long lLJIIZILJ = c1103550eiMConvertToVideoTaskData.LJIIZILJ();
        if (lLJIIZILJ != null && lLJIIZILJ.longValue() == 0) {
            Long lLIZJ = c1103550eiMConvertToVideoTaskData.LIZJ();
            if (lLIZJ != null) {
                jLongValue2 = lLIZJ.longValue();
            } else {
                jLongValue2 = 300;
            }
            jLongValue = jLongValue2 * 1000;
        } else {
            Long lLJIIZILJ2 = c1103550eiMConvertToVideoTaskData.LJIIZILJ();
            if (lLJIIZILJ2 != null) {
                jLongValue = lLJIIZILJ2.longValue();
            } else {
                jLongValue = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
            }
        }
        videoTaskHelper.LIZLLL(params, c1103550eiMConvertToVideoTaskData, new ALambdaS248S0300000_25(this, (VideoTaskHandler) videoTaskHelper, (VideoTaskHelper) function1, (Function1<? super ITask, Unit>) 16), null, jLongValue);
    }
}
