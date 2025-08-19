package com.bytedance.lynx.hybrid.service;

import X.AbstractC1563550qgI;
import X.C1562160qe3;
import X.C1563540qgH;
import X.InterfaceC1562250qeC;
import X.InterfaceC1563890qgq;
import com.bytedance.lynx.hybrid.resource.config.GeckoConfig;
import com.bytedance.lynx.hybrid.resource.config.IHybridResourceLoader;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.resource.model.LoaderPriority;
import com.bytedance.lynx.hybrid.resource.model.ResourceInfo;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public interface IResourceService extends InterfaceC1563890qgq {
    void cancel(C1563540qgH c1563540qgH);

    IResourceService copyAndModifyConfig(AbstractC1563550qgI abstractC1563550qgI);

    void deleteResource(ResourceInfo resourceInfo);

    /* synthetic */ String getBid();

    Map<String, String> getPreloadConfigs();

    C1562160qe3 getResourceConfig();

    void init(InterfaceC1562250qeC interfaceC1562250qeC);

    C1563540qgH loadAsync(String str, TaskConfig taskConfig, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12);

    ResourceInfo loadSync(String str, TaskConfig taskConfig);

    @Override // X.InterfaceC1563890qgq
    /* synthetic */ void onRegister(String str);

    @Override // X.InterfaceC1563890qgq
    /* synthetic */ void onUnRegister();

    void registerConfig(String str, GeckoConfig geckoConfig);

    void registerCustomLoader(Class<? extends IHybridResourceLoader> cls, LoaderPriority loaderPriority);

    void unRegisterConfig(String str);

    void unregisterCustomLoader(Class<? extends IHybridResourceLoader> cls, LoaderPriority loaderPriority);
}
