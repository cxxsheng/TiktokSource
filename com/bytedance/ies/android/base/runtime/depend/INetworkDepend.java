package com.bytedance.ies.android.base.runtime.depend;

import X.AbstractC1518490pVc;
import X.AbstractC1561630qdC;
import X.C1561650qdE;
import com.bytedance.ies.android.base.runtime.network.RequestMethod;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.IAdNetworkDepend", imports = {}))
/* loaded from: classes26.dex */
public interface INetworkDepend {
    AbstractC1561630qdC requestForStream(RequestMethod requestMethod, C1561650qdE c1561650qdE);

    AbstractC1518490pVc requestForString(RequestMethod requestMethod, C1561650qdE c1561650qdE);
}
