package com.ss.android.ugc.aweme.task.core.impl;

import X.C1103550eiM;
import X.C1103580eiP;
import X.C1103650eiW;
import X.C1103670eiY;
import X.C1103890eiu;
import X.C1103900eiv;
import X.InterfaceC1102410egW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.specact.undertake.UnderTakeServiceImpl;
import com.ss.android.ugc.aweme.specact.untertake.IUnderTakeService;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHelper;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskNewCacheHelper;
import com.ss.android.ugc.aweme.task.commontask.videotask.setting.VideoTaskSystemNewCache;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class TaskManager {
    public static final /* synthetic */ int LJ = 0;
    public final C1103670eiY LIZ = new C1103670eiY();
    public final TaskStateMachine LIZIZ = new TaskStateMachine();
    public final TaskLifeCycleManager LIZJ = new TaskLifeCycleManager();
    public String LIZLLL;

    public TaskManager() {
        String curUserId;
        if (AccountProxyService.userService().isLogin()) {
            curUserId = AccountProxyService.userService().getCurUserId();
        } else {
            curUserId = null;
        }
        this.LIZLLL = curUserId;
        ALog.i("TaskManager", "TaskManager init");
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: com.ss.android.ugc.aweme.task.core.impl.TaskManager.1
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "TaskManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                String uid;
                String uid2;
                String uid3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on user login:");
                String uid4 = null;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                sb.append(uid);
                ALog.d("TaskManager", StringBuilderCache.release(sb));
                if (VideoTaskSystemNewCache.LIZ()) {
                    int i = VideoTaskNewCacheHelper.LIZ;
                    String str = TaskManager.this.LIZLLL;
                    if (user != null) {
                        uid3 = user.getUid();
                    } else {
                        uid3 = null;
                    }
                    VideoTaskNewCacheHelper.LIZJ(str, uid3, new ALambdaS856S0100000_25(TaskManager.this, 354));
                } else {
                    String str2 = TaskManager.this.LIZLLL;
                    if (str2 != null && str2.length() != 0) {
                        String str3 = TaskManager.this.LIZLLL;
                        if (user != null) {
                            uid2 = user.getUid();
                        } else {
                            uid2 = null;
                        }
                        if (!Intrinsics.areEqual(str3, uid2)) {
                            String str4 = TaskManager.this.LIZLLL;
                            if (str4 != null) {
                                TaskManager.LIZLLL(str4);
                            }
                            TaskManager.this.LIZJ();
                        }
                    }
                    TaskManager.this.getClass();
                    TaskManager.LIZ();
                }
                TaskManager taskManager = TaskManager.this;
                if (user != null) {
                    uid4 = user.getUid();
                }
                taskManager.LIZLLL = uid4;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on user loginout:");
                sb.append(user.getUid());
                sb.append(",last:");
                sb.append(TaskManager.this.LIZLLL);
                ALog.d("TaskManager", StringBuilderCache.release(sb));
                if (VideoTaskSystemNewCache.LIZ()) {
                    int i = VideoTaskNewCacheHelper.LIZ;
                    TaskManager taskManager = TaskManager.this;
                    VideoTaskNewCacheHelper.LIZJ(taskManager.LIZLLL, null, new ALambdaS856S0100000_25(taskManager, 355));
                } else {
                    String str = TaskManager.this.LIZLLL;
                    if (str != null) {
                        TaskManager.LIZLLL(str);
                    }
                    TaskManager.this.LIZJ();
                }
                TaskManager.this.LIZLLL = null;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on user onUserSwitched:");
                sb.append(oldUser.getUid());
                sb.append(",new:");
                sb.append(newUser.getUid());
                ALog.d("TaskManager", StringBuilderCache.release(sb));
                if (VideoTaskSystemNewCache.LIZ()) {
                    int i = VideoTaskNewCacheHelper.LIZ;
                    VideoTaskNewCacheHelper.LIZJ(oldUser.getUid(), newUser.getUid(), new ALambdaS856S0100000_25(TaskManager.this, 356));
                } else {
                    String uid = oldUser.getUid();
                    if (uid != null) {
                        TaskManager.this.getClass();
                        TaskManager.LIZLLL(uid);
                    }
                    TaskManager.this.LIZJ();
                    TaskManager.this.getClass();
                    TaskManager.LIZ();
                }
                TaskManager.this.LIZLLL = newUser.getUid();
            }
        });
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 357);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
        EventBusWrapper.register(this);
    }

    public final void LIZJ() {
        VideoTaskCacheImpl.LIZ.getClass();
        Iterator it = new ArrayList(VideoTaskCacheImpl.LIZIZ()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ITask task = (ITask) it.next();
            Intrinsics.checkNotNull(task);
            Intrinsics.checkNotNullParameter(task, "task");
            this.LIZIZ.LIZ(task, ITask.State.PAUSE);
            this.LIZIZ.LIZ(task, ITask.State.STOP);
            this.LIZJ.LIZ(task, ITask.Lifecycle.EXPIRED);
            this.LIZIZ.LIZ(task, ITask.State.ERROR);
            LIZIZ(task);
        }
        VideoTaskCacheImpl.LIZ.getClass();
        VideoTaskCacheImpl.LJI();
    }

    public static void LIZ() {
        C1103550eiM c1103550eiM;
        Long lLJ;
        C1103580eiP c1103580eiP;
        CampaignLogger.INSTANCE.d("TaskManager", "getUserStoreVideoTasks");
        VideoTaskCacheImpl.LIZ.getClass();
        ArrayList arrayList = new ArrayList();
        ALog.i("VideoTaskCacheImpl", "getAllVideoTaskWhenLogin in lucky dog");
        LuckyDogSDK.stashPopTaskByType("watch_video", new ITaskDispatchCallback() { // from class: X.0eiX
            @Override // com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback
            public final void onDispatchFail(String failMsg) {
                Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAllVideoTaskWhenLogin onDispatchFail:");
                sb.append(failMsg);
                ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb));
            }
        });
        if (!AccountProxyService.userService().isLogin()) {
            ALog.e("VideoTaskCacheImpl", "getAllVideoTaskWhenLogin unlogin return");
        } else {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Map<String, ?> all = VideoTaskCacheImpl.LIZLLL.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    try {
                        C1103650eiW c1103650eiW = (C1103650eiW) VideoTaskCacheImpl.LJ.fromJson((String) value, C1103650eiW.class);
                        if (c1103650eiW != null && (c1103550eiM = c1103650eiW.LIZ.LIZJ) != null && (lLJ = c1103550eiM.LJ()) != null) {
                            long jLongValue = lLJ.longValue();
                            VideoTaskCacheImpl.LIZ.getClass();
                            if (jLongValue > VideoTaskCacheImpl.LIZJ()) {
                                ITask.State state = c1103650eiW.LIZ.LJFF;
                                if (state != ITask.State.FINISH && state != ITask.State.ERROR) {
                                    if (curUserId.equals(c1103650eiW.LIZIZ)) {
                                        Calendar calendar = Calendar.getInstance();
                                        long j = 1000;
                                        calendar.setTime(new Date(VideoTaskCacheImpl.LIZJ() * j));
                                        int i = calendar.get(6);
                                        int i2 = calendar.get(1);
                                        Calendar calendar2 = Calendar.getInstance();
                                        try {
                                            calendar2.setTime(new Date(c1103650eiW.LIZJ * j));
                                            int i3 = calendar2.get(6);
                                            int i4 = calendar2.get(1);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("getTasks for user nowYear:");
                                            sb.append(i2);
                                            sb.append(",today:");
                                            sb.append(i);
                                            sb.append(",lastYear:");
                                            sb.append(i4);
                                            sb.append(",today:");
                                            sb.append(i3);
                                            ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb));
                                            if (i2 == i4) {
                                                if (i - i3 <= 1) {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("getTasks for user success: ");
                                                    sb2.append(c1103650eiW.LIZ.getTaskKey());
                                                    sb2.append(",lt:");
                                                    sb2.append(c1103650eiW.LIZ.LIZJ.LJI());
                                                    ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb2));
                                                    arrayList.add(c1103650eiW.LIZ);
                                                    c1103650eiW.LIZ.LIZLLL = true;
                                                    VideoTaskCacheImpl.LIZLLL.erase(key);
                                                } else {
                                                    VideoTaskCacheImpl.LIZLLL.erase(key);
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("getTasks for user time interval1: ");
                                                    sb3.append(c1103650eiW.LIZ.getTaskKey());
                                                    ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb3));
                                                    C1103580eiP c1103580eiP2 = c1103650eiW.LIZ;
                                                    if (!(c1103580eiP2 instanceof C1103580eiP)) {
                                                        c1103580eiP2 = null;
                                                    }
                                                    C1103890eiu.LJFF(C1103890eiu.LIZLLL(c1103580eiP2), "time_limit");
                                                }
                                            } else if (i4 + 1 == i2) {
                                                if ((calendar2.getMaximum(6) + i) - i3 <= 1) {
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("getTasks for user success: ");
                                                    sb4.append(c1103650eiW.LIZ.getTaskKey());
                                                    sb4.append(",lt:");
                                                    sb4.append(c1103650eiW.LIZ.LIZJ.LJI());
                                                    ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb4));
                                                    arrayList.add(c1103650eiW.LIZ);
                                                    c1103650eiW.LIZ.LIZLLL = true;
                                                    VideoTaskCacheImpl.LIZLLL.erase(key);
                                                } else {
                                                    VideoTaskCacheImpl.LIZLLL.erase(key);
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append("getTasks for user time interval2: ");
                                                    sb5.append(c1103650eiW.LIZ.getTaskKey());
                                                    ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb5));
                                                    C1103580eiP c1103580eiP3 = c1103650eiW.LIZ;
                                                    if (!(c1103580eiP3 instanceof C1103580eiP)) {
                                                        c1103580eiP3 = null;
                                                    }
                                                    C1103890eiu.LJFF(C1103890eiu.LIZLLL(c1103580eiP3), "time_limit");
                                                }
                                            } else {
                                                VideoTaskCacheImpl.LIZLLL.erase(key);
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("getTasks for user time interval3: ");
                                                sb6.append(c1103650eiW.LIZ.getTaskKey());
                                                ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb6));
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.im.vid50", "galvitawhlog", "java/lang/Exception", ProfileManager.VERSION);
                                            VideoTaskCacheImpl.LIZLLL.clear();
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("getAllVideoTaskWhenLogin error:");
                                            sb7.append(e);
                                            ALog.e("VideoTaskCacheImpl", StringBuilderCache.release(sb7));
                                        }
                                    } else {
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("getTasks for user uid not match: ");
                                        sb8.append(c1103650eiW.LIZ.getTaskKey());
                                        ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb8));
                                    }
                                } else {
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("getTasks for user state error: ");
                                    sb9.append(c1103650eiW.LIZ.getTaskKey());
                                    ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb9));
                                }
                            } else {
                                VideoTaskCacheImpl.LIZLLL.erase(key);
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("getTasks for user timeout: ");
                                sb10.append(c1103650eiW.LIZ.getTaskKey());
                                sb10.append(",endTime:");
                                sb10.append(jLongValue);
                                ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb10));
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) it2.next();
            interfaceC1102410egW.LIZIZ(ITask.State.INIT);
            if (interfaceC1102410egW instanceof C1103580eiP) {
                c1103580eiP = (C1103580eiP) interfaceC1102410egW;
            } else {
                c1103580eiP = null;
            }
            C1103890eiu.LJI(C1103890eiu.LIZLLL(c1103580eiP));
            new VideoTaskHelper().LIZJ(interfaceC1102410egW);
        }
        IUnderTakeService iUnderTakeServiceLIZLLL = UnderTakeServiceImpl.LIZLLL();
        if (iUnderTakeServiceLIZLLL != null) {
            iUnderTakeServiceLIZLLL.LIZ();
        }
    }

    public final ITask LIZIZ(ITask task) {
        String str;
        Intrinsics.checkNotNullParameter(task, "task");
        C1103670eiY c1103670eiY = this.LIZ;
        c1103670eiY.getClass();
        ITask iTaskRemove = c1103670eiY.LIZ.remove(task.getTaskKey());
        StringBuilder sb = StringBuilderCache.get();
        if (iTaskRemove != null) {
            str = "success";
        } else {
            str = "fail";
        }
        sb.append(str);
        sb.append(" remove task ");
        sb.append(task);
        sb.append(", current exist task size ");
        sb.append(c1103670eiY.LIZ.size());
        ALog.d("TaskQueue", StringBuilderCache.release(sb));
        return iTaskRemove;
    }

    @Subscribe
    public final void onBasicModeChanged(GuestModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBaseModeChange:");
        sb.append(event.getStatus());
        ALog.i("TaskManager", StringBuilderCache.release(sb));
        if (VideoTaskSystemNewCache.LIZ()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId != null) {
                if (event.getStatus()) {
                    int i = VideoTaskNewCacheHelper.LIZ;
                    VideoTaskNewCacheHelper.LIZJ(curUserId, null, new ALambdaS856S0100000_25(this, 358));
                    return;
                } else {
                    int i2 = VideoTaskNewCacheHelper.LIZ;
                    VideoTaskNewCacheHelper.LIZJ(null, curUserId, new ALambdaS856S0100000_25(this, 359));
                    return;
                }
            }
            return;
        }
        if (event.getStatus()) {
            String curUserId2 = AccountProxyService.userService().getCurUserId();
            if (curUserId2 == null) {
                return;
            }
            LIZLLL(curUserId2);
            LIZJ();
            return;
        }
        LIZ();
    }

    @Subscribe
    public final void onTeenModeChange(TeenageModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTeenModeChange:");
        sb.append(event.getStatus());
        ALog.i("TaskManager", StringBuilderCache.release(sb));
        if (VideoTaskSystemNewCache.LIZ()) {
            if (event.getStatus()) {
                int i = VideoTaskNewCacheHelper.LIZ;
                VideoTaskNewCacheHelper.LIZJ(this.LIZLLL, null, new ALambdaS856S0100000_25(this, 360));
                return;
            } else {
                int i2 = VideoTaskNewCacheHelper.LIZ;
                VideoTaskNewCacheHelper.LIZJ(null, this.LIZLLL, new ALambdaS856S0100000_25(this, 361));
                return;
            }
        }
        if (event.getStatus()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId == null) {
                return;
            }
            LIZLLL(curUserId);
            LIZJ();
            return;
        }
        LIZ();
    }

    public static void LIZLLL(String uid) {
        long jLongValue;
        C1103580eiP c1103580eiP;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeUserVideoTasks:");
        sb.append(uid);
        campaignLogger.d("TaskManager", StringBuilderCache.release(sb));
        VideoTaskCacheImpl.LIZ.getClass();
        Intrinsics.checkNotNullParameter(uid, "uid");
        ArrayList arrayList = (ArrayList) VideoTaskCacheImpl.LIZIZ();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ITask iTask = (ITask) it.next();
                if (iTask instanceof C1103580eiP) {
                    C1103580eiP c1103580eiP2 = (C1103580eiP) iTask;
                    Long lLJ = c1103580eiP2.LIZJ.LJ();
                    if (lLJ != null) {
                        jLongValue = lLJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jLongValue > VideoTaskCacheImpl.LIZJ() && VideoTaskCacheImpl.LIZ((InterfaceC1102410egW) iTask)) {
                        C1103650eiW c1103650eiWLIZLLL = VideoTaskCacheImpl.LIZLLL(c1103580eiP2, uid);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("storeTask for user : ");
                        sb2.append(iTask.getTaskKey());
                        sb2.append(",time:");
                        sb2.append(c1103650eiWLIZLLL.LIZJ);
                        ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(iTask.getTaskKey());
                        sb3.append(uid);
                        String strRelease = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("storeTaskForUser ,key is: ");
                        sb4.append(strRelease);
                        sb4.append('}');
                        ALog.i("VideoTaskCacheImpl", StringBuilderCache.release(sb4));
                        VideoTaskCacheImpl.LIZLLL.storeString(strRelease, GsonProtectorUtils.toJson(VideoTaskCacheImpl.LJ, c1103650eiWLIZLLL));
                        if (iTask instanceof C1103580eiP) {
                            c1103580eiP = (C1103580eiP) iTask;
                        } else {
                            c1103580eiP = null;
                        }
                        C1103900eiv c1103900eivLIZLLL = C1103890eiu.LIZLLL(c1103580eiP);
                        String strLIZJ = ((C1103580eiP) iTask).LIZIZ.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        C1103890eiu.LIZ(c1103900eivLIZLLL, "for_user", strLIZJ);
                    }
                }
            }
        }
    }
}
