package com.bytedance.ies.ugc.aweme.script.core.method;

import X.C1868210ybg;
import X.C1868730ycW;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes32.dex */
public class DefaultScriptMethodContext implements IScriptMethodContext {
    public static final String TAG = "DefaultScriptMethodContext";
    public Map<String, IScriptMethod> globalMethodMap;
    public Map<String, IScriptMethodModule> methodModuleMap;
    public IScriptMethodContext scriptMethodScopeProxy;

    public TargetMethod resolvePrivateMethod(String str, Object obj, C1868730ycW c1868730ycW) {
        return null;
    }

    public DefaultScriptMethodContext() {
        this(BuildInMethodContext.getInstance());
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public void onDestroy() {
        for (IScriptMethodModule iScriptMethodModule : this.methodModuleMap.values()) {
            if (iScriptMethodModule != null) {
                iScriptMethodModule.onDestroy();
            }
        }
    }

    public DefaultScriptMethodContext(IScriptMethodContext iScriptMethodContext) {
        this.scriptMethodScopeProxy = iScriptMethodContext;
        this.methodModuleMap = new HashMap();
        this.globalMethodMap = new HashMap();
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public IScriptMethod getGlobalMethod(String str) {
        IScriptMethod iScriptMethod = this.globalMethodMap.get(str);
        if (iScriptMethod == null) {
            IScriptMethodContext iScriptMethodContext = this.scriptMethodScopeProxy;
            if (iScriptMethodContext != null) {
                return iScriptMethodContext.getGlobalMethod(str);
            }
            return null;
        }
        return iScriptMethod;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public IScriptMethodModule getMethodModule(String str) {
        IScriptMethodModule iScriptMethodModule = this.methodModuleMap.get(str);
        if (iScriptMethodModule == null) {
            IScriptMethodContext iScriptMethodContext = this.scriptMethodScopeProxy;
            if (iScriptMethodContext != null) {
                return iScriptMethodContext.getMethodModule(str);
            }
            return null;
        }
        return iScriptMethodModule;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public void injectHostInfo(C1868210ybg c1868210ybg) {
        for (IScriptMethodModule iScriptMethodModule : this.methodModuleMap.values()) {
            if (iScriptMethodModule != null) {
                iScriptMethodModule.injectHostInfo(c1868210ybg);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public void registerModule(IScriptMethodModule iScriptMethodModule) {
        Map<String, IScriptMethod> mapGlobalScriptMethods = iScriptMethodModule.globalScriptMethods();
        if (mapGlobalScriptMethods != null && mapGlobalScriptMethods.size() > 0) {
            for (String str : mapGlobalScriptMethods.keySet()) {
                if (this.globalMethodMap.containsKey(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("global methods already contains this ");
                    sb.append(str);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
            this.globalMethodMap.putAll(mapGlobalScriptMethods);
        }
        this.methodModuleMap.put(iScriptMethodModule.name(), iScriptMethodModule);
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public TargetMethod getPropertyMethod(String str, Object obj) {
        TargetMethod targetMethodResolvePrivateMethod = resolvePrivateMethod(str, obj, new C1868730ycW(ScriptMethodType.Property));
        if (targetMethodResolvePrivateMethod == null) {
            IScriptMethodContext iScriptMethodContext = this.scriptMethodScopeProxy;
            if (iScriptMethodContext != null) {
                return iScriptMethodContext.getPropertyMethod(str, obj);
            }
            return null;
        }
        return targetMethodResolvePrivateMethod;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public TargetMethod getPrototypeMethod(String str, Object obj) {
        TargetMethod targetMethodResolvePrivateMethod = resolvePrivateMethod(str, obj, new C1868730ycW(ScriptMethodType.ProtoType));
        if (targetMethodResolvePrivateMethod == null) {
            IScriptMethodContext iScriptMethodContext = this.scriptMethodScopeProxy;
            if (iScriptMethodContext != null) {
                return iScriptMethodContext.getPrototypeMethod(str, obj);
            }
            return null;
        }
        return targetMethodResolvePrivateMethod;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public TargetMethod getMethod(String str, Object obj, C1868730ycW c1868730ycW) {
        TargetMethod targetMethodResolvePrivateMethod = resolvePrivateMethod(str, obj, c1868730ycW);
        if (targetMethodResolvePrivateMethod == null) {
            IScriptMethodContext iScriptMethodContext = this.scriptMethodScopeProxy;
            if (iScriptMethodContext != null) {
                return iScriptMethodContext.getMethod(str, obj, c1868730ycW);
            }
            return null;
        }
        return targetMethodResolvePrivateMethod;
    }
}
