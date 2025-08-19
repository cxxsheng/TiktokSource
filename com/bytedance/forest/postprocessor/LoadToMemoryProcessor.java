package com.bytedance.forest.postprocessor;

import X.AbstractC1528690pm4;
import X.C1530670ppG;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.ThreadUtils;

/* loaded from: classes26.dex */
public final class LoadToMemoryProcessor extends AbstractC1528690pm4 {
    public LoadToMemoryProcessor(boolean z) {
        super(z);
    }

    @Override // X.AbstractC1528690pm4
    public void onBuiltinProcess(Response response) {
        response.LJIILLIIL.isASync();
        if (ThreadUtils.LIZ()) {
            C1530670ppG.LIZ(getContext().LJI, 5, "FOREST", "IO operation in UI thread", false, null, null, 56);
        }
        getContext().LIZIZ(null, new String[]{"load_to_memory_start"});
        response.LJII();
        getContext().LIZIZ(null, new String[]{"load_to_memory_finish"});
    }
}
