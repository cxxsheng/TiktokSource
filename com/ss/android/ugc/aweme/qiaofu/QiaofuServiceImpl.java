package com.ss.android.ugc.aweme.qiaofu;

/* loaded from: classes12.dex */
public final class QiaofuServiceImpl implements IQiaofuService {
    public static volatile QiaofuServiceImpl LIZ;

    public static QiaofuServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (QiaofuServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new QiaofuServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.qiaofu.IQiaofuService
    public final void init() {
    }
}
