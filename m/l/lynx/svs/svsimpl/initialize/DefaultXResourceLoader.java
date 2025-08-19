package m.l.lynx.svs.svsimpl.initialize;

import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS113S1200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DefaultXResourceLoader implements IXResourceLoader<XResourceLoadInfo> {
    public final TaskConfig LIZ;

    public DefaultXResourceLoader(TaskConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    @Override // com.bytedance.ies.xelement.api.IXResourceLoader
    public final void loadResource(String resUrl, Function1<? super XResourceLoadInfo, Unit> resolve, final Function2<? super Throwable, ? super Boolean, Unit> reject) {
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.from(this.LIZ);
        resourceLoaderServiceWith.loadAsync(resUrl, taskConfig, new ALambdaS113S1200000_31((Function1) resolve, (Function1<? super XResourceLoadInfo, Unit>) resUrl, (String) this, (DefaultXResourceLoader) 19), new Function1<Throwable, Unit>() { // from class: m.l.lynx.svs.svsimpl.initialize.DefaultXResourceLoader.loadResource.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                reject.invoke(it, Boolean.FALSE);
                return Unit.INSTANCE;
            }
        });
    }
}
