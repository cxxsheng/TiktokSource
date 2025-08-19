package com.huawei.hms.api;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.huawei.hms.support.log.HMSLog;
import java.sql.Timestamp;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class FailedBinderCallBack {
    public static FailedBinderCallBack a;
    public static Map<Long, BinderCallBack> b = new ConcurrentHashMap();
    public static final Object c = new Object();

    public interface BinderCallBack {
        void binderCallBack(int i);
    }

    public static FailedBinderCallBack getInstance() {
        synchronized (c) {
            if (a == null) {
                a = new FailedBinderCallBack();
            }
        }
        return a;
    }

    private void a() {
        long time = new Timestamp(System.currentTimeMillis()).getTime() - ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        for (Long l : b.keySet()) {
            if (time >= l.longValue()) {
                b.remove(l);
            }
        }
    }

    public BinderCallBack getCallBack(Long l) {
        Map<Long, BinderCallBack> map = b;
        if (map == null) {
            HMSLog.e("FailedBinderCallBack", "binderCallBackMap is null");
            return null;
        }
        return map.remove(l);
    }

    public void setCallBack(Long l, BinderCallBack binderCallBack) {
        a(l, binderCallBack);
    }

    private void a(Long l, BinderCallBack binderCallBack) {
        if (b == null) {
            HMSLog.e("FailedBinderCallBack", "binderCallBackMap is null");
        } else {
            a();
            b.put(l, binderCallBack);
        }
    }
}
