package com.ss.android.ugc.aweme.platform.collect.imp.aweme;

/* loaded from: classes22.dex */
public final class AwemeClientBuilderServiceImpl implements IAwemeCollectService {
    public static volatile AwemeClientBuilderServiceImpl LIZ;

    public static AwemeClientBuilderServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AwemeClientBuilderServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AwemeClientBuilderServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.imp.aweme.IAwemeCollectService
    public final AwemeCollectBuilder LIZ() {
        return new AwemeCollectBuilder();
    }
}
