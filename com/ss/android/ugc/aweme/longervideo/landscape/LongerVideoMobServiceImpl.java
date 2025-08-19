package com.ss.android.ugc.aweme.longervideo.landscape;

import X.C1972707hK;
import X.C2342908zw;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.longervideo.filter.LandscapeFilterReason;
import com.ss.android.ugc.aweme.longervideo.landscape.mob.MobDSLKt;
import com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeMobService;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes45.dex */
public final class LongerVideoMobServiceImpl implements ILongerVideoLandscapeMobService {
    public static volatile LongerVideoMobServiceImpl LIZ;

    public static LongerVideoMobServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (LongerVideoMobServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LongerVideoMobServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.service.ILongerVideoLandscapeMobService
    public final void mobStructFilterReason(final String str, final String str2, final String str3, final LandscapeFilterReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        MobDSLKt.LIZIZ("landscape_filter_reason", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new Function1<C2342908zw, Unit>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.LongerVideoMobServiceImpl.mobStructFilterReason.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2342908zw c2342908zw) throws JSONException {
                C2342908zw mobAsync = c2342908zw;
                Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
                mobAsync.LIZIZ("enter_from", str);
                mobAsync.LIZIZ(MiPushCommandMessage.KEY_REASON, reason.getMsg());
                mobAsync.LIZIZ("log_pb", C1972707hK.LIZ.LIZIZ(str2));
                mobAsync.LIZIZ("request_id", str2);
                mobAsync.LIZIZ("aid", str3);
                return Unit.INSTANCE;
            }
        });
    }
}
