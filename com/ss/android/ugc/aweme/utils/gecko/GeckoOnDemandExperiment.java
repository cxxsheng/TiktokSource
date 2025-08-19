package com.ss.android.ugc.aweme.utils.gecko;

import X.C21333318Tw;
import com.bytedance.geckox.model.Resources;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes40.dex */
public final class GeckoOnDemandExperiment {
    public static final GeckoOnDemandExperimentsType LIZ = (GeckoOnDemandExperimentsType) ABManager.getInstance().getValueSafely(true, "gecko_on_demand", 31744, GeckoOnDemandExperimentsType.class, GeckoOnDemandOptExperiment.VALUE);

    public static class GeckoOnDemandExperimentsType {

        @SerializedName("on_demand_list")
        public Map<String, Resources> onDemandList;

        @SerializedName("on_demand_policy")
        public int onDemandPolicy;
    }

    @ABKey("gecko_on_demand")
    public interface GeckoOnDemandOptExperiment {

        @Group(isDefault = true, value = "experiments")
        public static final GeckoOnDemandExperimentsType VALUE = C21333318Tw.LIZIZ.getType();
    }
}
