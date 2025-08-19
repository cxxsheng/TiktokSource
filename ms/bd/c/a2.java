package ms.bd.c;

import X.C0H39;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class a2 implements C0H39 {
    public final /* synthetic */ b2 a;

    public a2(b2 b2Var) {
        this.a = b2Var;
    }

    @Override // X.C0H39
    public final Map<String, String> onCallToAddSecurityFactor(String str, Map<String, List<String>> map) {
        int i;
        Object objA;
        HashMap map2 = new HashMap();
        if (str != null && map != null) {
            String lowerCase = str.toLowerCase();
            if (!lowerCase.contains((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "9c45b0", new byte[]{32, 117, 83, 81})) && !lowerCase.contains((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "653837", new byte[]{47, 35, 84, 92, 31})) && !lowerCase.contains((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b918b2", new byte[]{100, 40}))) {
                throw new RuntimeException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "a767d0", new byte[]{121, 33, 5, 78, 78, 52, 118, 86, 101, 98, 48, 61, 81, 87, 75, 104, 106, 2, 115, 119, 99, 122, 82, 80, 72}));
            }
            v1.a().c();
            ArrayList arrayList = new ArrayList();
            Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
            while (true) {
                String str2 = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, List<String>> next = it.next();
                String key = next.getKey();
                if (next.getValue() != null && next.getValue().size() > 0) {
                    str2 = next.getValue().get(0);
                }
                if (key != null && str2 != null) {
                    arrayList.add(key);
                    arrayList.add(str2);
                }
            }
            if (lowerCase.startsWith((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1bc9cf", new byte[]{40, 116, 4, 93}))) {
                objA = com.bytedance.mobsec.matrix.a.a(50331649, 0, this.a.c, str, arrayList.toArray(new String[0]));
            } else if (lowerCase.startsWith((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6a166f", new byte[]{48, 112}))) {
                arrayList.add(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "acbf43", new byte[]{69, 83, 61}));
                arrayList.add(str);
                objA = com.bytedance.mobsec.matrix.a.a(100663297, 0, this.a.c, null, arrayList.toArray(new String[0]));
            }
            String[] strArr = (String[]) objA;
            if (strArr != null) {
                HashMap map3 = new HashMap();
                for (i = 0; i < strArr.length; i += 2) {
                    map3.put(strArr[i], strArr[i + 1]);
                }
                return map3;
            }
        }
        return map2;
    }
}
