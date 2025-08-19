package com.tt.miniapp.video.feature.supplier.impl;

import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.video.feature.FeatureContext;
import com.tt.miniapp.video.feature.supplier.IFeatureSupplier;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DeviceScoreFeatureSupplier implements IFeatureSupplier<Double> {
    public static final DeviceScoreFeatureSupplier INSTANCE = new DeviceScoreFeatureSupplier();

    @Override // com.tt.miniapp.video.feature.supplier.IFeatureSupplier
    public String getKey() {
        return "device_score";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tt.miniapp.video.feature.supplier.IFeatureSupplier
    public Double get(FeatureContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Double.valueOf(MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_DEVICE_SCORES}).optDouble("overall", -1.0d));
    }
}
