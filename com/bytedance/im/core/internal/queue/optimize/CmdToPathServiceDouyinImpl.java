package com.bytedance.im.core.internal.queue.optimize;

import android.util.SparseArray;
import com.bytedance.im.core.dependency.ICmdToPathMapService;

/* loaded from: classes37.dex */
public final class CmdToPathServiceDouyinImpl implements ICmdToPathMapService {
    @Override // com.bytedance.im.core.dependency.ICmdToPathMapService
    public final SparseArray<String> getCmdToPathMap() {
        return new SparseArray<>();
    }
}
