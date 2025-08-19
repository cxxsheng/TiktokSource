package com.bytedance.timon.douyin.service;

import X.C1246260iQX;
import com.bytedance.timon.douyin.INetTransService;

/* loaded from: classes21.dex */
public final class NetTransServiceImpl implements INetTransService {
    public static volatile NetTransServiceImpl LIZ;

    public static NetTransServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (NetTransServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NetTransServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.douyin.INetTransService
    public final void openRenderFirstFrame() {
        C1246260iQX.LIZ = true;
    }

    @Override // com.bytedance.timon.douyin.INetTransService
    public final void injectGetColumnIndexAB(boolean z) {
        C1246260iQX.LIZIZ = z;
    }
}
