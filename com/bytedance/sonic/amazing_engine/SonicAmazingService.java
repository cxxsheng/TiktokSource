package com.bytedance.sonic.amazing_engine;

import android.content.ContextWrapper;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.SonicService;
import com.module.effect_resource_downloader.EffectResourceDownloader;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicAmazingService implements SonicService {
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
        SonicAmazingServiceKt.LIZ.getValue();
        SonicService.DefaultImpls.onInit(this, sonicApp);
        ContextWrapper contextWrapper = sonicApp.LIZJ;
        if (contextWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
        }
        EffectResourceDownloader.init(contextWrapper);
    }
}
