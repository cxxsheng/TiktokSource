package com.bytedance.lynx.service.model;

import X.InterfaceC831960Wdb;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public interface ILynxKitInitParam extends IKitInitParam {
    InterfaceC831960Wdb LIZ();

    void LIZIZ(Map<String, List<Object>> map);

    void LJ(Integer num);

    void LJFF(String str);

    void LJI(Integer num);

    void LJII(Integer num);

    HybridSchemaParam LJIIIIZZ();

    void LJIIIZ(String str, boolean z, boolean z2, boolean z3, boolean z4);

    Map<String, Object> LJIIJ();

    void LJIILIIL(List<Object> list);

    void LJIILJJIL();

    void addLynxClientDelegate(ILynxViewClient iLynxViewClient);

    void setCacheScreenSize(boolean z);

    void setInitDataFromString(String str);

    void updateInitDataFromMap(Map<String, ? extends Object> map);
}
