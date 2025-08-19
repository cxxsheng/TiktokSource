package com.bytedance.unisus.uniservice.resource;

import android.content.Context;
import android.content.res.AssetManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnisusResourceService {
    private final native void nativeInitAssets(AssetManager assetManager);

    public UnisusResourceService(Context context) {
        AssetManager assets = context.getAssets();
        Intrinsics.checkExpressionValueIsNotNull(assets, "context.assets");
        nativeInitAssets(assets);
    }
}
