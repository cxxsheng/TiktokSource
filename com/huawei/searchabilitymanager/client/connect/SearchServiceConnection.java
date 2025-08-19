package com.huawei.searchabilitymanager.client.connect;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.huawei.nb.searchmanager.utils.logger.DSLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class SearchServiceConnection implements ServiceConnection {
    public AsyncContext _async_context;
    public IBinder binder;
    public ConnectionListener connectListener;

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_huawei_searchabilitymanager_client_connect_SearchServiceConnection_fork_by_transmit_onServiceConnected(componentName, iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (this.binder != null) {
            this.binder = null;
            ConnectionListener connectionListener = this.connectListener;
            if (connectionListener != null) {
                connectionListener.onDisconnect();
            }
            DSLog.et("SearchServiceConnection", "Connection to search service is disconnected unexpectedly.", new Object[0]);
        }
    }

    public SearchServiceConnection(IBinder iBinder, ConnectionListener connectionListener) {
        this.binder = iBinder;
        this.connectListener = connectionListener;
    }

    public void com_huawei_searchabilitymanager_client_connect_SearchServiceConnection_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.binder = iBinder;
        ConnectionListener connectionListener = this.connectListener;
        if (connectionListener != null) {
            connectionListener.onConnect(iBinder);
        }
    }
}
