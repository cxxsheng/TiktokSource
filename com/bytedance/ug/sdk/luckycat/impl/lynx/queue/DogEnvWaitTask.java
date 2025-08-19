package com.bytedance.ug.sdk.luckycat.impl.lynx.queue;

import X.AbstractC1156890g6O;
import X.C1156790g6E;
import X.C1160410gC4;
import X.C783440UhX;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.api.depend.Dependency;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.IUgService;
import com.bytedance.ug.sdk.service.UgServiceListener;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS909S0100000_25;

/* loaded from: classes19.dex */
public final class DogEnvWaitTask extends AbstractC1156890g6O<C1156790g6E> implements UgServiceListener<ILuckyDogService> {
    public C783440UhX LIZLLL;
    public final long LJ;

    @Override // X.AbstractC1156890g6O
    public final String LIZJ() {
        return "dog";
    }

    @Override // X.AbstractC1156890g6O
    public final boolean LIZ() {
        if (UgServiceMgr.get(ILuckyDogService.class) != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1156890g6O
    public final void LIZLLL() {
        super.LIZLLL();
        C783440UhX c783440UhX = this.LIZLLL;
        if (c783440UhX != null) {
            TransmitHandler transmitHandler = c783440UhX.LIZIZ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            c783440UhX.LIZIZ = null;
            C1160410gC4.LIZJ("WaitTaskProgress", "stop");
        }
        this.LIZLLL = null;
    }

    @Override // X.AbstractC1156890g6O
    public final void LJFF() {
        C783440UhX c783440UhX = this.LIZLLL;
        if (c783440UhX != null) {
            TransmitHandler transmitHandler = c783440UhX.LIZIZ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            c783440UhX.LIZIZ = null;
            C1160410gC4.LIZJ("WaitTaskProgress", "stop");
        }
        this.LIZLLL = null;
        UgServiceMgr.removeListener(this);
    }

    public DogEnvWaitTask(long j) {
        this.LJ = j;
    }

    @Override // X.AbstractC1156890g6O
    public final void LJ(C1156790g6E c1156790g6E) {
        UgServiceMgr.addListener(ILuckyDogService.class, this);
        if (UgServiceMgr.get(ILuckyDogService.class) != null) {
            LIZIZ("dog plugin is ready!!!");
            LIZLLL();
            return;
        }
        C783440UhX c783440UhX = this.LIZLLL;
        if (c783440UhX != null) {
            TransmitHandler transmitHandler = c783440UhX.LIZIZ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            c783440UhX.LIZIZ = null;
            C1160410gC4.LIZJ("WaitTaskProgress", "stop");
        }
        this.LIZLLL = null;
        LuckyCatConfigManager.getInstance().createEnvListener(Dependency.DOG);
        C783440UhX c783440UhX2 = new C783440UhX();
        c783440UhX2.LIZ(this.LJ, new ALambdaS909S0100000_25(this, 43));
        this.LIZLLL = c783440UhX2;
        LIZIZ("wait dog plugin ready...");
    }

    @Override // com.bytedance.ug.sdk.service.UgServiceListener
    public final void serviceChange(Class cls, IUgService iUgService) {
        if (iUgService != null) {
            LIZIZ("dog plugin is ready!!!");
            LIZLLL();
        } else {
            LIZIZ("ServiceChange, but service not found");
        }
    }
}
