package com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble;

import X.C972830bJW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponBsrSessionManager {
    public static final C972830bJW<GrouponBsrSessionManager> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(41));
    public String LIZ;

    public GrouponBsrSessionManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = "";
    }

    public final String LIZ(boolean z) {
        boolean z2;
        Object objCreateFailure;
        if (this.LIZ.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || z) {
            try {
                StringBuilder sb = new StringBuilder();
                String serverDeviceId = TeaAgent.getServerDeviceId();
                if (serverDeviceId == null) {
                    serverDeviceId = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(serverDeviceId, "toString(...)");
                }
                sb.append(Md5Utils.hexDigest(serverDeviceId));
                sb.append(System.currentTimeMillis());
                objCreateFailure = sb.toString();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.bsr.BsrSessionUtils", "generateSessionIdByDid", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = "";
            }
            this.LIZ = (String) objCreateFailure;
        }
        return this.LIZ;
    }
}
