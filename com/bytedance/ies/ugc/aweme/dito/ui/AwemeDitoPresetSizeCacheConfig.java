package com.bytedance.ies.ugc.aweme.dito.ui;

import X.InterfaceC1910600zi3;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AwemeDitoPresetSizeCacheConfig implements InterfaceC1910600zi3 {
    public static final AwemeDitoPresetSizeCacheConfig LIZ = new AwemeDitoPresetSizeCacheConfig();

    @Override // X.InterfaceC1910600zi3
    public final String LIZ(DitoViewModel viewModel, BaseDitoView<?> ditoView, BaseDitoModel<?> baseDitoModel) {
        Object objLJI;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        if (baseDitoModel != null) {
            objLJI = DitoExtUtilsKt.LJI(baseDitoModel, "preset_size_cache", new ALambdaS562S0200000_37((BaseDitoModel) baseDitoModel, (BaseDitoModel<?>) viewModel, (DitoViewModel) 47));
        } else {
            objLJI = null;
        }
        return (String) objLJI;
    }

    @Override // X.InterfaceC1910600zi3
    public final boolean LIZIZ(DitoViewModel viewModel, BaseDitoView<?> ditoView, BaseDitoModel<?> baseDitoModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        if (baseDitoModel != null) {
            return Intrinsics.areEqual(DitoExtUtilsKt.LJI(baseDitoModel, "enable_preset_size_cache", new ALambdaS562S0200000_37(viewModel, (DitoViewModel) baseDitoModel, (BaseDitoModel<?>) 48)), Boolean.TRUE);
        }
        return false;
    }
}
