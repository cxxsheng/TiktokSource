package com.bytedance.caijing.sdk.infra.base.api.container;

/* loaded from: classes26.dex */
public interface IHostJSWorker {
    void destroy();

    void evaluateJavaScript(String str);
}
