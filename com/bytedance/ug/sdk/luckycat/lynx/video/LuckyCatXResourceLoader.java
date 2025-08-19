package com.bytedance.ug.sdk.luckycat.lynx.video;

import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LuckyCatXResourceLoader implements IXResourceLoader<XResourceLoadInfo> {
    @Override // com.bytedance.ies.xelement.api.IXResourceLoader
    public final void loadResource(String str, Function1<? super XResourceLoadInfo, Unit> function1, Function2<? super Throwable, ? super Boolean, Unit> function2) {
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("luckycat", "default_bid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resourceLoader : ");
        sb.append(resourceLoaderServiceWith);
        StringBuilderCache.release(sb);
        if (resourceLoaderServiceWith == null) {
            Throwable th = new Throwable("resource loader is null");
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            function2.invoke(th, Boolean.valueOf(luckyCatConfigManager.isDebug()));
            return;
        }
        resourceLoaderServiceWith.loadAsync(str, new TaskConfig(""), new ALambdaS113S1200000_31(this, function1, str, 13), new ALambdaS493S0200000_20(this, function2, 37));
    }
}
