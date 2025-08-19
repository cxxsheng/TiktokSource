package com.bytedance.common.ultra.danmaku.util;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface IEnsureInstance {
    void ensureNotReachHere(Throwable th);

    void ensureNotReachHere(Throwable th, String str);

    public static final class Stub implements IEnsureInstance {
        public static final int $stable = 0;
        public static final Stub INSTANCE = new Stub();

        @Override // com.bytedance.common.ultra.danmaku.util.IEnsureInstance
        public void ensureNotReachHere(Throwable e) throws Throwable {
            Intrinsics.checkNotNullParameter(e, "e");
            throw e;
        }

        @Override // com.bytedance.common.ultra.danmaku.util.IEnsureInstance
        public void ensureNotReachHere(Throwable th, String str) {
            DefaultImpls.ensureNotReachHere(this, th, str);
        }
    }

    public static final class DefaultImpls {
        public static void ensureNotReachHere(IEnsureInstance iEnsureInstance, Throwable e, String msg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(msg, "msg");
            iEnsureInstance.ensureNotReachHere(e);
        }
    }
}
