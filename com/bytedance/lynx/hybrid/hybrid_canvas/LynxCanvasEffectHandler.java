package com.bytedance.lynx.hybrid.hybrid_canvas;

import com.bytedance.lynx.service.LynxServiceInitializer;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.lynx.canvas.KryptonEffectConfigService;

/* loaded from: classes26.dex */
public final class LynxCanvasEffectHandler extends KryptonEffectConfigService {
    @Override // com.lynx.canvas.KryptonEffectConfigService
    public String accessKey() {
        return "68d32050064f11e891efe7cc07299bc5";
    }

    @Override // com.lynx.canvas.KryptonEffectConfigService
    public String effectHost() {
        return "https://effect.snssdk.com/";
    }

    @Override // com.lynx.canvas.KryptonEffectConfigService
    public String effectResourcePath() {
        return "https://lf3-developer.bytemastatic.com/obj/developer/misc/IESLiveEffectResource.zip";
    }

    @Override // com.lynx.canvas.KryptonEffectConfigService
    public String appID() {
        String str;
        LynxServiceConfig lynxServiceConfig = LynxServiceInitializer.INSTANCE.getLynxServiceConfig();
        if (lynxServiceConfig != null) {
            str = lynxServiceConfig.LIZLLL;
        } else {
            str = null;
        }
        return String.valueOf(str);
    }
}
