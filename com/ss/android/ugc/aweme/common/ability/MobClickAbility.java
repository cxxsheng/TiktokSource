package com.ss.android.ugc.aweme.common.ability;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.IMobClickAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class MobClickAbility implements IMobClickAbility {
    public static volatile MobClickAbility LIZ;

    public static MobClickAbility LIZJ() {
        if (LIZ == null) {
            synchronized (MobClickAbility.class) {
                if (LIZ == null) {
                    LIZ = new MobClickAbility();
                }
            }
        }
        return LIZ;
    }

    public static IMobClickAbility LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMobClickAbility.class, false);
        if (serviceFromMap != null) {
            return (IMobClickAbility) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.ability.IMobClickAbility
    public final void LIZ(JSONObject map) {
        Intrinsics.checkNotNullParameter(map, "map");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("back_to_vendor_intent_info", map, "com.ss.android.ugc.aweme.common.ability.MobClickAbility", "com.ss.android.ugc.aweme.common.ability.MobClickAbility", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.ability.IMobClickAbility
    public final void onEventV3(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, map, "com.ss.android.ugc.aweme.common.ability.MobClickAbility", "com.ss.android.ugc.aweme.common.ability.MobClickAbility", "onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
