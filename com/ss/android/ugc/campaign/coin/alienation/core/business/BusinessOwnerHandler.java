package com.ss.android.ugc.campaign.coin.alienation.core.business;

import X.InterfaceC1033303uC;
import Y.AComparatorS788S0100000_1;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.campaign.api.coin.alienation.IBusinessOwnerService;
import com.ss.android.ugc.campaign.coin.alienation.register.BusinessRegisterService;
import java.util.Iterator;
import java.util.TreeMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;

/* loaded from: classes12.dex */
public final class BusinessOwnerHandler {
    public final TreeMap<Integer, InterfaceC1033303uC> LIZ = new TreeMap<>(new AComparatorS788S0100000_1((Function2) AFLambdaS414S0000000_1.get$arr$(116), 4));

    public final TreeMap<Integer, InterfaceC1033303uC> LIZ() {
        TreeMap<Integer, InterfaceC1033303uC> treeMap = new TreeMap<>(new AComparatorS788S0100000_1((Function2) AFLambdaS414S0000000_1.get$arr$(115), 4));
        treeMap.putAll(this.LIZ);
        return treeMap;
    }

    public BusinessOwnerHandler() {
        IBusinessOwnerService iBusinessOwnerServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBusinessOwnerService.class, false);
        if (serviceFromMap != null) {
            iBusinessOwnerServiceLIZ = (IBusinessOwnerService) serviceFromMap;
        } else {
            iBusinessOwnerServiceLIZ = BusinessRegisterService.LIZ();
        }
        Iterator<InterfaceC1033303uC> it = iBusinessOwnerServiceLIZ.ownerRegisterList().iterator();
        while (it.hasNext()) {
            InterfaceC1033303uC next = it.next();
            this.LIZ.put(Integer.valueOf(next.priority()), next);
        }
    }
}
