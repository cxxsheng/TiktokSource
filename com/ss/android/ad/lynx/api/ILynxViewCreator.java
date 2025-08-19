package com.ss.android.ad.lynx.api;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ad.rewarded.context.AdSdkContextProvider;
import com.bytedance.android.ad.rewarded.lynx.AdLynxConfig;
import com.bytedance.android.ad.sdk.spi.ReflectServiceFactory;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.ad.lynx.api.model.ComponentInfo;
import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import java.util.Map;
import org.json.JSONObject;

@ReflectServiceFactory(implClassName = "com.ss.android.ad.lynx.apiimpl.LynxViewCreatorImpl")
/* loaded from: classes40.dex */
public interface ILynxViewCreator {
    void createView(Context context, TemplateDataInfo templateDataInfo, JSONObject jSONObject, AdJs2NativeParams adJs2NativeParams, ILynxViewCreateStatusListener iLynxViewCreateStatusListener, ILynxVideoInitServiceCreator iLynxVideoInitServiceCreator, ILynxEmbeddedInitServiceCreator iLynxEmbeddedInitServiceCreator, Map<String, ComponentInfo> map, AdLynxConfig adLynxConfig, LifecycleOwner lifecycleOwner, AdSdkContextProvider adSdkContextProvider);
}
