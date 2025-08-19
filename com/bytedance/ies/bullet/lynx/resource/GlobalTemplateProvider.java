package com.bytedance.ies.bullet.lynx.resource;

import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.lynx.resource.forest.GlobalForestTemplateProvider;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.lynx.tasm.provider.AbsTemplateProvider;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GlobalTemplateProvider extends AbsTemplateProvider {
    public final GlobalForestTemplateProvider a = new GlobalForestTemplateProvider();

    @Override // com.lynx.tasm.provider.AbsTemplateProvider
    public final void loadTemplate(String url, AbsTemplateProvider.Callback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (IConditionCallKt.enableForestTemplateProvider()) {
            this.a.loadTemplate(url, callback);
            return;
        }
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setResTag("template");
        resourceLoaderServiceWith.loadAsync(url, taskConfig, new ALambdaS915S0100000_31(callback, 83), new ALambdaS915S0100000_31(callback, 84));
    }
}
