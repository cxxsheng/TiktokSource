package com.huawei.hms.common.data;

import android.os.Bundle;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes37.dex */
public final class DataBufferUtils {
    public static boolean hasData(DataBuffer<?> dataBuffer) {
        if (dataBuffer == null || dataBuffer.getCount() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean hasNextPage(DataBuffer<?> dataBuffer) {
        return containKey(dataBuffer.getMetadata(), "next_page");
    }

    public static boolean hasPrevPage(DataBuffer<?> dataBuffer) {
        return containKey(dataBuffer.getMetadata(), "prev_page");
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freezeAndClose(DataBuffer<E> dataBuffer) {
        LayerDescriptorList layerDescriptorList = (ArrayList<T>) new ArrayList(dataBuffer.getCount());
        Iterator<E> it = dataBuffer.iterator();
        while (it.hasNext()) {
            layerDescriptorList.add(it.next().freeze());
        }
        dataBuffer.release();
        return layerDescriptorList;
    }

    public static boolean containKey(Bundle bundle, String str) {
        if (bundle == null || bundle.getString(str) == null) {
            return false;
        }
        return true;
    }
}
