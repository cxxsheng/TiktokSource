package com.ss.ugc.live.sdk.message.interfaces;

/* loaded from: classes44.dex */
public interface UrlSwitcher {
    boolean canSwitch();

    String getSwitchHttpUrl();

    String getSwitchPrivateProtocolWSUrl();

    String getSwitchWSUrl();

    void processHttpSwitchUrl(String str);

    void processPrivateProtocolWSSwitchUrl(String str);

    void processWSSwitchUrl(String str);
}
