package com.ss.android.ugc.aweme.rips2;

import X.C1737900vDV;
import X.InterfaceC1728110uxi;
import X.InterfaceC1738350vEE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class RipsServiceLogic implements InterfaceC1738350vEE {
    public ServiceType a;
    public final InjectionAware b;

    public enum ServiceType {
        None,
        Basic,
        Business,
        BusinessAfterFirstFrame
    }

    public void doLogicAfterFirstFrame() {
    }

    public boolean needFirstFrameOpt() {
        return false;
    }

    public void observerDataAfterBootFinish() {
    }

    @Override // X.InterfaceC1738350vEE
    public void onHidden(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public InjectionAware getInjectionAware() {
        return this.b;
    }

    public final boolean isBasicServiceType$rips_release() {
        if (this.a == ServiceType.Basic) {
            return true;
        }
        return false;
    }

    public void onBootFinished() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsServiceLogic call onBootFinished ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        if (needFirstFrameOpt()) {
            doLogicAfterFirstFrame();
            observerDataAfterBootFinish();
        }
    }

    @Override // X.InterfaceC1738350vEE
    public void onCreate() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsServiceLogic call onCreate: ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onCreateOpt() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsServiceLogic call onCreateOpt: ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsServiceLogic call onDestroy: ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsServiceLogic call onPause: ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsServiceLogic call onResume: ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public void onStop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsServiceLogic call onStop: ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
    }

    public final void markServiceType$rips_release(ServiceType t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.a = t2;
    }

    public RipsServiceLogic(InterfaceC1728110uxi ripsContext, InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.b = injectionAware;
        this.a = ServiceType.None;
    }
}
