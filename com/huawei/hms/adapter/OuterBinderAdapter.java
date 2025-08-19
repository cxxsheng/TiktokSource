package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.support.log.HMSLog;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class OuterBinderAdapter extends BinderAdapter {
    public static final Object LOCK_OBJECT_INIT = new Object();
    public static BinderAdapter adapter;
    public static String sActionName;
    public static String sServiceName;
    public AsyncContext _async_context;

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getConnTimeOut() {
        return 1001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getMsgDelayDisconnect() {
        return 1002;
    }

    public OuterBinderAdapter(Context context, String str, String str2) {
        super(context, str, str2);
    }

    public static BinderAdapter getInstance(Context context, String str, String str2) {
        BinderAdapter binderAdapter;
        HMSLog.i("OuterBinderAdapter", "OuterBinderAdapter getInstance.");
        synchronized (LOCK_OBJECT_INIT) {
            if (adapter == null) {
                sActionName = str;
                sServiceName = str2;
                adapter = new BinderAdapter(context, str, str2);
            } else if (!Objects.equal(sActionName, str) || !Objects.equal(sServiceName, str2)) {
                HMSLog.i("OuterBinderAdapter", "OuterBinderAdapter getInstance refresh adapter");
                sActionName = str;
                sServiceName = str2;
                adapter.unBind();
                adapter = new BinderAdapter(context, str, str2);
            }
            binderAdapter = adapter;
        }
        return binderAdapter;
    }
}
