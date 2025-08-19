package com.tiktok.ttm.ttmparam;

import X.C13L6;
import X.C13L7;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes36.dex */
public class TTMCollectionParam extends ITTMParamData {
    public Collection<Object> inputData;
    public boolean isList;

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public int getType() {
        return 1;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public Object getInputData() {
        return this.inputData;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public int getArraySize() {
        Collection<Object> collection = this.inputData;
        if (collection != null) {
            return collection.size();
        }
        return 0;
    }

    public TTMCollectionParam(Collection<Object> collection) {
        this.inputData = collection;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public void addArrayItem(ITTMParamData iTTMParamData) {
        Collection<Object> collection = this.inputData;
        if (collection != null) {
            collection.add(iTTMParamData);
        }
    }

    public TTMCollectionParam(List<Object> list) {
        this.inputData = list;
        this.isList = true;
    }

    private int getRealIndex(int i) {
        if ((i >= 0 || (i = i + this.inputData.size()) >= 0) && i < this.inputData.size()) {
            return i;
        }
        return -1;
    }

    private Object getObjectValue(int i) {
        int realIndex = getRealIndex(i);
        if (realIndex == -1) {
            return null;
        }
        if (this.isList) {
            return ((List) this.inputData).get(realIndex);
        }
        int i2 = 0;
        for (Object obj : this.inputData) {
            int i3 = i2 + 1;
            if (i2 == realIndex) {
                return obj;
            }
            i2 = i3;
        }
        return null;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public double[] getAllDoubleValue(String str) {
        Collection<Object> collection = this.inputData;
        if (collection == null) {
            return null;
        }
        double[] dArr = new double[collection.size()];
        Iterator<Object> it = this.inputData.iterator();
        int i = 0;
        while (it.hasNext()) {
            dArr[i] = C13L7.LIZ(it.next(), null);
            i++;
        }
        return dArr;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public long[] getAllIntValue(String str) {
        Collection<Object> collection = this.inputData;
        if (collection == null) {
            return null;
        }
        long[] jArr = new long[collection.size()];
        Iterator<Object> it = this.inputData.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = C13L7.LIZIZ(it.next(), null);
            i++;
        }
        return jArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public String[] getAllStringValue(String str) {
        int i;
        Collection<Object> collection = this.inputData;
        if (collection != null) {
            String[] strArr = new String[collection.size()];
            int i2 = 0;
            for (Object obj : this.inputData) {
                if (obj instanceof ITTMParamData) {
                    i = i2 + 1;
                    strArr[i2] = ((ITTMParamData) obj).getStringValue(str, UserPublishActiveness.INVALID_VALUE);
                } else if (obj instanceof String) {
                    i = i2 + 1;
                    strArr[i2] = obj;
                }
                i2 = i;
            }
            return strArr;
        }
        return null;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public ITTMParamData getArrayItem(int i) {
        int realIndex;
        Object obj = null;
        if (this.inputData == null || (realIndex = getRealIndex(i)) == -1) {
            return null;
        }
        if (this.isList) {
            return C13L6.LIZ(((List) this.inputData).get(realIndex));
        }
        Iterator<Object> it = this.inputData.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 == realIndex) {
                obj = next;
                break;
            }
            i2 = i3;
        }
        return C13L6.LIZ(obj);
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public double getDoubleValue(String str, int i) {
        if (i != Integer.MAX_VALUE && this.inputData != null) {
            return C13L7.LIZ(getObjectValue(i), str);
        }
        return Double.MAX_VALUE;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public long getIntValue(String str, int i) {
        if (i != Integer.MAX_VALUE && this.inputData != null) {
            return C13L7.LIZIZ(getObjectValue(i), str);
        }
        return Long.MAX_VALUE;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public String getStringValue(String str, int i) {
        if (i != Integer.MAX_VALUE && this.inputData != null) {
            return C13L7.LIZJ(getObjectValue(i), str);
        }
        return null;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public boolean removeValue(String str, int i) {
        int realIndex;
        if (i == Integer.MAX_VALUE || this.inputData == null || (realIndex = getRealIndex(i)) == -1) {
            return false;
        }
        if (this.isList) {
            ((List) this.inputData).remove(realIndex);
            return true;
        }
        int i2 = 0;
        for (Object obj : this.inputData) {
            int i3 = i2 + 1;
            if (i2 == realIndex) {
                this.inputData.remove(obj);
                return true;
            }
            i2 = i3;
        }
        return false;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public boolean addValue(String str, int i, Object obj) {
        Collection<Object> collection = this.inputData;
        if (collection != null) {
            collection.add(obj);
            return true;
        }
        return false;
    }

    @Override // com.tiktok.ttm.ttmparam.ITTMParamData
    public boolean replaceValue(String str, int i, Object obj) {
        int realIndex;
        int i2 = 0;
        if (i == Integer.MAX_VALUE || this.inputData == null || (realIndex = getRealIndex(i)) == -1) {
            return false;
        }
        if (this.isList) {
            ((List) this.inputData).set(realIndex, obj);
            return true;
        }
        for (Object obj2 : this.inputData) {
            this.inputData.remove(obj2);
            int i3 = i2 + 1;
            if (i2 == realIndex) {
                this.inputData.add(obj);
            } else {
                this.inputData.add(obj2);
            }
            i2 = i3;
        }
        return true;
    }
}
