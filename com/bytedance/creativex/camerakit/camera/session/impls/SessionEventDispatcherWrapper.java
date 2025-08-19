package com.bytedance.creativex.camerakit.camera.session.impls;

import X.C704310RdC;
import X.InterfaceC705330Req;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS161S0101000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS8S1102000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SessionEventDispatcherWrapper implements InterfaceC705330Req {
    public final C704310RdC LIZ;
    public final InterfaceC705330Req LIZIZ;

    @Override // X.InterfaceC705330Req
    public final void LIZLLL() {
        new ALambdaS847S0100000_16(this, 40).invoke();
    }

    @Override // X.InterfaceC705330Req
    public final void LJFF() {
        new ALambdaS847S0100000_16(this, 41).invoke();
    }

    @Override // X.InterfaceC705330Req
    public final void LIZIZ(int i) {
        new ALambdaS161S0101000_16(this, i, 1).invoke();
    }

    @Override // X.InterfaceC705330Req
    public final void LJII(int i) {
        new ALambdaS161S0101000_16(this, i, 0).invoke();
    }

    @Override // X.InterfaceC705330Req
    public final void previewSize(final int i, final int i2) {
        new Function0<Unit>() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.SessionEventDispatcherWrapper.previewSize.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC705330Req interfaceC705330Req = SessionEventDispatcherWrapper.this.LIZIZ;
                if (interfaceC705330Req != null) {
                    interfaceC705330Req.previewSize(i, i2);
                }
                return Unit.INSTANCE;
            }
        }.invoke();
    }

    public SessionEventDispatcherWrapper(Observable<Boolean> sessionActiveState, C704310RdC sessionEventDispatcher) {
        Intrinsics.checkNotNullParameter(sessionActiveState, "sessionActiveState");
        Intrinsics.checkNotNullParameter(sessionEventDispatcher, "sessionEventDispatcher");
        this.LIZ = sessionEventDispatcher;
        this.LIZIZ = sessionEventDispatcher.LIZJ;
        new CompositeDisposable();
    }

    @Override // X.InterfaceC705330Req
    public final void LIZJ(final float f, final int i, final boolean z) {
        new Function0<Unit>() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.SessionEventDispatcherWrapper$onCameraZoomChange$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC705330Req interfaceC705330Req = this.this$0.LIZIZ;
                if (interfaceC705330Req != null) {
                    interfaceC705330Req.LIZJ(f, i, z);
                }
                return Unit.INSTANCE;
            }
        }.invoke();
    }

    @Override // X.InterfaceC705330Req
    public final void LJ(int i, int i2, String str) {
        new ALambdaS8S1102000_16(this, i, i2, str, 1).invoke();
    }

    @Override // X.InterfaceC705330Req
    public final void LJI(int i, int i2, String str) {
        new ALambdaS8S1102000_16(this, i, i2, str, 0).invoke();
    }

    @Override // X.InterfaceC705330Req
    public final void LJIIIIZZ(final List zoomList, final float f, final boolean z) {
        Intrinsics.checkNotNullParameter(zoomList, "zoomList");
        new Function0<Unit>() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.SessionEventDispatcherWrapper$onCameraScale$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC705330Req interfaceC705330Req = this.this$0.LIZIZ;
                if (interfaceC705330Req != null) {
                    boolean z2 = z;
                    interfaceC705330Req.LJIIIIZZ(zoomList, f, z2);
                }
                return Unit.INSTANCE;
            }
        }.invoke();
    }

    @Override // X.InterfaceC705330Req
    public void onCameraChangedLogEvent(final long j, final String str, final String str2, final String str3) {
        new Function0<Unit>() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.SessionEventDispatcherWrapper.onCameraChangedLogEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC705330Req interfaceC705330Req = SessionEventDispatcherWrapper.this.LIZIZ;
                if (interfaceC705330Req != null) {
                    interfaceC705330Req.onCameraChangedLogEvent(j, str, str2, str3);
                }
                return Unit.INSTANCE;
            }
        }.invoke();
    }

    @Override // X.InterfaceC705330Req
    public final void LIZ(final int i, final boolean z, final boolean z2, final float f, final List<Integer> list) {
        new Function0<Unit>() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.SessionEventDispatcherWrapper$onCameraZoomSupport$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC705330Req interfaceC705330Req = this.this$0.LIZIZ;
                if (interfaceC705330Req != null) {
                    interfaceC705330Req.LIZ(i, z, z2, f, list);
                }
                return Unit.INSTANCE;
            }
        }.invoke();
    }
}
