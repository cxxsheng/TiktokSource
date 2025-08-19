package com.bytedance.android.shopping.api.ligo.api.cache;

import android.view.View;
import com.bytedance.android.ec.model.live.ligo.DynamicRegionModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ViewCacheWrapper {
    public final View LIZ;
    public final int LIZIZ;
    public final Map.Entry<String, DynamicRegionModel> LIZJ;

    public final Map.Entry<String, DynamicRegionModel> getRegionInfo() {
        return this.LIZJ;
    }

    public final View getView() {
        return this.LIZ;
    }

    public final int getViewIndex() {
        return this.LIZIZ;
    }

    public ViewCacheWrapper(View view, int i, Map.Entry<String, DynamicRegionModel> regionInfo) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(regionInfo, "regionInfo");
        this.LIZ = view;
        this.LIZIZ = i;
        this.LIZJ = regionInfo;
    }
}
