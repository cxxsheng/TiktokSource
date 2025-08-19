package com.bytedance.sdk.xbridge.cn.storage.utils;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UserDomainNativeProviderFactory {
    static {
        new UserDomainNativeProviderFactory();
    }

    @JvmStatic
    public static final IUserDomainNativeStorage providerUserDomainNativeStorage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UserDomainNativeStorageImpl.LIZIZ.LIZ(context.getApplicationContext());
    }
}
