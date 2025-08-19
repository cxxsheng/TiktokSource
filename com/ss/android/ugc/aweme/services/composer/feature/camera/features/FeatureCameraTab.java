package com.ss.android.ugc.aweme.services.composer.feature.camera.features;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FeatureCameraTab implements Serializable {

    @SerializedName("landing_mode_id")
    public String landingModeId;

    @SerializedName("mode_list")
    public List<FeatureCameraTabMode> modeList;

    @SerializedName("mode_sort_map")
    public LinkedHashMap<String, List<String>> modeSortMap;

    public final String getLandingModeId() {
        return this.landingModeId;
    }

    public final List<FeatureCameraTabMode> getModeList() {
        return this.modeList;
    }

    public final LinkedHashMap<String, List<String>> getModeSortMap() {
        return this.modeSortMap;
    }

    public FeatureCameraTab() {
        this(null, new ArrayList(), new LinkedHashMap());
    }

    public final String findSubLandingModeId() {
        Object next;
        Iterator<T> it = this.modeList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((FeatureCameraTabMode) next).getModeId(), this.landingModeId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeatureCameraTabMode featureCameraTabMode = (FeatureCameraTabMode) next;
        if (featureCameraTabMode == null) {
            return null;
        }
        String landingSubModeId = featureCameraTabMode.getLandingSubModeId();
        if (landingSubModeId == null) {
            return this.landingModeId;
        }
        return landingSubModeId;
    }

    public final void setLandingModeId(String str) {
        this.landingModeId = str;
    }

    public final void setModeList(List<FeatureCameraTabMode> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.modeList = list;
    }

    public final void setModeSortMap(LinkedHashMap<String, List<String>> linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
        this.modeSortMap = linkedHashMap;
    }

    public final boolean containsMode(String modeId) {
        Intrinsics.checkNotNullParameter(modeId, "modeId");
        for (FeatureCameraTabMode featureCameraTabMode : this.modeList) {
            if (Intrinsics.areEqual(featureCameraTabMode.getModeId(), modeId)) {
                return true;
            }
            Iterator<T> it = featureCameraTabMode.getSubModeList().iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((FeatureCameraTabMode) it.next()).getModeId(), modeId)) {
                    return true;
                }
            }
        }
        return false;
    }

    public FeatureCameraTab(String str, List<FeatureCameraTabMode> modeList, LinkedHashMap<String, List<String>> modeSortMap) {
        Intrinsics.checkNotNullParameter(modeList, "modeList");
        Intrinsics.checkNotNullParameter(modeSortMap, "modeSortMap");
        this.landingModeId = str;
        this.modeList = modeList;
        this.modeSortMap = modeSortMap;
    }
}
