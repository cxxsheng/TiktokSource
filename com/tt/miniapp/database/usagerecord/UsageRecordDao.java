package com.tt.miniapp.database.usagerecord;

import android.content.ContentValues;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.scene.Scene;
import com.tt.miniapp.database.base.BaseDao;

/* loaded from: classes4.dex */
public class UsageRecordDao extends BaseDao {
    public synchronized void deleteExpiredUsageRecordInfos() {
        beginTrans();
        this.db.execSQL(String.format("delete from %s where startTime<=?", "TB_USAGE_RECODR"), new Object[]{Long.valueOf(System.currentTimeMillis() - 172800000)});
        commit();
    }

    public UsageRecordDao(SQLiteOpenHelper sQLiteOpenHelper) {
        super(sQLiteOpenHelper);
    }

    public synchronized void insert(UsageRecordInfo usageRecordInfo) {
        beginTrans();
        ContentValues contentValues = new ContentValues();
        if (usageRecordInfo != null) {
            contentValues.put("appID", usageRecordInfo.appID);
            contentValues.put("startTime", usageRecordInfo.startTime);
            contentValues.put("duration", usageRecordInfo.duration);
            contentValues.put(Scene.SCENE_SERVICE, usageRecordInfo.scene);
            contentValues.put("subScene", usageRecordInfo.subScene);
        }
        this.db.insert("TB_USAGE_RECODR", null, contentValues);
        commit();
    }
}
