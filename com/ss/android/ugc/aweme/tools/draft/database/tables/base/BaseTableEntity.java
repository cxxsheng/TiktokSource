package com.ss.android.ugc.aweme.tools.draft.database.tables.base;

import android.content.ContentValues;
import android.database.Cursor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.tools.draft.database.tables.basic.field.DBBaseField;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class BaseTableEntity {
    public final Lazy mFields$delegate;
    public final Lazy mFieldsIgnored$delegate;
    public final String tableName;

    public final String getTableName() {
        return this.tableName;
    }

    public final String toString() {
        return this.tableName;
    }

    private final List<DBBaseField<?>> getMFields() {
        return (List) this.mFields$delegate.getValue();
    }

    private final List<String> getMFieldsIgnored() {
        return (List) this.mFieldsIgnored$delegate.getValue();
    }

    public final ContentValues putToContentValues() {
        ContentValues contentValues = new ContentValues();
        Iterator<T> it = getMFields().iterator();
        while (it.hasNext()) {
            DBBaseField dBBaseField = (DBBaseField) it.next();
            if (!getMFieldsIgnored().contains(dBBaseField.getName())) {
                dBBaseField.putValueTo(contentValues);
            }
        }
        return contentValues;
    }

    public String buildCreateSQL() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE TABLE IF NOT EXISTS `");
        sb2.append(this.tableName);
        sb2.append("` (");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(getMFields(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(180), 30, null));
        sb.append(")");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void resetByCursor(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Iterator<T> it = getMFields().iterator();
        while (it.hasNext()) {
            ((DBBaseField) it.next()).parseValueFrom(cursor);
        }
    }

    public BaseTableEntity(String tableName) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        this.tableName = tableName;
        this.mFields$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 340));
        this.mFieldsIgnored$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(LivePhotoEditExperiments.DEFAULT));
    }
}
