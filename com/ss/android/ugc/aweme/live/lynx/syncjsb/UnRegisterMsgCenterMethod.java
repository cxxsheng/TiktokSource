package com.ss.android.ugc.aweme.live.lynx.syncjsb;

import X.AbstractC1510460pIf;
import X.C1510510pIk;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS488S0000000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class UnRegisterMsgCenterMethod extends AbstractC1510460pIf {
    @Override // X.AbstractC1510460pIf
    public final String LIZJ() {
        return "unRegisterLiveLifeMsgCenter";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnRegisterMsgCenterMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1510460pIf
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (PoiLiveServiceDelegate.LJIL().unRegisterLiveLifeMsgCenter(C1510510pIk.LIZLLL(data, "eventName"), C1510510pIk.LJ(C1510510pIk.LIZJ(MiPushMessage.KEY_EXTRA, data), new ALambdaS915S0100000_31(this, 184)), AFLambdaS488S0000000_31.get$arr$(13)) == 0) {
            return AbstractC1510460pIf.LIZIZ(null);
        }
        return AbstractC1510460pIf.LIZLLL(this, null, 3);
    }
}
