package com.tencent.wcdb.compat;

import android.database.AbstractCursor;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.winq.ColumnType;
import java.util.List;

/* loaded from: classes54.dex */
public class ValueCursor extends AbstractCursor {
    public final String[] mColumnNames;
    public final List<Value[]> mRows;

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.mColumnNames;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        return this.mRows.size();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public byte[] getBlob(int i) {
        return this.mRows.get(((AbstractCursor) this).mPos)[i].getBLOB();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public double getDouble(int i) {
        return this.mRows.get(((AbstractCursor) this).mPos)[i].getDouble();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public float getFloat(int i) {
        return (float) this.mRows.get(((AbstractCursor) this).mPos)[i].getDouble();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getInt(int i) {
        return this.mRows.get(((AbstractCursor) this).mPos)[i].getInt();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public long getLong(int i) {
        return this.mRows.get(((AbstractCursor) this).mPos)[i].getLong();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public short getShort(int i) {
        return (short) this.mRows.get(((AbstractCursor) this).mPos)[i].getLong();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String getString(int i) {
        return this.mRows.get(((AbstractCursor) this).mPos)[i].getText();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getType(int i) {
        return this.mRows.get(((AbstractCursor) this).mPos)[i].getType().ordinal();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean isNull(int i) {
        if (this.mRows.get(((AbstractCursor) this).mPos)[i].getType() == ColumnType.Null) {
            return true;
        }
        return false;
    }

    public ValueCursor(List<Value[]> list, String[] strArr) {
        this.mRows = list;
        this.mColumnNames = strArr;
    }
}
