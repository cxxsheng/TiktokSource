package com.bytedance.android.xr.common.notification;

import X.AbstractC1820110xM6;
import X.C1822560xQ3;
import X.InterfaceC1820180xMD;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class XrCommonNotificationChecker implements InterfaceC1820180xMD {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(102));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(103));
    public boolean LIZJ;

    @Override // X.InterfaceC1820180xMD
    public void LIZIZ(AbstractC1820110xM6 data, XrNotificationRequestAbandonReason reason) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.InterfaceC1820180xMD
    public final void LIZJ(XrPushStashReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.InterfaceC1820180xMD
    public boolean LIZ(AbstractC1820110xM6 data) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZJ = XrHostInquireUtils.LIZJ();
        Long l = data.g;
        long jLIZJ = XrUserManager.LIZJ();
        boolean z2 = false;
        if (l != null && l.longValue() == jLIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (!this.LIZJ && z) {
            z2 = true;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkNotificationCanShow, canShow = ");
        sb.append(z2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "NotificationChecker", StringBuilderCache.release(sb), 1);
        return z2;
    }
}
