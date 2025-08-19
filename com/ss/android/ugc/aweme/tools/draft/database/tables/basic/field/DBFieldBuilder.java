package com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DBFieldBuilder {
    public boolean mAllowNull;
    public boolean mIndexAsc;
    public String mIndexName;
    public boolean mIsPrimaryKey;
    public boolean mIsUnique;
    public final String mName;

    public final DBFieldBuilder createIndex(String indexName, boolean z) {
        Intrinsics.checkNotNullParameter(indexName, "indexName");
        return this;
    }

    public final DBFieldBuilder allowNull(boolean z) {
        this.mAllowNull = z;
        return this;
    }

    public final DBFieldBuilder isPrimaryKey(boolean z) {
        this.mIsPrimaryKey = z;
        return this;
    }

    public final DBFieldBuilder unique(boolean z) {
        this.mIsUnique = z;
        return this;
    }

    public DBFieldBuilder(String mName) {
        Intrinsics.checkNotNullParameter(mName, "mName");
        this.mName = mName;
        this.mAllowNull = true;
        this.mIndexName = "";
        this.mIndexAsc = true;
    }

    public final DBFloatField floatField(Float f) {
        return new DBFloatField(this.mName, this.mIsPrimaryKey, this.mIsUnique, this.mAllowNull, this.mIndexName, this.mIndexAsc, f);
    }

    public final DBIntField intField(Integer num) {
        return new DBIntField(this.mName, this.mIsPrimaryKey, this.mIsUnique, this.mAllowNull, this.mIndexName, this.mIndexAsc, num);
    }

    public final DBLongField longField(Long l) {
        return new DBLongField(this.mName, this.mIsPrimaryKey, this.mIsUnique, this.mAllowNull, this.mIndexName, this.mIndexAsc, l);
    }

    public final DBTextField textField(String str) {
        return new DBTextField(this.mName, this.mIsPrimaryKey, this.mIsUnique, this.mAllowNull, this.mIndexName, this.mIndexAsc, str);
    }
}
