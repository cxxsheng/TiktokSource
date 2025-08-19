package com.bytedance.sonic.vm_worker;

import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SonicVMWorkerService implements SonicService {
    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onDestroy() {
        SonicService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onPause() {
        SonicService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onResume() {
        SonicService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onInit(SonicApp sonicApp) {
        Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        SonicVMWorkerServiceKt.LIZ.getValue();
        SonicService.DefaultImpls.onInit(this, sonicApp);
    }
}
