package com.bytedance.android.shopping.api.ligo.api.p011default;

import android.view.ViewGroup;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.live.ligo.DynamicRegionIdentifier;
import com.bytedance.android.shopping.api.ligo.api.ILigoLoadCallback;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DefaultLigoViewManager implements ILigoViewManager {
    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewManager
    public final void LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewManager
    public final void unload(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewManager
    public final DynamicRegionIdentifier load(ViewGroup parent, DynamicRegion data, boolean z, ILigoLoadCallback iLigoLoadCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(data, "data");
        return new DynamicRegionIdentifier(-1, null);
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoViewManager
    public final DynamicRegionIdentifier LIZIZ(ViewGroup parent, DynamicRegion data, String str, boolean z, ILigoLoadCallback iLigoLoadCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(data, "data");
        return new DynamicRegionIdentifier(-1, null);
    }
}
