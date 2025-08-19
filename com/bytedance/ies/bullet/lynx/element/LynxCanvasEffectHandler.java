package com.bytedance.ies.bullet.lynx.element;

import X.C1564020qh3;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.lynx.canvas.KryptonEffectConfigService;

/* loaded from: classes26.dex */
public final class LynxCanvasEffectHandler extends KryptonEffectConfigService {
    public static final C1564020qh3 Companion = new Object() { // from class: X.0qh3
    };
    public static volatile LynxCanvasEffectHandler instance;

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
        return "https://lf3-developer.bytemastatic.com/obj/developer/misc/EffectFaceResource.zip";
    }

    @Override // com.lynx.canvas.KryptonEffectConfigService
    public String appID() {
        String str = BulletEnv.Companion.getInstance().LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }
}
