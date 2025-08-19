package com.bytedance.bdp.app.live;

import X.C1796230wja;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes30.dex */
public interface BdpLiveService extends IBdpService {
    public static final C1796230wja Companion = new Object() { // from class: X.0wja
    };

    boolean checkMediaPermission(int i);

    int getMediaState(int i);

    boolean operateMedia(int i, int i2, OperateResultListener operateResultListener);

    void registerMediaStateListener(int i, MediaStateListener mediaStateListener);
}
