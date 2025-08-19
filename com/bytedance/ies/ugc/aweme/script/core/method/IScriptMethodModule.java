package com.bytedance.ies.ugc.aweme.script.core.method;

import X.C1868210ybg;
import X.C1868730ycW;
import java.util.Map;

/* loaded from: classes32.dex */
public interface IScriptMethodModule extends IMethodModule {
    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IMethodModule
    /* bridge */ /* synthetic */ IMethod getMethod(String str);

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IMethodModule
    IScriptMethod getMethod(String str);

    Map<String, IScriptMethod> globalScriptMethods();

    void injectHostInfo(C1868210ybg c1868210ybg);

    void loadModule();

    String name();

    void onDestroy();

    void registerGlobalMethod(String str, AbsScriptModuleMethodInvoker absScriptModuleMethodInvoker);

    void registerMethod(IScriptMethod iScriptMethod);

    void registerMethod(String str, AbsScriptModuleMethodInvoker absScriptModuleMethodInvoker);

    void registerMethod(String str, IScriptMethodInvoker iScriptMethodInvoker, C1868730ycW c1868730ycW);

    void registerPropertyMethod(String str, AbsPropertyMethodInvoker absPropertyMethodInvoker);

    void registerProtoMethod(String str, AbsProtoTypeMethodInvoker absProtoTypeMethodInvoker);
}
