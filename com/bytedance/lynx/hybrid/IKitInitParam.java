package com.bytedance.lynx.hybrid;

import android.net.Uri;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IKitInitParam {
    boolean LIZJ();

    HybridSchemaParam LIZLLL();

    void LJIIJJI(HybridKitType hybridKitType);

    Map<String, Object> LJIIL();

    Uri getLoadUri();

    HybridKitType getType();

    void setGlobalProps(Map<String, ? extends Object> map);

    void setLoadUri(Uri uri);
}
