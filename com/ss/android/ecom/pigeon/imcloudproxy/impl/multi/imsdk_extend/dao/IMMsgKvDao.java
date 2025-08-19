package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMMsgKvDao;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class IMMsgKvDao extends AbsDaoProvider implements IIMMsgKvDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final int LJJJJL() {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final /* synthetic */ Map batchGet(Map map) {
        return Collections.emptyMap();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMMsgKvDao.CC.$default$getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final String[] getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create index msg_ky_id_index on message_kv(");
        sb.append(DBConversationKvColumn.COLUMN_MSG_ID.key);
        sb.append(")");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create index msg_ky_key_index on message_kv(");
        sb2.append(DBConversationKvColumn.COLUMN_KEY.key);
        sb2.append(")");
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2)};
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists message_kv(");
        for (DBConversationKvColumn dBConversationKvColumn : DBConversationKvColumn.values()) {
            sb.append(dBConversationKvColumn.key);
            sb.append(" ");
            sb.append(dBConversationKvColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("primary key(");
        sb.append(DBConversationKvColumn.COLUMN_MSG_ID.key);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(DBConversationKvColumn.COLUMN_KEY.key);
        sb.append("));");
        return sb.toString();
    }

    public IMMsgKvDao(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final List<Pair<String, String>> get(String str) {
        ICursor iCursorRawQuery = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from message_kv where ");
                sb.append(DBConversationKvColumn.COLUMN_KEY.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(new Pair(iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBConversationKvColumn.COLUMN_MSG_ID.key)), iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBConversationKvColumn.COLUMN_VALUE.key))));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm3", "g", "java/lang/Exception", ProfileManager.VERSION);
                loge(FetchV3Method.METHOD_GET, e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final boolean delete(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                boolean zExecSQL = getIMDBProxy().execSQL(O.C("delete from message_kv where ", DBConversationKvColumn.COLUMN_MSG_ID.key, "=\"", str, "\" AND ", DBConversationKvColumn.COLUMN_KEY.key, "=\"", str2, "\""));
                if (!zExecSQL) {
                    loge(O.C("delete failed:", str, ", ", str2));
                }
                return zExecSQL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm3", "del", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgKvDao");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                return false;
            }
        }
        loge("IMMsgKvDao", O.C("delete invalid:", str, ", ", str2));
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final String get(String str, String str2) {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select value from message_kv where ");
            sb.append(DBConversationKvColumn.COLUMN_MSG_ID.key);
            sb.append("=? AND ");
            sb.append(DBConversationKvColumn.COLUMN_KEY.key);
            sb.append("=?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, str2});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            String string = iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBConversationKvColumn.COLUMN_VALUE.key));
                            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                            return string;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm3", "g", "java/lang/Exception", ProfileManager.VERSION);
                        loge(FetchV3Method.METHOD_GET, e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDbHelperMultiInstanceExt().close(iCursor);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDbHelperMultiInstanceExt().close(iCursor);
            throw th;
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        return null;
    }

    public enum DBConversationKvColumn implements MarkDb {
        COLUMN_MSG_ID(UserBox.TYPE),
        COLUMN_KEY("key"),
        COLUMN_VALUE("value");

        public final String key;
        public final String type = "TEXT";

        DBConversationKvColumn(String str) {
            this.key = str;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final boolean insertOrUpdate(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return delete(str, str2);
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationKvColumn.COLUMN_MSG_ID.key, str);
            contentValues.put(DBConversationKvColumn.COLUMN_KEY.key, str2);
            contentValues.put(DBConversationKvColumn.COLUMN_VALUE.key, str3);
            long jReplace = getIMDBProxy().replace("message_kv", null, contentValues);
            if (jReplace < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertOrUpdate failed, cid:");
                sb.append(str);
                sb.append(", key:");
                sb.append(str2);
                sb.append(", value:");
                sb.append(str3);
                sb.append(", result:");
                sb.append(jReplace);
                loge(StringBuilderCache.release(sb));
            }
            if (isDebug() && !str3.contains("referenced_message_status")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMMsgKvDao the value may by wrong ");
                sb2.append(str3);
                sb2.append(" call from ");
                sb2.append(Log.getStackTraceString(new Exception()));
                logi(StringBuilderCache.release(sb2));
            }
            if (jReplace <= 0) {
                return false;
            }
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("insertOrUpdate params invalid, cid:");
        sb3.append(str);
        sb3.append(", key:");
        sb3.append(str2);
        loge(StringBuilderCache.release(sb3));
        return false;
    }
}
