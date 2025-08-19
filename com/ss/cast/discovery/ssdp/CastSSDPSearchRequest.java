package com.ss.cast.discovery.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDP;

/* loaded from: classes43.dex */
public class CastSSDPSearchRequest extends CastSSDPRequest {
    public String getProtocol() {
        return getHeaderValue("PROTOCOL");
    }

    public String getProtocolVersion() {
        return getHeaderValue("PROTOCOLVERSION");
    }

    public String getSearchTarget() {
        return getHeaderValue("SEARCHTARGET");
    }

    public String getSourceVersion() {
        return getHeaderValue("SOURCEVERSION");
    }

    public void setProtocol(String str) {
        setHeader("PROTOCOL", str);
    }

    public void setProtocolVersion(String str) {
        setHeader("PROTOCOLVERSION", str);
    }

    public void setSearchTarget(String str) {
        setHeader("SEARCHTARGET", str);
    }

    public void setSourceVersion(String str) {
        setHeader("SOURCEVERSION", str);
    }

    public CastSSDPSearchRequest(ContextManager.CastContext castContext) {
        super(castContext);
        setMethod("M-SEARCH");
        setURI("*");
        setHeader("MAN", "\"ssdp:discover\"");
    }

    public void setLocalAddress(String str) {
        String iPv6Address;
        if (HostInterface.isIPv6Address(str)) {
            iPv6Address = SSDP.getIPv6Address();
        } else {
            iPv6Address = "239.250.250.250";
        }
        setHost(iPv6Address, 1900);
    }
}
