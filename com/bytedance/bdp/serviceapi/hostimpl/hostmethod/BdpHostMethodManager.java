package com.bytedance.bdp.serviceapi.hostimpl.hostmethod;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes22.dex */
public class BdpHostMethodManager {
    public final Map<String, BdpHostMethod> mHostMethodMap;

    public interface Holder {
        public static final BdpHostMethodManager INSTANCE = new BdpHostMethodManager();
    }

    public static BdpHostMethodManager getInstance() {
        return Holder.INSTANCE;
    }

    public Set<String> getHostMethod() {
        return this.mHostMethodMap.keySet();
    }

    public void unregisterAllHostMethod() {
        this.mHostMethodMap.clear();
    }

    public BdpHostMethodManager() {
        this.mHostMethodMap = new ConcurrentHashMap();
    }

    private BdpHostMethodResult buildHostMethodNotFound() {
        return BdpHostMethodResult.Builder.createFail("host method not found").build();
    }

    public BdpHostMethod getHostMethod(String str) {
        return this.mHostMethodMap.get(str);
    }

    public void unregisterHostMethod(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHostMethodMap.remove(str);
    }

    private BdpHostMethodResult buildNativeException(Exception exc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("native exception, exception: ");
        sb.append(exc.toString());
        return BdpHostMethodResult.Builder.createFail(StringBuilderCache.release(sb)).build();
    }

    public void registerHostMethod(BdpHostMethod bdpHostMethod) {
        if (bdpHostMethod != null && !TextUtils.isEmpty(bdpHostMethod.getMethodName())) {
            this.mHostMethodMap.put(bdpHostMethod.getMethodName(), bdpHostMethod);
        }
    }

    public BdpHostMethodResult callHostMethodSync(String str, BdpHostMethodParams bdpHostMethodParams) {
        try {
            BdpHostMethod bdpHostMethod = this.mHostMethodMap.get(str);
            if (bdpHostMethod != null) {
                return bdpHostMethod.callSync(bdpHostMethodParams);
            }
            return buildHostMethodNotFound();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.hos4.bdp40", "calhosmetsy", "java/lang/Exception", ProfileManager.VERSION);
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("BdpHostMethodManager", e.toString());
            return buildNativeException(e);
        }
    }

    public void callHostMethodAsync(String str, BdpHostMethodParams bdpHostMethodParams, BdpHostMethodCallback bdpHostMethodCallback) {
        try {
            BdpHostMethod bdpHostMethod = this.mHostMethodMap.get(str);
            if (bdpHostMethod != null) {
                bdpHostMethod.callAsync(bdpHostMethodParams, bdpHostMethodCallback);
            } else {
                bdpHostMethodCallback.onResponse(buildHostMethodNotFound());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.hos4.bdp40", "calhosmetas", "java/lang/Exception", ProfileManager.VERSION);
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("BdpHostMethodManager", e.toString());
            bdpHostMethodCallback.onResponse(buildNativeException(e));
        }
    }
}
