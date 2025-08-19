package com.ss.cast.discovery.ssdp;

import android.text.TextUtils;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.cast.CastSSDPPacket;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.upnp.device.SearchListener;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDP;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPPacket;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes43.dex */
public class CastDevice implements SearchListener {
    public static final String TAG = "CastDevice";
    public ArrayList<String> hostAddresses;
    public CastAdvertiser mAdvertiser;
    public ContextManager.CastContext mCastContext;
    public String mDeviceId;
    public String mIp;
    public int mLeaseTime;
    public String mMyName;
    public int mPort;
    public String mProtocol;
    public String mServiceType;
    public String mSinkVersion;
    public CastSSDPSearchSocketList mSsdpSearchSockList;

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.device.SearchListener
    public final /* synthetic */ void deviceSearchReceived(SSDPPacket sSDPPacket) {
        SearchListener.CC.$default$deviceSearchReceived(this, sSDPPacket);
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public String getIp() {
        return this.mIp;
    }

    public int getLeaseTime() {
        return this.mLeaseTime;
    }

    public String getMyName() {
        return this.mMyName;
    }

    public int getPort() {
        return this.mPort;
    }

    public String getProtocol() {
        return this.mProtocol;
    }

    public String getServiceType() {
        return this.mServiceType;
    }

    public String getSinkVersion() {
        return this.mSinkVersion;
    }

    public CastDevice() {
        this(null);
    }

    public boolean stop() {
        return stop(true);
    }

    public void announce() {
        Iterator<String> it = this.hostAddresses.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                announce(next);
            }
        }
    }

    public void byebye() {
        int nHostAddresses = HostInterface.getNHostAddresses();
        String[] strArr = new String[nHostAddresses];
        for (int i = 0; i < nHostAddresses; i++) {
            strArr[i] = HostInterface.getHostAddress(i);
        }
        for (int i2 = 0; i2 < nHostAddresses; i2++) {
            String str = strArr[i2];
            if (str != null && str.length() > 0) {
                byebye(strArr[i2]);
            }
        }
    }

    public boolean start() {
        stop(true);
        this.hostAddresses = HostInterface.getHostAddresses();
        CastSSDPSearchSocketList castSSDPSearchSocketList = new CastSSDPSearchSocketList(this.mCastContext, null, 1900, "239.250.250.250", SSDP.getIPv6Address());
        this.mSsdpSearchSockList = castSSDPSearchSocketList;
        if (!castSSDPSearchSocketList.open()) {
            return false;
        }
        this.mSsdpSearchSockList.addSearchListener(this);
        this.mSsdpSearchSockList.start();
        announce();
        CastAdvertiser castAdvertiser = new CastAdvertiser(this);
        this.mAdvertiser = castAdvertiser;
        castAdvertiser.start();
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Device{, mDeviceId='");
        sb.append(this.mDeviceId);
        sb.append('\'');
        sb.append(", mServiceType='");
        sb.append(this.mServiceType);
        sb.append('\'');
        sb.append(", mIp='");
        sb.append(this.mIp);
        sb.append('\'');
        sb.append(", mPort='");
        sb.append(this.mPort);
        sb.append('\'');
        sb.append(", mProtocol='");
        sb.append(this.mProtocol);
        sb.append('\'');
        sb.append(", mLeaseTime='");
        sb.append(this.mLeaseTime);
        sb.append('\'');
        sb.append(", mSinkVersion='");
        sb.append(this.mSinkVersion);
        sb.append('\'');
        sb.append(", mMyName='");
        sb.append(this.mMyName);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.device.SearchListener
    public void bdlinkDeviceSearchReceived(CastSSDPPacket castSSDPPacket) {
        deviceSearchResponse(castSSDPPacket);
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setIp(String str) {
        this.mIp = str;
    }

    public void setLeaseTime(int i) {
        this.mLeaseTime = i;
    }

    public void setMyName(String str) {
        this.mMyName = str;
    }

    public void setPort(int i) {
        this.mPort = i;
    }

    public void setProtocol(String str) {
        this.mProtocol = str;
    }

    public void setServiceType(String str) {
        this.mServiceType = str;
    }

    public void setSinkVersion(String str) {
        this.mSinkVersion = str;
    }

    public CastDevice(ContextManager.CastContext castContext) {
        this.hostAddresses = new ArrayList<>();
        this.mCastContext = castContext;
    }

    private boolean stop(boolean z) {
        if (z) {
            byebye();
        }
        CastSSDPSearchSocketList castSSDPSearchSocketList = this.mSsdpSearchSockList;
        if (castSSDPSearchSocketList != null) {
            castSSDPSearchSocketList.stop();
            this.mSsdpSearchSockList.close();
            this.mSsdpSearchSockList.clear();
        }
        CastAdvertiser castAdvertiser = this.mAdvertiser;
        if (castAdvertiser != null) {
            castAdvertiser.stop();
            this.mAdvertiser = null;
            return true;
        }
        return true;
    }

    public void byebye(String str) {
        CastSSDPNotifyRequest castSSDPNotifyRequest = new CastSSDPNotifyRequest(this.mCastContext);
        castSSDPNotifyRequest.setNTS("ssdp:byebye");
        castSSDPNotifyRequest.setDeviceId(getDeviceId());
        castSSDPNotifyRequest.setService(getServiceType());
        castSSDPNotifyRequest.setProtocol(getProtocol());
        castSSDPNotifyRequest.setProtocolVersion(ProfileManager.VERSION);
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" byebye ssdpReq is : ");
        sb.append(castSSDPNotifyRequest);
        sb.append(" bindAddr is: ");
        sb.append(str);
        Logger.d(str2, StringBuilderCache.release(sb));
        new CastSSDPNotifySocket(this.mCastContext, false).post(castSSDPNotifyRequest, str, 0);
        if (DLNAOptionUtils.isEnableSinkBDLinkSSDPBroadcast(this.mCastContext)) {
            new CastSSDPNotifySocket(this.mCastContext, false).postWithBroadcast(castSSDPNotifyRequest, str, 0);
        }
    }

    public boolean postSearchResponse(CastSSDPPacket castSSDPPacket) {
        CastSSDPSearchResponse castSSDPSearchResponse = new CastSSDPSearchResponse(this.mCastContext);
        castSSDPSearchResponse.setDeviceId(getDeviceId());
        castSSDPSearchResponse.setService(getServiceType());
        castSSDPSearchResponse.setProtocol(getProtocol());
        castSSDPSearchResponse.setProtocolVersion(ProfileManager.VERSION);
        castSSDPSearchResponse.setIp(getIp());
        castSSDPSearchResponse.setPort(String.valueOf(getPort()));
        castSSDPSearchResponse.setMyName(getMyName());
        castSSDPSearchResponse.setSinkVersion(getSinkVersion());
        String remoteAddress = castSSDPPacket.getRemoteAddress();
        int remotePort = castSSDPPacket.getRemotePort();
        CastSSDPSearchResponseSocket castSSDPSearchResponseSocket = new CastSSDPSearchResponseSocket(this.mCastContext);
        castSSDPSearchResponseSocket.open();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" postSearchResponse ssdpRes is : ");
        sb.append(castSSDPSearchResponse);
        sb.append(" remoteAddr is: ");
        sb.append(remoteAddress);
        Logger.d(str, StringBuilderCache.release(sb));
        castSSDPSearchResponseSocket.post(remoteAddress, remotePort, castSSDPSearchResponse);
        return true;
    }

    public void announce(String str) {
        CastSSDPNotifyRequest castSSDPNotifyRequest = new CastSSDPNotifyRequest(this.mCastContext);
        castSSDPNotifyRequest.setNTS("ssdp:alive");
        castSSDPNotifyRequest.setDeviceId(getDeviceId());
        castSSDPNotifyRequest.setService(getServiceType());
        castSSDPNotifyRequest.setProtocol(getProtocol());
        castSSDPNotifyRequest.setProtocolVersion(ProfileManager.VERSION);
        castSSDPNotifyRequest.setIp(getIp());
        castSSDPNotifyRequest.setPort(String.valueOf(getPort()));
        castSSDPNotifyRequest.setMyName(getMyName());
        castSSDPNotifyRequest.setSinkVersion(getSinkVersion());
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" announce ssdpReq is : ");
        sb.append(castSSDPNotifyRequest);
        sb.append(" bindAddr is: ");
        sb.append(str);
        Logger.d(str2, StringBuilderCache.release(sb));
        new CastSSDPNotifySocket(this.mCastContext, false).post(castSSDPNotifyRequest, str, 0);
        if (DLNAOptionUtils.isEnableSinkBDLinkSSDPBroadcast(this.mCastContext)) {
            new CastSSDPNotifySocket(this.mCastContext, false).postWithBroadcast(castSSDPNotifyRequest, str, 0);
        }
    }

    public void deviceSearchResponse(CastSSDPPacket castSSDPPacket) {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deviceSearchResponse, ssdpPacket:");
        sb.append(castSSDPPacket);
        Logger.d(str, StringBuilderCache.release(sb));
        String searchTarget = castSSDPPacket.getSearchTarget();
        String protocol = castSSDPPacket.getProtocol();
        if (!TextUtils.isEmpty(searchTarget) && !TextUtils.isEmpty(getServiceType()) && searchTarget.contains(getServiceType())) {
            if (!TextUtils.isEmpty(protocol) && !TextUtils.isEmpty(getProtocol()) && protocol.contains(getProtocol())) {
                postSearchResponse(castSSDPPacket);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deviceSearchResponse, protocol:");
            sb2.append(protocol);
            sb2.append(" getProtocol() ");
            sb2.append(getProtocol());
            Logger.d(str, StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("deviceSearchResponse, searchTarget:");
        sb3.append(searchTarget);
        sb3.append(" getServiceType ");
        sb3.append(getServiceType());
        Logger.d(str, StringBuilderCache.release(sb3));
    }
}
