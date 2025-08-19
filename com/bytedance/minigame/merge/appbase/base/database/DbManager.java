package com.bytedance.minigame.merge.appbase.base.database;

import android.app.Application;
import android.database.SQLException;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.minigame.merge.appbase.base.database.recentapps.RecentAppsDao;
import com.bytedance.minigame.merge.appbase.base.database.recentapps.RecentAppsDbOpenHelper;
import com.bytedance.minigame.merge.appbase.base.database.usagerecord.UsageRecordDao;
import com.bytedance.minigame.merge.appbase.base.database.usagerecord.UsageRecordDbOpenHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DbManager {
    public static final Companion Companion = new Companion();
    public final RecentAppsDao recentAppsDao;
    public final UsageRecordDao usageRecordDao;

    public static final DbManager getInstance() {
        return Companion.getInstance();
    }

    public static final class Holder {
        public static final Holder INSTANCE = new Holder();
        public static final DbManager mInstance = new DbManager();

        public final DbManager getMInstance() {
            return mInstance;
        }
    }

    public final RecentAppsDao getRecentAppsDao() {
        return this.recentAppsDao;
    }

    public final UsageRecordDao getUsageRecordDao() {
        return this.usageRecordDao;
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final DbManager getInstance() {
            return Holder.INSTANCE.getMInstance();
        }
    }

    public DbManager() throws SQLException {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        UsageRecordDao usageRecordDao = new UsageRecordDao(new UsageRecordDbOpenHelper(application));
        this.usageRecordDao = usageRecordDao;
        usageRecordDao.deleteExpiredUsageRecordInfos();
        this.recentAppsDao = new RecentAppsDao(new RecentAppsDbOpenHelper(application));
    }
}
