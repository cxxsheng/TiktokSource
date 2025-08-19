package com.bytedance.android.xrtc.host.storage;

import X.C1830510xcs;
import com.bytedance.android.xrsdk.api.host.storage.IXQKevaApiFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQKevaApiFactoryImpl implements IXQKevaApiFactory {
    public static volatile XQKevaApiFactoryImpl LIZ;

    public static XQKevaApiFactoryImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (XQKevaApiFactoryImpl.class) {
                if (LIZ == null) {
                    LIZ = new XQKevaApiFactoryImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.host.storage.IXQKevaApiFactory
    public final C1830510xcs LIZ(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        return new C1830510xcs(repoName);
    }
}
