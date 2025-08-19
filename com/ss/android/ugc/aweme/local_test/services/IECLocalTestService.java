package com.ss.android.ugc.aweme.local_test.services;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public interface IECLocalTestService {

    public static final class DefaultImpls {
        public static void close(IECLocalTestService iECLocalTestService) {
        }

        public static void init(IECLocalTestService iECLocalTestService, IProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
        }
    }

    public interface IProvider {
        String roomID();
    }

    void close();

    void init(IProvider iProvider);
}
