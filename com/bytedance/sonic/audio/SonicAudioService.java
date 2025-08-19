package com.bytedance.sonic.audio;

import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SonicAudioService implements SonicService {
    public long LIZ;

    private final native void nativeOnDestroy(long j);

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onPause() {
        SonicService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onResume() {
        SonicService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onDestroy() {
        nativeOnDestroy(this.LIZ);
        SonicService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public final void onInit(SonicApp sonicApp) {
        Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        SonicAudioServiceKt.LIZ.getValue();
        this.LIZ = sonicApp.LIZ;
        SonicService.DefaultImpls.onInit(this, sonicApp);
    }
}
