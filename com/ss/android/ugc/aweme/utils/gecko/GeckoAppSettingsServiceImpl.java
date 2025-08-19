package com.ss.android.ugc.aweme.utils.gecko;

import X.C1560500qbN;
import X.C440570H9g;
import X.C709802j7;
import X.InterfaceC1557520qWZ;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.model.Resources;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.gecko.GeckoAIExperiment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes49.dex */
public class GeckoAppSettingsServiceImpl implements AppSettingsManager.IGeckoAppSettings {
    public static Map<String, Resources> LIZ;
    public static volatile GeckoAppSettingsServiceImpl LIZIZ;

    public static GeckoAppSettingsServiceImpl LJIIIZ() {
        if (LIZIZ == null) {
            synchronized (GeckoAppSettingsServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GeckoAppSettingsServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final List<C1560500qbN> LIZ() {
        return GeckoGkFSExperiment.LIZ.LIZIZ;
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final int LIZJ() {
        return GeckoOnDemandExperiment.LIZ.onDemandPolicy;
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final boolean LJ() {
        return GeckoGkFSExperiment.LIZ.LIZJ;
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final boolean LJI() {
        return GeckoGkFSExperiment.LIZ.LIZ;
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final boolean LJIIIIZZ() {
        return GeckoUtils.enableEncrypt();
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final InterfaceC1557520qWZ getConfig() {
        return new InterfaceC1557520qWZ() { // from class: X.0FfF
            @Override // X.InterfaceC1557520qWZ
            public final Map<String, List<String>> LIZ() {
                return GeckoAIExperiment.LIZ.b;
            }

            @Override // X.InterfaceC1557520qWZ
            public final boolean LIZIZ() {
                return GeckoAIExperiment.LIZ.a;
            }

            @Override // X.InterfaceC1557520qWZ
            public final Map<String, String> LIZJ() {
                return GeckoAIExperiment.LIZ.c;
            }
        };
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final boolean LIZLLL() {
        return ((Boolean) GeckoRequestExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final boolean LJFF() {
        return GeckoUtils.geckoExperiment().getEnableProbe();
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final boolean LJII() {
        return ((Boolean) GeckoSPIExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final boolean ignoreLock() {
        return ((Boolean) GeckoLockExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.geckox.AppSettingsManager.IGeckoAppSettings
    public final Map<String, Resources> LIZIZ() {
        Resources resources;
        if (C440570H9g.LIZIZ(1L) && C709802j7.LIZIZ() && ABManager.getInstance().getBooleanValue(true, "first_install_gecko_high_demand", ClientExpManager.first_install_gecko_high_demand())) {
            if (LIZ == null) {
                Map map = GeckoOnDemandExperiment.LIZ.onDemandList;
                if (map != null) {
                    resources = (Resources) map.get("2373bbcf94c1b893dad48961d0a2d086");
                } else {
                    map = new HashMap(1);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("highGroup", "null");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("gecko_highgroup_null", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.gecko.GeckoAppSettingsServiceImpl", "com.ss.android.ugc.aweme.utils.gecko.GeckoAppSettingsServiceImpl", "addAwemeHighPriority", "()V", "0");
                    resources = null;
                }
                if (resources != null) {
                    if (resources.getGroups() != null && !resources.getGroups().contains("high_priority")) {
                        ArrayList arrayList = new ArrayList(resources.getGroups());
                        arrayList.add("high_priority");
                        resources.setGroups(arrayList);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add("high_priority");
                        resources.setGroups(arrayList2);
                    }
                    map.put("2373bbcf94c1b893dad48961d0a2d086", resources);
                } else {
                    Resources resources2 = new Resources();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add("high_priority");
                    if (map.isEmpty()) {
                        arrayList3.add("on_demand");
                        arrayList3.add(LiveAudienceAvatarConfig.DEFAULT);
                        arrayList3.add("cwl");
                    }
                    resources2.setGroups(arrayList3);
                    resources2.setChannels(null);
                    map.put("2373bbcf94c1b893dad48961d0a2d086", resources2);
                }
                LIZ = map;
            }
            return LIZ;
        }
        return GeckoOnDemandExperiment.LIZ.onDemandList;
    }
}
