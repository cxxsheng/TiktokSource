package com.bytedance.caijing.sdk.infra.base.api.container;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.annie_container.ICJAnnieContext;
import com.bytedance.caijing.sdk.infra.base.api.container.annie_container.IPageConfig;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerUIDepend;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IEvent;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.webview.IWebView;

/* loaded from: classes26.dex */
public interface IBulletHelper {
    void finishActivity(boolean z);

    ICJAnnieContext getCJAnnieContext();

    ICJContextProvider getCJContextProvider();

    IContainerContext getContainerContext();

    IContainerUIDepend getContainerUIDepend();

    String getCurPageUrl();

    IEvent getEvent();

    IPageConfig getPageConfig();

    IWebView getWebView();

    Context provideContext();

    <T> void putDependency(Class<T> cls, T t2);
}
