package com.bytedance.android.livesdk.widgetdescriptor.loadstrategy;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DescriptorContainer {
    public final LayerDescriptorList LIZ;
    public final LayerDescriptorList LIZIZ;

    public final LayerDescriptorList getFontDescriptorList() {
        return this.LIZ;
    }

    public final LayerDescriptorList getOtherDescriptorList() {
        return this.LIZIZ;
    }

    public final int getSize() {
        int size;
        LayerDescriptorList layerDescriptorList = this.LIZ;
        int size2 = 0;
        if (layerDescriptorList != null) {
            size = layerDescriptorList.size();
        } else {
            size = 0;
        }
        LayerDescriptorList layerDescriptorList2 = this.LIZIZ;
        if (layerDescriptorList2 != null) {
            size2 = layerDescriptorList2.size();
        }
        return size + size2;
    }

    public DescriptorContainer(LayerDescriptorList layerDescriptorList, LayerDescriptorList layerDescriptorList2) {
        this.LIZ = layerDescriptorList;
        this.LIZIZ = layerDescriptorList2;
    }

    public final void put(boolean z, LayerDescriptor<LayerContext> descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (z) {
            LayerDescriptorList layerDescriptorList = this.LIZ;
            if (layerDescriptorList != null) {
                layerDescriptorList.add(descriptor);
                return;
            }
            return;
        }
        LayerDescriptorList layerDescriptorList2 = this.LIZIZ;
        if (layerDescriptorList2 == null) {
            return;
        }
        layerDescriptorList2.add(descriptor);
    }
}
