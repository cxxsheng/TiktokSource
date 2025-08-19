package com.tencent.wcdb.core;

import com.tencent.wcdb.base.CppObject;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.Statement;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class PreparedStatement extends CppObject {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public boolean autoFinalize;
    public int columnCount = -1;

    public static native void bindBLOB(long j, byte[] bArr, int i);

    public static native void bindDouble(long j, double d, int i);

    public static native void bindInteger(long j, long j2, int i);

    public static native void bindNull(long j, int i);

    public static native int bindParameterIndex(long j, String str);

    public static native void bindText(long j, String str, int i);

    public static native boolean checkPrepared(long j);

    public static native void clearBindings(long j);

    public static native void finalize(long j);

    public static native byte[] getBLOB(long j, int i);

    public static native int getColumnCount(long j);

    public static native String getColumnName(long j, int i);

    public static native String getColumnTableName(long j, int i);

    public static native int getColumnType(long j, int i);

    public static native double getDouble(long j, int i);

    public static native long getError(long j);

    public static native long getInteger(long j, int i);

    public static native String getOriginalColumnName(long j, int i);

    public static native String getText(long j, int i);

    public static native boolean isDone(long j);

    public static native boolean isReadOnly(long j);

    public static native boolean prepare(long j, long j2);

    public static native boolean prepareSQL(long j, String str);

    public static native void reset(long j);

    public static native boolean step(long j);

    public boolean checkPrepared() {
        return checkPrepared(this.cppObj);
    }

    public void clearBindings() {
        clearBindings(this.cppObj);
    }

    public void finalizeStatement() {
        finalize(this.cppObj);
    }

    public boolean isDone() {
        return isDone(this.cppObj);
    }

    public boolean isReadOnly() {
        return isReadOnly(this.cppObj);
    }

    public void reset() {
        reset(this.cppObj);
    }

    private WCDBException createException() {
        return WCDBException.createException(getError(this.cppObj));
    }

    public int getColumnCount() {
        if (this.columnCount == -1) {
            this.columnCount = getColumnCount(this.cppObj);
        }
        return this.columnCount;
    }

    public void step() {
        if (step(this.cppObj)) {
        } else {
            throw createException();
        }
    }

    public List<Value[]> getMultiRows() {
        ArrayList arrayList = new ArrayList();
        step();
        while (!isDone(this.cppObj)) {
            arrayList.add(getOneRow());
            step();
        }
        return arrayList;
    }

    public List<Value> getOneColumn() {
        ArrayList arrayList = new ArrayList();
        step();
        while (!isDone(this.cppObj)) {
            arrayList.add(getValue(0));
            step();
        }
        return arrayList;
    }

    public List<byte[]> getOneColumnBLOB() {
        ArrayList arrayList = new ArrayList();
        step();
        while (!isDone(this.cppObj)) {
            arrayList.add(getBLOB(0));
            step();
        }
        return arrayList;
    }

    public List<String> getOneColumnString() {
        ArrayList arrayList = new ArrayList();
        step();
        while (!isDone(this.cppObj)) {
            arrayList.add(getText(0));
            step();
        }
        return arrayList;
    }

    public Value[] getOneRow() {
        int columnCount = getColumnCount();
        if (columnCount == 0) {
            return new Value[0];
        }
        Value[] valueArr = new Value[columnCount];
        for (int i = 0; i < columnCount; i++) {
            valueArr[i] = getValue(i);
        }
        return valueArr;
    }

    /* renamed from: com.tencent.wcdb.core.PreparedStatement$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tencent$wcdb$winq$ColumnType;

        static {
            int[] iArr = new int[ColumnType.values().length];
            $SwitchMap$com$tencent$wcdb$winq$ColumnType = iArr;
            try {
                iArr[ColumnType.Integer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Float.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Text.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.BLOB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Null.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public List<Double> getOneColumnDouble() {
        ArrayList arrayList = new ArrayList();
        step();
        while (!isDone(this.cppObj)) {
            arrayList.add(Double.valueOf(getDouble(0)));
            step();
        }
        return arrayList;
    }

    public List<Float> getOneColumnFloat() {
        ArrayList arrayList = new ArrayList();
        step();
        while (!isDone(this.cppObj)) {
            arrayList.add(Float.valueOf((float) getDouble(0)));
            step();
        }
        return arrayList;
    }

    public List<Integer> getOneColumnInt() {
        ArrayList arrayList = new ArrayList();
        step();
        while (!isDone(this.cppObj)) {
            arrayList.add(Integer.valueOf((int) getLong(0)));
            step();
        }
        return arrayList;
    }

    public List<Long> getOneColumnLong() {
        ArrayList arrayList = new ArrayList();
        step();
        while (!isDone(this.cppObj)) {
            arrayList.add(Long.valueOf(getLong(0)));
            step();
        }
        return arrayList;
    }

    public void bindNull(int i) {
        bindNull(this.cppObj, i);
    }

    public int bindParameterIndex(String str) {
        return bindParameterIndex(this.cppObj, str);
    }

    public byte[] getBLOB(int i) {
        return getBLOB(this.cppObj, i);
    }

    public String getColumnName(int i) {
        return getColumnName(this.cppObj, i);
    }

    public String getColumnTableName(int i) {
        return getColumnTableName(this.cppObj, i);
    }

    public double getDouble(int i) {
        return getDouble(this.cppObj, i);
    }

    public float getFloat(int i) {
        return (float) getDouble(this.cppObj, i);
    }

    public int getInt(int i) {
        return (int) getInteger(this.cppObj, i);
    }

    public long getLong(int i) {
        return getInteger(this.cppObj, i);
    }

    public String getOriginalColumnName(int i) {
        return getOriginalColumnName(this.cppObj, i);
    }

    public String getText(int i) {
        return getText(this.cppObj, i);
    }

    public PreparedStatement(long j) {
        this.cppObj = j;
    }

    public void bindRow(Value[] valueArr) {
        int i = 1;
        for (Value value : valueArr) {
            bindValue(value, i);
            i++;
        }
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr) {
        return getAllObjects(fieldArr, Field.getBindClass(fieldArr));
    }

    public boolean getBool(int i) {
        if (getInteger(this.cppObj, i) > 0) {
            return true;
        }
        return false;
    }

    public byte getByte(int i) {
        return (byte) getInteger(this.cppObj, i);
    }

    public ColumnType getColumnType(int i) {
        return ColumnType.valueOf(getColumnType(this.cppObj, i));
    }

    public <T> T getOneObject(Field<T>[] fieldArr) {
        return (T) getOneObject(fieldArr, Field.getBindClass(fieldArr));
    }

    public short getShort(int i) {
        return (short) getInteger(this.cppObj, i);
    }

    public void prepare(String str) {
        if (prepareSQL(this.cppObj, str)) {
        } else {
            throw createException();
        }
    }

    public void prepare(Statement statement) {
        if (prepare(this.cppObj, CppObject.get((CppObject) statement))) {
        } else {
            throw createException();
        }
    }

    public Value getValue(int i) {
        int columnType = getColumnType(this.cppObj, i);
        if (columnType != 1) {
            if (columnType != 2) {
                if (columnType != 3) {
                    if (columnType != 4) {
                        return new Value();
                    }
                    return new Value(getBLOB(this.cppObj, i));
                }
                return new Value(getText(this.cppObj, i));
            }
            return new Value(getDouble(this.cppObj, i));
        }
        return new Value(getInteger(this.cppObj, i));
    }

    public void bindDouble(double d, int i) {
        bindDouble(this.cppObj, d, i);
    }

    public void bindInteger(long j, int i) {
        bindInteger(this.cppObj, j, i);
    }

    public void bindBLOB(byte[] bArr, int i) {
        if (bArr == null) {
            bindNull(i);
        } else {
            bindBLOB(this.cppObj, bArr, i);
        }
    }

    public void bindBool(boolean z, int i) {
        long j;
        long j2 = this.cppObj;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        bindInteger(j2, j, i);
    }

    public void bindDouble(float f, int i) {
        bindDouble(this.cppObj, f, i);
    }

    public void bindInteger(int i, int i2) {
        bindInteger(this.cppObj, i, i2);
    }

    public void bindText(String str, int i) {
        if (str == null) {
            bindNull(i);
        } else {
            bindText(this.cppObj, str, i);
        }
    }

    public void bindBool(Boolean bool, int i) {
        long j;
        if (bool != null) {
            long j2 = this.cppObj;
            if (bool.booleanValue()) {
                j = 1;
            } else {
                j = 0;
            }
            bindInteger(j2, j, i);
            return;
        }
        bindNull(i);
    }

    public void bindDouble(Double d, int i) {
        if (d != null) {
            bindDouble(this.cppObj, d.doubleValue(), i);
        } else {
            bindNull(i);
        }
    }

    public void bindInteger(short s, int i) {
        bindInteger(this.cppObj, s, i);
    }

    public <T> void bindObject(T t2, TableBinding<T> tableBinding) {
        if (t2 == null) {
            return;
        }
        int i = 1;
        for (Field<T> field : tableBinding.allBindingFields()) {
            tableBinding.bindField(t2, field, i, this);
            i++;
        }
    }

    public <T, R extends T> R getOneObject(Field<T>[] fieldArr, Class<R> cls) {
        try {
            return (R) fieldArr[0].getTableBinding().extractObject(fieldArr, this, cls);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public void bindDouble(Float f, int i) {
        if (f != null) {
            bindDouble(this.cppObj, f.floatValue(), i);
        } else {
            bindNull(i);
        }
    }

    public void bindInteger(byte b, int i) {
        bindInteger(this.cppObj, b, i);
    }

    public <T> void bindObject(T t2, Field<T>[] fieldArr) {
        if (t2 != null && fieldArr.length != 0) {
            TableBinding<T> tableBinding = fieldArr[0].getTableBinding();
            int i = 1;
            for (Field<T> field : fieldArr) {
                tableBinding.bindField(t2, field, i, this);
                i++;
            }
        }
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, Class<R> cls) {
        TableBinding<T> tableBinding = fieldArr[0].getTableBinding();
        ArrayList arrayList = new ArrayList();
        step();
        while (!isDone(this.cppObj)) {
            try {
                arrayList.add(tableBinding.extractObject(fieldArr, this, cls));
                step();
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
        return arrayList;
    }

    public void bindInteger(Long l, int i) {
        if (l != null) {
            bindInteger(this.cppObj, l.longValue(), i);
        } else {
            bindNull(i);
        }
    }

    public void bindValue(Value value, int i) {
        if (value == null) {
            bindNull(i);
            return;
        }
        int i2 = AnonymousClass1.$SwitchMap$com$tencent$wcdb$winq$ColumnType[value.getType().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            bindNull(i);
                            return;
                        }
                        return;
                    }
                    bindBLOB(value.getBLOB(), i);
                    return;
                }
                bindText(value.getText(), i);
                return;
            }
            bindDouble(value.getDouble(), i);
            return;
        }
        bindInteger(value.getLong(), i);
    }

    public void bindInteger(Integer num, int i) {
        if (num != null) {
            bindInteger(this.cppObj, num.intValue(), i);
        } else {
            bindNull(i);
        }
    }

    public void bindInteger(Byte b, int i) {
        if (b != null) {
            bindInteger(this.cppObj, b.byteValue(), i);
        } else {
            bindNull(i);
        }
    }

    public void bindInteger(Short sh, int i) {
        if (sh != null) {
            bindInteger(this.cppObj, sh.shortValue(), i);
        } else {
            bindNull(i);
        }
    }

    public <T> void bindObject(T t2, Field<T> field, int i) {
        if (t2 == null) {
            bindNull(i);
        } else {
            field.getTableBinding().bindField(t2, field, i, this);
        }
    }
}
