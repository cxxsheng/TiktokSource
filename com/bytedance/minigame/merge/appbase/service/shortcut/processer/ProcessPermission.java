package com.bytedance.minigame.merge.appbase.service.shortcut.processer;

import android.app.Activity;
import com.byted.mgl.merge.service.api.shortcut.BdpShortcutService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.service.shortcut.chain.AbstractProcessChain;
import com.bytedance.minigame.merge.appbase.service.shortcut.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.shortcut.experiment.AddShortcutExperiment;
import com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ProcessPermission extends AbstractProcess {
    public final String sTAG;

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess
    public void onRelease() {
    }

    private final void tryRequestShortcutPermission(final AbstractProcess.Action action) {
        CustomShortcutManagerCompat.requestShortcutPermission(getChain().getContext().getCurrentActivity(), getChain().getMRomInfo(), new CustomShortcutManagerCompat.PermissionResultCallback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.processer.ProcessPermission.tryRequestShortcutPermission.1
            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.PermissionResultCallback
            public void onGranted() {
                BdpLogger.i(ProcessPermission.this.sTAG, "requestShortcutPermission onGranted");
                ProcessPermission.this.next(action);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.PermissionResultCallback
            public void onUncertain() {
                BdpLogger.i(ProcessPermission.this.sTAG, "requestShortcutPermission onUncertain");
                ProcessPermission.this.next(action);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.PermissionResultCallback
            public void onDenied(int i) {
                BdpLogger.i(ProcessPermission.this.sTAG, "requestShortcutPermission onDenied");
                ProcessPermission.this.onProcessChainCompleted$minigame_basic_release(ResultType.PERMISSION_DENY, null);
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.processer.AbstractProcess
    public void proceed(final AbstractProcess.Action action) {
        if (AddShortcutExperiment.INSTANCE.isExp()) {
            int iIsRomPermissionGranted = ((BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class)).isRomPermissionGranted();
            if (iIsRomPermissionGranted != 0) {
                if (iIsRomPermissionGranted != 1) {
                    if (iIsRomPermissionGranted == 2) {
                        tryRequestShortcutPermission(action);
                        return;
                    }
                    return;
                } else {
                    BdpLogger.i(this.sTAG, "isRomPermissionGranted onGranted");
                    next(action);
                    return;
                }
            }
            tryRequestShortcutPermission(action);
            return;
        }
        Activity currentActivity = getChain().getContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        CustomShortcutManagerCompat.checkShortcutPermission(currentActivity, getChain().getMRomInfo(), new CustomShortcutManagerCompat.PermissionResultCallback() { // from class: com.bytedance.minigame.merge.appbase.service.shortcut.processer.ProcessPermission.proceed.1
            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.PermissionResultCallback
            public void onGranted() {
                ProcessPermission.this.next(action);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.PermissionResultCallback
            public void onUncertain() {
                ProcessPermission.this.next(action);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.shortcut.supprot.CustomShortcutManagerCompat.PermissionResultCallback
            public void onDenied(int i) {
                ResultType resultType;
                ProcessPermission processPermission = ProcessPermission.this;
                if (i == 0) {
                    resultType = ResultType.PERMISSION_DENY;
                } else {
                    resultType = ResultType.ROM_PERMISSION_DENY;
                }
                processPermission.onProcessChainCompleted$minigame_basic_release(resultType, null);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessPermission(AbstractProcessChain chain, AbstractProcess abstractProcess) {
        super(chain, abstractProcess);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.sTAG = "ProcessPermission";
    }
}
