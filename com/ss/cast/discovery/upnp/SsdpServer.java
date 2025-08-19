package com.ss.cast.discovery.upnp;

import android.content.Context;
import com.byted.cast.common.Logger;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.sink.IServer;
import com.byted.cast.common.utils.DLNAOptionUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class SsdpServer implements IServer {
    public static final String TAG = "SsdpServer";
    public ICastSink mBdlinkSink;
    public ICastSink mBytelinkSink;
    public final List<String> mProtocols = new ArrayList();
    public String mServiceName;

    @Override // com.byted.cast.common.sink.IServer
    public final /* synthetic */ void deInit() {
        IServer.CC.$default$deInit(this);
    }

    @Override // com.byted.cast.common.sink.IServer
    public void setOption(int i, Object... objArr) {
    }

    @Override // com.byted.cast.common.sink.IServer
    public void setServerListener(IServerListener iServerListener) {
    }

    @Override // com.byted.cast.common.sink.IServer
    public void reStartServer() {
        stopServer();
        startServer(this.mServiceName, this.mProtocols);
    }

    @Override // com.byted.cast.common.sink.IServer
    public void stopServer() {
        String str = TAG;
        Logger.d(str, "stopServer");
        if (!DLNAOptionUtils.isEnableSinkSsdpServer()) {
            Logger.d(str, "stopServer ssdp server is not open");
        } else if (this.mBdlinkSink != null && this.mProtocols.contains("BDLink")) {
            this.mBdlinkSink.stopSsdpServer();
        }
    }

    @Override // com.byted.cast.common.sink.IServer
    public void setPrivateChannel(String str) {
        ICastSink iCastSink = this.mBdlinkSink;
        if (iCastSink != null) {
            iCastSink.setSsdpPrivateChannel(str);
        }
    }

    @Override // com.byted.cast.common.sink.IServer
    public void addProtocols(List<String> list) {
        this.mProtocols.clear();
        this.mProtocols.addAll(list);
    }

    @Override // com.byted.cast.common.sink.IServer
    public void init(Context context, Config config) {
        setPrivateChannel(config.getPrivateChannel());
    }

    public SsdpServer(ICastSink iCastSink, ICastSink iCastSink2) {
        this.mBdlinkSink = iCastSink;
        this.mBytelinkSink = iCastSink2;
    }

    @Override // com.byted.cast.common.sink.IServer
    public void startServer(String str, List<String> list) {
        String str2 = TAG;
        Logger.d(str2, "startServer");
        if (!DLNAOptionUtils.isEnableSinkSsdpServer()) {
            Logger.d(str2, "startServer ssdp server is not open");
            return;
        }
        this.mProtocols.addAll(list);
        this.mServiceName = str;
        if (this.mBdlinkSink != null && this.mProtocols.contains("BDLink")) {
            this.mBdlinkSink.startSsdpServer(str);
        }
    }
}
