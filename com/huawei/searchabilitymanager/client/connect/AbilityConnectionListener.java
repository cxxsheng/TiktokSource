package com.huawei.searchabilitymanager.client.connect;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.nb.searchmanager.client.connect.ServiceConnectCallback;
import com.huawei.nb.searchmanager.utils.logger.DSLog;
import com.huawei.searchservice.service.IHOSPSearchServiceCall;

/* loaded from: classes3.dex */
public class AbilityConnectionListener implements ConnectionListener {
    public IBinder clientDeathBinder;
    public volatile ServiceConnectCallback connectCallback;
    public Context mContext;
    public volatile IHOSPSearchServiceCall searchService;

    public IHOSPSearchServiceCall getSearchService() {
        return this.searchService;
    }

    @Override // com.huawei.searchabilitymanager.client.connect.ConnectionListener
    public void onDisconnect() {
        this.searchService = null;
        DSLog.it("AbilityConnectionListener", "async connection to search service is broken down.", new Object[0]);
        invokeConnectCallback(false);
    }

    public void setClientDeathBinder(IBinder iBinder) {
        this.clientDeathBinder = iBinder;
    }

    public void setConnectCallback(ServiceConnectCallback serviceConnectCallback) {
        this.connectCallback = serviceConnectCallback;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    private void invokeConnectCallback(boolean z) {
        if (z) {
            if (this.connectCallback != null) {
                DSLog.it("AbilityConnectionListener", "connectCallback.onConnect", new Object[0]);
                this.connectCallback.onConnect();
                return;
            }
            return;
        }
        if (this.connectCallback == null) {
            return;
        }
        DSLog.it("AbilityConnectionListener", "connectCallback.onDisconnect", new Object[0]);
        this.connectCallback.onDisconnect();
    }

    @Override // com.huawei.searchabilitymanager.client.connect.ConnectionListener
    public void onConnect(IBinder iBinder) {
        if (iBinder != null) {
            this.searchService = IHOSPSearchServiceCall.Stub.asInterface(iBinder);
            try {
                this.searchService.registerClientDeathBinder(this.clientDeathBinder, this.mContext.getPackageName());
            } catch (RemoteException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerClientDeathBinder RemoteException: ");
                sb.append(e.getMessage());
                DSLog.et("AbilityConnectionListener", StringBuilderCache.release(sb), new Object[0]);
            }
            DSLog.it("AbilityConnectionListener", "Succeed async connect search service", new Object[0]);
            invokeConnectCallback(true);
        }
    }
}
