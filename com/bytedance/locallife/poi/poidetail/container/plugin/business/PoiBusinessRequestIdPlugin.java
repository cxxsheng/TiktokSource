package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1908520zeh;
import X.InterfaceC1916990zsM;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessRequestIdPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJIII(C1908520zeh data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJJIIJZLJL(data);
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJIIJ(C1908520zeh data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJJIIJZLJL(data);
    }

    public final void LJJIIJZLJL(C1908520zeh c1908520zeh) {
        String str;
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) LJI().q).get("body");
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                BaseDitoModel baseDitoModel = (BaseDitoModel) it.next();
                InterfaceC1916990zsM interfaceC1916990zsMLJJJJ = HostServiceUtilsKt.LJJJJ();
                Object objLIZJ = baseDitoModel.LIZJ();
                DitoPage ditoPage = c1908520zeh.LIZIZ;
                Object obj = null;
                if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
                    obj = data.get("extraLogId");
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                if (interfaceC1916990zsMLJJJJ.LJII(i, objLIZJ, str)) {
                    i++;
                }
            }
        }
    }
}
