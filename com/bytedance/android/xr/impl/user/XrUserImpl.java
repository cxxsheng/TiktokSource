package com.bytedance.android.xr.impl.user;

import X.C1757200vid;
import X.C1817300xHZ;
import X.C1824700xTV;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrUserImpl implements IXrUserApi {
    public static volatile XrUserImpl LIZ;

    public static XrUserImpl LIZ() {
        if (LIZ == null) {
            synchronized (XrUserImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrUserImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi
    public final C1824700xTV getCurrentUser() {
        return XrHostInquireUtils.LIZ().getCurrentUser();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi
    public final boolean isLogin() {
        return XrHostInquireUtils.LIZ().isLogin();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi
    public final Pair<Boolean, String> LJI(long j) {
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        return XrHostUtils.LJIIIIZZ(j);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi
    public final void LJII(List secUidList, C1817300xHZ userActiveCallback) {
        Intrinsics.checkNotNullParameter(secUidList, "secUidList");
        Intrinsics.checkNotNullParameter(userActiveCallback, "userActiveCallback");
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null) {
            interfaceC1817040xH9LJ.LJIILL(secUidList, new C1757200vid(userActiveCallback));
        }
    }
}
