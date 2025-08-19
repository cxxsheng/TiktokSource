package com.tencent.wcdb.base;

import com.tencent.wcdb.winq.ColumnType;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes54.dex */
public class Value {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final Object value;

    public Value() {
    }

    public Value(Object obj) {
        if (obj == null) {
            this.value = null;
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == Long.class || cls == Double.class || cls == String.class || cls == byte[].class) {
            this.value = obj;
            return;
        }
        if (cls == Integer.class || cls == Short.class || cls == Byte.class) {
            this.value = Long.valueOf(((Number) obj).longValue());
        } else if (cls == Float.class) {
            this.value = Double.valueOf(((Number) obj).doubleValue());
        } else {
            this.value = obj.toString();
        }
    }

    public byte getByte() {
        return (byte) getLong();
    }

    public float getFloat() {
        return (float) getDouble();
    }

    public int getInt() {
        return (int) getLong();
    }

    public short getShort() {
        return (short) getLong();
    }

    public boolean getBool() {
        if (getLong() != 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public byte[] getBLOB() {
        Object obj = this.value;
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return obj.toString().getBytes();
    }

    public String getText() {
        Object obj = this.value;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof byte[]) {
            return new String((byte[]) obj);
        }
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: com.tencent.wcdb.base.Value$1, reason: invalid class name */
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
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.BLOB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public double getDouble() {
        Object obj = this.value;
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof String) {
            try {
                return Double.parseDouble((String) obj);
            } catch (NumberFormatException unused) {
                return 0.0d;
            }
        }
        return 0.0d;
    }

    public long getLong() {
        Object obj = this.value;
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (obj instanceof Double) {
            return ((Long) obj).longValue();
        }
        if (obj instanceof String) {
            try {
                return Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return 0L;
            }
        }
        return 0L;
    }

    public ColumnType getType() {
        Object obj = this.value;
        if (obj == null) {
            return ColumnType.Null;
        }
        Class<?> cls = obj.getClass();
        if (cls == Long.class) {
            return ColumnType.Integer;
        }
        if (cls == String.class) {
            return ColumnType.Text;
        }
        if (cls == byte[].class) {
            return ColumnType.BLOB;
        }
        if (cls == Double.class) {
            return ColumnType.Float;
        }
        throw new AssertionError();
    }

    public Value(String str) {
        this.value = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Value(Value value) {
        Object obj;
        if (value == null) {
            obj = null;
        } else {
            obj = value.value;
        }
        this(obj);
    }

    public Value(int i) {
        this.value = Long.valueOf(i);
    }

    public Value(boolean z) {
        this.value = Long.valueOf(z ? 1L : 0L);
    }

    public Value(byte b) {
        this.value = Long.valueOf(b);
    }

    public boolean equals(Object obj) {
        if (obj == this || obj == this.value) {
            return true;
        }
        if (obj instanceof Value) {
            Value value = (Value) obj;
            int i = AnonymousClass1.$SwitchMap$com$tencent$wcdb$winq$ColumnType[getType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return Arrays.equals((byte[]) this.value, value.getBLOB());
                            }
                        } else {
                            return this.value.equals(value.getText());
                        }
                    } else {
                        if (((Double) this.value).doubleValue() == value.getDouble()) {
                            return true;
                        }
                        return false;
                    }
                } else {
                    if (((Long) this.value).longValue() == value.getLong()) {
                        return true;
                    }
                    return false;
                }
            } else {
                if (value.getLong() == 0) {
                    return true;
                }
                return false;
            }
        }
        return Objects.deepEquals(obj, this.value);
    }

    public Value(float f) {
        this.value = Double.valueOf(f);
    }

    public Value(long j) {
        this.value = Long.valueOf(j);
    }

    public Value(double d) {
        this.value = Double.valueOf(d);
    }

    public Value(byte[] bArr) {
        this.value = bArr;
    }
}
