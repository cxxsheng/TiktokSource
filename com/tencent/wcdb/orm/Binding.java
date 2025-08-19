package com.tencent.wcdb.orm;

import com.tencent.wcdb.base.CppObject;
import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.StatementCreateIndex;
import com.tencent.wcdb.winq.TableConstraint;

/* loaded from: classes37.dex */
public class Binding extends CppObject {
    public long baseBinding;

    public static native void addColumnDef(long j, long j2);

    public static native void addIndex(long j, String str, boolean z, long j2);

    public static native void addTableConstraint(long j, long j2);

    public static native void configVirtualModule(long j, String str);

    public static native void configVirtualModuleArgument(long j, String str);

    public static native void configWithoutRowId(long j);

    public static native long createCppObj();

    public static native boolean createTable(long j, String str, long j2);

    public static native boolean createVirtualTable(long j, String str, long j2);

    public static native void enableAutoIncrementForExistingTable(long j);

    public static native long getBaseBinding(long j);

    public void configWithoutRowId() {
        configWithoutRowId(this.cppObj);
    }

    public void enableAutoIncrementForExistingTable() {
        enableAutoIncrementForExistingTable(this.cppObj);
    }

    public Binding() {
        this.cppObj = createCppObj();
    }

    public long getBaseBinding() {
        if (this.baseBinding == 0) {
            this.baseBinding = getBaseBinding(this.cppObj);
        }
        return this.baseBinding;
    }

    public Binding configVirtualModule(String str) {
        configVirtualModule(this.cppObj, str);
        return this;
    }

    public void configVirtualModuleArgument(String str) {
        configVirtualModuleArgument(this.cppObj, str);
    }

    public void addColumnDef(ColumnDef columnDef) {
        addColumnDef(this.cppObj, CppObject.get((CppObject) columnDef));
    }

    public void addTableConstraint(TableConstraint tableConstraint) {
        addTableConstraint(this.cppObj, CppObject.get((CppObject) tableConstraint));
    }

    public boolean createTable(String str, Handle handle) {
        return createTable(this.cppObj, str, handle.getCppHandle());
    }

    public boolean createVirtualTable(String str, Handle handle) {
        return createVirtualTable(this.cppObj, str, handle.getCppHandle());
    }

    public void addIndex(String str, boolean z, StatementCreateIndex statementCreateIndex) {
        addIndex(this.cppObj, str, z, CppObject.get((CppObject) statementCreateIndex));
    }
}
