package com.sina.weibo.sdk.network.intercept;

import com.sina.weibo.sdk.network.IRequestIntercept;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class GlobalInterceptHelper {
    public static GlobalInterceptHelper globalInterceptHelper;
    public HashMap<String, IRequestIntercept> globalIntercept;

    public static GlobalInterceptHelper init() {
        if (globalInterceptHelper == null) {
            globalInterceptHelper = new GlobalInterceptHelper();
        }
        return globalInterceptHelper;
    }

    public HashMap<String, IRequestIntercept> getGlobalIntercept() {
        HashMap<String, IRequestIntercept> map = this.globalIntercept;
        if (map == null) {
            return new HashMap<>();
        }
        return map;
    }

    public GlobalInterceptHelper() {
        HashMap<String, IRequestIntercept> map = new HashMap<>();
        this.globalIntercept = map;
        map.put(GuestParamInterception.class.getName(), new GuestParamInterception());
        this.globalIntercept.put(CommonParamInterception.class.getName(), new CommonParamInterception());
    }

    public void removeIntercept(String str) {
        if (this.globalIntercept.containsKey(str)) {
            this.globalIntercept.remove(str);
        }
    }

    public void addIntercept(String str, IRequestIntercept iRequestIntercept) {
        this.globalIntercept.put(str, iRequestIntercept);
    }
}
