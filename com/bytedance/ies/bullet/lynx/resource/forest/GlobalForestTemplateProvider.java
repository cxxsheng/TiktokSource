package com.bytedance.ies.bullet.lynx.resource.forest;

import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.lynx.tasm.provider.AbsTemplateProvider;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GlobalForestTemplateProvider extends AbsTemplateProvider {
    @Override // com.lynx.tasm.provider.AbsTemplateProvider
    public final void loadTemplate(String url, AbsTemplateProvider.Callback callback) throws Throwable {
        Intrinsics.checkNotNullParameter(url, "url");
        ForestLoader.loadAsync$default(ForestLoader.INSTANCE, null, url, null, Scene.LYNX_TEMPLATE, null, null, false, null, new ALambdaS915S0100000_31(callback, 87), 225, null);
    }
}
