package com.ss.android.ugc.aweme.legoimpl.task;

import X.C1237240iBz;
import X.C1DWT;
import X.C2268221DjV;
import X.InterfaceC1237250iC0;
import android.content.Context;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.experiment.EffectSensitiveMemOpt;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;

/* loaded from: classes44.dex */
public final class DCPreloadEffectTask extends AVLegoTask {
    public static final AtomicBoolean a = new AtomicBoolean();

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        final List<String> listPreloadEffectList;
        List<String> listPreloadEffectList2;
        String strJoinToString$default;
        if (!a.compareAndSet(false, true) || context == null || FileCacheManagerServiceImpl.LJIIJ().isDeepCleanDowngrade()) {
            return;
        }
        C1DWT c1dwt = C1DWT.LIZIZ;
        ToolsLogUtil.i(c1dwt, "DCPreloadEffectTask", "DCPreloadEffectTask run");
        String strJoinToString$default2 = null;
        if (StoryOptimizeSwitch.LJI() && !C2268221DjV.LIZ().getAccountService().isTeenModeOn() && DeviceInfo.getAvailableInternalStorageSize() / 1073741824 > 5 && !((Boolean) EffectSensitiveMemOpt.LIZ.getValue()).booleanValue()) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().preloadEffect("");
        }
        if (AvOutsideServiceImpl.LIZ().abTestService().enablePreloadEffectBootFinish() && (listPreloadEffectList2 = AvOutsideServiceImpl.LIZ().abTestService().preloadEffectList()) != null && !listPreloadEffectList2.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadEffectList bootFinish businessKey:");
            if (listPreloadEffectList2 != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listPreloadEffectList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            sb.append(strJoinToString$default);
            ToolsLogUtil.i(c1dwt, "DCPreloadEffectTask", StringBuilderCache.release(sb));
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9((List) listPreloadEffectList2, 220));
        }
        if (AvOutsideServiceImpl.LIZ().abTestService().enablePreloadEffectPreloadManager() && (listPreloadEffectList = AvOutsideServiceImpl.LIZ().abTestService().preloadEffectList()) != null && !listPreloadEffectList.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preloadEffectList PreloadControlManager businessKey:");
            if (listPreloadEffectList != null) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(listPreloadEffectList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            sb2.append(strJoinToString$default2);
            ToolsLogUtil.i(c1dwt, "DCPreloadEffectTask", StringBuilderCache.release(sb2));
            C1237240iBz.LIZ().LIZ.add(new InterfaceC1237250iC0() { // from class: com.ss.android.ugc.aweme.legoimpl.task.DCPreloadEffectTask.run.2
                @Override // X.InterfaceC1237250iC0
                public final void LIZ() {
                    String strJoinToString$default3;
                    C1DWT c1dwt2 = C1DWT.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PreloadControlManager triggerDownloadPause businessKey:");
                    List<String> list = listPreloadEffectList;
                    if (list != null) {
                        strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    } else {
                        strJoinToString$default3 = null;
                    }
                    sb3.append(strJoinToString$default3);
                    ToolsLogUtil.i(c1dwt2, "DCPreloadEffectTask", StringBuilderCache.release(sb3));
                    IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9((List) listPreloadEffectList, 221));
                }

                @Override // X.InterfaceC1237250iC0
                public final void LIZIZ() {
                    String strJoinToString$default3;
                    C1DWT c1dwt2 = C1DWT.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PreloadControlManager triggerDownloadResume businessKey:");
                    List<String> list = listPreloadEffectList;
                    if (list != null) {
                        strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    } else {
                        strJoinToString$default3 = null;
                    }
                    sb3.append(strJoinToString$default3);
                    ToolsLogUtil.i(c1dwt2, "DCPreloadEffectTask", StringBuilderCache.release(sb3));
                    IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9((List) listPreloadEffectList, 222));
                }
            });
        }
    }
}
