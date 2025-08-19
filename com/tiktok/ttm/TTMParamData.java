package com.tiktok.ttm;

import X.C13L6;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tiktok.ttm.ttmparam.ITTMParamData;
import com.tiktok.ttm.ttmparam.TTMCollectionParam;
import com.tiktok.ttm.ttmparam.TTMJSONArrayParam;
import com.tiktok.ttm.ttmparam.TTMJSONObjectParam;
import com.tiktok.ttm.ttmparam.TTMMapParam;
import com.tiktok.ttm.ttmparam.TTMNumberArrayParam;
import com.tiktok.ttm.ttmparam.TTMNumberObjectArrayParam;
import com.tiktok.ttm.ttmparam.TTMNumberParam;
import com.tiktok.ttm.ttmparam.TTMStringArrayParam;
import com.tiktok.ttm.ttmparam.TTMStringParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class TTMParamData {
    public ITTMParamData actualParamData;

    public ITTMParamData getActualParamData() {
        return this.actualParamData;
    }

    public TTMParamData(Map<String, Object> map) {
        this.actualParamData = map == null ? null : new TTMMapParam(map);
    }

    public TTMParamData(int[] iArr) {
        this.actualParamData = iArr == null ? null : new TTMNumberArrayParam(iArr);
    }

    public TTMParamData(long[] jArr) {
        this.actualParamData = jArr == null ? null : new TTMNumberArrayParam(jArr);
    }

    public TTMParamData(double[] dArr) {
        this.actualParamData = dArr == null ? null : new TTMNumberArrayParam(dArr);
    }

    public TTMParamData(float[] fArr) {
        this.actualParamData = fArr == null ? null : new TTMNumberArrayParam(fArr);
    }

    public TTMParamData(Number[] numberArr) {
        this.actualParamData = numberArr == null ? null : new TTMNumberObjectArrayParam(numberArr);
    }

    public TTMParamData(Collection<Object> collection) {
        this.actualParamData = collection == null ? null : new TTMCollectionParam(collection);
    }

    public TTMParamData(List<Object> list) {
        this.actualParamData = list == null ? null : new TTMCollectionParam(list);
    }

    public TTMParamData(String str) {
        this.actualParamData = str == null ? null : new TTMStringParam(str);
    }

    public TTMParamData(String[] strArr) {
        this.actualParamData = strArr == null ? null : new TTMStringArrayParam(strArr);
    }

    public TTMParamData(JSONObject jSONObject) {
        this.actualParamData = jSONObject == null ? null : new TTMJSONObjectParam(jSONObject);
    }

    public int getArraySize() {
        return GetArraySize();
    }

    public String[] getDictKeys() {
        return GetDictKeys();
    }

    private double[] jniGetDictDoubleValuesImmediate() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getDictDoubleValuesImmediate();
        } catch (Throwable unused) {
            return null;
        }
    }

    private long[] jniGetDictIntValuesImmediate() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getDictIntValuesImmediate();
        } catch (Throwable unused) {
            return null;
        }
    }

    private String[] jniGetDictStringValuesImmediate() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getDictStringValuesImmediate();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static TTMParamData newEmptyListData() {
        return new TTMParamData((List<Object>) new ArrayList());
    }

    public static TTMParamData newEmptyMapData() {
        return new TTMParamData((Map<String, Object>) new HashMap());
    }

    public int GetArraySize() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return 0;
            }
            return iTTMParamData.getArraySize();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public String[] GetDictKeys() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getDictKeys();
        } catch (Throwable unused) {
            return null;
        }
    }

    public Object[] GetDictValuesImmediate() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getDictValuesImmediate();
        } catch (Throwable unused) {
            return null;
        }
    }

    public double GetDoubleValue() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return Double.MAX_VALUE;
            }
            return iTTMParamData.getDoubleValue();
        } catch (Throwable unused) {
            return Double.MAX_VALUE;
        }
    }

    public long GetIntValue() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return Long.MAX_VALUE;
            }
            return iTTMParamData.getIntValue();
        } catch (Throwable unused) {
            return Long.MAX_VALUE;
        }
    }

    public String GetStringValue() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getStringValue();
        } catch (Throwable unused) {
            return null;
        }
    }

    public Object getInputData() {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getInputData();
        } catch (Throwable unused) {
            return null;
        }
    }

    public int getType() {
        ITTMParamData iTTMParamData = this.actualParamData;
        if (iTTMParamData == null) {
            return 13;
        }
        return iTTMParamData.getType();
    }

    public void setActualParamData(ITTMParamData iTTMParamData) {
        this.actualParamData = iTTMParamData;
    }

    public TTMParamData(ITTMParamData iTTMParamData) {
        this.actualParamData = iTTMParamData;
    }

    public TTMParamData getArrayItem(int i) {
        return GetArrayItem(i);
    }

    public TTMParamData getObjectItem(String str) {
        return GetObjectItem(str);
    }

    public TTMParamData(Object obj) {
        this.actualParamData = C13L6.LIZ(obj);
    }

    private boolean jniDictContainsKey(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return false;
            }
            return iTTMParamData.containsKey(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    private double[] jniGetAllDoubleValue(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getAllDoubleValue(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private long[] jniGetAllIntValue(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getAllIntValue(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private String[] jniGetAllStringValue(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getAllStringValue(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void AddArrayItem(TTMParamData tTMParamData) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return;
            }
            iTTMParamData.addArrayItem(tTMParamData.actualParamData);
        } catch (Throwable unused) {
        }
    }

    public boolean containsKey(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return false;
            }
            return iTTMParamData.containsKey(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public double getDoubleValue(int i) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return Double.MAX_VALUE;
            }
            return iTTMParamData.getDoubleValue(null, i);
        } catch (Throwable unused) {
            return Double.MAX_VALUE;
        }
    }

    public long getIntValue(int i) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return Long.MAX_VALUE;
            }
            return iTTMParamData.getIntValue(null, i);
        } catch (Throwable unused) {
            return Long.MAX_VALUE;
        }
    }

    public String getStringValue(int i) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getStringValue(null, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void removeData(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return;
            }
            iTTMParamData.removeData(str);
        } catch (Throwable unused) {
        }
    }

    public boolean removeKey(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return false;
            }
            return iTTMParamData.removeValue(str, UserPublishActiveness.INVALID_VALUE);
        } catch (Throwable unused) {
            return false;
        }
    }

    public TTMParamData(float f) {
        this.actualParamData = new TTMNumberParam(f);
    }

    public TTMParamData GetArrayItem(int i) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return new TTMParamData(iTTMParamData.getArrayItem(i));
        } catch (Throwable unused) {
            return null;
        }
    }

    public TTMParamData GetObjectItem(String str) {
        ITTMParamData objectItem;
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData != null && (objectItem = iTTMParamData.getObjectItem(str)) != null) {
                return new TTMParamData(objectItem);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public double getDoubleValue(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return Double.MAX_VALUE;
            }
            return iTTMParamData.getDoubleValue(str, UserPublishActiveness.INVALID_VALUE);
        } catch (Throwable unused) {
            return Double.MAX_VALUE;
        }
    }

    public long getIntValue(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return Long.MAX_VALUE;
            }
            return iTTMParamData.getIntValue(str, UserPublishActiveness.INVALID_VALUE);
        } catch (Throwable unused) {
            return Long.MAX_VALUE;
        }
    }

    public String getStringValue(String str) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getStringValue(str, UserPublishActiveness.INVALID_VALUE);
        } catch (Throwable unused) {
            return null;
        }
    }

    public TTMParamData(boolean z) {
        this.actualParamData = new TTMNumberParam(z);
    }

    public TTMParamData(int i) {
        this.actualParamData = new TTMNumberParam(i);
    }

    public TTMParamData(double d) {
        this.actualParamData = new TTMNumberParam(d);
    }

    public TTMParamData(long j) {
        this.actualParamData = new TTMNumberParam(j);
    }

    public TTMParamData(Boolean bool) {
        TTMNumberParam tTMNumberParam;
        if (bool == null) {
            tTMNumberParam = null;
        } else {
            tTMNumberParam = new TTMNumberParam(bool);
        }
        this.actualParamData = tTMNumberParam;
    }

    public TTMParamData(JSONArray jSONArray) {
        TTMJSONArrayParam tTMJSONArrayParam;
        if (jSONArray == null) {
            tTMJSONArrayParam = null;
        } else {
            tTMJSONArrayParam = new TTMJSONArrayParam(jSONArray);
        }
        this.actualParamData = tTMJSONArrayParam;
    }

    private double JniGetDoubleValue(String str, int i) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return Double.MAX_VALUE;
            }
            return iTTMParamData.getDoubleValue(str, i);
        } catch (Throwable unused) {
            return Double.MAX_VALUE;
        }
    }

    private long JniGetIntValue(String str, int i) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return Long.MAX_VALUE;
            }
            return iTTMParamData.getIntValue(str, i);
        } catch (Throwable unused) {
            return Long.MAX_VALUE;
        }
    }

    private String JniGetStringValue(String str, int i) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return null;
            }
            return iTTMParamData.getStringValue(str, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean addValue(String str, Object obj) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return false;
            }
            return iTTMParamData.addValue(str, UserPublishActiveness.INVALID_VALUE, obj);
        } catch (Throwable unused) {
            return false;
        }
    }

    public void mergeDataAsSubData(String str, TTMParamData tTMParamData) {
        try {
            ITTMParamData iTTMParamData = this.actualParamData;
            if (iTTMParamData == null) {
                return;
            }
            iTTMParamData.mergeDataAsSubData(str, tTMParamData.actualParamData);
        } catch (Throwable unused) {
        }
    }

    private boolean jniModifyData(String str, int i, double d, int i2) {
        ITTMParamData iTTMParamData = this.actualParamData;
        if (iTTMParamData == null) {
            return false;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                return iTTMParamData.addValue(str, i, Double.valueOf(d));
            }
            return false;
        }
        return iTTMParamData.replaceValue(str, i, Double.valueOf(d));
    }

    private boolean jniModifyData(String str, int i, Object obj, int i2) {
        ITTMParamData iTTMParamData = this.actualParamData;
        if (iTTMParamData == null) {
            return false;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        if (obj instanceof TTMParamData) {
                            obj = ((TTMParamData) obj).getInputData();
                        }
                        return this.actualParamData.addValue(str, i, obj);
                    }
                    return false;
                }
                return iTTMParamData.removeValue(str, i);
            }
            return iTTMParamData.addValue(str, i, obj);
        }
        return iTTMParamData.replaceValue(str, i, obj);
    }

    private boolean jniModifyData(String str, int i, long j, int i2) {
        ITTMParamData iTTMParamData = this.actualParamData;
        if (iTTMParamData == null) {
            return false;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                return iTTMParamData.addValue(str, i, Long.valueOf(j));
            }
            return false;
        }
        return iTTMParamData.replaceValue(str, i, Long.valueOf(j));
    }
}
