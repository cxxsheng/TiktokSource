package com.bytedance.ies.ugc.aweme.cube.api.impl;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxKitInitParams;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.android.agilelogger.ALog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DefaultCubeServiceImpl implements ICubeService {
    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public View getLynxView(XContextProviderFactory xContextProviderFactory) {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public IPoiPageLynxKitManager getPageLynxKitManager(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public IPoiLynxKitDelegate mapPoiLynxViewDelegateFromOrigin(ILynxKitViewService lynxViewDelegate) {
        Intrinsics.checkNotNullParameter(lynxViewDelegate, "lynxViewDelegate");
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void onCubeInit() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public JSONObject readDataFromLynxEventCenter(String session, String key) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void registerEventToLynxEventCenter(IPoiLynxKitDelegate iPoiLynxKitDelegate, String eventName, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void registerLynxNativeModule() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void saveDataToLynxEventCenter(String session, JSONObject data) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void sendEventByLynxEventCenter(String eventName, JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void setLynxDefaultDensity(Float f) {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void unregisterEventFromLynxEventCenter(IPoiLynxKitDelegate iPoiLynxKitDelegate, String eventName, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public ContextProviderFactory getContextProviderFactory(Map<String, Object> map) {
        return new ContextProviderFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public IPoiLynxKitDelegate createCubeInstance(CubeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ALog.e("Cube", "DefaultCubeServiceImpl createCubeInstance invoked");
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public IPoiLynxKitDelegate createLynxKitDelegate(Context context, String str, String str2, CubeLynxKitInitParams injectCustomLynxKitInitParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(injectCustomLynxKitInitParams, "injectCustomLynxKitInitParams");
        ALog.e("Cube", "DefaultCubeServiceImpl createLynxKitDelegate invoked");
        return null;
    }
}
