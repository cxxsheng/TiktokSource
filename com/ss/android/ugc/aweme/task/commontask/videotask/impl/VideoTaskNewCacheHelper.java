package com.ss.android.ugc.aweme.task.commontask.videotask.impl;

import X.C1103580eiP;
import X.C1103610eiS;
import X.C1103650eiW;
import X.C1103890eiu;
import X.C1103900eiv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.CacheTaskModel;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.commontask.videotask.setting.VideoTaskSystemNewCache;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class VideoTaskNewCacheHelper {
    public static final /* synthetic */ int LIZ = 0;

    static {
        VideoTaskSystemNewCache.LIZ();
    }

    public static List LIZ() {
        C1103650eiW c1103650eiWLIZIZ;
        ArrayList arrayList = new ArrayList();
        try {
            VideoTaskCacheImpl.LIZ.getClass();
            arrayList.addAll(VideoTaskCacheImpl.LJ());
            ALog.i("VideoTaskNewCacheHelper", "getCacheTaskForType, get task form local:" + arrayList.size() + '}');
            JSONObject cachedTask = ActionTaskManager.INSTANCE.getCachedTask();
            Iterator<String> itKeys = cachedTask.keys();
            while (itKeys.hasNext()) {
                String strOptString = cachedTask.optString(itKeys.next());
                if (strOptString == null) {
                    strOptString = "";
                }
                CacheTaskModel cacheTaskModelLIZIZ = LIZIZ(strOptString);
                if (cacheTaskModelLIZIZ != null && (c1103650eiWLIZIZ = C1103610eiS.LIZIZ(cacheTaskModelLIZIZ.LIZ())) != null) {
                    VideoTaskCacheImpl videoTaskCacheImpl = VideoTaskCacheImpl.LIZ;
                    AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = AFLambdaS323S0000000_25.get$arr$(506);
                    videoTaskCacheImpl.getClass();
                    if (VideoTaskCacheImpl.LJFF(c1103650eiWLIZIZ, aFLambdaS323S0000000_25)) {
                        ALog.i("VideoTaskNewCacheHelper", "getCacheTaskForType, get task form luckdog enable:" + c1103650eiWLIZIZ.LIZ.getTaskKey() + '}');
                        arrayList.add(c1103650eiWLIZIZ.LIZ);
                    } else {
                        ALog.i("VideoTaskNewCacheHelper", "getCacheTaskForType, get task form luckdog unenable:" + c1103650eiWLIZIZ.LIZ.getTaskKey() + '}');
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ta.com20.vid4.im.vid97", "gcata", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.i("VideoTaskNewCacheHelper", "getcache error " + th.getMessage());
        }
        return arrayList;
    }

    public static CacheTaskModel LIZIZ(String cacheStr) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(cacheStr, "cacheStr");
        try {
            Object objFromJson = new Gson().fromJson(cacheStr, CacheTaskModel.class);
            ((CacheTaskModel) objFromJson).LIZ().setFrom("cache");
            objCreateFailure = (CacheTaskModel) objFromJson;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ta.com20.vid4.im.vid97", "gcacmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("VideoTaskNewCacheHelper", "发生JsonSyntaxException: cacheStr: ".concat(cacheStr), thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (CacheTaskModel) objCreateFailure;
    }

    public static void LIZJ(String str, String str2, Function0 clearTaskCallback) {
        C1103580eiP c1103580eiP;
        Intrinsics.checkNotNullParameter(clearTaskCallback, "clearTaskCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserSwitch old:");
        sb.append(str);
        sb.append(",new:");
        sb.append(str2);
        ALog.i("VideoTaskNewCacheHelper", StringBuilderCache.release(sb));
        if (str != null) {
            ALog.i("VideoTaskNewCacheHelper", "onUserLogout");
            VideoTaskCacheImpl.LIZ.getClass();
            ArrayList arrayList = (ArrayList) VideoTaskCacheImpl.LIZIZ();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ITask iTask = (ITask) it.next();
                    if ((iTask instanceof C1103580eiP) && (c1103580eiP = (C1103580eiP) iTask) != null) {
                        if (((C1103580eiP) iTask).LJFF != ITask.State.ERROR) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onUserLogout: save task to luckyDog ");
                            sb2.append(iTask.getTaskKey());
                            ALog.i("VideoTaskNewCacheHelper", StringBuilderCache.release(sb2));
                            Gson gson = C1103610eiS.LIZ;
                            VideoTaskCacheImpl.LIZ.getClass();
                            C1103650eiW bean = VideoTaskCacheImpl.LIZLLL(c1103580eiP, str);
                            Intrinsics.checkNotNullParameter(bean, "bean");
                            ActionTaskModel actionTaskModelLIZ = C1103610eiS.LIZ(bean);
                            if (actionTaskModelLIZ != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("saveToLuckyDogSdk:");
                                sb3.append(bean.LIZ.getTaskKey());
                                ALog.i("VideoTaskLuckyDogHelper", StringBuilderCache.release(sb3));
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(bean.LIZIZ);
                                sb4.append("watch_video");
                                LuckyDogSDK.stashTask(StringBuilderCache.release(sb4), actionTaskModelLIZ);
                            }
                            C1103900eiv c1103900eivLIZLLL = C1103890eiu.LIZLLL(c1103580eiP);
                            String strLIZJ = c1103580eiP.LIZIZ.LIZJ();
                            if (strLIZJ == null) {
                                strLIZJ = "";
                            }
                            C1103890eiu.LIZ(c1103900eivLIZLLL, "for_user", strLIZJ);
                        } else {
                            ALog.i("VideoTaskNewCacheHelper", "onUserLogout: save task to luckyDog fail state is error");
                        }
                    }
                }
            }
        }
        clearTaskCallback.invoke();
        if (str2 != null) {
            ALog.i("VideoTaskNewCacheHelper", "onUserLogin");
            LuckyDogSDK.stashPopTaskByType("watch_video", new ITaskDispatchCallback() { // from class: X.0egd
                @Override // com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback
                public final void onDispatchFail(String failMsg) {
                    Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onUserLogin onDispatchFail:");
                    sb5.append(failMsg);
                    ALog.i("VideoTaskNewCacheHelper", StringBuilderCache.release(sb5));
                }
            });
        }
    }
}
