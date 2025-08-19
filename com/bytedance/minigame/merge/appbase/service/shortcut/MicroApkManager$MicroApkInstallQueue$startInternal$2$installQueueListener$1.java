package com.bytedance.minigame.merge.appbase.service.shortcut;

import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class MicroApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$1 implements MicroApkManager.InstallQueueListener {
    public final /* synthetic */ ApkRequest $it;
    public final /* synthetic */ MicroApkManager.MicroApkInstallQueue this$0;

    public MicroApkManager$MicroApkInstallQueue$startInternal$2$installQueueListener$1(MicroApkManager.MicroApkInstallQueue microApkInstallQueue, ApkRequest apkRequest) {
        this.this$0 = microApkInstallQueue;
        this.$it = apkRequest;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.MicroApkManager.InstallQueueListener
    public void onResult(ApkRequest apkRequest, int i) {
        Intrinsics.checkNotNullParameter(apkRequest, "apkRequest");
        this.this$0.callbackAndPoll(this.$it, i);
    }
}
