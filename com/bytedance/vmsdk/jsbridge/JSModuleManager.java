package com.bytedance.vmsdk.jsbridge;

import android.content.Context;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class JSModuleManager {
    public Context mContext;
    public ConcurrentHashMap<String, JSModuleWrapper> mModulesByName;
    public final ConcurrentHashMap<String, ParamWrapper> wrappers = new ConcurrentHashMap<>();

    private void getModuleExceptionReport(Exception exc) {
    }

    public void destroy() {
        this.mContext = null;
        ConcurrentHashMap<String, JSModuleWrapper> concurrentHashMap = this.mModulesByName;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
            this.mModulesByName = null;
        }
        this.wrappers.clear();
    }

    private JSModuleWrapper moduleWrapperForName(String str) {
        return getModule(str);
    }

    public JSModuleManager(Context context) {
        this.mContext = context;
    }

    public void addModuleParamWrapper(List<ParamWrapper> list) {
        if (list != null && list.size() != 0) {
            for (ParamWrapper paramWrapper : list) {
                String name = paramWrapper.getName();
                this.wrappers.get(name);
                this.wrappers.put(name, paramWrapper);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.vmsdk.jsbridge.JSModuleWrapper getModule(java.lang.String r15) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.vmsdk.jsbridge.JSModuleManager.getModule(java.lang.String):com.bytedance.vmsdk.jsbridge.JSModuleWrapper");
    }

    public void registerModule(String str, Class<? extends JSModule> cls, Object obj) {
        ParamWrapper paramWrapper = new ParamWrapper();
        paramWrapper.setName(str);
        paramWrapper.setModuleClass(cls);
        paramWrapper.setParam(obj);
        this.wrappers.get(str);
        this.wrappers.put(str, paramWrapper);
    }
}
