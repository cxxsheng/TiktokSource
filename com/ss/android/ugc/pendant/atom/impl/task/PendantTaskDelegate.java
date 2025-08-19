package com.ss.android.ugc.pendant.atom.impl.task;

import X.C1102220egD;
import X.C1106380emv;
import X.InterfaceC1102240egF;
import X.InterfaceC1102410egW;
import X.InterfaceC1104090ejE;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantTaskDelegate implements InterfaceC1104090ejE {
    public static final C1106380emv Companion = new Object() { // from class: X.0emv
    };
    public InterfaceC1102240egF listener;
    public InterfaceC1102410egW mTask;

    @Override // X.InterfaceC1104090ejE
    public void onEnterScene() {
        C1102220egD.LIZIZ("PendantTaskDelegate", "onEnterScene");
    }

    @Override // X.InterfaceC1104090ejE
    public void onExitScene() {
        C1102220egD.LIZIZ("PendantTaskDelegate", "onExitScene");
    }

    @Override // X.InterfaceC1104090ejE
    public void onPause() {
        C1102220egD.LIZIZ("PendantTaskDelegate", "onPause");
    }

    @Override // X.InterfaceC1104090ejE
    public void onStart() {
        C1102220egD.LIZIZ("PendantTaskDelegate", "onStart");
    }

    @Override // X.InterfaceC1104090ejE
    public void onFinish() {
        C1102220egD.LIZIZ("PendantTaskDelegate", "onFinish");
        this.listener = null;
    }

    @Override // X.InterfaceC1104090ejE
    public void onCreate(InterfaceC1102410egW task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.mTask = task;
    }

    @Override // X.InterfaceC1104090ejE
    public void onTriggerDateUpdate(Object obj) {
        C1102220egD.LIZIZ("PendantTaskDelegate", "onTriggerDateUpdate");
        if (obj instanceof InterfaceC1102240egF) {
            this.listener = (InterfaceC1102240egF) obj;
        }
    }

    @Override // X.InterfaceC1104090ejE
    public void onUpdateProgress(long j, long j2) {
        InterfaceC1102240egF interfaceC1102240egF = this.listener;
        if (interfaceC1102240egF != null) {
            interfaceC1102240egF.LIZ(j, j2);
        }
    }
}
