package com.bytedance.ies.ugc.aweme.cube.impl;

import X.C1521720pap;
import X.C1533900puT;
import X.C1533920puV;
import X.C1534060puj;
import X.C1534090pum;
import X.C1534110puo;
import X.C600502Fs;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.lynx.LynxKitService;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiPageLynxKitManager;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxKitInitParams;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS30S0000100_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CubeServiceImpl implements ICubeService {
    public static volatile CubeServiceImpl singletonServiceImplInstanceOfSPI;

    public static CubeServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (CubeServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new CubeServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void registerLynxNativeModule() {
        C1533920puV.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void onCubeInit() {
        PoiServiceImpl.LLJJJJLIIL().onCubeInit();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void setLynxDefaultDensity(Float f) {
        LynxViewBuilder.setDefaultDensity(f);
    }

    public static ICubeService createICubeServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICubeService.class, z);
        if (serviceFromMap != null) {
            return (ICubeService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public IPoiPageLynxKitManager getPageLynxKitManager(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new C1534060puj(sessionId);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public IPoiLynxKitDelegate mapPoiLynxViewDelegateFromOrigin(ILynxKitViewService lynxViewDelegate) {
        Intrinsics.checkNotNullParameter(lynxViewDelegate, "lynxViewDelegate");
        return (IPoiLynxKitDelegate) ((LinkedHashMap) C1534090pum.LIZ).get(lynxViewDelegate);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public ContextProviderFactory getContextProviderFactory(Map<String, Object> map) {
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        if (map != null) {
            LynxInitDataWrapper.Companion.getClass();
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.LIZ(map));
        }
        return contextProviderFactory;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public View getLynxView(XContextProviderFactory xContextProviderFactory) {
        View view;
        if (xContextProviderFactory == null) {
            return null;
        }
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class);
        if (contextProviderFactory != null && (view = (View) contextProviderFactory.provideInstance(LynxView.class)) != null) {
            return view;
        }
        if (xContextProviderFactory == null) {
            return null;
        }
        return (View) xContextProviderFactory.provideInstance(LynxView.class);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public IPoiLynxKitDelegate createCubeInstance(CubeConfig config) {
        LynxKitService lynxKitService;
        Intrinsics.checkNotNullParameter(config, "config");
        CopyOnWriteArrayList<C1533900puT> copyOnWriteArrayList = CubeInstance.LJJIII;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1533920puV.LIZ();
        boolean z = false;
        BaseServiceContext baseServiceContext = new BaseServiceContext(config.getActivity(), false);
        C1521720pap c1521720pap = new C1521720pap(baseServiceContext, (String) CubeSettings.LIZJ.getValue());
        IBulletService service = IServiceToken.DefaultImpls.getService(c1521720pap, ILynxKitService.class);
        if (service instanceof LynxKitService) {
            lynxKitService = (LynxKitService) service;
        } else {
            lynxKitService = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create cube instance, is bullet service null = ");
        if (lynxKitService == null) {
            z = true;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (lynxKitService == null) {
            return null;
        }
        CubeInstance cubeInstance = new CubeInstance(config, baseServiceContext, lynxKitService, c1521720pap);
        C1534110puo.LIZ(cubeInstance, new ALambdaS30S0000100_31(jCurrentTimeMillis, 0));
        return cubeInstance;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public JSONObject readDataFromLynxEventCenter(String session, String key) throws JSONException {
        boolean z;
        C1534060puj c1534060puj;
        Object data;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(key, "key");
        if (session.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || (c1534060puj = (C1534060puj) ((LinkedHashMap) C1534090pum.LIZJ).get(session)) == null || (data = c1534060puj.readData(key)) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(key, data);
        return jSONObject;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void saveDataToLynxEventCenter(String session, JSONObject data) {
        C1534060puj c1534060puj;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(data, "data");
        if (session.length() != 0 && (c1534060puj = (C1534060puj) ((LinkedHashMap) C1534090pum.LIZJ).get(session)) != null) {
            Map mapLIZIZ = C600502Fs.LIZIZ(data);
            if (!mapLIZIZ.isEmpty()) {
                c1534060puj.storeAllData(MapsKt__MapsKt.toMutableMap(mapLIZIZ));
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void unregisterEventFromLynxEventCenter(IPoiLynxKitDelegate iPoiLynxKitDelegate, String eventName, String str) {
        List list;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (iPoiLynxKitDelegate != null && eventName.length() != 0) {
            C1534060puj c1534060puj = (C1534060puj) ((LinkedHashMap) C1534090pum.LIZJ).get(str);
            if (c1534060puj != null) {
                c1534060puj.unregisterEvent(eventName, iPoiLynxKitDelegate);
            }
            if ((str == null || str.length() == 0) && (list = (List) ((LinkedHashMap) C1534090pum.LIZIZ).get(eventName)) != null) {
                list.remove(iPoiLynxKitDelegate);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void registerEventToLynxEventCenter(IPoiLynxKitDelegate iPoiLynxKitDelegate, String eventName, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (iPoiLynxKitDelegate != null && eventName.length() != 0) {
            C1534060puj c1534060puj = (C1534060puj) ((LinkedHashMap) C1534090pum.LIZJ).get(str);
            if (c1534060puj != null) {
                c1534060puj.registerEvent(eventName, iPoiLynxKitDelegate);
            }
            if (str == null || str.length() == 0) {
                Map<String, List<IPoiLynxKitDelegate>> map = C1534090pum.LIZIZ;
                List list = (List) ((LinkedHashMap) map).get(eventName);
                if (list == null) {
                    map.put(eventName, CollectionsKt__CollectionsKt.mutableListOf(iPoiLynxKitDelegate));
                } else {
                    list.add(iPoiLynxKitDelegate);
                }
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public void sendEventByLynxEventCenter(String eventName, JSONObject jSONObject, String str) {
        List list;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (eventName.length() != 0) {
            C1534060puj c1534060puj = (C1534060puj) ((LinkedHashMap) C1534090pum.LIZJ).get(str);
            if (c1534060puj != null) {
                c1534060puj.sendEvent(eventName, jSONObject);
            }
            if ((str == null || str.length() == 0) && (list = (List) ((LinkedHashMap) C1534090pum.LIZIZ).get(eventName)) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((IPoiLynxKitDelegate) it.next()).sendEvent(eventName, jSONObject);
                }
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeService
    public IPoiLynxKitDelegate createLynxKitDelegate(Context context, String str, String str2, CubeLynxKitInitParams injectCustomLynxKitInitParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(injectCustomLynxKitInitParams, "injectCustomLynxKitInitParams");
        return new PoiLynxKitDelegateImpl(new WeakReference(context), str, str2, new ALambdaS174S1100000_50(injectCustomLynxKitInitParams, str2, 10));
    }
}
