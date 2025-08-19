package com.bytedance.android.shopping.api.ligo.api;

import android.view.ViewGroup;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.live.ligo.DynamicRegionIdentifier;

/* loaded from: classes7.dex */
public interface ILigoViewManager {
    void LIZ(ViewGroup viewGroup);

    DynamicRegionIdentifier LIZIZ(ViewGroup viewGroup, DynamicRegion dynamicRegion, String str, boolean z, ILigoLoadCallback iLigoLoadCallback);

    DynamicRegionIdentifier load(ViewGroup viewGroup, DynamicRegion dynamicRegion, boolean z, ILigoLoadCallback iLigoLoadCallback);

    void unload(ViewGroup viewGroup);

    public static final class DefaultImpls {
        public static /* synthetic */ DynamicRegionIdentifier load$default(ILigoViewManager iLigoViewManager, ViewGroup viewGroup, DynamicRegion dynamicRegion, boolean z, ILigoLoadCallback iLigoLoadCallback, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = false;
                }
                if ((i & 8) != 0) {
                    iLigoLoadCallback = null;
                }
                return iLigoViewManager.load(viewGroup, dynamicRegion, z, iLigoLoadCallback);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
    }
}
