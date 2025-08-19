package com.bytedance.android.xr.xrsdk_api.base.user;

import X.C1817300xHZ;
import X.C1824700xTV;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;

/* loaded from: classes31.dex */
public interface IXrUserApi {
    @Deprecated(message = "use XrHostUtils#processUserLastActiveTime instead")
    Pair<Boolean, String> LJI(long j);

    @Deprecated(message = "use XrHostUtils#getUserActiveByNetwork instead")
    void LJII(List list, C1817300xHZ c1817300xHZ);

    @Deprecated(message = "use XrHostUtils#getCurrentUser instead")
    C1824700xTV getCurrentUser();

    @Deprecated(message = "use XrHostInquireUtils#IXrUserApi instead")
    boolean isLogin();
}
