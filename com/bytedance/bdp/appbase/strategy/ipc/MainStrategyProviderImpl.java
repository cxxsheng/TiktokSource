package com.bytedance.bdp.appbase.strategy.ipc;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.bdp.appbase.strategy.ipc.TaskResultIpcWrapper;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS131S0400000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MainStrategyProviderImpl implements MainStrategyProvider {
    @Override // com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider
    public void pornCheck(TaskConfig taskConfig, JSONObject data, @Callback final IpcBaseCallback<TaskResultIpcWrapper> ipcBaseCallback) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(data, "data");
        Object objOpt = data.opt("snapshot_file_path");
        TaskResultCallback taskResultCallback = null;
        if (objOpt instanceof String) {
            str = (String) objOpt;
        } else {
            str = null;
        }
        data.put("snapshot", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str));
        if (ipcBaseCallback != null) {
            taskResultCallback = new TaskResultCallback() { // from class: X.0Icl
                @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
                public final void onResult(boolean z, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) {
                    ipcBaseCallback.onResponse(100, null, new TaskResultIpcWrapper(z, strategyError, jSONObject, jSONObject2, pitayaPackageInfo));
                }
            };
        }
        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).pornCheck(taskConfig, taskResultCallback, data);
    }

    @Override // com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider
    public void executeModel(TaskConfig taskConfig, JSONObject jSONObject, Map<String, String> imageData, IpcBaseCallback<TaskResultIpcWrapper> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(imageData, "imageData");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS131S0400000_11((Map) imageData, (Map<String, String>) ipcBaseCallback, (IpcBaseCallback<TaskResultIpcWrapper>) taskConfig, (TaskConfig) jSONObject, (JSONObject) 2));
    }

    @Override // com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider
    public void inference(TaskConfig taskConfig, JSONObject jSONObject, boolean z, final IpcBaseCallback<TaskResultIpcWrapper> ipcBaseCallback) {
        TaskResultCallback taskResultCallback;
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        if (ipcBaseCallback != null) {
            taskResultCallback = new TaskResultCallback() { // from class: X.0Icj
                @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
                public final void onResult(boolean z2, StrategyError strategyError, JSONObject jSONObject2, JSONObject jSONObject3, PitayaPackageInfo pitayaPackageInfo) {
                    ipcBaseCallback.onResponse(100, null, new TaskResultIpcWrapper(z2, strategyError, jSONObject2, jSONObject3, pitayaPackageInfo));
                }
            };
        } else {
            taskResultCallback = null;
        }
        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).inference(taskConfig, taskResultCallback, jSONObject, z);
    }

    @Override // com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider
    public void inference(final TaskConfig taskConfig, final JSONObject jSONObject, final Map<String, String> bitmapsInputFileAbsPaths, final boolean z, @Callback final IpcBaseCallback<TaskResultIpcWrapper> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(bitmapsInputFileAbsPaths, "bitmapsInputFileAbsPaths");
        BdpPool.execute(BdpTask.TaskType.IO, new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProviderImpl.inference.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                TaskResultCallback taskResultCallback;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<T> it = bitmapsInputFileAbsPaths.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile((String) entry.getValue());
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                        linkedHashMap.put(entry.getKey(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("inference() ipc 通信。图片入参文件转 bitmap 为 null\nbitmapFile = ");
                        sb.append((String) entry.getValue());
                        BdpLogger.e("MainStrategyProviderImpl", StringBuilderCache.release(sb));
                    }
                }
                final IpcBaseCallback<TaskResultIpcWrapper> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    taskResultCallback = new TaskResultCallback() { // from class: X.0Ici
                        @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
                        public final void onResult(boolean z2, StrategyError strategyError, JSONObject jSONObject2, JSONObject jSONObject3, PitayaPackageInfo pitayaPackageInfo) {
                            ipcBaseCallback2.onResponse(100, null, new TaskResultIpcWrapper(z2, strategyError, jSONObject2, jSONObject3, pitayaPackageInfo));
                        }
                    };
                } else {
                    taskResultCallback = null;
                }
                ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).inference(taskConfig, taskResultCallback, jSONObject, linkedHashMap, z);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.strategy.ipc.MainStrategyProvider
    public void partialBlankCheck(String str, TaskConfig taskConfig, JSONObject data, boolean z, @Callback final IpcBaseCallback<TaskResultIpcWrapper> ipcCallback) {
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(ipcCallback, "ipcCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「半白屏检测」snapshotFilePath = ");
        sb.append(str);
        BdpLogger.i("MainStrategyProviderImpl", StringBuilderCache.release(sb));
        ((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).partialBlankCheck(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str), taskConfig, data, new TaskResultCallback() { // from class: X.0Ick
            @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
            public final void onResult(boolean z2, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) {
                ipcCallback.onResponse(100, null, new TaskResultIpcWrapper(z2, strategyError, jSONObject, jSONObject2, pitayaPackageInfo));
            }
        }, z);
    }
}
