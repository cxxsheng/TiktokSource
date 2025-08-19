package com.bytedance.timonbase.v2.kit.providers;

import X.C1242550iKY;
import com.bytedance.timonbase.v2.kit.HookType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class SessionProvider<T> implements IDataProvider<T> {
    public static volatile SessionProvider LIZ;

    public static SessionProvider LIZLLL() {
        if (LIZ == null) {
            synchronized (SessionProvider.class) {
                if (LIZ == null) {
                    LIZ = new SessionProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String getKey() {
        return "session_id";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final HookType LIZ() {
        return HookType.ALL;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final DataProviderType type() {
        return DataProviderType.INIT_REPORT;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String LIZJ(Object obj) {
        if (!(obj instanceof String)) {
            obj = null;
        }
        return (String) obj;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final Object LIZIZ(C1242550iKY<T> c1242550iKY) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        return StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null);
    }
}
