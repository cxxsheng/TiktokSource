package com.bytedance.forest.postprocessor;

import X.AbstractC1528690pm4;
import X.C1529640pnb;
import X.C1530940pph;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.ForestNetAPI;

/* loaded from: classes26.dex */
public final class UpdateToMemoryCacheProcessor extends AbstractC1528690pm4 {
    public UpdateToMemoryCacheProcessor() {
        super(true);
    }

    @Override // X.AbstractC1528690pm4
    public void onBuiltinProcess(Response response) {
        boolean z;
        if ((response instanceof C1529640pnb) && ((C1529640pnb) response).LJIL) {
            z = true;
        } else {
            z = false;
        }
        if (response.getFrom() != ResourceFrom.BUILTIN) {
            if (z || response.getFrom() != ResourceFrom.MEMORY) {
                ForestNetAPI.HttpResponse httpResponseLIZ = response.LIZ();
                if (httpResponseLIZ == null || httpResponseLIZ.LIZIZ() || response.LJIILLIIL.getCustomHttpMaxAge() > 0) {
                    response.LJIILLIIL.getForest().getMemoryManager$forest_release().LIZ(new C1530940pph(response, null));
                }
            }
        }
    }
}
