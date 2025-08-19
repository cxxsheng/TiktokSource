package com.bytedance.imc.resource.db;

import O.O;
import X.C19919812q1;
import X.C19919912q2;
import X.C19920112q4;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.imc.resource.impl.IMCResourceManager;
import com.bytedance.imc.resource.model.AdjustType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class IMCResourceDataBaseHelper {
    public static final SQLiteDatabase LIZ;

    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(119283376);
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

    public static void LIZLLL() {
        SQLiteDatabase sQLiteDatabase = LIZ;
        if (sQLiteDatabase != null) {
            LIZJ(sQLiteDatabase, new ALambdaS871S0100000_40(sQLiteDatabase, 51));
        }
    }

    static {
        Object objCreateFailure;
        Application application = IMCResourceManager.LIZ;
        if (application != null) {
            try {
                final Context baseContext = application.getBaseContext();
                Intrinsics.checkNotNullExpressionValue(baseContext, "it.baseContext");
                SQLiteOpenHelper sQLiteOpenHelper = new SQLiteOpenHelper(baseContext) { // from class: X.0UtR
                    public final String a;

                    @Override // android.database.sqlite.SQLiteOpenHelper
                    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.execSQL(this.a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(baseContext, "Content.db", (SQLiteDatabase.CursorFactory) null, 2);
                        Intrinsics.checkNotNullParameter(baseContext, "context");
                        this.a = "create table DynamicResource (resourceId String unique,adjustType int,adjustNum int,assetIdList text,currentAssetIndexList text,currentAdjustIdList text,dynamicReset int,lastClearTime long)";
                    }

                    @Override // android.database.sqlite.SQLiteOpenHelper
                    public final void onUpgrade(SQLiteDatabase db, int i, int i2) throws SQLException {
                        Intrinsics.checkNotNullParameter(db, "db");
                        if (i == 1) {
                            db.execSQL("ALTER TABLE DynamicResource ADD COLUMN currentAdjustIdList text");
                            db.execSQL("ALTER TABLE DynamicResource ADD COLUMN dynamicReset int");
                            db.execSQL("ALTER TABLE DynamicResource ADD COLUMN lastClearTime long");
                        }
                    }
                };
                sQLiteOpenHelper.setWriteAheadLoggingEnabled(false);
                LIZ = sQLiteOpenHelper.getWritableDatabase();
                objCreateFailure = Unit.INSTANCE;
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.imc.res2.db.IMCResourceDataBaseHelper", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DataBase init error, msg = ");
                sb.append(thM1869exceptionOrNullimpl.getLocalizedMessage());
                C19920112q4.LIZ(StringBuilderCache.release(sb));
            }
            kotlin.Result.m1865boximpl(objCreateFailure);
        }
    }

    public static void LJ(Collection dynamicResourceList) {
        Intrinsics.checkNotNullParameter(dynamicResourceList, "dynamicResourceList");
        SQLiteDatabase sQLiteDatabase = LIZ;
        if (sQLiteDatabase != null) {
            LIZJ(sQLiteDatabase, new ALambdaS565S0200000_40(sQLiteDatabase, dynamicResourceList, 6));
        }
    }

    public static C19919812q1 LIZIZ(Cursor cursor) throws Exception {
        boolean z;
        String resourceId = cursor.getString(LIZ(cursor, "resourceId"));
        AdjustType adjustTypeLIZ = C19919912q2.LIZ(cursor.getInt(LIZ(cursor, "adjustType")));
        int i = cursor.getInt(LIZ(cursor, "adjustNum"));
        String assetIdListString = cursor.getString(LIZ(cursor, "assetIdList"));
        List<String> arrayList = new ArrayList<>();
        Intrinsics.checkNotNullExpressionValue(assetIdListString, "assetIdListString");
        if (assetIdListString.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) assetIdListString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        }
        String currentAssetIndexListString = cursor.getString(LIZ(cursor, "currentAssetIndexList"));
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        try {
            Intrinsics.checkNotNullExpressionValue(currentAssetIndexListString, "currentAssetIndexListString");
            if (currentAssetIndexListString.length() > 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) currentAssetIndexListString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                listEmptyList = arrayList2;
            }
            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.imc.res2.db.IMCResourceDataBaseHelper", "cursor2DynamicResource", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String adjustIdListString = cursor.getString(LIZ(cursor, "currentAdjustIdList"));
        List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        if (assetIdListString.length() > 0) {
            Intrinsics.checkNotNullExpressionValue(adjustIdListString, "adjustIdListString");
            listEmptyList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) adjustIdListString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        }
        int i2 = cursor.getInt(LIZ(cursor, "dynamicReset"));
        long j = cursor.getLong(LIZ(cursor, "lastClearTime"));
        C19919812q1 c19919812q1 = new C19919812q1();
        Intrinsics.checkNotNullExpressionValue(resourceId, "resourceId");
        c19919812q1.LIZ = resourceId;
        Intrinsics.checkNotNullParameter(adjustTypeLIZ, "<set-?>");
        c19919812q1.LIZJ = adjustTypeLIZ;
        c19919812q1.LIZLLL = i;
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        c19919812q1.LJFF = arrayList;
        List<Integer> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
        Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
        c19919812q1.LJ = mutableList;
        List<String> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList2);
        Intrinsics.checkNotNullParameter(mutableList2, "<set-?>");
        c19919812q1.LJI = mutableList2;
        c19919812q1.LJII = i2;
        c19919812q1.LJIIIIZZ = j;
        return c19919812q1;
    }

    public static void LIZJ(SQLiteDatabase sQLiteDatabase, Function0 function0) {
        sQLiteDatabase.beginTransactionNonExclusive();
        try {
            try {
                function0.invoke();
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.imc.res2.db.IMCResourceDataBaseHelper", "doInTransaction", "java/lang/Exception", ProfileManager.VERSION);
                String msg = O.C("数据库异常: ", e.getMessage());
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }
}
