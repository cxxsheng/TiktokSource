package com.bytedance.bdp.app.miniapp.pkg.preload;

import X.C0IYV;
import X.C474850Icy;
import android.app.Application;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.tt.miniapp.trust.BdpTrustHelperService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class MiniAppPreloadManager {
    public static final AtomicInteger LIZ;
    public static final ArrayList<PreloadTask> LIZIZ;
    public static final ArrayList<PreloadTask> LIZJ;
    public static final C0IYV LIZLLL;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0IYV] */
    static {
        new MiniAppPreloadManager();
        LIZ = new AtomicInteger(-1);
        LIZIZ = new ArrayList<>();
        LIZJ = new ArrayList<>();
        LIZLLL = new PreloadTask.PreloadStateListener() { // from class: X.0IYV
            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadProgress(PreloadTask preloadTask, int i) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadPause(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" default onPreloadPause");
                BdpLogger.i("MiniAppPreloadManager", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadResume(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" default onPreloadResume");
                BdpLogger.i("MiniAppPreloadManager", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadStart(PreloadTask preloadTask) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" default onPreloadStart");
                BdpLogger.i("MiniAppPreloadManager", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadCancel(PreloadTask preloadTask, String reason) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" default onPreloadCancel");
                BdpLogger.i("MiniAppPreloadManager", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadFail(PreloadTask preloadTask, String errMsg) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" default onPreloadFail");
                BdpLogger.i("MiniAppPreloadManager", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask.PreloadStateListener
            public final void onPreloadFinish(PreloadTask preloadTask, MiniAppFileDao fileDao) {
                Intrinsics.checkNotNullParameter(preloadTask, "preloadTask");
                Intrinsics.checkNotNullParameter(fileDao, "fileDao");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" default onPreloadFinish");
                BdpLogger.i("MiniAppPreloadManager", StringBuilderCache.release(sb));
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object] */
    @JvmStatic
    public static final void LIZJ() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList<PreloadTask> arrayList = LIZJ;
        synchronized (arrayList) {
            if (arrayList.size() >= 2) {
                return;
            }
            ArrayList<PreloadTask> arrayList2 = LIZIZ;
            synchronized (arrayList2) {
                if (arrayList2.isEmpty()) {
                    return;
                }
                PreloadTask preloadTask = arrayList2.get(0);
                Intrinsics.checkNotNullExpressionValue(preloadTask, "mPriorityList[0]");
                if (preloadTask.triggerType == TriggerType.silence) {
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
                ?? Remove = LIZIZ.remove(0);
                Intrinsics.checkNotNullExpressionValue(Remove, "mPriorityList.removeAt(0)");
                objectRef.element = Remove;
                LIZJ.add(Remove);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(((PreloadTask) objectRef.element).taskId);
                sb.append(" tryScheduleTask");
                BdpLogger.i("MiniAppPreloadManager", StringBuilderCache.release(sb));
                ((PreloadTask) objectRef.element).getTask().certain(new ALambdaS998S0100000_11(objectRef, (Ref.ObjectRef<C474850Icy>) 10)).start();
            }
        }
    }

    @JvmStatic
    public static final void LIZ(PreloadTask task) {
        PreloadTask preloadTaskRemove;
        Intrinsics.checkNotNullParameter(task, "task");
        ArrayList<PreloadTask> arrayList = LIZIZ;
        synchronized (arrayList) {
            arrayList.add(0, task);
            CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
            if (arrayList.size() > 18) {
                preloadTaskRemove = arrayList.remove(arrayList.size() - 1);
            } else {
                preloadTaskRemove = null;
            }
        }
        PreloadTask preloadTask = preloadTaskRemove;
        if (preloadTask != null) {
            preloadTask.stateListener.onPreloadCancel(preloadTask, "exceed_queue_limit");
            BdpPreloadTimelineUtil.pkgDownloadFailed(preloadTask.preloadId, "cancel", "exceed_queue_limit");
        }
        LIZJ();
    }

    @JvmStatic
    public static final SchemaInfo LIZIZ(SchemaInfo entity, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (map == null) {
            return entity;
        }
        String str = map.get(Scene.SCENE_SERVICE);
        String str2 = map.get("launch_from");
        String str3 = map.get("location");
        if ((str == null || str.length() == 0) && ((str2 == null || str2.length() == 0) && (str3 == null || str3.length() == 0))) {
            return entity;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(entity);
        if (str != null && str.length() != 0) {
            builder.scene(str);
        }
        if (str2 != null && str2.length() != 0) {
            builder.bdpLogLaunchFrom(str2);
        }
        if (str3 != null && str3.length() != 0) {
            builder.bdpLogLocation(str3);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return schemaInfoBuild;
        }
        return entity;
    }

    @JvmStatic
    public static final void startPreloadMiniApp(List<? extends BdpAppPreloadEntity> list, ExtraParams extraParams, PreloadTask.PreloadStateListener preloadStateListener) {
        TriggerType triggerType;
        int iDecrementAndGet;
        int i;
        PreloadTask.PreloadStateListener preloadStateListener2;
        ExtraParams extraParamsCreate = extraParams;
        if (list == null) {
            return;
        }
        if (extraParamsCreate == null) {
            extraParamsCreate = ExtraParams.Companion.create((Map<String, String>) null);
        }
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        String innerPreloadType = extraParamsCreate.getInnerPreloadType();
        if (!Intrinsics.areEqual("silence", innerPreloadType) || innerPreloadType == null || (triggerType = TriggerType.silence) == null) {
            triggerType = TriggerType.preload;
        }
        String preloadId = extraParamsCreate.getPreloadId();
        if (triggerType == TriggerType.silence) {
            iDecrementAndGet = 0;
        } else {
            iDecrementAndGet = LIZ.decrementAndGet() * 10;
        }
        for (BdpAppPreloadEntity entity : list) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            int downloadPriority = entity.getDownloadPriority();
            if (downloadPriority != 1) {
                if (downloadPriority != 2) {
                    i = -1;
                } else {
                    i = -3;
                }
            } else {
                i = -2;
            }
            int i2 = iDecrementAndGet + i;
            SchemaInfo schemaInfo = entity.getSchemaInfo();
            if (schemaInfo != null && schemaInfo.getTechType() != 7) {
                SchemaInfo schemaInfoLIZIZ = LIZIZ(schemaInfo, extraParamsCreate.extraMap);
                boolean zIsNeedForcePreload = ForcePreloadManager.INSTANCE.isNeedForcePreload(schemaInfoLIZIZ, extraParamsCreate.extraMap);
                Intrinsics.checkNotNullExpressionValue(context, "context");
                if (preloadStateListener == null) {
                    preloadStateListener2 = LIZLLL;
                } else {
                    preloadStateListener2 = preloadStateListener;
                }
                PreloadTask preloadTask = new PreloadTask(context, schemaInfoLIZIZ, extraParamsCreate, iDecrementAndGet, i2, triggerType, zIsNeedForcePreload, preloadId, preloadStateListener2, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskId:");
                sb.append(preloadTask.taskId);
                sb.append(" put preload task to queue appId:");
                BdpLogger.i("MiniAppPreloadManager", StringBuilderCache.release(sb), entity.getAppId(), " triggerType:", triggerType, "priority:", Integer.valueOf(i2));
                LIZ(preloadTask);
                IBdpService service = BdpManager.getInst().getService(BdpTrustHelperService.class);
                Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(Bdp…elperService::class.java)");
                BdpTrustHelperService.DefaultImpls.preloadBullet$default((BdpTrustHelperService) service, "preloadMiniapp", schemaInfoLIZIZ, false, 4, null);
            }
        }
    }
}
