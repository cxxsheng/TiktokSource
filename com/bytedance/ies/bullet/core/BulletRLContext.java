package com.bytedance.ies.bullet.core;

import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BulletRLContext {
    public String LIZ = "unknown";
    public double LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public CustomLoaderConfig customLoaderConfig;

    public final CustomLoaderConfig getCustomLoaderConfig() {
        return this.customLoaderConfig;
    }

    public final void LIZ(CustomLoaderConfig customLoaderConfig) {
        this.customLoaderConfig = customLoaderConfig;
    }

    public final void setResFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }
}
