package com.ss.android.ugc.aweme.di;

import com.bytedance.android.xrtc.api.proxy.IXrtcHostInitService;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.ss.android.ugc.aweme.xrtc.XrtcMainProxy;

/* loaded from: classes31.dex */
public class XrtcHostInitServiceImp implements IXrtcHostInitService {
    public static volatile XrtcHostInitServiceImp LIZ;

    public static XrtcHostInitServiceImp LIZ() {
        if (LIZ == null) {
            synchronized (XrtcHostInitServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new XrtcHostInitServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrtcHostInitService
    public final void init() {
        IXrtcProxyService iXrtcProxyServiceLJJIJ = XrtcProxyServiceImpl.LJJIJ();
        XrtcMainProxy xrtcMainProxy = XrtcMainProxy.LIZ;
        iXrtcProxyServiceLJJIJ.LJIILIIL();
    }
}
