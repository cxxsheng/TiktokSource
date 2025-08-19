package com.ss.android.ugc.aweme.player.ab.abs;

import X.C1757460vj3;
import X.C1760630voA;
import X.InterfaceC1777920wG3;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp;
import com.ss.android.ugc.playerkit.exp.debug.IDynamicOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes30.dex */
public final class InjectDynamicOptions implements IDynamicOptions {
    @Override // com.ss.android.ugc.playerkit.exp.debug.IDynamicOptions
    public Map<String, Object> getDynamicOptions() {
        List<DynamicOptionModel> listLIZ;
        HashMap map = new HashMap();
        PlayerAbDynamicOptionKeysExp.LIZ.getClass();
        DynamicOptionConfig dynamicOptionConfig = (DynamicOptionConfig) PlayerAbDynamicOptionKeysExp.LIZIZ.getValue();
        if (dynamicOptionConfig != null && (listLIZ = dynamicOptionConfig.LIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (((DynamicOptionModel) obj).LIZJ() != null) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final DynamicOptionModel dynamicOptionModel = (DynamicOptionModel) it.next();
                C1757460vj3 c1757460vj3LJFF = dynamicOptionModel.LJFF();
                PlayerAbDynamicOptionKeysExp playerAbDynamicOptionKeysExp = PlayerAbDynamicOptionKeysExp.LIZ;
                String strLIZJ = dynamicOptionModel.LIZJ();
                playerAbDynamicOptionKeysExp.getClass();
                c1757460vj3LJFF.LIZ(PlayerAbDynamicOptionKeysExp.LIZIZ(strLIZJ, true));
                String strLIZJ2 = dynamicOptionModel.LIZJ();
                if (strLIZJ2 == null) {
                    strLIZJ2 = "";
                }
                map.put(strLIZJ2, c1757460vj3LJFF.LIZIZ);
                String strLIZJ3 = dynamicOptionModel.LIZJ();
                InterfaceC1777920wG3 interfaceC1777920wG3 = new InterfaceC1777920wG3() { // from class: X.0vnY
                    @Override // X.InterfaceC1777920wG3
                    public final Object get() {
                        C1757460vj3 c1757460vj3LJFF2 = dynamicOptionModel.LJFF();
                        dynamicOptionModel.LIZJ();
                        Map<String, InterfaceC1777920wG3> map2 = C1760630voA.LIZ;
                        c1757460vj3LJFF2.LIZ(null);
                        return c1757460vj3LJFF2.LIZIZ;
                    }
                };
                InterfaceC1777920wG3 interfaceC1777920wG32 = new InterfaceC1777920wG3() { // from class: X.0vnX
                    @Override // X.InterfaceC1777920wG3
                    public final Object get() {
                        C1757460vj3 c1757460vj3LJFF2 = dynamicOptionModel.LJFF();
                        PlayerAbDynamicOptionKeysExp playerAbDynamicOptionKeysExp2 = PlayerAbDynamicOptionKeysExp.LIZ;
                        String strLIZJ4 = dynamicOptionModel.LIZJ();
                        playerAbDynamicOptionKeysExp2.getClass();
                        c1757460vj3LJFF2.LIZ(PlayerAbDynamicOptionKeysExp.LIZIZ(strLIZJ4, true));
                        return c1757460vj3LJFF2.LIZIZ;
                    }
                };
                ((ConcurrentHashMap) C1760630voA.LIZ).put(strLIZJ3, interfaceC1777920wG3);
                ((ConcurrentHashMap) C1760630voA.LIZIZ).put(strLIZJ3, interfaceC1777920wG32);
            }
        }
        return map;
    }
}
