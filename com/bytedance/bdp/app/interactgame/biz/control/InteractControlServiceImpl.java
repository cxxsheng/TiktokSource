package com.bytedance.bdp.app.interactgame.biz.control;

import X.C0BL2;
import X.InterfaceC480730ImS;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.CertificateUseCase;
import com.bytedance.bdp.app.interactgame.biz.control.usecase.InteractIndependentStartUseCase;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractControlServiceImpl extends InteractControlService implements InterfaceC480730ImS {
    public volatile boolean a;
    public volatile boolean b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.InterfaceC480730ImS
    public boolean isReleased() {
        return this.b;
    }

    public final InteractIndependentStartUseCase getIndependentStartUseCase() {
        return (InteractIndependentStartUseCase) this.d.getValue();
    }

    public final C0BL2 getViewManager() {
        return (C0BL2) this.c.getValue();
    }

    @Override // X.InterfaceC480730ImS
    public void closeApp() {
        if (!this.a) {
            BdpLogger.i("InteractControl", "service is not initialized, can not close app");
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        chainCreate.map(new ALambdaS948S0100000_11(this, 7)).start();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.control.InteractControlService
    public void onCertificateComplete() {
        if (!this.a) {
            BdpLogger.i("InteractControl", "service is not initialized, can not notify certificate complete");
        } else if (isReleased()) {
            BdpLogger.i("InteractControl", "app is released, can not notify certificate complete");
        } else {
            ((CertificateUseCase) this.e.getValue()).LIZIZ();
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        if (!this.a) {
            BdpLogger.i("InteractControl", "service is not initialized, can not execute onDestroy");
            return;
        }
        this.a = false;
        setReleased(true);
        InteractIndependentStartUseCase independentStartUseCase = getIndependentStartUseCase();
        Object callback = this.e.getValue();
        independentStartUseCase.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) independentStartUseCase.g).remove(callback);
    }

    public void setReleased(boolean z) {
        this.b = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractControlServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS837S0100000_6(context, 239));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS536S0200000_11(context, this, 2));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS536S0200000_11(context, this, 1));
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.control.InteractControlService
    public void start(String launchType) {
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        if (this.a) {
            BdpLogger.i("InteractControl", "service is already initialized");
            return;
        }
        if (Intrinsics.areEqual(launchType, "independent")) {
            this.a = true;
            InteractIndependentStartUseCase independentStartUseCase = getIndependentStartUseCase();
            independentStartUseCase.getClass();
            BdpLogger.i("InteractControl-IndependentStart", "start");
            ((InteractLaunchSchedulerService) independentStartUseCase.a.getService(InteractLaunchSchedulerService.class)).registerLaunchStatusListener(independentStartUseCase);
            independentStartUseCase.a.addLifeObserver(independentStartUseCase.h);
            InteractIndependentStartUseCase independentStartUseCase2 = getIndependentStartUseCase();
            Object callback = this.e.getValue();
            independentStartUseCase2.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((ArrayList) independentStartUseCase2.g).add(callback);
        }
    }
}
