package com.ss.android.common.applog;

import O.O;
import X.C0IBZ;
import X.C20469114wQ;
import X.C21650819hX;
import X.C21652119hk;
import X.C21654919iC;
import X.C21655419iH;
import X.C21655619iJ;
import X.C21655719iK;
import X.C21656219iP;
import X.C21656819iV;
import X.C21657119iY;
import X.C21657219iZ;
import X.C21657319ia;
import X.InterfaceC21657519ic;
import X.InterfaceC21657619id;
import X.InterfaceC21657719ie;
import X.RunnableC21655519iI;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteFullException;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class DBHelper {
    public static volatile String DB_NAME = "ss_app_log.db";
    public static final String EventInsertCols;
    public static volatile int MAX_EVENT_PER_REQUEST = 200;
    public static volatile int MAX_EVENT_PER_TERMINATE_REQUEST = 200;
    public static volatile int MAX_LOG_PER_REQUEST = 100;
    public static final String MiscInsertCols;
    public static boolean closeSynchronous = false;
    public static volatile boolean enableCacheOpt = false;
    public static volatile boolean fixBatchSessionTransaction = false;
    public static volatile Set<String> immediatelyEventSet = null;
    public static DBHelper mInstance = null;
    public static boolean mLaunchRepeatable = false;
    public static final Object mLock;
    public static boolean mTerminateRepeatable = false;
    public static int maxCacheEventSize = -1;
    public static int maxMiscLogCacheSize = -1;
    public static long mmapSize = 0;
    public static volatile C0IBZ<String> onLaunchRepeatPackCallback = null;
    public static volatile C0IBZ<String> onTerminateRepeatPackCallback = null;
    public static volatile int sDatabaseErrorHandler = 0;
    public static int sDiskFullCount = 0;
    public static InterfaceC21657519ic sEventCacheListener = null;
    public static boolean useTransactionInsert = false;
    public static boolean useTransactionInsertMiscLog = false;
    public static volatile boolean useWcdb = false;
    public static long walCleanTime = -1;
    public final Context mContext;
    public InterfaceC21657719ie mDb;
    public static final String[] ALL_TABLE = {"event", "page", "session", "misc_log", "succ_rate", "queue", "forward"};
    public static final String[] PAGE_COLS = {"_id", "name", "duration", "session_id"};
    public static final String[] QUEUE_COLS = {"_id", "value", "is_crash", "timestamp", "retry_count", "retry_time", "log_type", "priority", "forward"};
    public static final String[] SESSION_COLS = {"_id", "value", "timestamp", "duration", "non_page", Constants.EXTRA_KEY_APP_VERSION, "version_code", "pausetime", "launch_sent", "event_index"};
    public static final String[] EVENT_COLS = {"_id", "category", "tag", "label", "value", "ext_value", "ext_json", "user_id", "timestamp", "session_id", "event_index", "user_type", "user_is_login", "user_is_auth", "uid", "priority", "monitor_id", "event_stained", "page_info"};
    public static final String[] MISC_LOG_COLS = {"_id", "log_type", "value", "session_id", "monitor_id", "event_stained"};
    public static final String[] QUERY_FORWARD_COLS = {"_id", "tag", "size", "ext_json"};
    public static final String[] MON_LOG_COLS = {"_id", "log_type", "value"};
    public long lastCheckPointTime = -1;
    public ArrayList<LogEvent> insertEventCache = new ArrayList<>();
    public ArrayList<C21655419iH> miscLogItemCache = new ArrayList<>();
    public final Set<Long> mSendTimelyLaunchSet = new HashSet();
    public final Set<Long> mSendTimelySuccessLaunchSet = new HashSet();
    public int piledUpEventCount = 0;
    public int piledUpLaunchCount = 0;
    public int piledUpTerminateCount = 0;
    public int piledUpPackCount = 0;
    public int piledUpDbSizeInKb = 0;
    public boolean hasHandleSessionLaunchCache = false;
    public boolean hasHandleSessionTerminateCache = false;

    public static int com_ss_android_common_applog_DBHelper_168331520_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(168331520);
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

    public int getPiledUpDbSizeInKb() {
        return this.piledUpDbSizeInKb;
    }

    public int getPiledUpEventCount() {
        return this.piledUpEventCount;
    }

    public int getPiledUpLaunchCount() {
        return this.piledUpLaunchCount;
    }

    public int getPiledUpPackCount() {
        return this.piledUpPackCount;
    }

    public int getPiledUpTerminateCount() {
        return this.piledUpTerminateCount;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:311:0x05ef
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized X.C21657019iX batchSession(X.C21650819hX r74, X.C21650819hX r75, org.json.JSONObject r76, boolean r77, long[] r78, java.lang.String[] r79, boolean r80, org.json.JSONObject r81, boolean r82, boolean r83) {
        /*
            Method dump skipped, instructions count: 2990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.batchSession(X.19hX, X.19hX, org.json.JSONObject, boolean, long[], java.lang.String[], boolean, org.json.JSONObject, boolean, boolean):X.19iX");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x038c A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03c9 A[Catch: Exception -> 0x04c4, all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #53 {Exception -> 0x04c4, blocks: (B:160:0x039a, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:178:0x03e8, B:169:0x03c9), top: B:553:0x039a }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03d4 A[Catch: Exception -> 0x04c4, all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #53 {Exception -> 0x04c4, blocks: (B:160:0x039a, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:178:0x03e8, B:169:0x03c9), top: B:553:0x039a }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03de A[Catch: Exception -> 0x04c4, all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #53 {Exception -> 0x04c4, blocks: (B:160:0x039a, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:178:0x03e8, B:169:0x03c9), top: B:553:0x039a }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03e8 A[Catch: Exception -> 0x04c4, all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #53 {Exception -> 0x04c4, blocks: (B:160:0x039a, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:178:0x03e8, B:169:0x03c9), top: B:553:0x039a }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03f4 A[Catch: Exception -> 0x04c4, all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #53 {Exception -> 0x04c4, blocks: (B:160:0x039a, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:178:0x03e8, B:169:0x03c9), top: B:553:0x039a }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0418 A[Catch: Exception -> 0x0429, all -> 0x08a8, OutOfMemoryError -> 0x08ab, TRY_ENTER, TRY_LEAVE, TryCatch #36 {Exception -> 0x0429, blocks: (B:186:0x0407, B:191:0x0418), top: B:537:0x0407 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0459 A[Catch: Exception -> 0x0462, all -> 0x08a8, OutOfMemoryError -> 0x08ab, TRY_LEAVE, TryCatch #9 {Exception -> 0x0462, blocks: (B:197:0x044a, B:199:0x0459), top: B:526:0x044a }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0498 A[Catch: Exception -> 0x04bb, all -> 0x08a8, OutOfMemoryError -> 0x08ab, TRY_ENTER, TryCatch #52 {Exception -> 0x04bb, blocks: (B:203:0x0477, B:208:0x0498), top: B:551:0x0477 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04c7 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TRY_ENTER, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04e4 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04f1 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04fe A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x050d A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x051a A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0524 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x052e A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x053a A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05f9 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TRY_ENTER, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0604 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0628 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TRY_ENTER, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0649 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TRY_ENTER, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x065d A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0665 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x06af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x06ba A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TRY_ENTER, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x06f5 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0705 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0714 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0730 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x076b A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0777 A[Catch: all -> 0x08a8, OutOfMemoryError -> 0x08ab, TryCatch #54 {OutOfMemoryError -> 0x08ab, all -> 0x08a8, blocks: (B:147:0x035e, B:148:0x0360, B:154:0x0380, B:156:0x038c, B:158:0x0392, B:160:0x039a, B:162:0x03aa, B:165:0x03b9, B:172:0x03d4, B:175:0x03de, B:182:0x03f4, B:183:0x03fb, B:185:0x0401, B:186:0x0407, B:277:0x05be, B:279:0x05da, B:189:0x0410, B:191:0x0418, B:194:0x042c, B:195:0x0441, B:197:0x044a, B:199:0x0459, B:202:0x0465, B:203:0x0477, B:205:0x048f, B:208:0x0498, B:210:0x049c, B:211:0x04a0, B:296:0x05f9, B:298:0x0604, B:300:0x060a, B:305:0x0628, B:307:0x062e, B:310:0x0649, B:312:0x0651, B:314:0x065d, B:315:0x0665, B:317:0x0670, B:319:0x0689, B:320:0x069c, B:330:0x06ba, B:332:0x06c4, B:334:0x06cc, B:336:0x06f5, B:337:0x06fb, B:339:0x0705, B:340:0x070e, B:342:0x0714, B:343:0x071b, B:345:0x0730, B:346:0x074a, B:348:0x076b, B:349:0x0777, B:377:0x0839, B:383:0x086d, B:384:0x087a, B:380:0x0849, B:392:0x08a5, B:275:0x05b5, B:216:0x04ae, B:178:0x03e8, B:169:0x03c9, B:229:0x04c7, B:231:0x04e4, B:234:0x04f1, B:237:0x04fe, B:244:0x051a, B:247:0x0524, B:254:0x053a, B:255:0x0543, B:257:0x0549, B:258:0x0554, B:260:0x0579, B:262:0x0588, B:264:0x0592, B:265:0x0597, B:267:0x059b, B:278:0x05d3, B:270:0x05a8, B:250:0x052e, B:241:0x050d, B:152:0x0367, B:153:0x037b), top: B:522:0x035e }] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x081f A[Catch: all -> 0x0829, OutOfMemoryError -> 0x082c, TRY_ENTER, TRY_LEAVE, TryCatch #53 {OutOfMemoryError -> 0x082c, all -> 0x0829, blocks: (B:352:0x0786, B:354:0x078a, B:356:0x0792, B:358:0x07c1, B:359:0x07ca, B:361:0x07d0, B:362:0x07d7, B:364:0x07ec, B:365:0x0806, B:368:0x081f), top: B:559:0x0786 }] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x09f2 A[Catch: all -> 0x0a39, OutOfMemoryError -> 0x0a3b, TRY_LEAVE, TryCatch #50 {OutOfMemoryError -> 0x0a3b, all -> 0x0a39, blocks: (B:402:0x08ce, B:404:0x08d8, B:406:0x08e2, B:408:0x08ec, B:410:0x08f6, B:465:0x0a31, B:412:0x0900, B:414:0x090a, B:416:0x0914, B:417:0x0925, B:419:0x092f, B:420:0x0940, B:422:0x094a, B:427:0x0977, B:429:0x098a, B:440:0x09c3, B:441:0x09d5, B:447:0x09df, B:448:0x09e6, B:449:0x09ee, B:451:0x09f2, B:432:0x099b, B:433:0x099f, B:435:0x09a5, B:436:0x09af, B:437:0x09b3, B:439:0x09b9, B:455:0x0a04, B:459:0x0a18, B:462:0x0a26), top: B:565:0x08ce }] */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0a31 A[Catch: all -> 0x0a39, OutOfMemoryError -> 0x0a3b, TRY_ENTER, TRY_LEAVE, TryCatch #50 {OutOfMemoryError -> 0x0a3b, all -> 0x0a39, blocks: (B:402:0x08ce, B:404:0x08d8, B:406:0x08e2, B:408:0x08ec, B:410:0x08f6, B:465:0x0a31, B:412:0x0900, B:414:0x090a, B:416:0x0914, B:417:0x0925, B:419:0x092f, B:420:0x0940, B:422:0x094a, B:427:0x0977, B:429:0x098a, B:440:0x09c3, B:441:0x09d5, B:447:0x09df, B:448:0x09e6, B:449:0x09ee, B:451:0x09f2, B:432:0x099b, B:433:0x099f, B:435:0x09a5, B:436:0x09af, B:437:0x09b3, B:439:0x09b9, B:455:0x0a04, B:459:0x0a18, B:462:0x0a26), top: B:565:0x08ce }] */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0a89 A[Catch: all -> 0x0ac2, TryCatch #13 {all -> 0x0ac2, blocks: (B:501:0x0a63, B:503:0x0a89, B:505:0x0a8f, B:508:0x0a95), top: B:528:0x0016, outer: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0900 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:526:0x044a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:532:0x048f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:535:0x049c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:539:0x04ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0786 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:565:0x08ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:603:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:605:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x021d A[Catch: all -> 0x023e, OutOfMemoryError -> 0x0244, TRY_ENTER, TryCatch #49 {OutOfMemoryError -> 0x0244, all -> 0x023e, blocks: (B:28:0x00e3, B:43:0x0129, B:45:0x0131, B:47:0x015f, B:48:0x0167, B:50:0x0171, B:51:0x017a, B:53:0x0180, B:54:0x0187, B:56:0x019f, B:57:0x01b7, B:66:0x021d, B:68:0x0223), top: B:567:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized X.C21657019iX batchSessionByLength(final X.C21650819hX r58, X.C21650819hX r59, org.json.JSONObject r60, boolean r61, long[] r62, java.lang.String[] r63, final boolean r64, org.json.JSONObject r65, boolean r66, boolean r67) {
        /*
            Method dump skipped, instructions count: 2766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.batchSessionByLength(X.19hX, X.19hX, org.json.JSONObject, boolean, long[], java.lang.String[], boolean, org.json.JSONObject, boolean, boolean):X.19iX");
    }

    public static void closeDB() {
        synchronized (mLock) {
            DBHelper dBHelper = mInstance;
            if (dBHelper != null) {
                dBHelper.closeDatabase();
            }
        }
    }

    private void recordDbSize() {
        File databasePath = this.mContext.getDatabasePath(DB_NAME);
        if (databasePath != null) {
            long length = databasePath.length() / 1024;
            int i = (int) length;
            if (length == i) {
                this.piledUpDbSizeInKb = i;
                return;
            }
            throw new ArithmeticException();
        }
    }

    private synchronized void closeDatabase() {
        try {
            InterfaceC21657719ie interfaceC21657719ie = this.mDb;
            if (interfaceC21657719ie != null && ((C21656819iV) interfaceC21657719ie).LJFF()) {
                ((C21656819iV) this.mDb).LIZ.close();
                this.mDb = null;
            }
        } finally {
        }
    }

    public static void onDiskFull() {
        List<InterfaceC21657619id> list = C21657219iZ.LIZ;
        int i = sDiskFullCount;
        sDiskFullCount = i + 1;
        if (list != null) {
            Iterator<InterfaceC21657619id> it = list.iterator();
            while (it.hasNext() && !it.next().LIZ(i)) {
            }
        }
    }

    private boolean tryIncreaseCursorWindowSize() {
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(null);
            if (i > 0) {
                if (i > 8388608) {
                    return true;
                }
                declaredField.setInt(null, i * 2);
                return false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "tryIncreaseCursorWindowSize", "java/lang/Throwable", ProfileManager.VERSION);
            C21657319ia.LIZ.LJIIJJI("tryIncreaseCursorWindowSize error", th, true);
            C21655719iK.LIZIZ("tryIncreaseCursorWindowSize", th);
        }
        return false;
    }

    public synchronized void clearAllEvents() {
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        if (interfaceC21657719ie != null && ((C21656819iV) interfaceC21657719ie).LJFF()) {
            for (String str : ALL_TABLE) {
                try {
                    ((C21656819iV) this.mDb).LIZIZ(str, null, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "clearAllEvents", "java/lang/Throwable", ProfileManager.VERSION);
                    C21657319ia.LIZ.LJIIJJI("clear all tables failed", th, true);
                }
            }
        }
    }

    public void walCheckpoint() {
        if (walCleanTime < 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastCheckPointTime < walCleanTime) {
            return;
        }
        this.lastCheckPointTime = jCurrentTimeMillis;
        Cursor cursorRawQuery = ((C21656819iV) this.mDb).LIZ.rawQuery("PRAGMA wal_checkpoint(2)", null);
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
    }

    public synchronized void cleanExpireLog() {
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        if (interfaceC21657719ie != null && ((C21656819iV) interfaceC21657719ie).LJFF()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("timestamp <= ? OR retry_count > ");
            sb.append(AppLog.sLogRetryMaxCount);
            String strRelease = StringBuilderCache.release(sb);
            String[] strArr = {String.valueOf(System.currentTimeMillis() - AppLog.sLogExpireTime)};
            Cursor cursorQuery = null;
            try {
            } finally {
                try {
                    try {
                        ((C21656819iV) this.mDb).LIZIZ("queue", strRelease, strArr);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.com.app1.dbh", "cleanExpireLog", "java/lang/Exception", ProfileManager.VERSION);
                        C21657319ia.LIZ.LJIIJJI("delete expire log error:", e, true);
                    }
                    return;
                } finally {
                }
            }
            if ((!C21657219iZ.LIZJ || C21657319ia.LIZ.a.LIZIZ) && (cursorQuery = ((C21656819iV) this.mDb).LIZ.query("queue", new String[]{"value"}, strRelease, strArr, null, null, null)) != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        monitorPackJsonCleanUp(new JSONObject(cursorQuery.getString(0)));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "cleanExpireLog", "java/lang/Throwable", ProfileManager.VERSION);
                        C21657319ia.LIZ.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                    }
                }
                ((C21656819iV) this.mDb).LIZIZ("queue", strRelease, strArr);
                return;
            }
            ((C21656819iV) this.mDb).LIZIZ("queue", strRelease, strArr);
            return;
        }
    }

    public void recordPiledUpEventCount() {
        int i;
        int i2;
        int i3;
        this.piledUpEventCount = 0;
        this.piledUpLaunchCount = 0;
        this.piledUpTerminateCount = 0;
        this.piledUpPackCount = 0;
        if (!C21657319ia.LIZ.a.LIZIZ) {
            return;
        }
        Cursor cursorRawQuery = null;
        try {
            Cursor cursorRawQuery2 = ((C21656819iV) this.mDb).LIZ.rawQuery("select count(1) from event", null);
            if (cursorRawQuery2 != null) {
                try {
                    if (cursorRawQuery2.moveToFirst() && (i = cursorRawQuery2.getInt(0)) > 0) {
                        this.piledUpEventCount += i;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursorRawQuery = cursorRawQuery2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "recordPiledUpEventCount", "java/lang/Throwable", ProfileManager.VERSION);
                        C20469114wQ c20469114wQ = C21657319ia.LIZ;
                        c20469114wQ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
                        c20469114wQ.LJIIJJI("recordPiledUpEventCount error", th, true);
                    } finally {
                        safeCloseCursor(cursorRawQuery);
                    }
                }
            }
            safeCloseCursor(cursorRawQuery2);
            cursorRawQuery2 = ((C21656819iV) this.mDb).LIZ.rawQuery("select count(1) from misc_log", null);
            if (cursorRawQuery2 != null && cursorRawQuery2.moveToFirst() && (i3 = cursorRawQuery2.getInt(0)) > 0) {
                this.piledUpEventCount += i3;
            }
            safeCloseCursor(cursorRawQuery2);
            cursorRawQuery = ((C21656819iV) this.mDb).LIZ.rawQuery("select count(1) from queue", null);
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst() && (i2 = cursorRawQuery.getInt(0)) > 0) {
                this.piledUpPackCount += i2;
            }
            safeCloseCursor(cursorRawQuery);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("tag");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("label");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("value");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("ext_value");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("ext_json");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("user_id");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("timestamp");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("session_id");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("event_index");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("user_type");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("user_is_login");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("user_is_auth");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("uid");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("priority");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("monitor_id");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("event_stained");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("page_info");
        EventInsertCols = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("log_type");
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append("value");
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append("session_id");
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append("monitor_id");
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append("event_stained");
        MiscInsertCols = StringBuilderCache.release(sb2);
        mLock = new Object();
        mLaunchRepeatable = true;
        mTerminateRepeatable = true;
        onLaunchRepeatPackCallback = null;
        onTerminateRepeatPackCallback = null;
    }

    public static void setFixBatchSessionTransaction(boolean z) {
        fixBatchSessionTransaction = z;
    }

    public static void setLaunchRepeatPackCallback(C0IBZ<String> c0ibz) {
        onLaunchRepeatPackCallback = c0ibz;
    }

    public static void setLaunchRepeatable(boolean z) {
        mLaunchRepeatable = z;
    }

    public static void setTerminateRepeatPackCallback(C0IBZ<String> c0ibz) {
        onTerminateRepeatPackCallback = c0ibz;
    }

    public static void setTerminateRepeatable(boolean z) {
        mTerminateRepeatable = z;
    }

    public static void setDBName(String str) {
        if (!StringUtils.isEmpty(str)) {
            DB_NAME = str;
        }
    }

    public synchronized long insertLog(String str) {
        return insertLog(str, -1, 0);
    }

    public static String blobBytesToString(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            if (bArr[bArr.length - 1] == 0) {
                return new String(bArr, 0, bArr.length - 1);
            }
            return new String(bArr);
        }
        return null;
    }

    public static DBHelper getInstance(Context context) {
        synchronized (mLock) {
            if (mInstance == null) {
                mInstance = new DBHelper(context.getApplicationContext());
            }
        }
        return mInstance;
    }

    public static void safeCloseCursor(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "safeCloseCursor", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private boolean canPackLaunch(String str) {
        if (mLaunchRepeatable || KevaSpAopHook.getSharedPreferences(this.mContext, "applog_session_launch", 0).getLong(str, 0L) <= 0) {
            return true;
        }
        if (onLaunchRepeatPackCallback != null) {
            onLaunchRepeatPackCallback.onCall(str);
        }
        return false;
    }

    private boolean canPackTerminate(String str) {
        if (mTerminateRepeatable || KevaSpAopHook.getSharedPreferences(this.mContext, "applog_session_terminate", 0).getLong(str, 0L) <= 0) {
            return true;
        }
        if (onTerminateRepeatPackCallback != null) {
            onTerminateRepeatPackCallback.onCall(str);
        }
        return false;
    }

    public synchronized boolean deleteEvent(long j) {
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        boolean z = false;
        if (interfaceC21657719ie == null || !((C21656819iV) interfaceC21657719ie).LJFF()) {
            return false;
        }
        if (((C21656819iV) this.mDb).LIZIZ("event", "_id = ?", new String[]{String.valueOf(j)}) > 0) {
            z = true;
        }
        return z;
    }

    public DBHelper(final Context context) {
        final boolean z = useWcdb;
        this.mDb = new C21656819iV(new C21657119iY(context, z) { // from class: X.19iS
            @Override // X.C21657119iY
            public final void LIZ(InterfaceC21657719ie interfaceC21657719ie) {
                try {
                    C21656819iV c21656819iV = (C21656819iV) interfaceC21657719ie;
                    c21656819iV.LIZLLL("CREATE TABLE IF NOT EXISTS session ( _id INTEGER PRIMARY KEY AUTOINCREMENT, value VARCHAR NOT NULL, timestamp INTEGER, duration INTEGER, non_page INTEGER, app_version VARCHAR, version_code INTEGER, pausetime INTEGER,launch_sent INTEGER NOT NULL DEFAULT 0, event_index INTEGER NOT NULL DEFAULT 0  )");
                    c21656819iV.LIZLLL("CREATE TABLE IF NOT EXISTS event ( _id INTEGER PRIMARY KEY AUTOINCREMENT, category VARCHAR, tag VARCHAR, label VARCHAR, value INTEGER, ext_value INTEGER, ext_json TEXT, user_id INTEGER, timestamp INTEGER, session_id INTEGER, event_index INTEGER NOT NULL DEFAULT 0, user_type INTEGER NOT NULL DEFAULT 0, user_is_login INTEGER NOT NULL DEFAULT 0, user_is_auth INTEGER NOT NULL DEFAULT 0, uid INTEGER NOT NULL DEFAULT 0,priority INTEGER NOT NULL DEFAULT -1, monitor_id INTEGER NOT NULL DEFAULT 0 , event_stained INTEGER NOT NULL DEFAULT 0 , page_info TEXT  )");
                    c21656819iV.LIZLLL("CREATE TABLE IF NOT EXISTS page ( _id INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR, duration INTEGER, session_id INTEGER )");
                    c21656819iV.LIZLLL("CREATE TABLE IF NOT EXISTS queue ( _id INTEGER PRIMARY KEY AUTOINCREMENT, value TEXT, is_crash INTEGER NOT NULL DEFAULT 0, log_type INTEGER NOT NULL DEFAULT 0, timestamp INTEGER, retry_count INTEGER, retry_time INTEGER, priority INTEGER, forward INTEGER )");
                    c21656819iV.LIZLLL("CREATE TABLE IF NOT EXISTS misc_log ( _id INTEGER PRIMARY KEY AUTOINCREMENT, log_type VARCHAR, value TEXT, session_id INTEGER, monitor_id INTEGER NOT NULL DEFAULT 0, event_stained INTEGER NOT NULL DEFAULT 0  )");
                    c21656819iV.LIZLLL("CREATE TABLE IF NOT EXISTS succ_rate ( _id INTEGER PRIMARY KEY AUTOINCREMENT, event_name VARCHAR, event_fail_reason INTEGER, event_fail_cnt INTEGER NOT NULL DEFAULT 0, event_date INTEGER )");
                    c21656819iV.LIZLLL("CREATE TABLE IF NOT EXISTS forward ( _id INTEGER PRIMARY KEY AUTOINCREMENT, tag VARCHAR, size INTEGER NOT NULL DEFAULT 0, ext_json TEXT  )");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.com.app1.DBHelper$OpenHelper", "oc", "java/lang/Exception", ProfileManager.VERSION);
                    C21657319ia.LIZ.LJIIJJI("create db error", e, true);
                }
            }

            {
                String str = DBHelper.DB_NAME;
                int i = DBHelper.sDatabaseErrorHandler;
            }
        }.LIZ.getWritableDatabase());
        this.mContext = context;
        recordPiledUpEventCount();
        recordDbSize();
    }

    public static void addPackOptions(JSONObject jSONObject) {
        int i;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("options");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        try {
            C20469114wQ c20469114wQ = C21657319ia.LIZ;
            int i2 = 0;
            if (c20469114wQ.LJIIIIZZ() && c20469114wQ.c.LJ()) {
                i = 1;
            } else {
                i = 0;
            }
            if (c20469114wQ.a.LJIILIIL) {
                i |= 2;
            }
            if (i > 0) {
                jSONObjectOptJSONObject.put("sentry_stained", i);
            }
            if (AppLog.getPriorityWrapper() != null) {
                AppLog.getPriorityWrapper().LIZIZ(jSONObjectOptJSONObject);
            }
            if (AppLog.sEventForwardEnable) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("enable", 1);
                    RunnableC21655519iI runnableC21655519iI = AppLog.forwardWorker;
                    if (runnableC21655519iI != null) {
                        C21655619iJ c21655619iJ = runnableC21655519iI.c;
                        if (c21655619iJ != null) {
                            i2 = c21655619iJ.LIZ;
                        }
                        jSONObject2.put("version", i2);
                    }
                    jSONObjectOptJSONObject.put("applog_forward", jSONObject2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "addPackOptions", "java/lang/Throwable", ProfileManager.VERSION);
                    C21655719iK.LIZIZ("add forward to pack failed", th);
                }
            }
            jSONObject.put("options", jSONObjectOptJSONObject);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.dbh", "addPackOptions", "java/lang/Throwable", ProfileManager.VERSION);
            C21655719iK.LIZIZ("addPackOptions error", th2);
        }
    }

    private long insertMiscLogByContentValues(C21655419iH c21655419iH) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_type", c21655419iH.LIZIZ);
        contentValues.put("value", c21655419iH.LIZJ);
        contentValues.put("session_id", Long.valueOf(c21655419iH.LIZ));
        contentValues.put("monitor_id", Long.valueOf(c21655419iH.LIZLLL));
        contentValues.put("event_stained", Integer.valueOf(c21655419iH.LJ));
        c21655419iH.checkSQLComplete(MiscInsertCols, "MiscInsertCols", "appendMiscLogItem");
        long jLJ = ((C21656819iV) this.mDb).LJ("misc_log", contentValues);
        if (jLJ < 0) {
            C21657319ia.LIZ.LJ(StatsCountKeys.INSERT_EVENT_MISC_FAILED_COUNT, 1);
        }
        return jLJ;
    }

    public static void monitorPackJsonCleanUp(JSONObject jSONObject) {
        if (jSONObject != null) {
            C20469114wQ c20469114wQ = C21657319ia.LIZ;
            if (c20469114wQ.a.LIZIZ) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("event_v3");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("event");
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("log_data");
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("launch");
                JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("terminate");
                if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                    c20469114wQ.LJ(StatsCountKeys.CLEAN_UP_LAUNCH_COUNT, jSONArrayOptJSONArray4.length());
                }
                if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() > 0) {
                    c20469114wQ.LJ(StatsCountKeys.CLEAN_UP_TERMINATE_COUNT, jSONArrayOptJSONArray5.length());
                }
                int length = 0;
                if (jSONArrayOptJSONArray != null) {
                    length = 0 + jSONArrayOptJSONArray.length();
                }
                if (jSONArrayOptJSONArray2 != null) {
                    length += jSONArrayOptJSONArray2.length();
                }
                if (jSONArrayOptJSONArray3 != null) {
                    length += jSONArrayOptJSONArray3.length();
                }
                if (length > 0) {
                    c20469114wQ.LJ(StatsCountKeys.CLEAN_UP_EVENT_COUNT, length);
                }
            }
        }
    }

    private void setLaunchPackSuccess(String str) {
        if (mLaunchRepeatable) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - 864000000;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.mContext, "applog_session_launch", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!this.hasHandleSessionLaunchCache) {
            this.hasHandleSessionLaunchCache = true;
            for (String str2 : sharedPreferences.getAll().keySet()) {
                if (sharedPreferences.getLong(str2, 0L) < jCurrentTimeMillis) {
                    editorEdit.remove(str2);
                }
            }
        }
        editorEdit.putLong(str, System.currentTimeMillis()).apply();
    }

    private void setTerminatePackSuccess(String str) {
        if (mTerminateRepeatable) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - 864000000;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.mContext, "applog_session_terminate", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!this.hasHandleSessionTerminateCache) {
            this.hasHandleSessionTerminateCache = true;
            for (String str2 : sharedPreferences.getAll().keySet()) {
                if (sharedPreferences.getLong(str2, 0L) < jCurrentTimeMillis) {
                    editorEdit.remove(str2);
                }
            }
        }
        editorEdit.putLong(str, System.currentTimeMillis()).apply();
    }

    public long countPackById(long j) {
        try {
            InterfaceC21657719ie interfaceC21657719ie = this.mDb;
            String[] strArr = {String.valueOf(j)};
            if (interfaceC21657719ie instanceof C21656819iV) {
                return DatabaseUtils.queryNumEntries(((C21656819iV) interfaceC21657719ie).LIZ, "queue", "_id = ?", strArr);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryNumEntries type match error ");
            sb.append(interfaceC21657719ie.getClass());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "countPackById", "java/lang/Throwable", ProfileManager.VERSION);
            C20469114wQ c20469114wQ = C21657319ia.LIZ;
            c20469114wQ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
            c20469114wQ.LJIIJJI("count pack by id exception", th, true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("count pack by id ");
            sb2.append(j);
            sb2.append(" failed");
            C21655719iK.LIZIZ(StringBuilderCache.release(sb2), th);
            return 0L;
        }
    }

    public synchronized void deleteForwardEvents(List<Pair<Long, JSONObject>> list) {
        C21656819iV c21656819iV;
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        if (interfaceC21657719ie != null && ((C21656819iV) interfaceC21657719ie).LJFF()) {
            try {
                ((C21656819iV) this.mDb).LIZ();
                Iterator<Pair<Long, JSONObject>> it = list.iterator();
                while (it.hasNext()) {
                    ((C21656819iV) this.mDb).LIZIZ("forward", "_id=?", new String[]{String.valueOf(it.next().first)});
                }
                ((C21656819iV) this.mDb).LJII();
                c21656819iV = (C21656819iV) this.mDb;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "deleteForwardEvents", "java/lang/Throwable", ProfileManager.VERSION);
                    C21655719iK.LIZIZ("delete forward events failed", th);
                    C21657319ia.LIZ.LJIIJJI("delete forward events error", th, true);
                    c21656819iV = (C21656819iV) this.mDb;
                } catch (Throwable th2) {
                    ((C21656819iV) this.mDb).LIZJ();
                    throw th2;
                }
            }
            c21656819iV.LIZJ();
        }
    }

    public synchronized long insertEvent(LogEvent logEvent) {
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        if (interfaceC21657719ie != null && ((C21656819iV) interfaceC21657719ie).LJFF()) {
            if (insertEventWithCache(logEvent)) {
                return 1L;
            }
            if (!enableCacheOpt && this.insertEventCache.size() > 0) {
                Iterator<LogEvent> it = this.insertEventCache.iterator();
                while (it.hasNext()) {
                    insertByContentValues(it.next());
                }
                this.insertEventCache.clear();
            }
            return insertByContentValues(logEvent);
        }
        return -1L;
    }

    public synchronized long insertSession(C21650819hX c21650819hX) {
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        if (interfaceC21657719ie != null && ((C21656819iV) interfaceC21657719ie).LJFF()) {
            boolean z = c21650819hX.LJII;
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", c21650819hX.LIZIZ);
            contentValues.put("timestamp", Long.valueOf(c21650819hX.LIZJ));
            contentValues.put("duration", (Integer) 0);
            contentValues.put("non_page", Integer.valueOf(z ? 1 : 0));
            contentValues.put(Constants.EXTRA_KEY_APP_VERSION, c21650819hX.LJ);
            contentValues.put("version_code", Integer.valueOf(c21650819hX.LJFF));
            contentValues.put("event_index", Long.valueOf(c21650819hX.LIZLLL));
            long jLJ = ((C21656819iV) this.mDb).LJ("session", contentValues);
            if (jLJ < 0) {
                C21657319ia.LIZ.LJ(StatsCountKeys.INSERT_SESSION_FAILED_COUNT, 1);
            }
            return jLJ;
        }
        return -1L;
    }

    public void loadPackJsonPiledUp(JSONObject jSONObject) {
        if (jSONObject != null && C21657319ia.LIZ.a.LIZIZ) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("event_v3");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("event");
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("log_data");
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("launch");
            JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("terminate");
            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                this.piledUpLaunchCount += jSONArrayOptJSONArray4.length();
            }
            if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() > 0) {
                this.piledUpTerminateCount += jSONArrayOptJSONArray5.length();
            }
            int length = 0;
            if (jSONArrayOptJSONArray != null) {
                length = 0 + jSONArrayOptJSONArray.length();
            }
            if (jSONArrayOptJSONArray2 != null) {
                length += jSONArrayOptJSONArray2.length();
            }
            if (jSONArrayOptJSONArray3 != null) {
                length += jSONArrayOptJSONArray3.length();
            }
            if (length > 0) {
                this.piledUpEventCount += length;
            }
        }
    }

    public synchronized void setSessionLaunchSent(long j) {
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        if (interfaceC21657719ie != null && ((C21656819iV) interfaceC21657719ie).LJFF()) {
            try {
                String[] strArr = {String.valueOf(j)};
                ContentValues contentValues = new ContentValues();
                contentValues.put("launch_sent", (Integer) 1);
                ((C21656819iV) this.mDb).LIZ.update("session", contentValues, "_id=?", strArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.dbh", "setSessionLaunchSent", "java/lang/Exception", ProfileManager.VERSION);
                C21657319ia.LIZ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00ba: MOVE (r7 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:17170618), block:B:38:0x00ba */
    public synchronized C21650819hX getSession(long j) {
        Cursor cursor;
        String str;
        String[] strArr;
        Cursor cursorLJI;
        boolean z;
        boolean z2;
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        Cursor cursor2 = null;
        C21650819hX c21650819hX = null;
        if (interfaceC21657719ie == null || !((C21656819iV) interfaceC21657719ie).LJFF()) {
            return null;
        }
        try {
            if (j > 0) {
                try {
                    str = "_id < ?";
                    strArr = new String[]{String.valueOf(j)};
                } catch (Exception e) {
                    e = e;
                    cursorLJI = null;
                    CatcherTrace.reportThrowable(e, "c.s.a.com.app1.dbh", "gses", "java/lang/Exception", ProfileManager.VERSION);
                    C20469114wQ c20469114wQ = C21657319ia.LIZ;
                    c20469114wQ.LJ(StatsCountKeys.QUERY_SESSION_FAILED_COUNT, 1);
                    c20469114wQ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
                    c20469114wQ.LJIIJJI("getSession exception", e, true);
                    safeCloseCursor(cursorLJI);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    safeCloseCursor(cursor2);
                    throw th;
                }
            } else {
                str = null;
                strArr = null;
            }
            cursorLJI = ((C21656819iV) this.mDb).LJI("session", SESSION_COLS, str, strArr, "_id DESC", ProfileManager.VERSION);
            try {
                if (cursorLJI.moveToNext()) {
                    C21650819hX c21650819hX2 = new C21650819hX();
                    c21650819hX2.LIZ = cursorLJI.getInt(0);
                    c21650819hX2.LIZIZ = cursorLJI.getString(1);
                    c21650819hX2.LIZJ = cursorLJI.getLong(2);
                    if (cursorLJI.getInt(4) > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c21650819hX2.LJII = z;
                    c21650819hX2.LJ = cursorLJI.getString(5);
                    c21650819hX2.LJFF = cursorLJI.getInt(6);
                    c21650819hX2.LJI = cursorLJI.getInt(7);
                    if (cursorLJI.getInt(8) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c21650819hX2.LJIIIIZZ = z2;
                    c21650819hX2.LIZLLL = cursorLJI.getLong(9);
                    c21650819hX2.LJIIIZ = false;
                    c21650819hX = c21650819hX2;
                }
                safeCloseCursor(cursorLJI);
                return c21650819hX;
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.dbh", "gses", "java/lang/Exception", ProfileManager.VERSION);
                C20469114wQ c20469114wQ2 = C21657319ia.LIZ;
                c20469114wQ2.LJ(StatsCountKeys.QUERY_SESSION_FAILED_COUNT, 1);
                c20469114wQ2.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
                c20469114wQ2.LJIIJJI("getSession exception", e, true);
                safeCloseCursor(cursorLJI);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor2 = cursor;
        }
    }

    public synchronized List<Pair<Long, JSONObject>> queryForwardEvents(long j) {
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        Cursor cursorLJI = null;
        if (interfaceC21657719ie == null || !((C21656819iV) interfaceC21657719ie).LJFF()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                cursorLJI = ((C21656819iV) this.mDb).LJI("forward", QUERY_FORWARD_COLS, null, null, "_id ASC", null);
                while (cursorLJI.moveToNext()) {
                    long j2 = cursorLJI.getLong(0);
                    long j3 = cursorLJI.getLong(2);
                    try {
                        arrayList.add(new Pair(Long.valueOf(j2), new JSONObject(cursorLJI.getString(3))));
                        j -= j3;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "queryForwardEvents", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (j <= 0) {
                        break;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.dbh", "queryForwardEvents", "java/lang/Exception", ProfileManager.VERSION);
                C20469114wQ c20469114wQ = C21657319ia.LIZ;
                c20469114wQ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
                c20469114wQ.LJIIJJI("queryForwardLog exception", e, true);
            }
            return arrayList;
        } finally {
            safeCloseCursor(cursorLJI);
        }
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0085: MOVE (r10 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:17170565), block:B:26:0x0085 */
    public synchronized C21654919iC queryLog(long j) {
        Cursor cursorLJI;
        Cursor cursor;
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        Cursor cursor2 = null;
        C21654919iC c21654919iC = null;
        if (interfaceC21657719ie == null || !((C21656819iV) interfaceC21657719ie).LJFF()) {
            return null;
        }
        try {
            try {
                cursorLJI = ((C21656819iV) this.mDb).LJI("queue", QUEUE_COLS, "_id = ?", new String[]{String.valueOf(j)}, null, ProfileManager.VERSION);
                try {
                    if (cursorLJI.moveToNext()) {
                        C21654919iC c21654919iC2 = new C21654919iC();
                        c21654919iC2.LIZ = cursorLJI.getInt(0);
                        c21654919iC2.LIZIZ = cursorLJI.getString(1);
                        cursorLJI.getLong(3);
                        cursorLJI.getInt(4);
                        cursorLJI.getLong(5);
                        c21654919iC2.LIZJ = cursorLJI.getInt(6);
                        cursorLJI.getInt(7);
                        cursorLJI.getInt(8);
                        c21654919iC = c21654919iC2;
                    }
                    safeCloseCursor(cursorLJI);
                    return c21654919iC;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.com.app1.dbh", "queryLog", "java/lang/Exception", ProfileManager.VERSION);
                    C20469114wQ c20469114wQ = C21657319ia.LIZ;
                    c20469114wQ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
                    c20469114wQ.LJIIJJI("queryLog exception", e, true);
                    safeCloseCursor(cursorLJI);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                safeCloseCursor(cursor2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursorLJI = null;
        } catch (Throwable th2) {
            th = th2;
            safeCloseCursor(cursor2);
            throw th;
        }
    }

    private long insertByContentValues(LogEvent logEvent) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("category", logEvent.category);
        contentValues.put("tag", logEvent.tag);
        if (!StringUtils.isEmpty(logEvent.label)) {
            contentValues.put("label", logEvent.label);
        }
        contentValues.put("value", Long.valueOf(logEvent.value));
        contentValues.put("ext_value", Long.valueOf(logEvent.ext_value));
        if (!StringUtils.isEmpty(logEvent.ext_json)) {
            contentValues.put("ext_json", logEvent.ext_json);
        }
        contentValues.put("user_id", Long.valueOf(logEvent.user_id));
        contentValues.put("timestamp", Long.valueOf(logEvent.timestamp));
        contentValues.put("session_id", Long.valueOf(logEvent.session_id));
        contentValues.put("event_index", Long.valueOf(logEvent.teaEventIndex));
        contentValues.put("user_type", Integer.valueOf(logEvent.user_type));
        contentValues.put("user_is_login", Integer.valueOf(logEvent.user_is_login));
        contentValues.put("user_is_auth", Integer.valueOf(logEvent.user_is_auth));
        contentValues.put("uid", Long.valueOf(logEvent.uid));
        contentValues.put("priority", Integer.valueOf(logEvent.priority));
        contentValues.put("monitor_id", Long.valueOf(logEvent.monitor_id));
        contentValues.put("event_stained", Integer.valueOf(logEvent.event_stained));
        if (!StringUtils.isEmpty(logEvent.page_info)) {
            contentValues.put("page_info", logEvent.page_info);
        }
        logEvent.checkSQLComplete(EventInsertCols, "EventInsertCols", "appendLogEvent");
        long jLJ = ((C21656819iV) this.mDb).LJ("event", contentValues);
        if (jLJ < 0) {
            if ("event_v3".equalsIgnoreCase(logEvent.category)) {
                C21657319ia.LIZ.LJ(StatsCountKeys.INSERT_EVENT_V3_FAILED_COUNT, 1);
            } else {
                C21657319ia.LIZ.LJ(StatsCountKeys.INSERT_EVENT_V1_FAILED_COUNT, 1);
                return jLJ;
            }
        }
        return jLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054 A[Catch: all -> 0x0107, PHI: r7
      0x0054: PHI (r7v3 com.ss.android.common.applog.LogEvent) = 
      (r7v2 com.ss.android.common.applog.LogEvent)
      (r7v0 com.ss.android.common.applog.LogEvent)
      (r7v0 com.ss.android.common.applog.LogEvent)
     binds: [B:27:0x0052, B:15:0x001b, B:18:0x0025] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {, blocks: (B:3:0x0001, B:7:0x0008, B:12:0x0010, B:14:0x0015, B:17:0x001f, B:19:0x0027, B:21:0x0034, B:23:0x0038, B:28:0x0054, B:35:0x007f, B:49:0x00f4, B:51:0x00fd, B:39:0x0090, B:40:0x00b4, B:42:0x00ba, B:43:0x00c9, B:44:0x00d1, B:46:0x00de, B:48:0x00ed, B:52:0x0101, B:37:0x0088, B:38:0x008f, B:24:0x003d, B:26:0x0045, B:30:0x0058, B:31:0x0065, B:33:0x006b, B:34:0x0075), top: B:62:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd A[Catch: all -> 0x0107, TryCatch #2 {, blocks: (B:3:0x0001, B:7:0x0008, B:12:0x0010, B:14:0x0015, B:17:0x001f, B:19:0x0027, B:21:0x0034, B:23:0x0038, B:28:0x0054, B:35:0x007f, B:49:0x00f4, B:51:0x00fd, B:39:0x0090, B:40:0x00b4, B:42:0x00ba, B:43:0x00c9, B:44:0x00d1, B:46:0x00de, B:48:0x00ed, B:52:0x0101, B:37:0x0088, B:38:0x008f, B:24:0x003d, B:26:0x0045, B:30:0x0058, B:31:0x0065, B:33:0x006b, B:34:0x0075), top: B:62:0x0001, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean insertEventWithCache(com.ss.android.common.applog.LogEvent r7) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.insertEventWithCache(com.ss.android.common.applog.LogEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004a A[Catch: all -> 0x0118, PHI: r8
      0x004a: PHI (r8v3 X.19iH) = (r8v2 X.19iH), (r8v0 X.19iH) binds: [B:23:0x0048, B:15:0x001d] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:3:0x0001, B:7:0x0008, B:12:0x0010, B:14:0x0015, B:16:0x001f, B:19:0x002e, B:24:0x004a, B:31:0x0075, B:50:0x0107, B:53:0x0113, B:36:0x0088, B:38:0x0097, B:39:0x009f, B:40:0x00a3, B:41:0x00c7, B:43:0x00cd, B:44:0x00dc, B:45:0x00e4, B:47:0x00f1, B:49:0x0100, B:51:0x010d, B:33:0x007f, B:34:0x0086, B:20:0x0033, B:22:0x003b), top: B:61:0x0001, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean insertMiscLogWithCache(X.C21655419iH r8) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.insertMiscLogWithCache(X.19iH):boolean");
    }

    public static void appendItem(StringBuilder sb, Object obj) {
        if (obj instanceof String) {
            DatabaseUtils.appendEscapedSQLString(sb, (String) obj);
        } else {
            sb.append(obj);
        }
    }

    private int getCheckPointInfo(Cursor cursor, String str) {
        int iCom_ss_android_common_applog_DBHelper_168331520_android_database_Cursor_getColumnIndex = com_ss_android_common_applog_DBHelper_168331520_android_database_Cursor_getColumnIndex(cursor, str);
        if (iCom_ss_android_common_applog_DBHelper_168331520_android_database_Cursor_getColumnIndex >= 0) {
            return cursor.getInt(iCom_ss_android_common_applog_DBHelper_168331520_android_database_Cursor_getColumnIndex);
        }
        return -1;
    }

    public static void appendMiscLogItem(StringBuilder sb, C21655419iH c21655419iH) {
        sb.append("(");
        appendItem(sb, c21655419iH.LIZIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, c21655419iH.LIZJ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(c21655419iH.LIZ));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(c21655419iH.LIZLLL));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Integer.valueOf(c21655419iH.LJ));
        sb.append(")");
    }

    public static JSONObject buildLogBody(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("magic_tag", "ss_app_log");
        if (jSONObject2 != null) {
            jSONObject3.put("time_sync", jSONObject2);
        }
        if (jSONObject != null) {
            jSONObject3.put("header", jSONObject);
        }
        jSONObject3.put("_gen_time", System.currentTimeMillis());
        return jSONObject3;
    }

    public synchronized void updateLogData(long j, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("value", str);
        ((C21656819iV) this.mDb).LIZ.update("queue", contentValues, "_id = ?", new String[]{String.valueOf(j)});
    }

    public synchronized void updateLogForward(long j, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("forward", Integer.valueOf(i));
        ((C21656819iV) this.mDb).LIZ.update("queue", contentValues, "_id = ?", new String[]{String.valueOf(j)});
    }

    public static void safeCloseCursorAndEndTX(Cursor cursor, InterfaceC21657719ie interfaceC21657719ie) {
        safeCloseCursor(cursor);
        if (interfaceC21657719ie != null) {
            try {
                C21656819iV c21656819iV = (C21656819iV) interfaceC21657719ie;
                if (c21656819iV.LIZ.inTransaction()) {
                    c21656819iV.LIZJ();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.app1.dbh", "safeCloseCursorAndEndTX", "java/lang/Throwable", ProfileManager.VERSION);
                C21655719iK.LIZIZ(O.C("safeCloseCursorAndEndTX failed: ", th.getMessage()), th);
                if (th instanceof SQLiteFullException) {
                    onDiskFull();
                    try {
                        ((C21656819iV) interfaceC21657719ie).LIZLLL("VACUUM");
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.dbh", "safeCloseCursorAndEndTX", "java/lang/Throwable", ProfileManager.VERSION);
                        C21655719iK.LIZIZ(O.C("VACUUM failed:", th.getMessage()), th2);
                    }
                    C21657319ia.LIZ.LJIIJJI("sqlite full exception", th, true);
                    return;
                }
                C21657319ia.LIZ.LJIIJJI("safeCloseCursorAndEndTX failed", th, true);
            }
        }
    }

    public static void stagePackJson(JSONObject jSONObject, EventStage eventStage) {
        if (jSONObject != null && C21657319ia.LIZ.LJIIIIZZ()) {
            LogReaper.LJIILJJIL(jSONObject.optJSONArray("event_v3"), StageEventType.V3_EVENT, eventStage);
            LogReaper.LJIILJJIL(jSONObject.optJSONArray("event"), StageEventType.V1_EVENT, eventStage);
            LogReaper.LJIILJJIL(jSONObject.optJSONArray("log_data"), StageEventType.LOG_DATA, eventStage);
            LogReaper.LJIILJJIL(jSONObject.optJSONArray("launch"), StageEventType.LAUNCH, eventStage);
            LogReaper.LJIILJJIL(jSONObject.optJSONArray("terminate"), StageEventType.TERMINATE, eventStage);
        }
    }

    public synchronized long insertForwardEvent(String str, String str2) {
        long jLJ;
        int length;
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", str);
        contentValues.put("size", Integer.valueOf(C21656219iP.LJIIIZ(str2)));
        contentValues.put("ext_json", str2);
        jLJ = ((C21656819iV) this.mDb).LJ("forward", contentValues);
        if (jLJ < 0) {
            C20469114wQ c20469114wQ = C21657319ia.LIZ;
            c20469114wQ.LIZJ(1, "insert_forward_event_failed");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event:");
            sb.append(str);
            sb.append(", json len:");
            if (str2 == null) {
                length = 0;
            } else {
                length = str2.length();
            }
            sb.append(length);
            c20469114wQ.LJIIJJI("insertForwardEventFail", new Throwable(StringBuilderCache.release(sb)), true);
        }
        return jLJ;
    }

    public static void appendLogEvent(StringBuilder sb, LogEvent logEvent) {
        sb.append("(");
        appendItem(sb, logEvent.category);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, logEvent.tag);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, logEvent.label);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(logEvent.value));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(logEvent.ext_value));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, logEvent.ext_json);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(logEvent.user_id));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(logEvent.timestamp));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(logEvent.session_id));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(logEvent.teaEventIndex));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Integer.valueOf(logEvent.user_type));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Integer.valueOf(logEvent.user_is_login));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Integer.valueOf(logEvent.user_is_auth));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(logEvent.uid));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Integer.valueOf(logEvent.priority));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Long.valueOf(logEvent.monitor_id));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, Integer.valueOf(logEvent.event_stained));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        appendItem(sb, logEvent.page_info);
        sb.append(")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00b5: MOVE (r11 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:33947829), block:B:44:0x00b5 */
    /* JADX WARN: Type inference failed for: r0v10, types: [long] */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    public synchronized C21654919iC getLog(long j, int i) {
        Cursor cursorLJI;
        Cursor cursor;
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        Cursor cursor2 = null;
        C21654919iC c21654919iC = null;
        if (interfaceC21657719ie == null || (jLJFF = ((C21656819iV) interfaceC21657719ie).LJFF()) == 0) {
            return null;
        }
        try {
            try {
                long jLJFF = j;
                cursorLJI = ((C21656819iV) this.mDb).LJI("queue", QUEUE_COLS, "_id > ?", new String[]{String.valueOf((long) jLJFF)}, "_id ASC", ProfileManager.VERSION);
                try {
                    if (cursorLJI.moveToNext()) {
                        C21654919iC c21654919iC2 = new C21654919iC();
                        c21654919iC2.LIZ = cursorLJI.getInt(0);
                        c21654919iC2.LIZIZ = cursorLJI.getString(1);
                        cursorLJI.getLong(3);
                        cursorLJI.getInt(4);
                        cursorLJI.getLong(5);
                        c21654919iC2.LIZJ = cursorLJI.getInt(6);
                        cursorLJI.getInt(7);
                        cursorLJI.getInt(8);
                        c21654919iC = c21654919iC2;
                    }
                    safeCloseCursor(cursorLJI);
                    return c21654919iC;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.com.app1.dbh", "gl", "java/lang/Exception", ProfileManager.VERSION);
                    C20469114wQ c20469114wQ = C21657319ia.LIZ;
                    c20469114wQ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
                    c20469114wQ.LJIIJJI("getLog exception", e, true);
                    if ((e instanceof SQLiteBlobTooBigException) && AppLog.getExtendCursorWindowIfQueryOverflow()) {
                        if (tryIncreaseCursorWindowSize()) {
                            safeCloseCursor(cursorLJI);
                            return null;
                        }
                        if (i <= 0) {
                            safeCloseCursor(cursorLJI);
                            return null;
                        }
                        C21654919iC log = getLog(jLJFF, i - 1);
                        safeCloseCursor(cursorLJI);
                        return log;
                    }
                    safeCloseCursor(cursorLJI);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                safeCloseCursor(cursor2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursorLJI = null;
        } catch (Throwable th2) {
            th = th2;
            safeCloseCursor(cursor2);
            throw th;
        }
    }

    public synchronized long insertPage(C21652119hk c21652119hk, long j) {
        InterfaceC21657719ie interfaceC21657719ie = this.mDb;
        if (interfaceC21657719ie != null && ((C21656819iV) interfaceC21657719ie).LJFF()) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("pausetime", Long.valueOf(j));
                ((C21656819iV) this.mDb).LIZ.update("session", contentValues, "_id = ?", new String[]{String.valueOf(c21652119hk.LIZJ)});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.dbh", "insertPage", "java/lang/Exception", ProfileManager.VERSION);
            }
            try {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("name", c21652119hk.LIZ);
                contentValues2.put("duration", Integer.valueOf(c21652119hk.LIZIZ));
                contentValues2.put("session_id", Long.valueOf(c21652119hk.LIZJ));
                long jLJ = ((C21656819iV) this.mDb).LJ("page", contentValues2);
                if (jLJ < 0) {
                    C21657319ia.LIZ.LJ(StatsCountKeys.INSERT_PAGE_FAILED_COUNT, 1);
                }
                return jLJ;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.dbh", "insertPage", "java/lang/Exception", ProfileManager.VERSION);
                return 0L;
            }
        }
        return -1L;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00b3: MOVE (r14 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:33947827), block:B:39:0x00b3 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean onLogSent(long r18, boolean r20) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.onLogSent(long, boolean):boolean");
    }

    private void notifySessionBatchEvent(long j, String str, JSONObject jSONObject) {
        AppLog.logSessionHookNotifier.onLogSessionBatchEvent(j, str, jSONObject);
    }

    private void notifySessionTerminate(long j, String str, JSONObject jSONObject) {
        AppLog.logSessionHookNotifier.LIZ(j, str, jSONObject);
    }

    public synchronized long insertLog(String str, int i, int i2) {
        return insertLog(str, 0, i, i2);
    }

    private void insertLogDataPack(JSONObject jSONObject, JSONObject jSONObject2, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObjectBuildLogBody = buildLogBody(jSONObject, jSONObject2);
        addPackOptions(jSONObjectBuildLogBody);
        jSONObjectBuildLogBody.put("log_data", jSONArray);
        if (insertLog(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuildLogBody)) < 0) {
            stagePackJson(jSONObjectBuildLogBody, EventStage.PACK_INSERT_FAILED);
            C20469114wQ c20469114wQ = C21657319ia.LIZ;
            c20469114wQ.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
            c20469114wQ.LJIIJJI("insert misc log < 0", null, true);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized long deleteAfterSend(X.C21657019iX r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.deleteAfterSend(X.19iX, java.lang.String, boolean):long");
    }

    public synchronized long insertLog(String str, int i, int i2, int i3) {
        long jLJ;
        ContentValues contentValues = new ContentValues();
        contentValues.put("value", str);
        contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        contentValues.put("retry_time", (Long) 0L);
        contentValues.put("log_type", Integer.valueOf(i));
        contentValues.put("priority", Integer.valueOf(i2));
        contentValues.put("forward", Integer.valueOf(i3));
        jLJ = ((C21656819iV) this.mDb).LJ("queue", contentValues);
        if (jLJ < 0) {
            C21657319ia.LIZ.LJ(StatsCountKeys.INSERT_PACK_FAILED_COUNT, 1);
        }
        return jLJ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01ac, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01ad, code lost:
    
        r18 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0196, code lost:
    
        X.C21657319ia.LIZ.LJIIJJI("pack log_data split empty", null, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d9 A[Catch: all -> 0x01ff, TryCatch #15 {all -> 0x01ff, blocks: (B:118:0x01bb, B:120:0x01d9, B:122:0x01df, B:125:0x01e6), top: B:165:0x01bb }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01e6 A[Catch: all -> 0x01ff, TryCatch #15 {all -> 0x01ff, blocks: (B:118:0x01bb, B:120:0x01d9, B:122:0x01df, B:125:0x01e6), top: B:165:0x01bb }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x011e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01ec A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONArray packMiscLogByLength(long r35, org.json.JSONObject r37, org.json.JSONObject r38, X.C21656219iP r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.packMiscLogByLength(long, org.json.JSONObject, org.json.JSONObject, X.19iP):org.json.JSONArray");
    }

    public synchronized long insertMiscLog(long j, String str, String str2, long j2, int i) {
        C21655419iH c21655419iH = new C21655419iH(j, str, str2, j2, i);
        if (insertMiscLogWithCache(c21655419iH)) {
            return 1L;
        }
        if (!enableCacheOpt && this.miscLogItemCache.size() > 0) {
            Iterator<C21655419iH> it = this.miscLogItemCache.iterator();
            while (it.hasNext()) {
                insertMiscLogByContentValues(it.next());
            }
            this.miscLogItemCache.clear();
        }
        return insertMiscLogByContentValues(c21655419iH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0183 A[Catch: all -> 0x01af, TryCatch #13 {all -> 0x01af, blocks: (B:86:0x0166, B:88:0x0183, B:90:0x0189, B:93:0x0190), top: B:132:0x0166 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0190 A[Catch: all -> 0x01af, TryCatch #13 {all -> 0x01af, blocks: (B:86:0x0166, B:88:0x0183, B:90:0x0189, B:93:0x0190), top: B:132:0x0166 }] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONArray packMiscLog(boolean r33, long r34, java.lang.String r36, org.json.JSONObject r37, org.json.JSONObject r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.packMiscLog(boolean, long, java.lang.String, org.json.JSONObject, org.json.JSONObject):org.json.JSONArray");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(36:376|23|(2:352|25)(1:26)|27|(1:29)(1:30)|31|374|32|(2:330|34)(1:35)|36|(1:38)(1:39)|40|41|(1:43)(1:44)|45|46|(1:48)(1:49)|50|51|(1:53)(1:54)|55|56|(1:58)(1:59)|60|61|(1:63)(1:64)|65|66|(1:68)(1:69)|70|71|(1:73)(1:74)|75|(1:77)|78|(5:322|80|337|84|(5:326|86|(9:334|139|(2:332|141)|142|(1:144)|145|(1:147)|(2:151|(1:(2:154|(1:(2:157|(1:(2:160|(11:162|(1:164)|165|(1:167)|168|(1:170)|(1:172)|173|(2:175|(1:177))|178|382)(0))(0))(0))(0))(0))(0))(0))(0)|180)(4:320|90|(4:346|92|93|(2:97|(1:(2:100|(1:(2:103|(1:(2:106|(13:108|(1:110)|111|(1:113)|114|(1:116)|117|(1:119)|(1:121)|124|360|125|(7:358|127|(1:129)|363|132|179|380)(4:363|132|179|380))(0))(0))(0))(0))(0))(0))(0))(0))(2:93|(3:95|97|(0)(0))(0))|180)|299|(2:307|308))(0))(4:83|337|84|(0)(0)))|19|344) */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x057a, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0603: INVOKE (r6 I:android.database.Cursor), (r0 I:X.19ie) STATIC call: com.ss.android.common.applog.DBHelper.safeCloseCursorAndEndTX(android.database.Cursor, X.19ie):void A[Catch: all -> 0x060b, MD:(android.database.Cursor, X.19ie):void (m)] (LINE:134809091), block:B:310:0x0601 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0224 A[Catch: Exception -> 0x02da, OutOfMemoryError -> 0x03c6, all -> 0x0563, TryCatch #1 {OutOfMemoryError -> 0x03c6, blocks: (B:90:0x01f1, B:93:0x0209, B:100:0x0224, B:103:0x022d, B:110:0x0243, B:111:0x0248, B:114:0x0255, B:117:0x026d, B:124:0x029b, B:125:0x02ab, B:127:0x02bf, B:106:0x0236, B:97:0x021b), top: B:320:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x022d A[Catch: Exception -> 0x02da, OutOfMemoryError -> 0x03c6, all -> 0x0563, TryCatch #1 {OutOfMemoryError -> 0x03c6, blocks: (B:90:0x01f1, B:93:0x0209, B:100:0x0224, B:103:0x022d, B:110:0x0243, B:111:0x0248, B:114:0x0255, B:117:0x026d, B:124:0x029b, B:125:0x02ab, B:127:0x02bf, B:106:0x0236, B:97:0x021b), top: B:320:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0236 A[Catch: Exception -> 0x02da, OutOfMemoryError -> 0x03c6, all -> 0x0563, TryCatch #1 {OutOfMemoryError -> 0x03c6, blocks: (B:90:0x01f1, B:93:0x0209, B:100:0x0224, B:103:0x022d, B:110:0x0243, B:111:0x0248, B:114:0x0255, B:117:0x026d, B:124:0x029b, B:125:0x02ab, B:127:0x02bf, B:106:0x0236, B:97:0x021b), top: B:320:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0243 A[Catch: Exception -> 0x02da, OutOfMemoryError -> 0x03c6, all -> 0x0563, TryCatch #1 {OutOfMemoryError -> 0x03c6, blocks: (B:90:0x01f1, B:93:0x0209, B:100:0x0224, B:103:0x022d, B:110:0x0243, B:111:0x0248, B:114:0x0255, B:117:0x026d, B:124:0x029b, B:125:0x02ab, B:127:0x02bf, B:106:0x0236, B:97:0x021b), top: B:320:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0340 A[Catch: OutOfMemoryError -> 0x03cf, all -> 0x0563, TryCatch #2 {all -> 0x0563, blocks: (B:80:0x01ae, B:84:0x01d7, B:86:0x01e1, B:88:0x01e7, B:90:0x01f1, B:92:0x01fe, B:93:0x0209, B:100:0x0224, B:103:0x022d, B:110:0x0243, B:111:0x0248, B:113:0x024e, B:114:0x0255, B:116:0x025d, B:117:0x026d, B:119:0x0286, B:121:0x0291, B:124:0x029b, B:125:0x02ab, B:127:0x02bf, B:132:0x02cf, B:179:0x03b9, B:180:0x03bb, B:138:0x02db, B:106:0x0236, B:97:0x021b, B:139:0x02fa, B:141:0x030e, B:144:0x031b, B:147:0x0328, B:154:0x0340, B:157:0x0349, B:164:0x035f, B:165:0x0364, B:167:0x036a, B:168:0x0371, B:170:0x038e, B:172:0x0399, B:173:0x03a0, B:175:0x03a6, B:178:0x03b3, B:160:0x0352, B:151:0x0337, B:83:0x01d2, B:82:0x01b5, B:204:0x03e3, B:206:0x03e9, B:216:0x046e, B:218:0x0478, B:220:0x0482, B:222:0x048c, B:224:0x0496, B:262:0x055b, B:229:0x04b2, B:240:0x0503, B:248:0x051d, B:250:0x052c, B:253:0x053a, B:257:0x054d, B:234:0x04e3), top: B:322:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0349 A[Catch: OutOfMemoryError -> 0x03cf, all -> 0x0563, TryCatch #2 {all -> 0x0563, blocks: (B:80:0x01ae, B:84:0x01d7, B:86:0x01e1, B:88:0x01e7, B:90:0x01f1, B:92:0x01fe, B:93:0x0209, B:100:0x0224, B:103:0x022d, B:110:0x0243, B:111:0x0248, B:113:0x024e, B:114:0x0255, B:116:0x025d, B:117:0x026d, B:119:0x0286, B:121:0x0291, B:124:0x029b, B:125:0x02ab, B:127:0x02bf, B:132:0x02cf, B:179:0x03b9, B:180:0x03bb, B:138:0x02db, B:106:0x0236, B:97:0x021b, B:139:0x02fa, B:141:0x030e, B:144:0x031b, B:147:0x0328, B:154:0x0340, B:157:0x0349, B:164:0x035f, B:165:0x0364, B:167:0x036a, B:168:0x0371, B:170:0x038e, B:172:0x0399, B:173:0x03a0, B:175:0x03a6, B:178:0x03b3, B:160:0x0352, B:151:0x0337, B:83:0x01d2, B:82:0x01b5, B:204:0x03e3, B:206:0x03e9, B:216:0x046e, B:218:0x0478, B:220:0x0482, B:222:0x048c, B:224:0x0496, B:262:0x055b, B:229:0x04b2, B:240:0x0503, B:248:0x051d, B:250:0x052c, B:253:0x053a, B:257:0x054d, B:234:0x04e3), top: B:322:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0352 A[Catch: OutOfMemoryError -> 0x03cf, all -> 0x0563, TryCatch #2 {all -> 0x0563, blocks: (B:80:0x01ae, B:84:0x01d7, B:86:0x01e1, B:88:0x01e7, B:90:0x01f1, B:92:0x01fe, B:93:0x0209, B:100:0x0224, B:103:0x022d, B:110:0x0243, B:111:0x0248, B:113:0x024e, B:114:0x0255, B:116:0x025d, B:117:0x026d, B:119:0x0286, B:121:0x0291, B:124:0x029b, B:125:0x02ab, B:127:0x02bf, B:132:0x02cf, B:179:0x03b9, B:180:0x03bb, B:138:0x02db, B:106:0x0236, B:97:0x021b, B:139:0x02fa, B:141:0x030e, B:144:0x031b, B:147:0x0328, B:154:0x0340, B:157:0x0349, B:164:0x035f, B:165:0x0364, B:167:0x036a, B:168:0x0371, B:170:0x038e, B:172:0x0399, B:173:0x03a0, B:175:0x03a6, B:178:0x03b3, B:160:0x0352, B:151:0x0337, B:83:0x01d2, B:82:0x01b5, B:204:0x03e3, B:206:0x03e9, B:216:0x046e, B:218:0x0478, B:220:0x0482, B:222:0x048c, B:224:0x0496, B:262:0x055b, B:229:0x04b2, B:240:0x0503, B:248:0x051d, B:250:0x052c, B:253:0x053a, B:257:0x054d, B:234:0x04e3), top: B:322:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x035f A[Catch: OutOfMemoryError -> 0x03cf, all -> 0x0563, TryCatch #2 {all -> 0x0563, blocks: (B:80:0x01ae, B:84:0x01d7, B:86:0x01e1, B:88:0x01e7, B:90:0x01f1, B:92:0x01fe, B:93:0x0209, B:100:0x0224, B:103:0x022d, B:110:0x0243, B:111:0x0248, B:113:0x024e, B:114:0x0255, B:116:0x025d, B:117:0x026d, B:119:0x0286, B:121:0x0291, B:124:0x029b, B:125:0x02ab, B:127:0x02bf, B:132:0x02cf, B:179:0x03b9, B:180:0x03bb, B:138:0x02db, B:106:0x0236, B:97:0x021b, B:139:0x02fa, B:141:0x030e, B:144:0x031b, B:147:0x0328, B:154:0x0340, B:157:0x0349, B:164:0x035f, B:165:0x0364, B:167:0x036a, B:168:0x0371, B:170:0x038e, B:172:0x0399, B:173:0x03a0, B:175:0x03a6, B:178:0x03b3, B:160:0x0352, B:151:0x0337, B:83:0x01d2, B:82:0x01b5, B:204:0x03e3, B:206:0x03e9, B:216:0x046e, B:218:0x0478, B:220:0x0482, B:222:0x048c, B:224:0x0496, B:262:0x055b, B:229:0x04b2, B:240:0x0503, B:248:0x051d, B:250:0x052c, B:253:0x053a, B:257:0x054d, B:234:0x04e3), top: B:322:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04a5 A[Catch: OutOfMemoryError -> 0x0574, all -> 0x0576, TRY_ENTER, TryCatch #11 {OutOfMemoryError -> 0x0574, blocks: (B:210:0x03f8, B:212:0x044a, B:214:0x0464, B:227:0x04a5, B:230:0x04b9, B:235:0x04ee), top: B:339:0x03f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05ad A[Catch: all -> 0x0600, TryCatch #22 {all -> 0x0600, blocks: (B:299:0x05bb, B:307:0x05f6, B:308:0x05ff, B:292:0x0587, B:294:0x05ad, B:296:0x05b3), top: B:356:0x000f, outer: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x046e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x01e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x02fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021b A[Catch: Exception -> 0x02da, OutOfMemoryError -> 0x03c6, all -> 0x0563, TryCatch #1 {OutOfMemoryError -> 0x03c6, blocks: (B:90:0x01f1, B:93:0x0209, B:100:0x0224, B:103:0x022d, B:110:0x0243, B:111:0x0248, B:114:0x0255, B:117:0x026d, B:124:0x029b, B:125:0x02ab, B:127:0x02bf, B:106:0x0236, B:97:0x021b), top: B:320:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0222  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized long batchSession(X.C21650819hX r48, X.C21650819hX r49, org.json.JSONObject r50, long[] r51, java.lang.String[] r52, org.json.JSONObject r53, int r54, boolean r55) {
        /*
            Method dump skipped, instructions count: 1550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.batchSession(X.19hX, X.19hX, org.json.JSONObject, long[], java.lang.String[], org.json.JSONObject, int, boolean):long");
    }
}
