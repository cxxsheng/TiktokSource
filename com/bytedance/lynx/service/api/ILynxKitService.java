package com.bytedance.lynx.service.api;

import android.content.Context;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.service.model.HybridKitServiceConfig;
import com.bytedance.lynx.service.model.ILynxKitInitParam;

/* loaded from: classes7.dex */
public interface ILynxKitService {
    void LIZ(HybridKitServiceConfig hybridKitServiceConfig);

    void LIZIZ(IKitView iKitView, String str, String str2);

    IKitView createKitView(String str, HybridContext hybridContext, Context context, IHybridKitLifeCycle iHybridKitLifeCycle);

    void ensureInitializeLynxService();

    ILynxKitInitParam getLynxKitInitParamsInstance();
}
