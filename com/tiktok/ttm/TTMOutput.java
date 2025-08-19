package com.tiktok.ttm;

import X.C2334151GIg;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public final class TTMOutput {
    public Object data;
    public String msg;
    public ReturnType type;

    public Object getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public ReturnType getType() {
        return this.type;
    }

    public String toString() {
        String string;
        int i = C2334151GIg.LIZ[this.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    Object obj = this.data;
                    if (obj != null) {
                        string = obj.toString();
                    } else {
                        string = "null";
                    }
                } else {
                    string = Arrays.toString((Object[]) this.data);
                }
            } else {
                string = Arrays.toString((double[]) this.data);
            }
        } else {
            string = Arrays.toString((long[]) this.data);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n\t\"msg\": ");
        sb.append(this.msg);
        sb.append(",\n\t\"data\": ");
        sb.append(string);
        sb.append("\n}");
        return StringBuilderCache.release(sb);
    }

    private void setErrorMessage(String str) {
        this.msg = str;
    }

    private void nativeSetDoubleValue(double d) {
        this.msg = "ok";
        this.type = ReturnType.DOUBLE;
        this.data = Double.valueOf(d);
    }

    public enum ReturnType {
        ERROR(-1),
        BOOL(0),
        LONG(1),
        DOUBLE(2),
        STRING(3),
        LONG_ARRAY(4),
        DOUBLE_ARRAY(5),
        STRING_ARRAY(6),
        OBJECT_ARRAY(7),
        MAP(8),
        NULL(9),
        LIST(10),
        UN_SUPPORT(12);

        public int value;

        public static ReturnType parseFromIntVal(int i) {
            switch (i) {
                case 0:
                    return BOOL;
                case 1:
                    return LONG;
                case 2:
                    return DOUBLE;
                case 3:
                    return STRING;
                case 4:
                    return LONG_ARRAY;
                case 5:
                    return DOUBLE_ARRAY;
                case 6:
                    return STRING_ARRAY;
                case 7:
                    return OBJECT_ARRAY;
                case 8:
                    return MAP;
                case 9:
                    return NULL;
                case 10:
                    return LIST;
                case 11:
                default:
                    return ERROR;
                case 12:
                    return UN_SUPPORT;
            }
        }

        ReturnType(int i) {
            this.value = i;
        }
    }

    private int convertParamTypeToReturnType(int i) {
        switch (i) {
            case 0:
            case 10:
                return ReturnType.MAP.value;
            case 1:
            case 11:
                return ReturnType.LIST.value;
            case 2:
            case 12:
            default:
                return i;
            case 3:
                return ReturnType.OBJECT_ARRAY.value;
            case 4:
                return ReturnType.LONG.value;
            case 5:
                return ReturnType.DOUBLE.value;
            case 6:
                return ReturnType.STRING.value;
            case 7:
                return ReturnType.LONG_ARRAY.value;
            case 8:
                return ReturnType.DOUBLE_ARRAY.value;
            case 9:
                return ReturnType.STRING_ARRAY.value;
            case 13:
                return ReturnType.NULL.value;
        }
    }

    public static void NativeSetListObjectValue(List<Object> list, Object obj) {
        list.add(obj);
    }

    public static void NativeSetListDoubleValue(List<Object> list, double d) {
        list.add(Double.valueOf(d));
    }

    public static void NativeSetListLongValue(List<Object> list, long j) {
        list.add(Long.valueOf(j));
    }

    private void nativeSetOutLongValue(int i, long j) {
        this.msg = "ok";
        boolean z = true;
        if (i != 0) {
            if (i != 1) {
                this.type = ReturnType.ERROR;
                this.data = Long.valueOf(j);
                this.msg = "error";
                return;
            } else {
                this.type = ReturnType.LONG;
                this.data = Long.valueOf(j);
                return;
            }
        }
        this.type = ReturnType.BOOL;
        if (j != 1) {
            z = false;
        }
        this.data = Boolean.valueOf(z);
    }

    private void nativeSetOutput(int i, Object obj) {
        if (i == -1) {
            this.type = ReturnType.ERROR;
            this.data = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttm execute failed, error_meessage: ");
            sb.append(obj);
            this.msg = StringBuilderCache.release(sb);
            return;
        }
        if (i == 11 && (obj instanceof TTMParamData)) {
            TTMParamData tTMParamData = (TTMParamData) obj;
            Object inputData = tTMParamData.getInputData();
            i = convertParamTypeToReturnType(tTMParamData.getType());
            obj = inputData;
        }
        this.msg = "ok";
        this.type = ReturnType.parseFromIntVal(i);
        this.data = obj;
    }

    public static void NativeSetMapObjectValue(Map<Object, Object> map, Object obj, Object obj2) {
        map.put(obj, obj2);
    }

    public static void NativeSetMapDoubleValue(Map<Object, Object> map, Object obj, double d) {
        map.put(obj, Double.valueOf(d));
    }

    public static void NativeSetMapLongValue(Map<Object, Object> map, Object obj, long j) {
        map.put(obj, Long.valueOf(j));
    }

    public static void NativeSetObjectArrayDoubleValue(Object[] objArr, int i, double d) {
        objArr[i] = Double.valueOf(d);
    }

    public static void NativeSetObjectArrayLongValue(Object[] objArr, int i, long j) {
        objArr[i] = Long.valueOf(j);
    }
}
