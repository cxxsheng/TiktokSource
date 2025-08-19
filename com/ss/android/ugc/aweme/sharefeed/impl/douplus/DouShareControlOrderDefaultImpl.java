package com.ss.android.ugc.aweme.sharefeed.impl.douplus;

import com.ss.android.ugc.aweme.share.improve.douplus.IDouShareControlOrder;

/* loaded from: classes18.dex */
public final class DouShareControlOrderDefaultImpl implements IDouShareControlOrder {
    public static volatile DouShareControlOrderDefaultImpl LIZ;

    public static DouShareControlOrderDefaultImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DouShareControlOrderDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DouShareControlOrderDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d4, code lost:
    
        if (r2.getPermissionStatus() == 1) goto L37;
     */
    @Override // com.ss.android.ugc.aweme.share.improve.douplus.IDouShareControlOrder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1088300eJl LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r17, com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r18) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.impl.douplus.DouShareControlOrderDefaultImpl.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey):X.0eJl");
    }
}
