package com.bytedance.ies.ugc.aweme.script.core.method;

import X.C1868210ybg;
import X.C1868730ycW;

/* loaded from: classes32.dex */
public interface IScriptMethodContext {
    IScriptMethod getGlobalMethod(String str);

    TargetMethod getMethod(String str, Object obj, C1868730ycW c1868730ycW);

    IScriptMethodModule getMethodModule(String str);

    TargetMethod getPropertyMethod(String str, Object obj);

    TargetMethod getPrototypeMethod(String str, Object obj);

    void injectHostInfo(C1868210ybg c1868210ybg);

    void onDestroy();

    void registerModule(IScriptMethodModule iScriptMethodModule);
}
