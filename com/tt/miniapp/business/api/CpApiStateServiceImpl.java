package com.tt.miniapp.business.api;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.api.CpApiStateService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CpApiStateServiceImpl extends CpApiStateService {
    public final ConcurrentHashMap<String, CpApiStateService.CpApiStateType> cpApiStates;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpApiStateServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.cpApiStates = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.api.CpApiStateService
    public CpApiStateService.CpApiStateType getCpApiState(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        CpApiStateService.CpApiStateType cpApiStateType = this.cpApiStates.get(apiName);
        if (cpApiStateType == null) {
            return CpApiStateService.CpApiStateType.DEFAULT;
        }
        return cpApiStateType;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.api.CpApiStateService
    public void changeCpApiState(String apiName, CpApiStateService.CpApiStateType type) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.cpApiStates.put(apiName, type);
    }
}
