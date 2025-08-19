package com.ss.android.ugc.aweme.services.binding;

import java.util.List;

/* loaded from: classes5.dex */
public interface IMaterialBindingService {
    void fetchBindings(List<MaterialBindingRequestParam> list, String str);

    void registerBindingDataApply(IMaterialBindingDataConsumer iMaterialBindingDataConsumer);

    void unregisterBindingDataApply(IMaterialBindingDataConsumer iMaterialBindingDataConsumer);
}
