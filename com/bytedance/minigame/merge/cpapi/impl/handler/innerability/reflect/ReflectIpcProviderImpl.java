package com.bytedance.minigame.merge.cpapi.impl.handler.innerability.reflect;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ReflectIpcProviderImpl implements ReflectIpcProvider {
    @Override // com.bytedance.minigame.merge.cpapi.impl.handler.innerability.reflect.ReflectIpcProvider
    public BdpDevToolService.ReflectResult reflectInMainProcess(JSONObject model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return ((BdpDevToolService) BdpManager.getInst().getService(BdpDevToolService.class)).reflectInMainProcess(model);
    }
}
