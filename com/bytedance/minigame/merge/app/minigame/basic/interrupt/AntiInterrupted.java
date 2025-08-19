package com.bytedance.minigame.merge.app.minigame.basic.interrupt;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AntiInterrupted implements IInterrupted {
    public final AntiAddictionMgr antiMgr;
    public final BdpAppContext mApp;

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public int getRole() {
        return 2;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public boolean isValid() {
        AntiAddictionMgr antiAddictionMgr = this.antiMgr;
        if (antiAddictionMgr == null) {
            return false;
        }
        return antiAddictionMgr.interceptResume();
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public void onContinue(int i) {
        ((GameAdManagerService) this.mApp.getService(GameAdManagerService.class)).onResumeActivity();
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public void onInterrupt(int i) {
        ((GameAdManagerService) this.mApp.getService(GameAdManagerService.class)).onPauseActivity();
    }

    public AntiInterrupted(AntiAddictionMgr antiAddictionMgr, BdpAppContext mApp) {
        Intrinsics.checkNotNullParameter(mApp, "mApp");
        this.antiMgr = antiAddictionMgr;
        this.mApp = mApp;
    }
}
