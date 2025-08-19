package com.bytedance.android.shopping.data.api;

import com.bytedance.android.ec.model.order.IOrderSchema;
import java.util.HashMap;

/* loaded from: classes53.dex */
public interface IChainMonitor {
    void addPoint(ChainPoint chainPoint, Long l);

    String checkSchema(String str);

    void checkSchema(IOrderSchema iOrderSchema);

    HashMap<ChainPoint, Long> getCheckedChainPointMap();

    public static final class DefaultImpls {
        public static /* synthetic */ void addPoint$default(IChainMonitor iChainMonitor, ChainPoint chainPoint, Long l, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    l = null;
                }
                iChainMonitor.addPoint(chainPoint, l);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPoint");
        }
    }
}
