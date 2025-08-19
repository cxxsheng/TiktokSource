package com.bytedance.ies.ugc.aweme.script.core.method;

import X.C1868210ybg;
import X.C1868730ycW;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.ArrayMethodModule;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.DateScriptMethodModule;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.JSONScriptMethodModule;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.MathScriptMethodModule;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.NumberScriptMethodModule;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.ObjectScriptMethodModule;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.StringScriptMethodModule;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.UrlScriptMethodModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public class BuildInMethodContext implements IScriptMethodContext {
    public static final String TAG = "BuildInMethodContext";
    public static volatile BuildInMethodContext sInstance;
    public Map<String, IScriptMethod> globalMethodMap;
    public Map<String, IScriptMethodModule> methodModuleMap;

    public BuildInMethodContext() {
        this(new HashMap(), new HashMap());
    }

    public static BuildInMethodContext getInstance() {
        if (sInstance == null) {
            synchronized (BuildInMethodContext.class) {
                if (sInstance == null) {
                    sInstance = new BuildInMethodContext();
                }
            }
        }
        return sInstance;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public void onDestroy() {
        for (IScriptMethodModule iScriptMethodModule : this.methodModuleMap.values()) {
            if (iScriptMethodModule != null) {
                iScriptMethodModule.onDestroy();
            }
        }
    }

    private void registerBuiltInModules() throws IllegalAccessException, InstantiationException {
        int i = 0;
        Class[] clsArr = {StringScriptMethodModule.class, ArrayMethodModule.class, DateScriptMethodModule.class, NumberScriptMethodModule.class, MathScriptMethodModule.class, UrlScriptMethodModule.class, JSONScriptMethodModule.class, ObjectScriptMethodModule.class};
        do {
            try {
                Object objNewInstance = clsArr[i].newInstance();
                if (objNewInstance instanceof IScriptMethodModule) {
                    registerModule((IScriptMethodModule) objNewInstance);
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.met.BuildInMethodContext", "registerBuiltInModules", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (InstantiationException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.scr8.co.met.BuildInMethodContext", "registerBuiltInModules", "java/lang/InstantiationException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            i++;
        } while (i < 8);
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public IScriptMethod getGlobalMethod(String str) {
        return this.globalMethodMap.get(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public IScriptMethodModule getMethodModule(String str) {
        return this.methodModuleMap.get(str);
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
        return resolvePrivateMethod(str, obj, new C1868730ycW(ScriptMethodType.Property));
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public TargetMethod getPrototypeMethod(String str, Object obj) {
        return resolvePrivateMethod(str, obj, new C1868730ycW(ScriptMethodType.ProtoType));
    }

    public BuildInMethodContext(Map<String, IScriptMethodModule> map, Map<String, IScriptMethod> map2) throws IllegalAccessException, InstantiationException {
        this.methodModuleMap = map;
        this.globalMethodMap = map2;
        registerBuiltInModules();
    }

    private IScriptMethod resolveModuleMethod(String str, String str2) {
        IScriptMethodModule iScriptMethodModule = this.methodModuleMap.get(str);
        if (iScriptMethodModule != null) {
            return iScriptMethodModule.getMethod(str2);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext
    public TargetMethod getMethod(String str, Object obj, C1868730ycW c1868730ycW) {
        if (c1868730ycW == null) {
            TargetMethod prototypeMethod = getPrototypeMethod(str, obj);
            if (prototypeMethod == null) {
                return getPropertyMethod(str, obj);
            }
            return prototypeMethod;
        }
        return resolvePrivateMethod(str, obj, c1868730ycW);
    }

    public TargetMethod resolvePrivateMethod(String str, Object obj, C1868730ycW c1868730ycW) {
        String str2;
        if (obj instanceof String) {
            str2 = "String";
        } else if (obj instanceof Number) {
            str2 = "Number";
        } else if ((obj instanceof List) || (obj != null && obj.getClass().isArray())) {
            str2 = "Array";
        } else {
            if (!(obj instanceof Date)) {
                return null;
            }
            str2 = "Date";
        }
        IScriptMethod iScriptMethodResolveModuleMethod = resolveModuleMethod(str2, str);
        if (iScriptMethodResolveModuleMethod == null || !iScriptMethodResolveModuleMethod.isMatchMethodOptions(c1868730ycW)) {
            return null;
        }
        return new ScriptBindMethod(obj, iScriptMethodResolveModuleMethod);
    }
}
