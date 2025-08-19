package com.ss.android.ugc.aweme.utils;

import X.C1530190poU;
import android.webkit.WebResourceResponse;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.ResourceType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdWebLoader extends IXResourceLoader {
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final ResourceInfo loadSync(ResourceInfo input, TaskConfig config) {
        WebResourceResponse webResourceResponseIntercept;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!Intrinsics.areEqual(config.getResTag(), "web") || (webResourceResponseIntercept = ((C1530190poU) LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(365)).getValue()).intercept(input.getSrcUri().toString())) == null) {
            return null;
        }
        input.setWebResourceResponse(webResourceResponseIntercept);
        input.setType(ResourceType.DISK);
        input.setFilePath("file://AdWebLoaderMockPath");
        return input;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void loadAsync(ResourceInfo input, TaskConfig config, Function1<? super ResourceInfo, Unit> resolve, Function1<? super Throwable, Unit> reject) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        if (!Intrinsics.areEqual(config.getResTag(), "web")) {
            reject.invoke(new Throwable("AdWebLoader: reject not web"));
        }
        WebResourceResponse webResourceResponseIntercept = ((C1530190poU) LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(364)).getValue()).intercept(input.getSrcUri().toString());
        if (webResourceResponseIntercept != null) {
            input.setWebResourceResponse(webResourceResponseIntercept);
            input.setType(ResourceType.DISK);
            input.setFilePath("file://AdWebLoaderMockPath");
            resolve.invoke(input);
            return;
        }
        reject.invoke(new Throwable("AdWebLoader: reject not found"));
    }
}
