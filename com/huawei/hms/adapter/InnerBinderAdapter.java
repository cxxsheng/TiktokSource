package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.support.log.HMSLog;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class InnerBinderAdapter extends BinderAdapter {
    public static final Object LOCK_OBJECT_INIT = new Object();
    public static BinderAdapter innerAdapter;
    public AsyncContext _async_context;

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getConnTimeOut() {
        return 2001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getMsgDelayDisconnect() {
        return 2002;
    }

    public InnerBinderAdapter(Context context, String str, String str2) {
        super(context, str, str2);
    }

    public static BinderAdapter getInstance(Context context, String str, String str2) {
        BinderAdapter binderAdapter;
        HMSLog.i("InnerBinderAdapter", "InnerBinderAdapter getInstance.");
        synchronized (LOCK_OBJECT_INIT) {
            if (innerAdapter == null) {
                innerAdapter = new BinderAdapter(context, str, str2);
            }
            binderAdapter = innerAdapter;
        }
        return binderAdapter;
    }
}
