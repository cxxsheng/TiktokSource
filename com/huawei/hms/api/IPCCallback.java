package com.huawei.hms.api;

import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.core.aidl.c;
import com.huawei.hms.core.aidl.e;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public class IPCCallback extends c.a {
    public final Class<? extends IMessageEntity> a;
    public final DatagramTransport.a b;

    public IMessageEntity newResponseInstance() {
        Class<? extends IMessageEntity> cls = this.a;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException | InstantiationException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("In newResponseInstance, instancing exception.");
                sb.append(e.getMessage());
                HMSLog.e("IPCCallback", StringBuilderCache.release(sb));
                return null;
            }
        }
        return null;
    }

    @Override // com.huawei.hms.core.aidl.c
    public void call(com.huawei.hms.core.aidl.b bVar) throws RemoteException {
        IMessageEntity iMessageEntityNewResponseInstance;
        if (bVar != null && !TextUtils.isEmpty(bVar.a)) {
            e eVarA = com.huawei.hms.core.aidl.a.a(bVar.c());
            if (bVar.b() > 0) {
                iMessageEntityNewResponseInstance = newResponseInstance();
                if (iMessageEntityNewResponseInstance != null) {
                    eVarA.a(bVar.a(), iMessageEntityNewResponseInstance);
                }
            } else {
                iMessageEntityNewResponseInstance = null;
            }
            if (bVar.b != null) {
                ResponseHeader responseHeader = new ResponseHeader();
                eVarA.a(bVar.b, responseHeader);
                this.b.a(responseHeader.getStatusCode(), iMessageEntityNewResponseInstance);
                return;
            }
            this.b.a(0, iMessageEntityNewResponseInstance);
            return;
        }
        HMSLog.e("IPCCallback", "In call, URI cannot be empty.");
        throw new RemoteException();
    }

    public IPCCallback(Class<? extends IMessageEntity> cls, DatagramTransport.a aVar) {
        this.a = cls;
        this.b = aVar;
    }
}
