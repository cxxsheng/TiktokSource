package com.ss.android.ugc.aweme.shortvideo.payment.util;

import X.InterfaceC2318208vx;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.payment.model.ShortVideoPrivilegeInfo;
import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.SubscribePrivilegeInfoResponse;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class PaymentEntranceShowUtils {
    public static SubscribePrivilegeInfoResponse LIZ;

    public static void LIZ() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PaymentEntranceShowUtils$cachePrivilegeInfo$1(null), 3, null);
    }

    public static boolean LIZJ() {
        SubscribePrivilegeInfoData data;
        ShortVideoPrivilegeInfo shortVideoInfo;
        SubscribePrivilegeInfoResponse subscribePrivilegeInfoResponse = LIZ;
        if (subscribePrivilegeInfoResponse != null && (data = subscribePrivilegeInfoResponse.getData()) != null && (shortVideoInfo = data.getShortVideoInfo()) != null && shortVideoInfo.getHasPrivilege()) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(InterfaceC2318208vx callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PaymentEntranceShowUtils$getPermissionResponse$1(callback, null), 3, null);
    }
}
