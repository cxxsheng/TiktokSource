package com.bytedance.minigame.preload;

import X.C472360IXn;
import X.C474850Icy;
import android.app.Application;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.preload.ForcePreloadManager;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class UnityGamePreloadManager {
    public static final UnityGamePreloadManager INSTANCE = new UnityGamePreloadManager();
    public static final AtomicInteger mPriGroup = new AtomicInteger(-1);
    public static final ArrayList<UnityGamePreloadTask> mPriorityList = new ArrayList<>();
    public static final ArrayList<PreloadTask> mRunningTasks = new ArrayList<>();
    public static final Lazy mDisablePreDownload$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(284));
    public static final PreloadTask.PreloadStateListener defaultStateListener = new PreloadTask.PreloadStateListener() { // from class: com.bytedance.minigame.preload.UnityGamePreloadManager$defaultStateListener$1
        @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
        public void onPreloadProgress(PreloadTask preloadTask, int i) {
            Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
        }

        @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
        public void onPreloadPause(PreloadTask preloadTask) {
            Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadTaskId:");
            sb.append(preloadTask.taskId);
            sb.append(" default onPreloadPause");
            BdpLogger.i("UnityGamePreloadManager", StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
        public void onPreloadResume(PreloadTask preloadTask) {
            Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadTaskId:");
            sb.append(preloadTask.taskId);
            sb.append(" default onPreloadResume");
            BdpLogger.i("UnityGamePreloadManager", StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
        public void onPreloadStart(PreloadTask preloadTask) {
            Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadTaskId:");
            sb.append(preloadTask.taskId);
            sb.append(" default onPreloadStart");
            BdpLogger.i("UnityGamePreloadManager", StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
        public void onPreloadCancel(PreloadTask preloadTask, String reason) {
            Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            Intrinsics.checkNotNullParameter(reason, "reason");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadTaskId:");
            sb.append(preloadTask.taskId);
            sb.append(" default onPreloadCancel");
            BdpLogger.i("UnityGamePreloadManager", StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
        public void onPreloadFail(PreloadTask preloadTask, String errMsg) {
            Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadTaskId:");
            sb.append(preloadTask.taskId);
            sb.append(" default onPreloadFail");
            BdpLogger.i("UnityGamePreloadManager", StringBuilderCache.release(sb));
        }

        @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
        public void onPreloadFinish(PreloadTask preloadTask, MiniAppFileDao fileDao) {
            Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            Intrinsics.checkNotNullParameter(fileDao, "fileDao");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadTaskId:");
            sb.append(preloadTask.taskId);
            sb.append(" default onPreloadFinish");
            BdpLogger.i("UnityGamePreloadManager", StringBuilderCache.release(sb));
        }
    };

    public final PreloadTask.PreloadStateListener getDefaultStateListener() {
        return defaultStateListener;
    }

    private final boolean getMDisablePreDownload() {
        return ((Boolean) mDisablePreDownload$delegate.getValue()).booleanValue();
    }

    public final void enablePreDownload() {
        BdpLogger.i("UnityGamePreloadManager", "enablePreDownload");
        if (!getMDisablePreDownload()) {
            return;
        }
        tryScheduleTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object] */
    @JvmStatic
    public static final void tryScheduleTask() {
        if (INSTANCE.getMDisablePreDownload()) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList<PreloadTask> arrayList = mRunningTasks;
        synchronized (arrayList) {
            if (arrayList.size() >= 2) {
                return;
            }
            ArrayList<UnityGamePreloadTask> arrayList2 = mPriorityList;
            synchronized (arrayList2) {
                if (arrayList2.isEmpty()) {
                    return;
                }
                UnityGamePreloadTask unityGamePreloadTask = arrayList2.get(0);
                Intrinsics.checkNotNullExpressionValue(unityGamePreloadTask, "mPriorityList[0]");
                if (unityGamePreloadTask.triggerType == TriggerType.silence) {
                    Iterator<PreloadTask> it = arrayList.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (it.next().triggerType == TriggerType.silence) {
                            i++;
                        }
                    }
                    if (i >= 1) {
                        return;
                    }
                }
                ?? Remove = mPriorityList.remove(0);
                Intrinsics.checkNotNullExpressionValue(Remove, "mPriorityList.removeAt(0)");
                objectRef.element = Remove;
                mRunningTasks.add(Remove);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(((PreloadTask) objectRef.element).taskId);
                sb.append(" tryScheduleTask");
                BdpLogger.i("UnityGamePreloadManager", StringBuilderCache.release(sb));
                ((PreloadTask) objectRef.element).getTask().certain(new ALambdaS998S0100000_11(objectRef, (Ref.ObjectRef<C474850Icy>) 17)).start();
            }
        }
    }

    @JvmStatic
    public static final int getEntryPriority(BdpAppPreloadEntity bdpAppPreloadEntity) {
        int downloadPriority = bdpAppPreloadEntity.getDownloadPriority();
        if (downloadPriority != 1) {
            if (downloadPriority != 2) {
                return -1;
            }
            return -3;
        }
        return -2;
    }

    @JvmStatic
    public static final void putTaskToQueue(UnityGamePreloadTask task) {
        UnityGamePreloadTask unityGamePreloadTaskRemove;
        Intrinsics.checkNotNullParameter(task, "task");
        ArrayList<UnityGamePreloadTask> arrayList = mPriorityList;
        synchronized (arrayList) {
            arrayList.add(0, task);
            CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
            if (arrayList.size() > 18) {
                unityGamePreloadTaskRemove = arrayList.remove(arrayList.size() - 1);
            } else {
                unityGamePreloadTaskRemove = null;
            }
        }
        UnityGamePreloadTask unityGamePreloadTask = unityGamePreloadTaskRemove;
        if (unityGamePreloadTask != null) {
            unityGamePreloadTask.stateListener.onPreloadCancel(unityGamePreloadTask, "exceed_queue_limit");
            BdpPreloadTimelineUtil.pkgDownloadFailed(unityGamePreloadTask.preloadId, "cancel", "exceed_queue_limit");
        }
        tryScheduleTask();
    }

    @JvmStatic
    public static final SchemaInfo replaceSchema(SchemaInfo entity, ExtraParams extraParams) {
        String scene;
        String launchFrom;
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (extraParams == null) {
            return entity;
        }
        SchemaInfo schemaInfo = extraParams.getSchemaInfo();
        String location = null;
        if (schemaInfo != null) {
            scene = schemaInfo.getScene();
        } else {
            scene = null;
        }
        SchemaInfo schemaInfo2 = extraParams.getSchemaInfo();
        if (schemaInfo2 != null) {
            launchFrom = schemaInfo2.getLaunchFrom();
        } else {
            launchFrom = null;
        }
        SchemaInfo schemaInfo3 = extraParams.getSchemaInfo();
        if (schemaInfo3 != null) {
            location = schemaInfo3.getLocation();
        }
        if ((scene == null || scene.length() == 0) && ((launchFrom == null || launchFrom.length() == 0) && (location == null || location.length() == 0))) {
            return entity;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(entity);
        if (scene != null && scene.length() != 0) {
            builder.scene(scene);
        }
        if (launchFrom != null && launchFrom.length() != 0) {
            builder.bdpLogLaunchFrom(launchFrom);
        }
        if (location != null && location.length() != 0) {
            builder.bdpLogLocation(location);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return schemaInfoBuild;
        }
        return entity;
    }

    @JvmStatic
    public static final void startPreloadUnityGame(List<? extends BdpAppPreloadEntity> list, ExtraParams extraParams, PreloadTask.PreloadStateListener preloadStateListener) {
        TriggerType triggerType;
        String preloadId;
        int iDecrementAndGet;
        HashMap<String, String> map;
        ExtraParams extraParamsCreate;
        PreloadTask.PreloadStateListener preloadStateListener2;
        String innerPreloadType;
        if (list == null) {
            return;
        }
        INSTANCE.enablePreDownload();
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        HashMap<String, String> map2 = null;
        if (extraParams == null || (innerPreloadType = extraParams.getInnerPreloadType()) == null || !Intrinsics.areEqual("silence", innerPreloadType) || (triggerType = TriggerType.silence) == null) {
            triggerType = TriggerType.preload;
        }
        if (extraParams == null || (preloadId = extraParams.getPreloadId()) == null) {
            preloadId = "";
        }
        if (triggerType == TriggerType.silence) {
            iDecrementAndGet = 0;
        } else {
            iDecrementAndGet = mPriGroup.decrementAndGet() * 10;
        }
        for (BdpAppPreloadEntity bdpAppPreloadEntity : list) {
            int entryPriority = iDecrementAndGet + getEntryPriority(bdpAppPreloadEntity);
            SchemaInfo schemaInfo = bdpAppPreloadEntity.getSchemaInfo();
            if (schemaInfo != null) {
                SchemaInfo schemaInfoReplaceSchema = replaceSchema(schemaInfo, extraParams);
                ForcePreloadManager forcePreloadManager = ForcePreloadManager.INSTANCE;
                if (extraParams != null) {
                    map = extraParams.extraMap;
                } else {
                    map = map2;
                }
                boolean zIsNeedForcePreload = forcePreloadManager.isNeedForcePreload(schemaInfoReplaceSchema, map);
                Intrinsics.checkNotNullExpressionValue(context, "context");
                if (extraParams == null) {
                    extraParamsCreate = ExtraParams.Companion.create(map2);
                } else {
                    extraParamsCreate = extraParams;
                }
                if (preloadStateListener == null) {
                    preloadStateListener2 = defaultStateListener;
                } else {
                    preloadStateListener2 = preloadStateListener;
                }
                UnityGamePreloadTask unityGamePreloadTask = new UnityGamePreloadTask(context, schemaInfoReplaceSchema, extraParamsCreate, iDecrementAndGet, entryPriority, triggerType, zIsNeedForcePreload, preloadId, preloadStateListener2, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(unityGamePreloadTask.taskId);
                sb.append(" put preload task to queue appId:");
                BdpLogger.i("UnityGamePreloadManager", StringBuilderCache.release(sb), bdpAppPreloadEntity.getAppId(), " triggerType:", triggerType, "priority:", Integer.valueOf(entryPriority));
                putTaskToQueue(unityGamePreloadTask);
            }
            map2 = null;
        }
    }

    @JvmStatic
    public static final void startSilenceUpdateUcGame(Context context, List<C472360IXn> list, ExtraParams extraParams, PreloadTask.PreloadStateListener preloadStateListener) {
        ExtraParams extraParams2;
        PreloadTask.PreloadStateListener preloadStateListener2;
        ExtraParams extraParamsCreate = extraParams;
        Intrinsics.checkNotNullParameter(context, "context");
        if (list == null) {
            return;
        }
        if (extraParamsCreate == null) {
            extraParamsCreate = ExtraParams.Companion.create((Map<String, String>) null);
        }
        String preloadId = extraParamsCreate.getPreloadId();
        for (C472360IXn c472360IXn : list) {
            int entryPriority = getEntryPriority(c472360IXn);
            SchemaInfo schemaInfo = c472360IXn.getSchemaInfo();
            if (schemaInfo != null) {
                SchemaInfo schemaInfoReplaceSchema = replaceSchema(schemaInfo, extraParamsCreate);
                TriggerType triggerType = TriggerType.silence;
                if (preloadStateListener == null) {
                    preloadStateListener2 = defaultStateListener;
                } else {
                    preloadStateListener2 = preloadStateListener;
                }
                extraParams2 = extraParamsCreate;
                UnityGamePreloadTask unityGamePreloadTask = new UnityGamePreloadTask(context, schemaInfoReplaceSchema, extraParams2, 0, entryPriority, triggerType, false, preloadId, preloadStateListener2, c472360IXn.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("silenceUpdateTask:");
                sb.append(unityGamePreloadTask.taskId);
                sb.append(" put preload task to queue appId:");
                BdpLogger.i("UnityGamePreloadManager", StringBuilderCache.release(sb), c472360IXn.getAppId(), "priority:", Integer.valueOf(entryPriority));
                putTaskToQueue(unityGamePreloadTask);
            } else {
                extraParams2 = extraParamsCreate;
            }
            extraParamsCreate = extraParams2;
        }
    }
}
