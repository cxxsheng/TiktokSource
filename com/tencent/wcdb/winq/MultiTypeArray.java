package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;
import com.tencent.wcdb.base.Value;
import java.util.Arrays;

/* loaded from: classes37.dex */
public class MultiTypeArray {
    public double[] doubleValues;
    public long[] longValues;
    public String[] stringValues;
    public int[] types;

    /* renamed from: com.tencent.wcdb.winq.MultiTypeArray$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tencent$wcdb$winq$ColumnType;

        static {
            int[] iArr = new int[ColumnType.values().length];
            $SwitchMap$com$tencent$wcdb$winq$ColumnType = iArr;
            try {
                iArr[ColumnType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Integer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Float.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Text.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static int getObjectType(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Identifier) {
            return 10;
        }
        Class<?> cls = obj.getClass();
        if (cls == String.class) {
            return 9;
        }
        if (cls == Integer.class) {
            return 5;
        }
        if (cls == Float.class) {
            return 7;
        }
        if (cls == Double.class) {
            return 8;
        }
        if (cls == Boolean.class) {
            return 1;
        }
        if (cls == Short.class) {
            return 4;
        }
        if (cls == Long.class) {
            return 6;
        }
        if (cls == Character.class) {
            return 2;
        }
        if (cls == Byte.class) {
            return 3;
        }
        if (cls == Value.class) {
            return 11;
        }
        return 12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultiTypeArray(Object[] objArr) {
        long j;
        int length = objArr.length;
        this.types = new int[length];
        this.longValues = new long[length];
        this.doubleValues = new double[length];
        this.stringValues = new String[length];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            Object obj = objArr[i4];
            switch (getObjectType(obj)) {
                case 0:
                    this.types[i4] = 1;
                    i2++;
                    break;
                case 1:
                    this.types[i4] = 2;
                    long[] jArr = this.longValues;
                    if (((Boolean) obj).booleanValue()) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    jArr[i2] = j;
                    i2++;
                    break;
                case 2:
                    this.types[i4] = 3;
                    this.longValues[i2] = ((Character) obj).charValue();
                    i2++;
                    break;
                case 3:
                    this.types[i4] = 3;
                    this.longValues[i2] = ((Byte) obj).byteValue();
                    i2++;
                    break;
                case 4:
                    this.types[i4] = 3;
                    this.longValues[i2] = ((Short) obj).shortValue();
                    i2++;
                    break;
                case 5:
                    this.types[i4] = 3;
                    this.longValues[i2] = ((Integer) obj).intValue();
                    i2++;
                    break;
                case 6:
                    this.types[i4] = 3;
                    this.longValues[i2] = ((Long) obj).longValue();
                    i2++;
                    break;
                case 7:
                    this.types[i4] = 5;
                    this.doubleValues[i3] = ((Float) obj).floatValue();
                    i3++;
                    break;
                case 8:
                    this.types[i4] = 5;
                    this.doubleValues[i3] = ((Double) obj).doubleValue();
                    i3++;
                    break;
                case 9:
                    this.types[i4] = 6;
                    this.stringValues[i] = obj;
                    i++;
                    break;
                case 10:
                    Identifier identifier = (Identifier) obj;
                    this.types[i4] = Identifier.getCppType(identifier);
                    this.longValues[i2] = CppObject.get((CppObject) identifier);
                    i2++;
                    break;
                case 11:
                    Value value = (Value) obj;
                    int i5 = AnonymousClass1.$SwitchMap$com$tencent$wcdb$winq$ColumnType[value.getType().ordinal()];
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    this.types[i4] = 6;
                                    this.stringValues[i] = value.getText();
                                    i++;
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                this.types[i4] = 5;
                                this.doubleValues[i3] = value.getDouble();
                                i3++;
                                break;
                            }
                        } else {
                            this.types[i4] = 3;
                            this.longValues[i2] = value.getLong();
                        }
                    } else {
                        this.types[i4] = 1;
                    }
                    i2++;
                    break;
            }
        }
        String[] strArr = this.stringValues;
        if (strArr.length * 0.75d > i) {
            if (i == 0) {
                this.stringValues = null;
            } else {
                this.stringValues = (String[]) Arrays.copyOf(strArr, i);
            }
        }
    }
}
