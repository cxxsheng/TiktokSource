package com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field;

import android.content.ContentValues;
import android.database.Cursor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS423S0000000_10;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DBIntField extends DBBaseField<Integer> {
    public final Function1<ContentValues, Unit> contentValuesPutOpt;
    public final Function2<Cursor, Integer, Integer> cursorParseOpt;
    public final String dbTypeName;

    @Override // com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBBaseField
    public Function1<ContentValues, Unit> getContentValuesPutOpt() {
        return this.contentValuesPutOpt;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBBaseField
    public Function2<Cursor, Integer, Integer> getCursorParseOpt() {
        return this.cursorParseOpt;
    }

    @Override // com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBBaseField
    public String getDbTypeName() {
        return this.dbTypeName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBIntField(String name, boolean z, boolean z2, boolean z3, String indexName, boolean z4, Integer num) {
        super(name, z, z2, z3, indexName, z4, num);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(indexName, "indexName");
        this.dbTypeName = "INTEGER";
        this.cursorParseOpt = AFLambdaS423S0000000_10.get$arr$(9);
        this.contentValuesPutOpt = new ALambdaS143S1100000_18(name, this, 36);
    }
}
