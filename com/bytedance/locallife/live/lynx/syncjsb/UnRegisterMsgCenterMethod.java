package com.bytedance.locallife.live.lynx.syncjsb;

import X.AbstractC1511000pJX;
import X.C1511100pJh;
import X.InterfaceC1511230pJu;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS488S0000000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class UnRegisterMsgCenterMethod extends AbstractC1511000pJX {
    @Override // X.AbstractC1511000pJX
    public final String LIZJ() {
        return "unRegisterLiveLifeMsgCenter";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnRegisterMsgCenterMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1511000pJX
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strLIZLLL = C1511100pJh.LIZLLL(data, "eventName");
        HashMap mapLIZJ = C1511100pJh.LIZJ(MiPushMessage.KEY_EXTRA, data);
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        if (((InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class)).unRegisterLiveLifeMsgCenter(strLIZLLL, C1511100pJh.LJ(mapLIZJ, new ALambdaS915S0100000_31(this, 114)), AFLambdaS488S0000000_31.get$arr$(6)) == 0) {
            return AbstractC1511000pJX.LIZIZ(null);
        }
        return AbstractC1511000pJX.LIZLLL(this, null, 3);
    }
}
