package com.bytedance.android.xr.xrsdk_api.base.user;

import X.C1817300xHZ;
import X.C1824700xTV;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IXrUserApiEmptyImpl implements IXrUserApi {
    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi
    public final void LJII(List secUidList, C1817300xHZ userActiveCallback) {
        Intrinsics.checkNotNullParameter(secUidList, "secUidList");
        Intrinsics.checkNotNullParameter(userActiveCallback, "userActiveCallback");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi
    public final boolean isLogin() {
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi
    public final C1824700xTV getCurrentUser() {
        return new C1824700xTV(null, null, null, null, null, 0, 0, 0, null, false, false, false);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi
    public final Pair<Boolean, String> LJI(long j) {
        return new Pair<>(Boolean.FALSE, null);
    }
}
