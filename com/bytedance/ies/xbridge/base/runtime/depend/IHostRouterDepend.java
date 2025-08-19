package com.bytedance.ies.xbridge.base.runtime.depend;

import X.AbstractC1152630fzW;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IHostRouterDepend {
    boolean closeView(XContextProviderFactory xContextProviderFactory, XBridgePlatformType xBridgePlatformType, String str, boolean z);

    boolean openSchema(XContextProviderFactory xContextProviderFactory, String str, Map<String, ? extends Object> map, XBridgePlatformType xBridgePlatformType, Context context);

    AbstractC1152630fzW provideRouteOpenExceptionHandler(XContextProviderFactory xContextProviderFactory);

    List<AbstractC1152630fzW> provideRouteOpenHandlerList(XContextProviderFactory xContextProviderFactory);
}
