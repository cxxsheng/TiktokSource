package com.bytedance.creationkit.domainservice.cache;

import X.C1877210yqC;
import X.InterfaceC1875700ynl;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ttve.model.VEMomentsBimResult;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class AppDatabase_Impl extends AppDatabase {
    public volatile C1877210yqC LIZIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC1875700ynl.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yqC] */
    @Override // com.bytedance.creationkit.domainservice.cache.AppDatabase
    public final InterfaceC1875700ynl LIZJ() {
        C1877210yqC c1877210yqC;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC1875700ynl(this) { // from class: X.0yqC
                    public final RoomDatabase LIZ;
                    public final C1876870ype LIZIZ;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v58 */
                    /* JADX WARN: Type inference failed for: r0v59 */
                    /* JADX WARN: Type inference failed for: r0v60, types: [float[]] */
                    /* JADX WARN: Type inference failed for: r0v74, types: [float[]] */
                    /* JADX WARN: Type inference failed for: r0v75 */
                    /* JADX WARN: Type inference failed for: r15v21, types: [java.nio.Buffer, java.nio.FloatBuffer] */
                    @Override // X.InterfaceC1875700ynl
                    public final List<FeatureInfo> getAll() throws Throwable {
                        String string;
                        String string2;
                        boolean z;
                        String string3;
                        String string4;
                        String string5;
                        String string6;
                        ?? r0;
                        byte[] blob;
                        String string7;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM FeatureInfo", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "assetId");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "localPath");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "faceVerifyFeatures");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reFrameInfos");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isPorn");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isLeader");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "momentTags");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "faceFeatures");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalScoreInfo");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "scoreInfos");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "similarityFeature");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "c3Feature");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "similarityId");
                            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "peopleIds");
                            try {
                                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "takenTime");
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    FeatureInfo featureInfo = new FeatureInfo();
                                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                                        featureInfo.assetId = null;
                                    } else {
                                        featureInfo.assetId = cursorQuery.getString(columnIndexOrThrow);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                        featureInfo.localPath = null;
                                    } else {
                                        featureInfo.localPath = cursorQuery.getString(columnIndexOrThrow2);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                        string = null;
                                    } else {
                                        string = cursorQuery.getString(columnIndexOrThrow3);
                                    }
                                    Gson gson = C1291050jam.LIZ;
                                    featureInfo.faceVerifyFeatures = (float[][]) GsonProtectorUtils.fromJson(gson, string, float[][].class);
                                    if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                        string2 = null;
                                    } else {
                                        string2 = cursorQuery.getString(columnIndexOrThrow4);
                                    }
                                    featureInfo.reFrameInfos = (VEMomentsBimResult.ReframeInfo[]) GsonProtectorUtils.fromJson(gson, string2, VEMomentsBimResult.ReframeInfo[].class);
                                    boolean z2 = true;
                                    if (cursorQuery.getInt(columnIndexOrThrow5) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    featureInfo.isPorn = z;
                                    if (cursorQuery.getInt(columnIndexOrThrow6) == 0) {
                                        z2 = false;
                                    }
                                    featureInfo.isLeader = z2;
                                    if (cursorQuery.isNull(columnIndexOrThrow7)) {
                                        string3 = null;
                                    } else {
                                        string3 = cursorQuery.getString(columnIndexOrThrow7);
                                    }
                                    featureInfo.momentTags = (VEMomentsBimResult.MomentTag[]) GsonProtectorUtils.fromJson(gson, string3, VEMomentsBimResult.MomentTag[].class);
                                    if (cursorQuery.isNull(columnIndexOrThrow8)) {
                                        string4 = null;
                                    } else {
                                        string4 = cursorQuery.getString(columnIndexOrThrow8);
                                    }
                                    featureInfo.faceFeatures = (VEMomentsBimResult.FaceFeature[]) GsonProtectorUtils.fromJson(gson, string4, VEMomentsBimResult.FaceFeature[].class);
                                    if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                        string5 = null;
                                    } else {
                                        string5 = cursorQuery.getString(columnIndexOrThrow9);
                                    }
                                    featureInfo.totalScoreInfo = (VEMomentsBimResult.ScoreInfo) GsonProtectorUtils.fromJson(gson, string5, VEMomentsBimResult.ScoreInfo.class);
                                    if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                        string6 = null;
                                    } else {
                                        string6 = cursorQuery.getString(columnIndexOrThrow10);
                                    }
                                    featureInfo.scoreInfos = (VEMomentsBimResult.ScoreInfo[]) GsonProtectorUtils.fromJson(gson, string6, VEMomentsBimResult.ScoreInfo[].class);
                                    if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                        r0 = 0;
                                        featureInfo.similarityFeature = null;
                                    } else {
                                        r0 = 0;
                                        featureInfo.similarityFeature = cursorQuery.getBlob(columnIndexOrThrow11);
                                    }
                                    if (!cursorQuery.isNull(columnIndexOrThrow12)) {
                                        blob = cursorQuery.getBlob(columnIndexOrThrow12);
                                    } else {
                                        blob = r0;
                                    }
                                    if (blob != null) {
                                        ?? AsFloatBuffer = ByteBuffer.wrap(blob).asFloatBuffer();
                                        r0 = new float[AsFloatBuffer.limit()];
                                        AsFloatBuffer.get(r0);
                                    }
                                    featureInfo.c3Feature = r0;
                                    featureInfo.similarityId = cursorQuery.getInt(columnIndexOrThrow13);
                                    if (cursorQuery.isNull(columnIndexOrThrow14)) {
                                        string7 = null;
                                    } else {
                                        string7 = cursorQuery.getString(columnIndexOrThrow14);
                                    }
                                    featureInfo.peopleIds = (List) GsonProtectorUtils.fromJson(gson, string7, new TypeToken<List<Integer>>() { // from class: X.089c
                                    }.getType());
                                    featureInfo.takenTime = cursorQuery.getLong(columnIndexOrThrow15);
                                    arrayList.add(featureInfo);
                                }
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                return arrayList;
                            } catch (Throwable th) {
                                th = th;
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ype] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<FeatureInfo>(this) { // from class: X.0ype
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `FeatureInfo` (`assetId`,`localPath`,`faceVerifyFeatures`,`reFrameInfos`,`isPorn`,`isLeader`,`momentTags`,`faceFeatures`,`totalScoreInfo`,`scoreInfos`,`similarityFeature`,`c3Feature`,`similarityId`,`peopleIds`,`takenTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, FeatureInfo featureInfo) {
                                byte[] bArr;
                                FeatureInfo featureInfo2 = featureInfo;
                                String str = featureInfo2.assetId;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = featureInfo2.localPath;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                float[][] fArr = featureInfo2.faceVerifyFeatures;
                                Gson gson = C1291050jam.LIZ;
                                String json = GsonProtectorUtils.toJson(gson, fArr);
                                if (json == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, json);
                                }
                                String json2 = GsonProtectorUtils.toJson(gson, featureInfo2.reFrameInfos);
                                if (json2 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, json2);
                                }
                                supportSQLiteStatement.bindLong(5, featureInfo2.isPorn ? 1L : 0L);
                                supportSQLiteStatement.bindLong(6, featureInfo2.isLeader ? 1L : 0L);
                                String json3 = GsonProtectorUtils.toJson(gson, featureInfo2.momentTags);
                                if (json3 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, json3);
                                }
                                String json4 = GsonProtectorUtils.toJson(gson, featureInfo2.faceFeatures);
                                if (json4 == null) {
                                    supportSQLiteStatement.bindNull(8);
                                } else {
                                    supportSQLiteStatement.bindString(8, json4);
                                }
                                String json5 = GsonProtectorUtils.toJson(gson, featureInfo2.totalScoreInfo);
                                if (json5 == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, json5);
                                }
                                String json6 = GsonProtectorUtils.toJson(gson, featureInfo2.scoreInfos);
                                if (json6 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, json6);
                                }
                                byte[] bArr2 = featureInfo2.similarityFeature;
                                if (bArr2 == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindBlob(11, bArr2);
                                }
                                float[] fArr2 = featureInfo2.c3Feature;
                                if (fArr2 == null) {
                                    bArr = null;
                                } else {
                                    bArr = new byte[fArr2.length * 4];
                                    ByteBuffer.wrap(bArr).asFloatBuffer().put(fArr2);
                                }
                                if (bArr == null) {
                                    supportSQLiteStatement.bindNull(12);
                                } else {
                                    supportSQLiteStatement.bindBlob(12, bArr);
                                }
                                supportSQLiteStatement.bindLong(13, featureInfo2.similarityId);
                                String json7 = GsonProtectorUtils.toJson(gson, featureInfo2.peopleIds);
                                if (json7 == null) {
                                    supportSQLiteStatement.bindNull(14);
                                } else {
                                    supportSQLiteStatement.bindString(14, json7);
                                }
                                supportSQLiteStatement.bindLong(15, featureInfo2.takenTime);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<FeatureInfo>(this) { // from class: X.0yqE
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `FeatureInfo` WHERE `assetId` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, FeatureInfo featureInfo) {
                                String str = featureInfo.assetId;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0yqG
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM FeatureInfo";
                            }
                        };
                    }

                    @Override // X.InterfaceC1875700ynl
                    public final List<Long> LIZ(List<? extends FeatureInfo> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            List<Long> listInsertAndReturnIdsList = insertAndReturnIdsList(list);
                            this.LIZ.setTransactionSuccessful();
                            return listInsertAndReturnIdsList;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1877210yqC = this.LIZIZ;
        }
        return c1877210yqC;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "FeatureInfo");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `FeatureInfo`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public final List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0wTd
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(10000009);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `FeatureInfo` (`assetId` TEXT NOT NULL, `localPath` TEXT, `faceVerifyFeatures` TEXT, `reFrameInfos` TEXT, `isPorn` INTEGER NOT NULL, `isLeader` INTEGER NOT NULL, `momentTags` TEXT, `faceFeatures` TEXT, `totalScoreInfo` TEXT, `scoreInfos` TEXT, `similarityFeature` BLOB, `c3Feature` BLOB, `similarityId` INTEGER NOT NULL, `peopleIds` TEXT, `takenTime` INTEGER NOT NULL, PRIMARY KEY(`assetId`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '12a17955d5d586bc11d08c73c75fc414')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `FeatureInfo`");
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                this.LIZ.mDatabase = supportSQLiteDatabase;
                this.LIZ.internalInitInvalidationTracker(supportSQLiteDatabase);
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(15);
                map.put("assetId", new TableInfo.Column("assetId", "TEXT", true, 1, null, 1));
                map.put("localPath", new TableInfo.Column("localPath", "TEXT", false, 0, null, 1));
                map.put("faceVerifyFeatures", new TableInfo.Column("faceVerifyFeatures", "TEXT", false, 0, null, 1));
                map.put("reFrameInfos", new TableInfo.Column("reFrameInfos", "TEXT", false, 0, null, 1));
                map.put("isPorn", new TableInfo.Column("isPorn", "INTEGER", true, 0, null, 1));
                map.put("isLeader", new TableInfo.Column("isLeader", "INTEGER", true, 0, null, 1));
                map.put("momentTags", new TableInfo.Column("momentTags", "TEXT", false, 0, null, 1));
                map.put("faceFeatures", new TableInfo.Column("faceFeatures", "TEXT", false, 0, null, 1));
                map.put("totalScoreInfo", new TableInfo.Column("totalScoreInfo", "TEXT", false, 0, null, 1));
                map.put("scoreInfos", new TableInfo.Column("scoreInfos", "TEXT", false, 0, null, 1));
                map.put("similarityFeature", new TableInfo.Column("similarityFeature", "BLOB", false, 0, null, 1));
                map.put("c3Feature", new TableInfo.Column("c3Feature", "BLOB", false, 0, null, 1));
                map.put("similarityId", new TableInfo.Column("similarityId", "INTEGER", true, 0, null, 1));
                map.put("peopleIds", new TableInfo.Column("peopleIds", "TEXT", false, 0, null, 1));
                map.put("takenTime", new TableInfo.Column("takenTime", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("FeatureInfo", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "FeatureInfo");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FeatureInfo(com.bytedance.creationkit.domainservice.model.FeatureInfo).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "12a17955d5d586bc11d08c73c75fc414", "a2bb8338363c1c532d2006bd94683949");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
