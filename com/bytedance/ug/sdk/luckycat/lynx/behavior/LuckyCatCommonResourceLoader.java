package com.bytedance.ug.sdk.luckycat.lynx.behavior;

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
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class LuckyCatCommonResourceLoader implements IXResourceLoader<XResourceLoadInfo> {
    public final String LIZ;

    public LuckyCatCommonResourceLoader(String str) {
        this.LIZ = str;
    }

    @Override // com.bytedance.ies.xelement.api.IXResourceLoader
    public final void loadResource(String str, Function1<? super XResourceLoadInfo, Unit> function1, Function2<? super Throwable, ? super Boolean, Unit> function2) {
        String str2;
        String str3 = this.LIZ;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            str2 = this.LIZ;
        } else {
            str2 = "luckycat";
        }
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(str2, "default_bid");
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
        resourceLoaderServiceWith.loadAsync(str, new TaskConfig(""), new ALambdaS113S1200000_31(this, function1, str, 11), new ALambdaS493S0200000_20(this, function2, 35));
    }
}
