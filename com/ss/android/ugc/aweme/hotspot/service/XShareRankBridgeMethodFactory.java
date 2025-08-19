package com.ss.android.ugc.aweme.hotspot.service;

import X.C16BP;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.bullet.XBridgeMethodFactory;

/* loaded from: classes12.dex */
public final class XShareRankBridgeMethodFactory implements XBridgeMethodFactory {
    public static volatile XShareRankBridgeMethodFactory LIZ;

    public static XShareRankBridgeMethodFactory LIZ() {
        if (LIZ == null) {
            synchronized (XShareRankBridgeMethodFactory.class) {
                if (LIZ == null) {
                    LIZ = new XShareRankBridgeMethodFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.XBridgeMethodFactory
    public final Class<? extends IDLXBridgeMethod> create() {
        return C16BP.class;
    }
}
