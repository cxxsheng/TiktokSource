package com.bytedance.minigame.merge.app.minigame.business.novel;

import X.RunnableC485660IuP;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NovelFMService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public final IpcBaseCallback<String> mListener;
    public final Lazy volumeDownRate$delegate;

    public static final class Companion {
    }

    public final void adjustGameVolume(float f) {
    }

    public final double getVolumeDownRate() {
        return ((Number) this.volumeDownRate$delegate.getValue()).doubleValue();
    }

    public final void subscribe() {
        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485660IuP("subscribe", this.mListener));
    }

    public final void unsubscribe() {
        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485660IuP("unsubscribe", this.mListener));
    }

    public final void play() {
        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485660IuP("play", new IpcBaseCallback<String>() { // from class: com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService.play.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                if (i == 100) {
                    BdpLogger.d("NovelFMManager", str2);
                }
            }
        }));
    }

    public final void stop() {
        BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485660IuP("stop", new IpcBaseCallback<String>() { // from class: com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService.stop.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                if (i == 100) {
                    BdpLogger.d("NovelFMManager", str2);
                }
            }
        }));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelFMService(final BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.volumeDownRate$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 314));
        this.mListener = new IpcBaseCallback<String>() { // from class: com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService$mListener$1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                double volumeDownRate;
                if (i != 100) {
                    if (i == 104) {
                        BdpLogger.d("NovelFMManager", "connect error");
                    }
                } else {
                    if (str2 == null) {
                        return;
                    }
                    if (Intrinsics.areEqual(str2, "stopped")) {
                        this.this$0.adjustGameVolume(-1.0f);
                    } else {
                        if (!Intrinsics.areEqual(str2, "playing")) {
                            return;
                        }
                        if (((ApiPermissionManager) appContext.getService(ApiPermissionManager.class)).isApiInBlockList("_muteWhenStoryTell")) {
                            volumeDownRate = 0.0d;
                        } else {
                            volumeDownRate = this.this$0.getVolumeDownRate();
                        }
                        this.this$0.adjustGameVolume((float) volumeDownRate);
                    }
                }
            }
        };
    }
}
