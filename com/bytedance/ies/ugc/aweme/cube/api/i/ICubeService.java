package com.bytedance.ies.ugc.aweme.cube.api.i;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxKitInitParams;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.Map;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface ICubeService {

    public static final class DefaultImpls {
    }

    IPoiLynxKitDelegate createCubeInstance(CubeConfig cubeConfig);

    @Deprecated(message = "use createCubeInstance instead")
    IPoiLynxKitDelegate createLynxKitDelegate(Context context, String str, String str2, CubeLynxKitInitParams cubeLynxKitInitParams);

    ContextProviderFactory getContextProviderFactory(Map<String, Object> map);

    View getLynxView(XContextProviderFactory xContextProviderFactory);

    IPoiPageLynxKitManager getPageLynxKitManager(String str);

    IPoiLynxKitDelegate mapPoiLynxViewDelegateFromOrigin(ILynxKitViewService iLynxKitViewService);

    void onCubeInit();

    JSONObject readDataFromLynxEventCenter(String str, String str2);

    void registerEventToLynxEventCenter(IPoiLynxKitDelegate iPoiLynxKitDelegate, String str, String str2);

    void registerLynxNativeModule();

    void saveDataToLynxEventCenter(String str, JSONObject jSONObject);

    void sendEventByLynxEventCenter(String str, JSONObject jSONObject, String str2);

    void setLynxDefaultDensity(Float f);

    void unregisterEventFromLynxEventCenter(IPoiLynxKitDelegate iPoiLynxKitDelegate, String str, String str2);
}
