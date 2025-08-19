package com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field;

import android.content.ContentValues;
import android.database.Cursor;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class DBBaseField<T> {
    public final boolean allowNull;
    public final T defaultValue;
    public final boolean indexAsc;
    public final String indexName;
    public final boolean isPrimaryKey;
    public final boolean isUnique;
    public final String name;
    public T value;

    public static int com_ss_android_ugc_aweme_tools_draft_database_tables_basic_field_DBBaseField_2035419232_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(2035419232);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public abstract Function1<ContentValues, Unit> getContentValuesPutOpt();

    public abstract Function2<Cursor, Integer, T> getCursorParseOpt();

    public abstract String getDbTypeName();

    public final boolean getAllowNull() {
        return this.allowNull;
    }

    public final T getDefaultValue() {
        return this.defaultValue;
    }

    public final boolean getIndexAsc() {
        return this.indexAsc;
    }

    public final String getIndexName() {
        return this.indexName;
    }

    public final String getName() {
        return this.name;
    }

    public final T getValue() {
        return this.value;
    }

    public final boolean isPrimaryKey() {
        return this.isPrimaryKey;
    }

    public final boolean isUnique() {
        return this.isUnique;
    }

    public final String toString() {
        return this.name;
    }

    public String buildCreateSQL() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('`');
        sb2.append(this.name);
        sb2.append("` ");
        sb2.append(getDbTypeName());
        sb.append(StringBuilderCache.release(sb2));
        if (this.isPrimaryKey) {
            sb.append(" PRIMARY KEY UNIQUE");
        } else if (this.isUnique) {
            sb.append(" UNIQUE");
        }
        if (!this.allowNull) {
            sb.append(" NOT NULL");
        }
        if (this.defaultValue != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" DEFAULT ");
            sb3.append(this.defaultValue);
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setValue(T t2) {
        this.value = t2;
    }

    public final void putValueTo(ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        getContentValuesPutOpt().invoke(contentValues);
    }

    public final void parseValueFrom(Cursor cursor) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        int iCom_ss_android_ugc_aweme_tools_draft_database_tables_basic_field_DBBaseField_2035419232_android_database_Cursor_getColumnIndex = com_ss_android_ugc_aweme_tools_draft_database_tables_basic_field_DBBaseField_2035419232_android_database_Cursor_getColumnIndex(cursor, this.name);
        if (iCom_ss_android_ugc_aweme_tools_draft_database_tables_basic_field_DBBaseField_2035419232_android_database_Cursor_getColumnIndex >= 0 && !cursor.isNull(iCom_ss_android_ugc_aweme_tools_draft_database_tables_basic_field_DBBaseField_2035419232_android_database_Cursor_getColumnIndex)) {
            tInvoke = getCursorParseOpt().invoke(cursor, Integer.valueOf(iCom_ss_android_ugc_aweme_tools_draft_database_tables_basic_field_DBBaseField_2035419232_android_database_Cursor_getColumnIndex));
        } else {
            tInvoke = null;
        }
        this.value = tInvoke;
    }

    public DBBaseField(String name, boolean z, boolean z2, boolean z3, String indexName, boolean z4, T t2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(indexName, "indexName");
        this.name = name;
        this.isPrimaryKey = z;
        this.isUnique = z2;
        this.allowNull = z3;
        this.indexName = indexName;
        this.indexAsc = z4;
        this.defaultValue = t2;
    }
}
