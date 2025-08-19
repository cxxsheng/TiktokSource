package com.ss.android.ugc.aweme.task.commontask.videotask.impl;

import X.C1103580eiP;
import X.C1103610eiS;
import X.C1103650eiW;
import X.InterfaceC784100Uib;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskExecutor;
import com.ss.android.ugc.aweme.task.commontask.videotask.setting.VideoTaskSystemNewCache;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S0400000_25;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VideoTaskExecutor extends BaseActionTaskExecutor {
    public static final HashMap<String, Function1<ITask, Unit>> LIZLLL = new HashMap<>();
    public static final String LJ = "task has been replace";
    public static final String LJFF = "cache params error";
    public static final String LJI = "task start error";
    public static IExecuteCallback LJII;
    public ActionTaskModel LIZIZ;
    public Function0<Unit> LIZJ;

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final String getTaskType() {
        return "watch_video";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean isUnique() {
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean needPersistence() {
        return true;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean stopOldWhenGlobalTaskIdConflict() {
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean stopOldWhenUniqueConflict() {
        return true;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void pause() {
        ALog.i("VideoTaskExecutor", "pause task");
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void stop() {
        String taskKey;
        C1103580eiP c1103580eiP;
        C1103580eiP c1103580eiP2;
        ALog.i("VideoTaskExecutor", "stop task");
        ActionTaskModel actionTaskModel = this.LIZIZ;
        if (actionTaskModel != null) {
            ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
            C1103650eiW c1103650eiWLIZIZ = C1103610eiS.LIZIZ(actionTaskModel);
            if (c1103650eiWLIZIZ == null || (c1103580eiP2 = c1103650eiWLIZIZ.LIZ) == null || (taskKey = c1103580eiP2.getTaskKey()) == null) {
                taskKey = "";
            }
            ITask iTaskLJIIZILJ = iTaskServiceLJJII.LJIIZILJ(taskKey);
            if ((iTaskLJIIZILJ instanceof C1103580eiP) && (c1103580eiP = (C1103580eiP) iTaskLJIIZILJ) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop task inner:");
                sb.append(actionTaskModel.getGlobalTaskId());
                ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb));
                VideoTaskLifecycleHelper.LIZ.getClass();
                VideoTaskLifecycleHelper.LIZ(c1103580eiP, "task_replace");
            }
        }
    }

    public static void LIZIZ() {
        C1103580eiP c1103580eiP;
        String curUserId;
        IExecuteCallback iExecuteCallback;
        VideoTaskCacheImpl.LIZ.getClass();
        ArrayList arrayList = (ArrayList) VideoTaskCacheImpl.LIZIZ();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ITask iTask = (ITask) it.next();
                if ((iTask instanceof C1103580eiP) && (c1103580eiP = (C1103580eiP) iTask) != null) {
                    C1103580eiP c1103580eiP2 = (C1103580eiP) iTask;
                    Integer numLJIIIZ = c1103580eiP2.LIZJ.LJIIIZ();
                    if (numLJIIIZ != null && numLJIIIZ.intValue() == 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("upgrade Task(");
                        sb.append(c1103580eiP.getTaskKey());
                        sb.append(") data inner leftTime:");
                        sb.append(c1103580eiP.LJII);
                        ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb));
                        Gson gson = C1103610eiS.LIZ;
                        VideoTaskCacheImpl videoTaskCacheImpl = VideoTaskCacheImpl.LIZ;
                        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
                            curUserId = "";
                        }
                        videoTaskCacheImpl.getClass();
                        ActionTaskModel actionTaskModelLIZ = C1103610eiS.LIZ(VideoTaskCacheImpl.LIZLLL(c1103580eiP2, curUserId));
                        if (actionTaskModelLIZ != null && (iExecuteCallback = LJII) != null) {
                            iExecuteCallback.onUpdate(actionTaskModelLIZ);
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void resume(ActionTaskModel actionTaskModel, IExecuteCallback iExecuteCallback) {
        Intrinsics.checkNotNullParameter(actionTaskModel, "actionTaskModel");
        super.resume(actionTaskModel, iExecuteCallback);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS299S0300000_25 aLambdaS299S0300000_25 = new ALambdaS299S0300000_25(iExecuteCallback, actionTaskModel, this, 10);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS299S0300000_25);
    }

    public final void LIZ(final ActionTaskModel actionTaskModel, final ITask task) {
        Intrinsics.checkNotNullParameter(actionTaskModel, "actionTaskModel");
        Intrinsics.checkNotNullParameter(task, "task");
        ALog.i("VideoTaskExecutor", "addTaskListener");
        InterfaceC784100Uib interfaceC784100Uib = new InterfaceC784100Uib() { // from class: X.0eiR
            @Override // X.InterfaceC784100Uib
            public final void LIZ(ITask.State originState, ITask.State destState) {
                Intrinsics.checkNotNullParameter(originState, "originState");
                Intrinsics.checkNotNullParameter(destState, "destState");
                int i = C1101840efb.LIZ[destState.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("on error:");
                            sb.append(actionTaskModel.getGlobalTaskId());
                            ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb));
                            ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                            if (iTaskServiceLJJII != null) {
                                iTaskServiceLJJII.LJIJI(task, this);
                            }
                            this.LIZIZ = null;
                            return;
                        }
                        return;
                    }
                    ALog.i("VideoTaskExecutor", "upgrade Task data");
                    this.getClass();
                    VideoTaskExecutor.LIZIZ();
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFinish:");
                sb2.append(actionTaskModel.getGlobalTaskId());
                ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb2));
                IExecuteCallback iExecuteCallback = VideoTaskExecutor.LJII;
                if (iExecuteCallback != null) {
                    iExecuteCallback.onComplete(actionTaskModel);
                }
                ITaskService iTaskServiceLJJII2 = TaskServiceImpl.LJJII();
                if (iTaskServiceLJJII2 != null) {
                    iTaskServiceLJJII2.LJIJI(task, this);
                }
                this.LIZIZ = null;
            }
        };
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null) {
            iTaskServiceLJJII.LJIIJJI(task, interfaceC784100Uib);
        }
        if (VideoTaskSystemNewCache.LIZ() && this.LIZJ == null) {
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 340);
            this.LIZJ = aLambdaS856S0100000_25;
            ThreadPoolUtils.INSTANCE.getClass();
            ThreadPoolUtils.LIZJ(aLambdaS856S0100000_25);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void execute(ActionTaskModel actionTaskModel, IExecuteCallback iExecuteCallback) {
        Intrinsics.checkNotNullParameter(actionTaskModel, "actionTaskModel");
        super.execute(actionTaskModel, iExecuteCallback);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execute task:");
        sb.append(actionTaskModel.getGlobalTaskId());
        ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb));
        if (LJII == null) {
            LJII = iExecuteCallback;
        }
        ActionTaskModel actionTaskModel2 = this.LIZIZ;
        if (actionTaskModel2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("task replace:");
            sb2.append(actionTaskModel.getGlobalTaskId());
            ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb2));
            IExecuteCallback iExecuteCallback2 = LJII;
            if (iExecuteCallback2 != null) {
                iExecuteCallback2.onFailure(actionTaskModel2, LJ);
            }
            this.LIZIZ = null;
        }
        ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(actionTaskModel, 199);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS144S0400000_25 aLambdaS144S0400000_25 = new ALambdaS144S0400000_25((C1103650eiW) null, (C1103650eiW) actionTaskModel, (ActionTaskModel) this, (VideoTaskExecutor) aLambdaS909S0100000_25, (Function1<? super Boolean, Unit>) 4);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS144S0400000_25);
    }
}
