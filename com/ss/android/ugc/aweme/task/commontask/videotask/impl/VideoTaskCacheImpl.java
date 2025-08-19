package com.ss.android.ugc.aweme.task.commontask.videotask.impl;

import X.C1103550eiM;
import X.C1103580eiP;
import X.C1103650eiW;
import X.C1103890eiu;
import X.C1103900eiv;
import X.InterfaceC1102410egW;
import Y.AConsumerS112S0100000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.commontask.videotask.setting.VideoTaskSystemNewCache;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VideoTaskCacheImpl {
    public static final VideoTaskCacheImpl LIZ = new VideoTaskCacheImpl();
    public static final Keva LIZIZ = Keva.getRepo("pause_toast_show_times_key");
    public static final Keva LIZJ = Keva.getRepo("video_play_task_cache_key");
    public static final Keva LIZLLL = Keva.getRepo("video_play_task_user_cache_key");
    public static final Gson LJ = new Gson();

    public static long LIZJ() {
        return SpecActUtilImpl.LIZIZ().getServerTime();
    }

    public static void LJI() {
        if (!VideoTaskSystemNewCache.LIZ()) {
            ALog.i("VideoTaskCacheImpl", "refreshLocalCache");
            LJII();
        } else {
            ALog.i("VideoTaskCacheImpl", "refreshLocalCache2");
            LIZJ.clear();
        }
    }

    public static List LIZIZ() {
        List listLJIIL;
        List<ITask> listLIZIZ;
        ArrayList arrayList = new ArrayList();
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null && (listLIZIZ = iTaskServiceLJJII.LIZIZ("watch_video")) != null) {
            arrayList.addAll(listLIZIZ);
        }
        ITaskService iTaskServiceLJJII2 = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII2 != null && (listLJIIL = iTaskServiceLJJII2.LJIIL()) != null) {
            arrayList.addAll(listLJIIL);
        }
        return arrayList;
    }

    static {
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(551), 112), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(552), 112));
    }

    public static List LJ() {
        Long lLJ;
        ALog.i("VideoTaskCacheImpl", "start getTasksOutSide");
        try {
            ArrayList arrayList = new ArrayList();
            Map<String, ?> all = LIZJ.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                ALog.i("VideoTaskCacheImpl", "getTask for:" + key);
                if (value instanceof String) {
                    C1103580eiP c1103580eiP = (C1103580eiP) LJ.fromJson((String) value, C1103580eiP.class);
                    C1103550eiM c1103550eiM = c1103580eiP.LIZJ;
                    if (c1103550eiM != null) {
                        lLJ = c1103550eiM.LJ();
                    } else {
                        lLJ = null;
                    }
                    if (lLJ != null && lLJ.longValue() > LIZJ()) {
                        ALog.i("VideoTaskCacheImpl", "getTasks: " + c1103580eiP.getTaskKey() + ",lt:" + c1103580eiP.LJII);
                        arrayList.add(c1103580eiP);
                        c1103580eiP.LIZLLL = true;
                    }
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.im.vid50", "gtasousid", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("VideoTaskCacheImpl", "getTask error:" + e);
            return new ArrayList();
        }
    }

    public static void LJII() {
        long jLongValue;
        C1103580eiP c1103580eiP;
        ALog.i("VideoTaskCacheImpl", "saveAllVideoTaskToDisk");
        LIZJ.clear();
        ArrayList arrayList = (ArrayList) LIZIZ();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ITask iTask = (ITask) it.next();
                if (iTask instanceof InterfaceC1102410egW) {
                    InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) iTask;
                    Long lLJ = interfaceC1102410egW.LIZLLL().LJ();
                    if (lLJ != null) {
                        jLongValue = lLJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jLongValue > LIZJ() && LIZ(interfaceC1102410egW)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the task string is : ");
                        Gson gson = LJ;
                        sb.append(GsonProtectorUtils.toJson(gson, interfaceC1102410egW));
                        ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb));
                        LIZJ.storeString(interfaceC1102410egW.getTaskKey(), GsonProtectorUtils.toJson(gson, interfaceC1102410egW));
                        if (iTask instanceof C1103580eiP) {
                            c1103580eiP = (C1103580eiP) iTask;
                        } else {
                            c1103580eiP = null;
                        }
                        C1103900eiv c1103900eivLIZLLL = C1103890eiu.LIZLLL(c1103580eiP);
                        String strLIZJ = iTask.LJII().LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        C1103890eiu.LIZ(c1103900eivLIZLLL, "for_restart", strLIZJ);
                    }
                }
            }
        }
    }

    public static boolean LIZ(InterfaceC1102410egW task) {
        Integer numLJIIIZ;
        Intrinsics.checkNotNullParameter(task, "task");
        C1103550eiM c1103550eiMLIZLLL = task.LIZLLL();
        if (c1103550eiMLIZLLL == null || (numLJIIIZ = c1103550eiMLIZLLL.LJIIIZ()) == null || numLJIIIZ.intValue() != 1) {
            return false;
        }
        return !CollectionsKt__CollectionsKt.arrayListOf(ITask.State.FINISH, ITask.State.ERROR, ITask.State.SUBMITTING, ITask.State.SUBMITTED).contains(task.LJFF());
    }

    public static void LJIIIIZZ(String str) {
        String str2 = new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime());
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_show_time_");
        sb.append(str);
        keva.storeString(StringBuilderCache.release(sb), str2);
    }

    public static C1103650eiW LIZLLL(C1103580eiP task, String uid) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(uid, "uid");
        C1103650eiW c1103650eiW = new C1103650eiW(task);
        LIZ.getClass();
        c1103650eiW.LIZJ = LIZJ();
        c1103650eiW.LIZIZ = uid;
        return c1103650eiW;
    }

    public static boolean LJFF(C1103650eiW c1103650eiW, Function0 deleteCallback) {
        String curUserId;
        Long lLJ;
        Intrinsics.checkNotNullParameter(deleteCallback, "deleteCallback");
        if (c1103650eiW == null) {
            ALog.i("VideoTaskCacheImpl", "isTaskCacheEnable task null");
            return false;
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            curUserId = "";
        }
        C1103550eiM c1103550eiM = c1103650eiW.LIZ.LIZJ;
        if (c1103550eiM != null && (lLJ = c1103550eiM.LJ()) != null) {
            long jLongValue = lLJ.longValue();
            LIZ.getClass();
            if (jLongValue > LIZJ()) {
                ITask.State state = c1103650eiW.LIZ.LJFF;
                if (state != ITask.State.FINISH && state != ITask.State.ERROR) {
                    if (curUserId.equals(c1103650eiW.LIZIZ)) {
                        Calendar calendar = Calendar.getInstance();
                        long j = 1000;
                        calendar.setTime(new Date(LIZJ() * j));
                        int i = calendar.get(6);
                        int i2 = calendar.get(1);
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.setTime(new Date(c1103650eiW.LIZJ * j));
                        int i3 = calendar2.get(6);
                        int i4 = calendar2.get(1);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkTask nowYear:");
                        sb.append(i2);
                        sb.append(",today:");
                        sb.append(i);
                        sb.append(",lastYear:");
                        sb.append(i4);
                        sb.append(",today:");
                        sb.append(i3);
                        ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb));
                        C1103580eiP c1103580eiP = null;
                        if (i2 == i4) {
                            if (i - i3 <= 1) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("checkTask success: ");
                                sb2.append(c1103650eiW.LIZ.getTaskKey());
                                sb2.append(",lt:");
                                sb2.append(c1103650eiW.LIZ.LIZJ.LJI());
                                ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb2));
                                c1103650eiW.LIZ.LIZLLL = true;
                                return true;
                            }
                            deleteCallback.invoke();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("checkTask time interval1: ");
                            sb3.append(c1103650eiW.LIZ.getTaskKey());
                            ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb3));
                            C1103580eiP c1103580eiP2 = c1103650eiW.LIZ;
                            if (c1103580eiP2 instanceof C1103580eiP) {
                                c1103580eiP = c1103580eiP2;
                            }
                            C1103890eiu.LJFF(C1103890eiu.LIZLLL(c1103580eiP), "time_limit");
                            return false;
                        }
                        if (i4 + 1 == i2) {
                            if ((i + calendar2.getMaximum(6)) - i3 <= 1) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("checkTask success: ");
                                sb4.append(c1103650eiW.LIZ.getTaskKey());
                                sb4.append(",lt:");
                                sb4.append(c1103650eiW.LIZ.LIZJ.LJI());
                                ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb4));
                                c1103650eiW.LIZ.LIZLLL = true;
                                return true;
                            }
                            deleteCallback.invoke();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("checkTask time interval2: ");
                            sb5.append(c1103650eiW.LIZ.getTaskKey());
                            ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb5));
                            C1103580eiP c1103580eiP3 = c1103650eiW.LIZ;
                            if (c1103580eiP3 instanceof C1103580eiP) {
                                c1103580eiP = c1103580eiP3;
                            }
                            C1103890eiu.LJFF(C1103890eiu.LIZLLL(c1103580eiP), "time_limit");
                            return false;
                        }
                        deleteCallback.invoke();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("checkTask time interval3: ");
                        sb6.append(c1103650eiW.LIZ.getTaskKey());
                        ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb6));
                        return false;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("checkTask uid not match: ");
                    sb7.append(c1103650eiW.LIZ.getTaskKey());
                    ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb7));
                    return false;
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("checkTask state error: ");
                sb8.append(c1103650eiW.LIZ.getTaskKey());
                ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb8));
                deleteCallback.invoke();
            } else {
                deleteCallback.invoke();
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("checkTask timeout: ");
                sb9.append(c1103650eiW.LIZ.getTaskKey());
                sb9.append(",endTime:");
                sb9.append(jLongValue);
                ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb9));
                return false;
            }
        }
        return false;
    }
}
