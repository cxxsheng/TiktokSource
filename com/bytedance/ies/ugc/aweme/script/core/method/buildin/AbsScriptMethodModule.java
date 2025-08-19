package com.bytedance.ies.ugc.aweme.script.core.method.buildin;

import X.C1868210ybg;
import X.C1868730ycW;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsPropertyMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsProtoTypeMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethod;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule;
import com.bytedance.ies.ugc.aweme.script.core.method.ScriptMethod;
import com.bytedance.ies.ugc.aweme.script.core.method.ScriptMethodType;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes32.dex */
public abstract class AbsScriptMethodModule implements IScriptMethodModule {
    public C1868210ybg hostInfo;
    public Map<String, IScriptMethod> globalMethodsMap = new HashMap();
    public Map<String, IScriptMethod> methodMethodsMap = new HashMap();

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public Map<String, IScriptMethod> globalScriptMethods() {
        return this.globalMethodsMap;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void onDestroy() {
        onDestroy(this.methodMethodsMap);
        this.hostInfo = null;
    }

    public AbsScriptMethodModule() {
        loadModule();
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule, com.bytedance.ies.ugc.aweme.script.core.method.IMethodModule
    public IScriptMethod getMethod(String str) {
        Map<String, IScriptMethod> map = this.methodMethodsMap;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void injectHostInfo(C1868210ybg c1868210ybg) {
        this.hostInfo = c1868210ybg;
        injectHostInfo(this.globalMethodsMap);
        injectHostInfo(this.methodMethodsMap);
    }

    private void injectHostInfo(Map<String, IScriptMethod> map) {
        for (IScriptMethod iScriptMethod : map.values()) {
            if (iScriptMethod != null) {
                iScriptMethod.injectHostInfo(this.hostInfo);
            }
        }
    }

    private void onDestroy(Map<String, IScriptMethod> map) {
        for (IScriptMethod iScriptMethod : map.values()) {
            if (iScriptMethod != null) {
                iScriptMethod.onDestroy();
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void registerMethod(IScriptMethod iScriptMethod) {
        if (iScriptMethod != null) {
            if (iScriptMethod.isGlobal()) {
                this.globalMethodsMap.put(iScriptMethod.name(), iScriptMethod);
            }
            this.methodMethodsMap.put(iScriptMethod.name(), iScriptMethod);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void registerGlobalMethod(String str, AbsScriptModuleMethodInvoker absScriptModuleMethodInvoker) {
        registerMethod(new ScriptMethod(str, absScriptModuleMethodInvoker, new C1868730ycW(ScriptMethodType.Global)));
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void registerMethod(String str, AbsScriptModuleMethodInvoker absScriptModuleMethodInvoker) {
        registerMethod(new ScriptMethod(str, absScriptModuleMethodInvoker, null));
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void registerPropertyMethod(String str, AbsPropertyMethodInvoker absPropertyMethodInvoker) {
        registerMethod(new ScriptMethod(str, absPropertyMethodInvoker, new C1868730ycW(ScriptMethodType.Property)));
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void registerProtoMethod(String str, AbsProtoTypeMethodInvoker absProtoTypeMethodInvoker) {
        registerMethod(new ScriptMethod(str, absProtoTypeMethodInvoker, new C1868730ycW(ScriptMethodType.ProtoType)));
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void registerMethod(String str, IScriptMethodInvoker iScriptMethodInvoker, C1868730ycW c1868730ycW) {
        registerMethod(new ScriptMethod(str, iScriptMethodInvoker, c1868730ycW));
    }
}
