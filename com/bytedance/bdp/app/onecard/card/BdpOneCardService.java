package com.bytedance.bdp.app.onecard.card;

import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes14.dex */
public interface BdpOneCardService extends IBdpService {
    void load(BdpOneCard bdpOneCard, String str, BdpCardLoadCallback bdpCardLoadCallback);

    void loadSchema(BdpOneCard bdpOneCard, String str, BdpCardLoadCallback bdpCardLoadCallback);

    void sendEvent(BdpOneCard bdpOneCard, String str, Object obj, SendCallback sendCallback);
}
