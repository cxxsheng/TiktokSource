package com.ss.android.ugc.aweme.task.core.impl;

import X.C1103670eiY;
import X.C1103860eir;
import X.C1103970ej2;
import X.C1103980ej3;
import X.C1104020ej7;
import X.C1104370ejg;
import X.C1104890ekW;
import X.C1110640etn;
import X.InterfaceC1102410egW;
import X.InterfaceC1103810eim;
import X.InterfaceC1103960ej1;
import X.InterfaceC1103990ej4;
import X.InterfaceC784100Uib;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskNewCacheHelper;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.api.IUploadCallback;
import com.ss.android.ugc.aweme.task.handler.UGBizTaskManagerHandler;
import com.ss.android.ugc.aweme.task.request.RefreshTaskApi;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IteratorsJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskServiceImpl implements ITaskService {
    public static volatile TaskServiceImpl LIZLLL;
    public final String LIZ = "TaskServiceImpl";
    public final TaskManager LIZIZ;
    public final Lazy LIZJ;

    public static TaskServiceImpl LJJIII() {
        if (LIZLLL == null) {
            synchronized (TaskServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new TaskServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void init() {
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LJIJJ() {
        RefreshTaskApi.LIZ("do_action");
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final ITaskParser getTaskParser() {
        return (TaskParser) this.LIZJ.getValue();
    }

    public static ITaskService LJJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITaskService.class, false);
        if (serviceFromMap != null) {
            return (ITaskService) serviceFromMap;
        }
        return LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final List LJFF() {
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        C1103670eiY c1103670eiY = taskManager.LIZ;
        c1103670eiY.getClass();
        ArrayList arrayList = new ArrayList();
        Enumeration<ITask> enumerationElements = c1103670eiY.LIZ.elements();
        Intrinsics.checkNotNullExpressionValue(enumerationElements, "elements(...)");
        Iterator it = CollectionsKt__IteratorsJVMKt.iterator(enumerationElements);
        while (it.hasNext()) {
            ITask iTask = (ITask) it.next();
            if (Intrinsics.areEqual(iTask.LJII().LJIIIIZZ(), "diversion_reactivate")) {
                arrayList.add(iTask);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success get all task for tag ");
        sb.append("diversion_reactivate");
        sb.append(" , size ");
        sb.append(arrayList.size());
        ALog.d("TaskQueue", StringBuilderCache.release(sb));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final List LJIIL() {
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        C1103670eiY c1103670eiY = taskManager.LIZ;
        c1103670eiY.getClass();
        ArrayList arrayList = new ArrayList();
        Enumeration<ITask> enumerationElements = c1103670eiY.LIZ.elements();
        Intrinsics.checkNotNullExpressionValue(enumerationElements, "elements(...)");
        Iterator it = CollectionsKt__IteratorsJVMKt.iterator(enumerationElements);
        while (it.hasNext()) {
            ITask iTask = (ITask) it.next();
            if (Intrinsics.areEqual(iTask.LJII().LJ(), "watch_video")) {
                arrayList.add(iTask);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success get all task for base type ");
        sb.append("watch_video");
        sb.append(", size ");
        sb.append(arrayList.size());
        ALog.d("TaskQueue", StringBuilderCache.release(sb));
        return arrayList;
    }

    public TaskServiceImpl() throws IllegalAccessException, InstantiationException {
        String str;
        C1103860eir.LIZ.LIZ();
        for (Map.Entry<String, String> entry : C1103860eir.LJFF.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (C1103980ej3.LIZ(key) == null) {
                try {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(value).newInstance();
                    if (objNewInstance instanceof InterfaceC1103990ej4) {
                        boolean zLIZIZ = C1103980ej3.LIZIZ(key, (InterfaceC1103990ej4) objNewInstance);
                        String str2 = this.LIZ;
                        StringBuilder sb = new StringBuilder();
                        sb.append("register handler for task ");
                        sb.append(key);
                        sb.append(' ');
                        if (zLIZIZ) {
                            str = "success";
                        } else {
                            str = "error";
                        }
                        sb.append(str);
                        ALog.i(str2, sb.toString());
                    } else {
                        ALog.w(this.LIZ, "the handler for task " + key + " is not ITaskHandler, check it " + objNewInstance);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.co.im.tas32", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e(this.LIZ, "load class error " + e);
                }
            }
        }
        this.LIZIZ = new TaskManager();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final List LJIILIIL() {
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCacheTaskForType,type:");
        sb.append("pendant_watch_video");
        ALog.i(str, StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        if ("pendant_watch_video".length() == 0) {
            ALog.i(this.LIZ, "getCacheTaskForType, return when null or empty");
            return arrayList;
        }
        Iterator it = ((ArrayList) VideoTaskNewCacheHelper.LIZ()).iterator();
        while (it.hasNext()) {
            ITask iTask = (ITask) it.next();
            if (Intrinsics.areEqual(iTask.LJII().LJIIIZ(), "pendant_watch_video")) {
                String str2 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCacheTaskForType, type match:");
                sb2.append(iTask.getTaskKey());
                ALog.i(str2, StringBuilderCache.release(sb2));
                arrayList.add(iTask);
            } else {
                String str3 = this.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getCacheTaskForType, type not match:");
                sb3.append(iTask.getTaskKey());
                ALog.i(str3, StringBuilderCache.release(sb3));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037 A[PHI: r3
      0x0037: PHI (r3v19 java.lang.String) = (r3v2 java.lang.String), (r3v21 java.lang.String) binds: [B:19:0x0035, B:84:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[PHI: r3
      0x004c: PHI (r3v18 java.lang.String) = (r3v2 java.lang.String), (r3v19 java.lang.String), (r3v20 java.lang.String) binds: [B:19:0x0035, B:82:0x00e8, B:26:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052 A[PHI: r3
      0x0052: PHI (r3v16 java.lang.String) = (r3v18 java.lang.String), (r3v19 java.lang.String) binds: [B:28:0x0050, B:82:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067 A[PHI: r3
      0x0067: PHI (r3v3 java.lang.String) = (r3v16 java.lang.String), (r3v17 java.lang.String), (r3v18 java.lang.String) binds: [B:80:0x00e5, B:35:0x0066, B:28:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d A[PHI: r3
      0x006d: PHI (r3v14 java.lang.String) = (r3v3 java.lang.String), (r3v16 java.lang.String) binds: [B:37:0x006b, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082 A[PHI: r3
      0x0082: PHI (r3v13 java.lang.String) = (r3v3 java.lang.String), (r3v14 java.lang.String), (r3v15 java.lang.String) binds: [B:37:0x006b, B:78:0x00e2, B:44:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088 A[PHI: r3
      0x0088: PHI (r3v11 java.lang.String) = (r3v13 java.lang.String), (r3v14 java.lang.String) binds: [B:46:0x0086, B:78:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d A[PHI: r3
      0x009d: PHI (r3v4 java.lang.String) = (r3v11 java.lang.String), (r3v12 java.lang.String), (r3v13 java.lang.String) binds: [B:76:0x00df, B:53:0x009c, B:46:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3 A[PHI: r3
      0x00a3: PHI (r3v9 java.lang.String) = (r3v4 java.lang.String), (r3v11 java.lang.String) binds: [B:55:0x00a1, B:76:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8 A[PHI: r3
      0x00b8: PHI (r3v8 java.lang.String) = (r3v4 java.lang.String), (r3v9 java.lang.String), (r3v10 java.lang.String) binds: [B:55:0x00a1, B:74:0x00dc, B:62:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be A[PHI: r3
      0x00be: PHI (r3v6 java.lang.String) = (r3v8 java.lang.String), (r3v9 java.lang.String) binds: [B:64:0x00bc, B:74:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIJ() {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl.LJIJ():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final InterfaceC1103990ej4 LJIILJJIL(String taskType) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        return C1103980ej3.LIZ(taskType);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final ITask LJIILL(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return this.LIZIZ.LIZIZ(task);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final boolean LIZ(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        taskManager.LIZIZ.LIZ(task, ITask.State.START);
        return taskManager.LIZJ.LIZ(task, ITask.Lifecycle.ACTIVE);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LIZJ(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        taskManager.LIZIZ.LIZ(task, ITask.State.ERROR);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LJII(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        taskManager.LIZIZ.LIZ(task, ITask.State.SUBMITTED);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LJIIIIZZ(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        taskManager.LIZIZ.LIZ(task, ITask.State.STOP);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LJIILLIIL(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        taskManager.LIZIZ.LIZ(task, ITask.State.SUBMITTING);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final boolean LJIJJLI(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        return taskManager.LIZJ.LIZ(task, ITask.Lifecycle.EXPIRED);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LJIL(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        taskManager.LIZIZ.LIZ(task, ITask.State.PAUSE);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LJJ(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        taskManager.LIZIZ.LIZ(task, ITask.State.RUNNING);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LJJI(ITask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        taskManager.LIZIZ.LIZ(task, ITask.State.FINISH);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final ITask LJIIZILJ(String taskKey) {
        String str;
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        C1103670eiY c1103670eiY = taskManager.LIZ;
        c1103670eiY.getClass();
        ITask iTask = c1103670eiY.LIZ.get(taskKey);
        StringBuilder sb = StringBuilderCache.get();
        if (iTask != null) {
            str = "success";
        } else {
            str = "fail";
        }
        sb.append(str);
        sb.append(" get task ");
        sb.append(iTask);
        ALog.d("TaskQueue", StringBuilderCache.release(sb));
        return iTask;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final List<ITask> LIZIZ(String taskType) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        C1103670eiY c1103670eiY = taskManager.LIZ;
        c1103670eiY.getClass();
        ArrayList arrayList = new ArrayList();
        Enumeration<ITask> enumerationElements = c1103670eiY.LIZ.elements();
        Intrinsics.checkNotNullExpressionValue(enumerationElements, "elements(...)");
        Iterator it = CollectionsKt__IteratorsJVMKt.iterator(enumerationElements);
        while (it.hasNext()) {
            ITask iTask = (ITask) it.next();
            if (Intrinsics.areEqual(iTask.LJII().LJIIIZ(), taskType)) {
                arrayList.add(iTask);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success get all task for type ");
        sb.append(taskType);
        sb.append(", size ");
        sb.append(arrayList.size());
        ALog.d("TaskQueue", StringBuilderCache.release(sb));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final boolean LJ(ITask task) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(task, "task");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        C1103670eiY c1103670eiY = taskManager.LIZ;
        c1103670eiY.getClass();
        if (c1103670eiY.LIZ.contains(task)) {
            z = false;
        } else {
            c1103670eiY.LIZ.put(task.getTaskKey(), task);
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        sb.append(str);
        sb.append(" add task ");
        sb.append(task);
        ALog.d("TaskQueue", StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final C1103970ej2 LJIIIZ(ITask task) {
        long jLJIIIIZZ;
        Long lLIZJ;
        long jLongValue;
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZIZ.getClass();
        boolean z = task instanceof InterfaceC1102410egW;
        if (z) {
            InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) task;
            Long lLIZJ2 = interfaceC1102410egW.LIZLLL().LIZJ();
            if (lLIZJ2 != null) {
                jLongValue = lLIZJ2.longValue();
            } else {
                jLongValue = 300;
            }
            jLJIIIIZZ = (jLongValue * 1000) - interfaceC1102410egW.LJIIIIZZ();
        } else {
            jLJIIIIZZ = -1;
        }
        if (task instanceof InterfaceC1103810eim) {
            ((InterfaceC1103810eim) task).LJIIIIZZ();
        }
        if (z && (lLIZJ = ((InterfaceC1102410egW) task).LIZLLL().LIZJ()) != null) {
            lLIZJ.longValue();
        }
        return new C1103970ej2(jLJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public void onSendEvent(String eventName, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1104890ekW.LJIIIZ(eventName, map);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final <T> T LJI(Class<T> clazz, boolean z) {
        UGBizTaskManagerHandler uGBizTaskManagerHandler;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1103990ej4 interfaceC1103990ej4LIZ = C1103980ej3.LIZ("biz_task_manager");
        if (!(interfaceC1103990ej4LIZ instanceof UGBizTaskManagerHandler) || (uGBizTaskManagerHandler = (UGBizTaskManagerHandler) interfaceC1103990ej4LIZ) == null) {
            return null;
        }
        return (T) uGBizTaskManagerHandler.getBusinessExtraData(clazz, z);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LJIIJ(String taskType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task ");
        sb.append(taskType);
        sb.append(" finish");
        ALog.i(str, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(taskType, "mole_share_video")) {
            C1104890ekW.LJIIIZ("mole_share_video", map);
            ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
            if (iCoinShareManagerServiceLJJIJLIJ != null) {
                iCoinShareManagerServiceLJJIJLIJ.LJIJJLI();
                return;
            }
            return;
        }
        C1104890ekW.LJIIIZ(taskType, map);
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final C1110640etn LIZLLL(String enterFrom, String sceneName) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        C1110640etn c1110640etnLJJIIJ = LJJIIJ(enterFrom, sceneName, "mole_friend_widget_guide");
        if (c1110640etnLJJIIJ == null && (c1110640etnLJJIIJ = LJJIIJ(enterFrom, sceneName, "mole_message_widget_guide")) == null && (c1110640etnLJJIIJ = LJJIIJ(enterFrom, sceneName, "mole_follow_widget_guide")) == null && (c1110640etnLJJIIJ = LJJIIJ(enterFrom, sceneName, "friend_widget_guide")) == null && (c1110640etnLJJIIJ = LJJIIJ(enterFrom, sceneName, "message_widget_guide")) == null && (c1110640etnLJJIIJ = LJJIIJ(enterFrom, sceneName, "follow_widget_guide")) == null && (c1110640etnLJJIIJ = LJJIIJ(enterFrom, sceneName, "mall_widget_guide_create")) == null) {
            c1110640etnLJJIIJ = LJJIIJ(enterFrom, sceneName, "mole_mall_widget_guide_create");
        }
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentIncentiveWidgetInfo data is ");
        sb.append(c1110640etnLJJIIJ);
        ALog.d(str, StringBuilderCache.release(sb));
        return c1110640etnLJJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final boolean LJIIJJI(ITask task, InterfaceC784100Uib listener) {
        boolean zAdd;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        TaskStateMachine taskStateMachine = taskManager.LIZIZ;
        taskStateMachine.getClass();
        synchronized (taskStateMachine.LIZ) {
            zAdd = false;
            if (taskStateMachine.LIZ.containsKey(task)) {
                ArrayList<InterfaceC784100Uib> arrayList = taskStateMachine.LIZ.get(task);
                if (arrayList != null) {
                    zAdd = arrayList.add(listener);
                }
            } else {
                taskStateMachine.LIZ.put(task, CollectionsKt__CollectionsKt.arrayListOf(listener));
                zAdd = true;
            }
        }
        return zAdd;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final boolean LJIJI(ITask task, InterfaceC784100Uib listener) {
        boolean zRemove;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TaskManager taskManager = this.LIZIZ;
        taskManager.getClass();
        TaskStateMachine taskStateMachine = taskManager.LIZIZ;
        taskStateMachine.getClass();
        synchronized (taskStateMachine.LIZ) {
            ArrayList<InterfaceC784100Uib> arrayList = taskStateMachine.LIZ.get(task);
            if (arrayList != null) {
                zRemove = arrayList.remove(listener);
            } else {
                zRemove = false;
            }
            ArrayList<InterfaceC784100Uib> arrayList2 = taskStateMachine.LIZ.get(task);
            if (arrayList2 != null && arrayList2.size() == 0) {
                taskStateMachine.LIZ.remove(task);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("success remove listener ");
            sb.append(listener);
            sb.append(", current task listeners size ");
            ArrayList<InterfaceC784100Uib> arrayList3 = taskStateMachine.LIZ.get(task);
            if (arrayList3 != null) {
                numValueOf = Integer.valueOf(arrayList3.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", current listeners ");
            sb.append(taskStateMachine.LIZ.size());
            ALog.d("TaskStateMachine", StringBuilderCache.release(sb));
        }
        return zRemove;
    }

    public static C1110640etn LJJIIJ(String str, String str2, String str3) {
        InterfaceC1103960ej1 interfaceC1103960ej1;
        C1110640etn widgetIncentiveInfo;
        List<C1104020ej7> listLIZLLL;
        List<C1104020ej7> listLIZLLL2;
        InterfaceC1103990ej4 interfaceC1103990ej4LIZ = C1103980ej3.LIZ(str3);
        if ((interfaceC1103990ej4LIZ instanceof InterfaceC1103960ej1) && (interfaceC1103960ej1 = (InterfaceC1103960ej1) interfaceC1103990ej4LIZ) != null && (widgetIncentiveInfo = interfaceC1103960ej1.getWidgetIncentiveInfo()) != null && (listLIZLLL = widgetIncentiveInfo.LIZLLL()) != null && (!listLIZLLL.isEmpty()) && (listLIZLLL2 = widgetIncentiveInfo.LIZLLL()) != null) {
            for (C1104020ej7 c1104020ej7 : listLIZLLL2) {
                if (Intrinsics.areEqual(c1104020ej7.LIZ(), str) && Intrinsics.areEqual(c1104020ej7.LIZIZ(), str2)) {
                    return widgetIncentiveInfo;
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskService
    public final void LJJIFFI(Map<Object, ? extends Object> params, IUploadCallback uploadCallback, String host, String path) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        TaskSubmitter taskSubmitter = new TaskSubmitter();
        C1104370ejg c1104370ejg = new C1104370ejg(host, path, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(':');
        sb.append(SpecActUtilImpl.LIZIZ().getServerTime() * 1000);
        String uniqueId = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        taskSubmitter.LJ = uniqueId;
        taskSubmitter.LIZ(c1104370ejg);
        taskSubmitter.LIZLLL(new ALambdaS909S0100000_25(uploadCallback, 203), new ALambdaS962S0100000_25(uploadCallback, 20), params, true);
    }
}
