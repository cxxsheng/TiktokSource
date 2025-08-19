package com.bytedance.im.core.internal.db.schema;

import X.InterfaceC20443014sD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseDbSchemaProvider extends MultiInstanceBaseObject implements InterfaceC20443014sD {

    public static final class Companion {
    }

    public abstract ISQLiteDatabase getDatabase();

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDbSchemaProvider(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final Map<String, ColumnSchema> g3(String str) {
        ISQLiteDatabase database = getDatabase();
        if (database == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PRAGMA table_info(");
            sb.append(str);
            sb.append(')');
            ICursor iCursor = null;
            ICursor iCursorRawQuery = database.rawQuery(StringBuilderCache.release(sb), null);
            if (iCursorRawQuery != null) {
                int columnIndex = iCursorRawQuery.getColumnIndex("name");
                int columnIndex2 = iCursorRawQuery.getColumnIndex("type");
                while (iCursorRawQuery.moveToNext()) {
                    String string = iCursorRawQuery.getString(columnIndex);
                    String str2 = "";
                    if (string == null) {
                        string = "";
                    }
                    String string2 = iCursorRawQuery.getString(columnIndex2);
                    if (string2 != null) {
                        str2 = string2;
                    }
                    linkedHashMap.put(string, new ColumnSchema(string, str, str2));
                }
                iCursor = iCursorRawQuery;
            }
            if (iCursor != null) {
                try {
                    iCursor.close();
                    return linkedHashMap;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sc.bas36", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                    return linkedHashMap;
                }
            }
        } finally {
            return linkedHashMap;
        }
        return linkedHashMap;
    }
}
