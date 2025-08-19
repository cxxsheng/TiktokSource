package com.tiktok.ttm.ttmparam;

import X.C13L6;
import X.C13L7;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes36.dex */
public class TTMMapParam extends ITTMParamData {
    public Map<String, Object> inputData;

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public int getType() {
        return 0;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public Object getInputData() {
        return this.inputData;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public String[] getDictKeys() {
        Map<String, Object> map = this.inputData;
        if (map != null) {
            Set<String> setKeySet = map.keySet();
            return (String[]) setKeySet.toArray(new String[setKeySet.size()]);
        }
        return null;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public Object[] getDictValuesImmediate() {
        Map<String, Object> map = this.inputData;
        if (map != null) {
            Collection<Object> collectionValues = map.values();
            return collectionValues.toArray(new Object[collectionValues.size()]);
        }
        return null;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public double[] getDictDoubleValuesImmediate() {
        Map<String, Object> map = this.inputData;
        if (map == null) {
            return null;
        }
        Collection<Object> collectionValues = map.values();
        double[] dArr = new double[collectionValues.size()];
        Iterator<Object> it = collectionValues.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            dArr[i] = C13L7.LIZ(dArr, null);
            i++;
        }
        return dArr;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public long[] getDictIntValuesImmediate() {
        Map<String, Object> map = this.inputData;
        if (map == null) {
            return null;
        }
        Collection<Object> collectionValues = map.values();
        long[] jArr = new long[collectionValues.size()];
        Iterator<Object> it = collectionValues.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            jArr[i] = C13L7.LIZIZ(jArr, null);
            i++;
        }
        return jArr;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public String[] getDictStringValuesImmediate() {
        Map<String, Object> map = this.inputData;
        if (map == null) {
            return null;
        }
        Collection<Object> collectionValues = map.values();
        String[] strArr = new String[collectionValues.size()];
        Iterator<Object> it = collectionValues.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            strArr[i] = C13L7.LIZJ(strArr, null);
            i++;
        }
        return strArr;
    }

    public TTMMapParam(Map<String, Object> map) {
        this.inputData = map;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public void removeData(String str) {
        Map<String, Object> map = this.inputData;
        if (map != null) {
            map.remove(str);
        }
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public boolean containsKey(String str) {
        Map<String, Object> map = this.inputData;
        if (map != null) {
            return map.containsKey(str);
        }
        return false;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public ITTMParamData getObjectItem(String str) {
        return C13L6.LIZ(this.inputData.get(str));
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public double[] getAllDoubleValue(String str) {
        Map<String, Object> map;
        ITTMParamData iTTMParamDataLIZ;
        if (str == null || (map = this.inputData) == null || (iTTMParamDataLIZ = C13L6.LIZ(map.get(str))) == null) {
            return null;
        }
        return iTTMParamDataLIZ.getAllDoubleValue(null);
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public long[] getAllIntValue(String str) {
        Map<String, Object> map;
        ITTMParamData iTTMParamDataLIZ;
        if (str == null || (map = this.inputData) == null || (iTTMParamDataLIZ = C13L6.LIZ(map.get(str))) == null) {
            return null;
        }
        return iTTMParamDataLIZ.getAllIntValue(null);
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public String[] getAllStringValue(String str) {
        Map<String, Object> map;
        ITTMParamData iTTMParamDataLIZ;
        if (str == null || (map = this.inputData) == null || (iTTMParamDataLIZ = C13L6.LIZ(map.get(str))) == null) {
            return null;
        }
        return iTTMParamDataLIZ.getAllStringValue(null);
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public void mergeDataAsSubData(String str, ITTMParamData iTTMParamData) {
        Map<String, Object> map = this.inputData;
        if (map != null) {
            map.put(str, iTTMParamData.getInputData());
        }
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public boolean removeValue(String str, int i) {
        Map<String, Object> map;
        if (str != null && (map = this.inputData) != null) {
            map.remove(str);
            return true;
        }
        return false;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public double getDoubleValue(String str, int i) {
        Map<String, Object> map;
        if (str != null && (map = this.inputData) != null) {
            return C13L7.LIZ(map.get(str), str);
        }
        return Double.MAX_VALUE;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public long getIntValue(String str, int i) {
        Map<String, Object> map;
        if (str != null && (map = this.inputData) != null) {
            return C13L7.LIZIZ(map.get(str), str);
        }
        return Long.MAX_VALUE;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public String getStringValue(String str, int i) {
        Map<String, Object> map;
        if (str != null && (map = this.inputData) != null) {
            return C13L7.LIZJ(map.get(str), str);
        }
        return null;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public boolean addValue(String str, int i, Object obj) {
        Map<String, Object> map;
        if (str != null && (map = this.inputData) != null) {
            map.put(str, obj);
            return true;
        }
        return false;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public boolean replaceValue(String str, int i, Object obj) {
        Map<String, Object> map;
        if (str != null && (map = this.inputData) != null && map.containsKey(str)) {
            this.inputData.put(str, obj);
            return true;
        }
        return false;
    }
}
