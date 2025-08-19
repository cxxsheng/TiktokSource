package com.bytedance.user.engagement.hw.search.donate.service.impl;

import X.C453070Hiw;
import X.C463080Hz5;
import X.C463110Hz8;
import X.C463420Hzd;
import X.C463510Hzm;
import X.C463520Hzn;
import X.C463580Hzt;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.hw.search.BdIndexData;
import com.bytedance.user.engagement.hw.search.DonationBatch;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class HwSearchDonationHistoryServiceImpl {
    public static final HwSearchDonationHistoryServiceImpl LIZ = new HwSearchDonationHistoryServiceImpl();
    public static final int LIZIZ = LIZLLL().LIZIZ();
    public static final String[] LIZJ = {"unique_identifier"};
    public static final C463510Hzm LIZLLL;
    public static int LJ;
    public static int LJFF;

    public static C453070Hiw LIZLLL() {
        return SettingsServiceImpl.LIZ.LIZIZ().LJJLIIIJILLIZJL();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Hzm] */
    static {
        final Context contextLIZIZ = C463110Hz8.LIZIZ();
        LIZLLL = new SQLiteOpenHelper(contextLIZIZ) { // from class: X.0Hzm
            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase db) throws SQLException {
                Intrinsics.checkNotNullParameter(db, "db");
                try {
                    db.execSQL("CREATE TABLE hw_search_donation_history ( unique_identifier  VARCHAR PRIMARY KEY, expiration_date VARCHAR)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.us.eng1.hw.sea.don.se.im.HwSearchDonationHistoryServiceImpl$OpenHelper", "oc", "java/lang/Exception", ProfileManager.VERSION);
                    C463080Hz5.LIZIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("create db exception:", e));
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onUpgrade(SQLiteDatabase db, int i, int i2) {
                Intrinsics.checkNotNullParameter(db, "db");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpgrade db,oldVersion:");
                sb.append(i);
                sb.append(",newVersion:");
                sb.append(i2);
                C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", StringBuilderCache.release(sb));
            }
        };
    }

    public final long LIZJ() {
        long jQueryNumEntries;
        SQLiteDatabase sQLiteDatabaseLJ = LJ();
        try {
            jQueryNumEntries = DatabaseUtils.queryNumEntries(sQLiteDatabaseLJ, "hw_search_donation_history");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.hw.sea.don.se.im.hws", "gcur1tab1cnt", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[getCurTableCnt]exception:", th.getLocalizedMessage()));
            jQueryNumEntries = -1;
        }
        LIZ(sQLiteDatabaseLJ);
        return jQueryNumEntries;
    }

    public final synchronized SQLiteDatabase LJ() {
        SQLiteDatabase writableDatabase;
        int i = LJ + 1;
        LJ = i;
        C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("onDbOpen,openCnt:", Integer.valueOf(i)));
        writableDatabase = LIZLLL.getWritableDatabase();
        Intrinsics.checkNotNullExpressionValue(writableDatabase, "mOpenHelper.writableDatabase");
        return writableDatabase;
    }

    public final synchronized void LIZ(SQLiteDatabase sQLiteDatabase) {
        int i = LJ - 1;
        LJ = i;
        if (i == 0) {
            C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", "onDbClose,openCnt is 0,close db now");
            sQLiteDatabase.close();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDbClose,openCnt is ");
            sb.append(LJ);
            sb.append(",not close now");
            C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, java.lang.String] */
    public final void LIZIZ(final SQLiteDatabase sQLiteDatabase, final long j) throws JSONException {
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "success";
        final JSONObject jSONObject = new JSONObject();
        try {
            String str = new SimpleDateFormat("yyyy.MM.dd", Locale.getDefault()).format(new Date());
            Intrinsics.checkNotNullExpressionValue(str, "smFormat.format(currentDate)");
            Cursor cursorQuery = sQLiteDatabase.query("hw_search_donation_history", LIZJ, "expiration_date <= ?", new String[]{str}, null, null, null, String.valueOf(LIZIZ));
            ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            while (cursorQuery.moveToNext()) {
                String id = cursorQuery.getString(0);
                Intrinsics.checkNotNullExpressionValue(id, "id");
                arrayList2.add(id);
                BdIndexData.Builder builder = new BdIndexData.Builder();
                builder.unique_identifier = id;
                BdIndexData bdIndexDataBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(bdIndexDataBuild, "bdIndexDataBuilder.build()");
                arrayList.add(bdIndexDataBuild);
            }
            cursorQuery.close();
            C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteExpiredIndexDataInternal]start delete cur batch,size is:", Integer.valueOf(arrayList.size())));
            try {
                if (arrayList.size() > 0) {
                    DonationBatch.Builder builder2 = new DonationBatch.Builder();
                    builder2.delete = arrayList;
                    final DonationBatch donationBatch = builder2.build();
                    try {
                        HwFusionSearchServiceImpl hwFusionSearchServiceImpl = HwFusionSearchServiceImpl.LIZ;
                        Intrinsics.checkNotNullExpressionValue(donationBatch, "donationBatch");
                        hwFusionSearchServiceImpl.LIZIZ(donationBatch, "expiration_delete", new Function1<C463520Hzn, Unit>() { // from class: com.bytedance.user.engagement.hw.search.donate.service.impl.HwSearchDonationHistoryServiceImpl$deleteExpiredIndexDataInternal$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C463520Hzn c463520Hzn) throws JSONException {
                                C463520Hzn batchDonationResult = c463520Hzn;
                                Intrinsics.checkNotNullParameter(batchDonationResult, "batchDonationResult");
                                C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteExpiredIndexDataInternal]delete cur batch result:", batchDonationResult));
                                if (batchDonationResult.LIZ) {
                                    DonationBatch donationBatch2 = donationBatch;
                                    Intrinsics.checkNotNullExpressionValue(donationBatch2, "donationBatch");
                                    float fLJFF = C463580Hzt.LJFF(donationBatch2);
                                    float f = 0.0f;
                                    if (fLJFF > 0.0f) {
                                        f = batchDonationResult.LJFF / fLJFF;
                                    }
                                    HwSearchDonationHistoryServiceImpl hwSearchDonationHistoryServiceImpl = HwSearchDonationHistoryServiceImpl.LIZ;
                                    float fLIZLLL = HwSearchDonationHistoryServiceImpl.LIZLLL().LIZLLL();
                                    if (f <= fLIZLLL) {
                                        try {
                                            sQLiteDatabase.beginTransaction();
                                            Iterator<String> it = arrayList2.iterator();
                                            while (it.hasNext()) {
                                                sQLiteDatabase.delete("hw_search_donation_history", "unique_identifier = ? ", new String[]{it.next()});
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                CatcherTrace.reportThrowable(th, "c.b.us.eng1.hw.sea.don.se.im.HwSearchDonationHistoryServiceImpl$deleteExpiredIndexDataInternal$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                                C463080Hz5.LIZIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteExpiredIndexDataInternal]error:", th.getLocalizedMessage()));
                                                if (sQLiteDatabase.isOpen()) {
                                                }
                                            } finally {
                                                if (sQLiteDatabase.isOpen()) {
                                                    sQLiteDatabase.setTransactionSuccessful();
                                                    sQLiteDatabase.endTransaction();
                                                }
                                            }
                                        }
                                        HwSearchDonationHistoryServiceImpl hwSearchDonationHistoryServiceImpl2 = HwSearchDonationHistoryServiceImpl.LIZ;
                                        HwSearchDonationHistoryServiceImpl.LJFF += arrayList2.size();
                                        int size = arrayList2.size();
                                        int i = HwSearchDonationHistoryServiceImpl.LIZIZ;
                                        if (size == i) {
                                            C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteAllExpirationIndexData]cur idList size=BATCH_SIZE,start next batch delete,BATCH_SIZE:", Integer.valueOf(i)));
                                            hwSearchDonationHistoryServiceImpl2.LIZIZ(sQLiteDatabase, j);
                                            return Unit.INSTANCE;
                                        }
                                        C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", "[deleteAllExpirationIndexData]success delete all expire data");
                                    } else {
                                        intRef.element = 2;
                                        objectRef.element = "failure rate too high";
                                        jSONObject.put("failure_threshold", Float.valueOf(fLIZLLL));
                                        jSONObject.put("cur_failure_rate", Float.valueOf(f));
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("[deleteAllExpirationIndexData]interrupt delete expire data because failure rate too high,failureRateThreshold:");
                                        sb.append(fLIZLLL);
                                        sb.append(",failureRate:");
                                        sb.append(f);
                                        C463080Hz5.LJ("HwSearchDonationHistoryServiceImpl", StringBuilderCache.release(sb));
                                    }
                                } else {
                                    intRef.element = 1;
                                    objectRef.element = "batchDonationResult.result is false";
                                    C463080Hz5.LJ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteAllExpirationIndexData]interrupt delete expire data because ", "batchDonationResult.result is false"));
                                }
                                HwSearchDonationHistoryServiceImpl hwSearchDonationHistoryServiceImpl3 = HwSearchDonationHistoryServiceImpl.LIZ;
                                hwSearchDonationHistoryServiceImpl3.LIZ(sQLiteDatabase);
                                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[deleteAllExpirationIndexData]finish delete all expire data,resultCode:");
                                sb2.append(intRef.element);
                                sb2.append(" msg:");
                                sb2.append(objectRef.element);
                                sb2.append(" time cost:");
                                sb2.append(jCurrentTimeMillis);
                                C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", StringBuilderCache.release(sb2));
                                jSONObject.put("delete_cnt", HwSearchDonationHistoryServiceImpl.LJFF);
                                C463420Hzd.a.LJJII(intRef.element, jCurrentTimeMillis, hwSearchDonationHistoryServiceImpl3.LIZJ(), objectRef.element, jSONObject);
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        th = th;
                        objectRef = objectRef;
                        objectRef = objectRef;
                        CatcherTrace.reportThrowable(th, "c.b.us.eng1.hw.sea.don.se.im.hws", "delexp1inddint1", "java/lang/Throwable", ProfileManager.VERSION);
                        C463080Hz5.LIZIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteAllExpirationIndexData]error when deleteAllExpirationIndexData:", th.getLocalizedMessage()));
                        intRef.element = 3;
                        objectRef.element = Intrinsics.stringPlus("exception:", th.getLocalizedMessage());
                        long jCurrentTimeMillis = System.currentTimeMillis() - j;
                        C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteAllExpirationIndexData]finish delete all expire data because exception,time cost:", Long.valueOf(jCurrentTimeMillis)));
                        C463420Hzd.a.LJJII(intRef.element, jCurrentTimeMillis, LIZJ(), (String) objectRef.element, jSONObject);
                    }
                }
                objectRef = objectRef;
                LIZ(sQLiteDatabase);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                jSONObject.put("delete_cnt", LJFF);
                C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteAllExpirationIndexData]finish delete all expire data because bdIndexDataList.size is 0,time cost:", Long.valueOf(jCurrentTimeMillis2)));
                try {
                    C463420Hzd.a.LJJII(intRef.element, jCurrentTimeMillis2, LIZJ(), (String) objectRef.element, jSONObject);
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.b.us.eng1.hw.sea.don.se.im.hws", "delexp1inddint1", "java/lang/Throwable", ProfileManager.VERSION);
                    C463080Hz5.LIZIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteAllExpirationIndexData]error when deleteAllExpirationIndexData:", th.getLocalizedMessage()));
                    intRef.element = 3;
                    objectRef.element = Intrinsics.stringPlus("exception:", th.getLocalizedMessage());
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - j;
                    C463080Hz5.LIZ("HwSearchDonationHistoryServiceImpl", Intrinsics.stringPlus("[deleteAllExpirationIndexData]finish delete all expire data because exception,time cost:", Long.valueOf(jCurrentTimeMillis3)));
                    C463420Hzd.a.LJJII(intRef.element, jCurrentTimeMillis3, LIZJ(), (String) objectRef.element, jSONObject);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
