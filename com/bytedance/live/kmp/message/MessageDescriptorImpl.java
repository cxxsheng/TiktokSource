package com.bytedance.live.kmp.message;

import X.C0AHR;
import X.InterfaceC1638720sdX;
import com.bytedance.revenue.platform.api.core.model.ModelMetaOrJvmClass;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MessageDescriptorImpl<T extends InterfaceC1638720sdX> implements C0AHR<T> {
    public final String LIZ;
    public final ModelMetaOrJvmClass<T> LIZIZ;

    @Override // X.C0AHR
    public String getName() {
        return this.LIZ;
    }

    @Override // X.C0AHR
    public ModelMetaOrJvmClass<T> getType() {
        return this.LIZIZ;
    }

    public MessageDescriptorImpl(String name, ModelMetaOrJvmClass<T> type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = name;
        this.LIZIZ = type;
    }
}
