package com.huawei.hms.api;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.RequestHeader;
import com.huawei.hms.core.aidl.c;
import com.huawei.hms.core.aidl.e;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public class IPCTransport implements DatagramTransport {
    public final String a;
    public final IMessageEntity b;
    public final Class<? extends IMessageEntity> c;
    public int d;

    @Override // com.huawei.hms.support.api.transport.DatagramTransport
    public final void post(ApiClient apiClient, DatagramTransport.a aVar) {
        send(apiClient, aVar);
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport
    public final void send(ApiClient apiClient, DatagramTransport.a aVar) {
        int iA = a(apiClient, new IPCCallback(this.c, aVar));
        if (iA != 0) {
            aVar.a(iA, null);
        }
    }

    private int a(ApiClient apiClient, c cVar) {
        if (apiClient instanceof HuaweiApiClientImpl) {
            com.huawei.hms.core.aidl.b bVar = new com.huawei.hms.core.aidl.b(this.a, ProtocolNegotiate.getInstance().getVersion());
            e eVarA = com.huawei.hms.core.aidl.a.a(bVar.c());
            IMessageEntity iMessageEntity = this.b;
            Bundle bundle = new Bundle();
            eVarA.a(iMessageEntity, bundle);
            bVar.a(bundle);
            RequestHeader requestHeader = new RequestHeader();
            requestHeader.setAppID(apiClient.getAppID());
            requestHeader.setPackageName(apiClient.getPackageName());
            requestHeader.setSdkVersion(60400302);
            requestHeader.setApiNameList(((HuaweiApiClientImpl) apiClient).getApiNameList());
            requestHeader.setSessionId(apiClient.getSessionId());
            requestHeader.setApiLevel(this.d);
            Bundle bundle2 = new Bundle();
            eVarA.a(requestHeader, bundle2);
            bVar.b = bundle2;
            try {
                HuaweiApiClientImpl huaweiApiClientImpl = (HuaweiApiClientImpl) apiClient;
                if (huaweiApiClientImpl.getService() == null) {
                    HMSLog.e("IPCTransport", "HuaweiApiClient is not binded to service yet.");
                    return 907135001;
                }
                huaweiApiClientImpl.getService().a(bVar, cVar);
                return 0;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sync call ex:");
                sb.append(e);
                HMSLog.e("IPCTransport", StringBuilderCache.release(sb));
                return 907135001;
            }
        }
        if (apiClient instanceof AidlApiClient) {
            AidlApiClient aidlApiClient = (AidlApiClient) apiClient;
            com.huawei.hms.core.aidl.b bVar2 = new com.huawei.hms.core.aidl.b(this.a, ProtocolNegotiate.getInstance().getVersion());
            e eVarA2 = com.huawei.hms.core.aidl.a.a(bVar2.c());
            IMessageEntity iMessageEntity2 = this.b;
            Bundle bundle3 = new Bundle();
            eVarA2.a(iMessageEntity2, bundle3);
            bVar2.a(bundle3);
            try {
                aidlApiClient.getService().a(bVar2, cVar);
                return 0;
            } catch (Exception e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sync call ex:");
                sb2.append(e2);
                HMSLog.e("IPCTransport", StringBuilderCache.release(sb2));
            }
        }
        return 907135001;
    }

    public IPCTransport(String str, IMessageEntity iMessageEntity, Class<? extends IMessageEntity> cls) {
        this.a = str;
        this.b = iMessageEntity;
        this.c = cls;
    }

    public IPCTransport(String str, IMessageEntity iMessageEntity, Class<? extends IMessageEntity> cls, int i) {
        this.a = str;
        this.b = iMessageEntity;
        this.c = cls;
        this.d = i;
    }
}
