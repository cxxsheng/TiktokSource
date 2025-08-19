package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMAttachmentDao;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class IMAttachmentDao extends AbsDaoProvider implements IIMAttachmentDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final int LJJIIJ() {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final /* synthetic */ List LJJIL(List list) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMAttachmentDao.CC.$default$getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final String getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create index attchment_index on attchment(");
        sb.append(DBAttachmentColumn.COLUMN_UUID.key);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists attchment (");
        for (DBAttachmentColumn dBAttachmentColumn : DBAttachmentColumn.values()) {
            sb.append(dBAttachmentColumn.key);
            sb.append(" ");
            sb.append(dBAttachmentColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final List<String> getUuidList() throws Throwable {
        ICursor iCursorRawQuery;
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            DBAttachmentColumn dBAttachmentColumn = DBAttachmentColumn.COLUMN_UUID;
            iCursorRawQuery = getIMDBProxy().rawQuery(O.C("SELECT rowId,", dBAttachmentColumn.key, " FROM attchment"), null);
            if (iCursorRawQuery != null) {
                try {
                    try {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBAttachmentColumn.key);
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(iCursorRawQuery.getString(columnIndex));
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.ima14", "guuli", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMAttachmentDao getUuidList ", e);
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
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            return arrayList;
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDbHelperMultiInstanceExt().close(iCursor);
            throw th;
        }
    }

    public IMAttachmentDao(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final List<Attachment> getAttachments(String str) {
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from attchment where ");
                sb.append(DBAttachmentColumn.COLUMN_UUID.key);
                sb.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        Attachment attachmentR3 = r3(iCursorRawQuery);
                        if (attachmentR3 != null) {
                            arrayList.add(attachmentR3);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.ima14", "gatt2", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMAttachmentDao getAttachments ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final boolean addAttachments(List<Attachment> list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        int i = 0;
        for (Attachment attachment : list) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBAttachmentColumn.COLUMN_UUID.key, attachment.getMsgUuid());
            contentValues.put(DBAttachmentColumn.COLUMN_LOCAL_URI.key, attachment.getLocalPath());
            contentValues.put(DBAttachmentColumn.COLUMN_REMOTE_URI.key, attachment.getRemoteUrl());
            contentValues.put(DBAttachmentColumn.COLUMN_HASH.key, attachment.getHash());
            contentValues.put(DBAttachmentColumn.COLUMN_INDEX.key, Integer.valueOf(attachment.getIndex()));
            contentValues.put(DBAttachmentColumn.COLUMN_EXT.key, attachment.getExtStr());
            contentValues.put(DBAttachmentColumn.COLUMN_STATUS.key, Integer.valueOf(attachment.getStatus()));
            contentValues.put(DBAttachmentColumn.COLUMN_TYPE.key, attachment.getType());
            contentValues.put(DBAttachmentColumn.COLUMN_SIZE.key, Long.valueOf(attachment.getLength()));
            contentValues.put(DBAttachmentColumn.COLUMN_DISPLAY_TYPE.key, attachment.getDisplayType());
            contentValues.put(DBAttachmentColumn.COLUMN_MIME_TYPE.key, attachment.getMimeType());
            if (getIMDBProxy().insert("attchment", null, contentValues) >= 0) {
                i++;
            }
        }
        if (i == list.size()) {
            return true;
        }
        return false;
    }

    public final Attachment r3(ICursor iCursor) {
        Attachment attachment = new Attachment();
        attachment.setMsgUuid(iCursor.getString(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_UUID.key)));
        attachment.setLocalPath(iCursor.getString(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_LOCAL_URI.key)));
        attachment.setRemoteUrl(iCursor.getString(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_REMOTE_URI.key)));
        attachment.setIndex(iCursor.getInt(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_INDEX.key)));
        attachment.setLength(iCursor.getLong(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_SIZE.key)));
        attachment.setType(iCursor.getString(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_TYPE.key)));
        attachment.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_EXT.key)));
        attachment.setStatus(iCursor.getInt(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_STATUS.key)));
        attachment.setHash(iCursor.getString(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_HASH.key)));
        attachment.setDisplayType(iCursor.getString(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_DISPLAY_TYPE.key)));
        attachment.setMimeType(iCursor.getString(iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_MIME_TYPE.key)));
        return attachment;
    }

    public final List<Attachment> s3(ICursor iCursor) {
        if (iCursor == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int columnIndex = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_UUID.key);
        int columnIndex2 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_LOCAL_URI.key);
        int columnIndex3 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_REMOTE_URI.key);
        int columnIndex4 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_INDEX.key);
        int columnIndex5 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_SIZE.key);
        int columnIndex6 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_TYPE.key);
        int columnIndex7 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_EXT.key);
        int columnIndex8 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_STATUS.key);
        int columnIndex9 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_HASH.key);
        int columnIndex10 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_DISPLAY_TYPE.key);
        int columnIndex11 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_MIME_TYPE.key);
        while (iCursor.moveToNext()) {
            Attachment attachment = new Attachment();
            attachment.setMsgUuid(iCursor.getString(columnIndex));
            attachment.setLocalPath(iCursor.getString(columnIndex2));
            attachment.setRemoteUrl(iCursor.getString(columnIndex3));
            attachment.setIndex(iCursor.getInt(columnIndex4));
            attachment.setLength(iCursor.getLong(columnIndex5));
            attachment.setType(iCursor.getString(columnIndex6));
            attachment.setExtStr(iCursor.getString(columnIndex7));
            attachment.setStatus(iCursor.getInt(columnIndex8));
            attachment.setHash(iCursor.getString(columnIndex9));
            attachment.setDisplayType(iCursor.getString(columnIndex10));
            attachment.setMimeType(iCursor.getString(columnIndex11));
            arrayList.add(attachment);
        }
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final boolean updateAttachments(List<Attachment> list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        for (Attachment attachment : list) {
            if (attachment != null && !TextUtils.isEmpty(attachment.getMsgUuid())) {
                sb.append(",\"");
                sb.append(attachment.getMsgUuid());
                sb.append('\"');
            }
        }
        String string = sb.toString();
        if (string.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("(");
            sb2.append(string.substring(1));
            sb2.append(")");
            String strRelease = StringBuilderCache.release(sb2);
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("delete from attchment where ");
            sb3.append(DBAttachmentColumn.COLUMN_UUID.key);
            sb3.append(" in ");
            sb3.append(strRelease);
            if (iMDBProxy.execSQL(StringBuilderCache.release(sb3))) {
                return addAttachments(list);
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMAttachmentDao
    public final Map<String, List<Attachment>> getAttachmentsMap(List<String> list) throws Throwable {
        int i;
        int i2;
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = list.size();
        HashMap map = new HashMap();
        int i3 = size / LivePhotoEditExperiments.DEFAULT;
        int i4 = 0;
        if (size % LivePhotoEditExperiments.DEFAULT == 0) {
            i = 0;
        } else {
            i = 1;
        }
        int i5 = i + i3;
        int i6 = 0;
        while (i6 < i5) {
            int i7 = i6 * LivePhotoEditExperiments.DEFAULT;
            if (i6 == i5 - 1) {
                i2 = size;
            } else {
                i2 = (i6 + 1) * LivePhotoEditExperiments.DEFAULT;
            }
            List<String> listSubList = list.subList(i7, i2);
            HashMap map2 = new HashMap();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                String strC = O.C("select * from attchment where ", DBAttachmentColumn.COLUMN_UUID.key, " in (");
                for (int i8 = 0; i8 < listSubList.size(); i8++) {
                    new StringBuilder();
                    strC = O.C(strC, "?");
                    if (i8 != listSubList.size() - 1) {
                        new StringBuilder();
                        strC = O.C(strC, Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                new StringBuilder();
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C(strC, ")"), (String[]) listSubList.toArray(new String[i4]));
                try {
                    try {
                        List<Attachment> listS3 = s3(iCursorRawQuery);
                        if (listS3 != null) {
                            Iterator it = ((ArrayList) listS3).iterator();
                            while (it.hasNext()) {
                                Attachment attachment = (Attachment) it.next();
                                List arrayList = (List) map2.get(attachment.getMsgUuid());
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    map2.put(attachment.getMsgUuid(), arrayList);
                                }
                                arrayList.add(attachment);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        iCursor = iCursorRawQuery;
                        getIMDbHelperMultiInstanceExt().close(iCursor);
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.ima14", "gatt2mainn", "java/lang/Exception", ProfileManager.VERSION);
                    loge("IMAttachmentDao getAttachments2 ", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    getReportManager().reportDBCost("getAttachmentsMap", jCurrentTimeMillis);
                    map.putAll(map2);
                    i6++;
                    i4 = 0;
                }
            } catch (Exception e2) {
                e = e2;
                iCursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
            }
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            getReportManager().reportDBCost("getAttachmentsMap", jCurrentTimeMillis);
            map.putAll(map2);
            i6++;
            i4 = 0;
        }
        return map;
    }

    public enum DBAttachmentColumn implements MarkDb {
        COLUMN_UUID(UserBox.TYPE, "TEXT NOT NULL"),
        COLUMN_LOCAL_URI("local_uri", "TEXT"),
        COLUMN_REMOTE_URI("remote_uri", "TEXT"),
        COLUMN_SIZE("size", "BIGINT"),
        COLUMN_TYPE("type", "TEXT"),
        COLUMN_HASH("hash", "TEXT"),
        COLUMN_INDEX("position", "INTEGER"),
        COLUMN_STATUS("status", "INTEGER"),
        COLUMN_EXT("ext", "TEXT"),
        COLUMN_DISPLAY_TYPE("display_type", "TEXT"),
        COLUMN_MIME_TYPE("mime_type", "TEXT");

        public final String key;
        public final String type;

        DBAttachmentColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }
}
