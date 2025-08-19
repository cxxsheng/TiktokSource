package com.bytedance.im.core.internal.db.base;

import O.O;
import X.C20416214nt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.exp.ImDbReconstructSettingV2Settings;
import com.bytedance.im.core.internal.db.IMAttachmentDao;
import com.bytedance.im.core.internal.db.IMBaseConversationDao;
import com.bytedance.im.core.internal.db.IMConversationMemberDao;
import com.bytedance.im.core.internal.db.IMMsgDao;
import com.bytedance.im.core.internal.db.IMMsgPropertyDao;
import com.bytedance.im.core.internal.db.IMNormalConversationDao;
import com.bytedance.im.core.internal.db.base.IMDBUpgradeHelper;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes37.dex */
public class IMDBUpgradeHelper extends SingleDaoProvider {
    public IMDBUpgradeHelper(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void B3(Throwable th) {
        try {
            IMMonitor.LIZLLL(this.imSdkContext, th);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.i.co.in.db.ba.imd3", "moexc", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void A3(ISQLiteDatabase iSQLiteDatabase) {
        try {
            iSQLiteDatabase.execSQL(((IMNormalConversationDao) getInstance(IMNormalConversationDao.class)).x3("temp_fu"));
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder("insert or replace into temp_fu(");
            int i = 0;
            for (IMBaseConversationDao.DBReBuildConversationColumn dBReBuildConversationColumn : IMBaseConversationDao.DBReBuildConversationColumn.values()) {
                if (i == IMBaseConversationDao.DBReBuildConversationColumn.values().length - 1) {
                    sb.append(dBReBuildConversationColumn.key);
                    sb.append(")");
                } else {
                    sb.append(dBReBuildConversationColumn.key);
                    sb.append(", ");
                    i++;
                }
            }
            sb.append(" select ");
            int i2 = 0;
            for (IMBaseConversationDao.DBReBuildConversationColumn dBReBuildConversationColumn2 : IMBaseConversationDao.DBReBuildConversationColumn.values()) {
                if (i2 == IMBaseConversationDao.DBReBuildConversationColumn.values().length - 1) {
                    sb.append(dBReBuildConversationColumn2.key);
                } else {
                    sb.append(dBReBuildConversationColumn2.key);
                    sb.append(", ");
                    i2++;
                }
            }
            sb.append(" from ");
            sb.append("conversation_list");
            iSQLiteDatabase.execSQL(sb.toString());
            iSQLiteDatabase.execSQL("alter table conversation_list rename to temp_conv");
            iSQLiteDatabase.execSQL("alter table temp_fu rename to conversation_list");
            iSQLiteDatabase.execSQL("drop table if exists temp_conv");
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fixSQLType time cost: ");
            sb2.append(jCurrentTimeMillis2);
            logi(StringBuilderCache.release(sb2));
            getIMPerfMonitor().x3(jCurrentTimeMillis2, null, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.ba.imd3", "fixsqlty", "java/lang/Throwable", ProfileManager.VERSION);
            loge("fixSQLType exception", th);
            getIMPerfMonitor().x3(0L, th, false);
        }
    }

    public final void F3(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
        if (i < 21) {
            IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
            y3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn.key, dBConversationColumn.type, GeckoXAdapter.INVALID_BUCKET_ID);
        } else if (i >= 30) {
            return;
        }
        IMBaseConversationDao.DBConversationColumn dBConversationColumn2 = IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V2;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn2.key, dBConversationColumn2.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn3 = IMBaseConversationDao.DBConversationColumn.COLUMN_MAX_INDEX_V2;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn3.key, dBConversationColumn3.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn4 = IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V2;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn4.key, dBConversationColumn4.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn5 = IMBaseConversationDao.DBConversationColumn.COLUMN_BADGE_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn5.key, dBConversationColumn5.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn6 = IMBaseConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn6.key, dBConversationColumn6.type);
        IMMsgDao.DBMsgColumn dBMsgColumn = IMMsgDao.DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
        x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn.key, dBMsgColumn.type);
        z3(iSQLiteDatabase, i, i2, m3().getCreator());
        z3(iSQLiteDatabase, i, i2, m3().getIndexCreator());
    }

    public final void D3(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
        if (i == 1) {
            IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_MEMBER_COUNT;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn.key, dBConversationColumn.type);
        } else {
            if (i > 2) {
                if (i > 3) {
                    if (i > 4) {
                        if (i == 5) {
                            IIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn = IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_FAVORITE;
                            x3(iSQLiteDatabase, i, i2, "conversation_setting", dBConversationSettingColumn.key, dBConversationSettingColumn.type);
                        } else {
                            if (i > 6) {
                                if (i >= 9) {
                                    if (i >= 10) {
                                        return;
                                    }
                                }
                                IMConversationMemberDao.DBParticipantColumn dBParticipantColumn = IMConversationMemberDao.DBParticipantColumn.COLUMN_SEC_UID;
                                x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn.key, dBParticipantColumn.type);
                            }
                            z3(iSQLiteDatabase, i, i2, r3().getCreator());
                            IMConversationMemberDao.DBParticipantColumn dBParticipantColumn2 = IMConversationMemberDao.DBParticipantColumn.COLUMN_SEC_UID;
                            x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn2.key, dBParticipantColumn2.type);
                        }
                    }
                    IMAttachmentDao.DBAttachmentColumn dBAttachmentColumn = IMAttachmentDao.DBAttachmentColumn.COLUMN_DISPLAY_TYPE;
                    x3(iSQLiteDatabase, i, i2, "attchment", dBAttachmentColumn.key, dBAttachmentColumn.type);
                    IMAttachmentDao.DBAttachmentColumn dBAttachmentColumn2 = IMAttachmentDao.DBAttachmentColumn.COLUMN_MIME_TYPE;
                    x3(iSQLiteDatabase, i, i2, "attchment", dBAttachmentColumn2.key, dBAttachmentColumn2.type);
                    z3(iSQLiteDatabase, i, i2, r3().getCreator());
                    IMConversationMemberDao.DBParticipantColumn dBParticipantColumn22 = IMConversationMemberDao.DBParticipantColumn.COLUMN_SEC_UID;
                    x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn22.key, dBParticipantColumn22.type);
                }
                z3(iSQLiteDatabase, i, i2, k3().getCreator());
                z3(iSQLiteDatabase, i, i2, p3().getCreator());
                IMAttachmentDao.DBAttachmentColumn dBAttachmentColumn3 = IMAttachmentDao.DBAttachmentColumn.COLUMN_DISPLAY_TYPE;
                x3(iSQLiteDatabase, i, i2, "attchment", dBAttachmentColumn3.key, dBAttachmentColumn3.type);
                IMAttachmentDao.DBAttachmentColumn dBAttachmentColumn22 = IMAttachmentDao.DBAttachmentColumn.COLUMN_MIME_TYPE;
                x3(iSQLiteDatabase, i, i2, "attchment", dBAttachmentColumn22.key, dBAttachmentColumn22.type);
                z3(iSQLiteDatabase, i, i2, r3().getCreator());
                IMConversationMemberDao.DBParticipantColumn dBParticipantColumn222 = IMConversationMemberDao.DBParticipantColumn.COLUMN_SEC_UID;
                x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn222.key, dBParticipantColumn222.type);
            }
            IMBaseConversationDao.DBConversationColumn dBConversationColumn2 = IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn2.key, dBConversationColumn2.type);
            z3(iSQLiteDatabase, i, i2, k3().getCreator());
            z3(iSQLiteDatabase, i, i2, p3().getCreator());
            IMAttachmentDao.DBAttachmentColumn dBAttachmentColumn32 = IMAttachmentDao.DBAttachmentColumn.COLUMN_DISPLAY_TYPE;
            x3(iSQLiteDatabase, i, i2, "attchment", dBAttachmentColumn32.key, dBAttachmentColumn32.type);
            IMAttachmentDao.DBAttachmentColumn dBAttachmentColumn222 = IMAttachmentDao.DBAttachmentColumn.COLUMN_MIME_TYPE;
            x3(iSQLiteDatabase, i, i2, "attchment", dBAttachmentColumn222.key, dBAttachmentColumn222.type);
            z3(iSQLiteDatabase, i, i2, r3().getCreator());
            IMConversationMemberDao.DBParticipantColumn dBParticipantColumn2222 = IMConversationMemberDao.DBParticipantColumn.COLUMN_SEC_UID;
            x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn2222.key, dBParticipantColumn2222.type);
        }
        IMMsgDao.DBMsgColumn dBMsgColumn = IMMsgDao.DBMsgColumn.COLUMN_READ_STATUS;
        x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn.key, dBMsgColumn.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn22 = IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn22.key, dBConversationColumn22.type);
        z3(iSQLiteDatabase, i, i2, k3().getCreator());
        z3(iSQLiteDatabase, i, i2, p3().getCreator());
        IMAttachmentDao.DBAttachmentColumn dBAttachmentColumn322 = IMAttachmentDao.DBAttachmentColumn.COLUMN_DISPLAY_TYPE;
        x3(iSQLiteDatabase, i, i2, "attchment", dBAttachmentColumn322.key, dBAttachmentColumn322.type);
        IMAttachmentDao.DBAttachmentColumn dBAttachmentColumn2222 = IMAttachmentDao.DBAttachmentColumn.COLUMN_MIME_TYPE;
        x3(iSQLiteDatabase, i, i2, "attchment", dBAttachmentColumn2222.key, dBAttachmentColumn2222.type);
        z3(iSQLiteDatabase, i, i2, r3().getCreator());
        IMConversationMemberDao.DBParticipantColumn dBParticipantColumn22222 = IMConversationMemberDao.DBParticipantColumn.COLUMN_SEC_UID;
        x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn22222.key, dBParticipantColumn22222.type);
    }

    public final void G3(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
        if (i < 32) {
            z3(iSQLiteDatabase, i, i2, t3().getCreator());
            for (String str : t3().getIndexCreator()) {
                z3(iSQLiteDatabase, i, i2, str);
            }
        } else {
            if (i >= 34) {
                if (i >= 35) {
                    if (i >= 36) {
                        if (i >= 37) {
                            if (i >= 39) {
                                if (i >= 40) {
                                    return;
                                }
                            }
                            IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID;
                            x3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn.key, dBConversationCoreColumn.type);
                        }
                        IMMsgDao.DBMsgColumn dBMsgColumn = IMMsgDao.DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX;
                        x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn.key, dBMsgColumn.type);
                        IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn2 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID;
                        x3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn2.key, dBConversationCoreColumn2.type);
                    }
                    z3(iSQLiteDatabase, i, i2, j3().getIndexCreator());
                    IMMsgDao.DBMsgColumn dBMsgColumn2 = IMMsgDao.DBMsgColumn.COLUMN_TABLE_FLAG;
                    x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn2.key, dBMsgColumn2.type);
                    IMMsgDao.DBMsgColumn dBMsgColumn3 = IMMsgDao.DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX;
                    x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn3.key, dBMsgColumn3.type);
                    IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn22 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID;
                    x3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn22.key, dBConversationCoreColumn22.type);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create index USER_ID_INDEX on participant(");
                sb.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_ID.key);
                sb.append(")");
                z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb));
                z3(iSQLiteDatabase, i, i2, j3().getIndexCreator());
                IMMsgDao.DBMsgColumn dBMsgColumn22 = IMMsgDao.DBMsgColumn.COLUMN_TABLE_FLAG;
                x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn22.key, dBMsgColumn22.type);
                IMMsgDao.DBMsgColumn dBMsgColumn32 = IMMsgDao.DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX;
                x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn32.key, dBMsgColumn32.type);
                IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn222 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID;
                x3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn222.key, dBConversationCoreColumn222.type);
            }
            IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_BOX;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn.key, dBConversationColumn.type);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create index USER_ID_INDEX on participant(");
            sb2.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_ID.key);
            sb2.append(")");
            z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb2));
            z3(iSQLiteDatabase, i, i2, j3().getIndexCreator());
            IMMsgDao.DBMsgColumn dBMsgColumn222 = IMMsgDao.DBMsgColumn.COLUMN_TABLE_FLAG;
            x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn222.key, dBMsgColumn222.type);
            IMMsgDao.DBMsgColumn dBMsgColumn322 = IMMsgDao.DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX;
            x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn322.key, dBMsgColumn322.type);
            IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn2222 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID;
            x3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn2222.key, dBConversationCoreColumn2222.type);
        }
        IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn3 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE;
        x3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn3.key, dBConversationCoreColumn3.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn2 = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_BOX;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn2.key, dBConversationColumn2.type);
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("create index USER_ID_INDEX on participant(");
        sb22.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_ID.key);
        sb22.append(")");
        z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb22));
        z3(iSQLiteDatabase, i, i2, j3().getIndexCreator());
        IMMsgDao.DBMsgColumn dBMsgColumn2222 = IMMsgDao.DBMsgColumn.COLUMN_TABLE_FLAG;
        x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn2222.key, dBMsgColumn2222.type);
        IMMsgDao.DBMsgColumn dBMsgColumn3222 = IMMsgDao.DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX;
        x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn3222.key, dBMsgColumn3222.type);
        IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn22222 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID;
        x3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn22222.key, dBConversationCoreColumn22222.type);
    }

    public final void I3(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
        if (i < 51) {
            IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn.key, dBConversationColumn.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn2 = IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_DOWNGRADE;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn2.key, dBConversationColumn2.type);
        } else {
            if (i >= 52) {
                if (i >= 53) {
                    if (i >= 54) {
                        if (i >= 55) {
                            if (i >= 57) {
                                if (i >= 58) {
                                    if (i >= 59) {
                                        if (i >= 60) {
                                            return;
                                        }
                                    }
                                    IMBaseConversationDao.DBConversationColumn dBConversationColumn3 = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED;
                                    x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn3.key, dBConversationColumn3.type);
                                }
                                IMConversationMemberDao.DBParticipantColumn dBParticipantColumn = IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_INFO_EXT;
                                x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn.key, dBParticipantColumn.type);
                                z3(iSQLiteDatabase, i, i2, v3().getCreator());
                                IMBaseConversationDao.DBConversationColumn dBConversationColumn32 = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED;
                                x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn32.key, dBConversationColumn32.type);
                            }
                            IMBaseConversationDao.DBConversationColumn dBConversationColumn4 = IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID;
                            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn4.key, dBConversationColumn4.type);
                            IMConversationMemberDao.DBParticipantColumn dBParticipantColumn2 = IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_INFO_EXT;
                            x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn2.key, dBParticipantColumn2.type);
                            z3(iSQLiteDatabase, i, i2, v3().getCreator());
                            IMBaseConversationDao.DBConversationColumn dBConversationColumn322 = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED;
                            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn322.key, dBConversationColumn322.type);
                        }
                        IMBaseConversationDao.DBConversationColumn dBConversationColumn5 = IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR;
                        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn5.key, dBConversationColumn5.type);
                        IMMsgDao.DBMsgColumn dBMsgColumn = IMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR;
                        x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn.key, dBMsgColumn.type);
                        IMBaseConversationDao.DBConversationColumn dBConversationColumn42 = IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID;
                        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn42.key, dBConversationColumn42.type);
                        IMConversationMemberDao.DBParticipantColumn dBParticipantColumn22 = IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_INFO_EXT;
                        x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn22.key, dBParticipantColumn22.type);
                        z3(iSQLiteDatabase, i, i2, v3().getCreator());
                        IMBaseConversationDao.DBConversationColumn dBConversationColumn3222 = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED;
                        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn3222.key, dBConversationColumn3222.type);
                    }
                    IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE;
                    y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn.key, dBConversationCoreColumn.type, "0");
                    IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn2 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME;
                    y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn2.key, dBConversationCoreColumn2.type, "0");
                    IMBaseConversationDao.DBConversationColumn dBConversationColumn52 = IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR;
                    x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn52.key, dBConversationColumn52.type);
                    IMMsgDao.DBMsgColumn dBMsgColumn2 = IMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR;
                    x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn2.key, dBMsgColumn2.type);
                    IMBaseConversationDao.DBConversationColumn dBConversationColumn422 = IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID;
                    x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn422.key, dBConversationColumn422.type);
                    IMConversationMemberDao.DBParticipantColumn dBParticipantColumn222 = IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_INFO_EXT;
                    x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn222.key, dBParticipantColumn222.type);
                    z3(iSQLiteDatabase, i, i2, v3().getCreator());
                    IMBaseConversationDao.DBConversationColumn dBConversationColumn32222 = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED;
                    x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn32222.key, dBConversationColumn32222.type);
                }
                IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn3 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME;
                y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn3.key, dBConversationCoreColumn3.type, "0");
                IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn4 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE;
                y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn4.key, dBConversationCoreColumn4.type, "0");
                IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn22 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME;
                y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn22.key, dBConversationCoreColumn22.type, "0");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn522 = IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR;
                x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn522.key, dBConversationColumn522.type);
                IMMsgDao.DBMsgColumn dBMsgColumn22 = IMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR;
                x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn22.key, dBMsgColumn22.type);
                IMBaseConversationDao.DBConversationColumn dBConversationColumn4222 = IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID;
                x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn4222.key, dBConversationColumn4222.type);
                IMConversationMemberDao.DBParticipantColumn dBParticipantColumn2222 = IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_INFO_EXT;
                x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn2222.key, dBParticipantColumn2222.type);
                z3(iSQLiteDatabase, i, i2, v3().getCreator());
                IMBaseConversationDao.DBConversationColumn dBConversationColumn322222 = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED;
                x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn322222.key, dBConversationColumn322222.type);
            }
            IMBaseConversationDao.DBConversationColumn dBConversationColumn6 = IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn6.key, dBConversationColumn6.type);
            IMConversationMemberDao.DBParticipantColumn dBParticipantColumn3 = IMConversationMemberDao.DBParticipantColumn.COLUMN_MENTION_TIME;
            y3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn3.key, dBParticipantColumn3.type, "0");
            IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn32 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME;
            y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn32.key, dBConversationCoreColumn32.type, "0");
            IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn42 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE;
            y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn42.key, dBConversationCoreColumn42.type, "0");
            IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn222 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME;
            y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn222.key, dBConversationCoreColumn222.type, "0");
            IMBaseConversationDao.DBConversationColumn dBConversationColumn5222 = IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn5222.key, dBConversationColumn5222.type);
            IMMsgDao.DBMsgColumn dBMsgColumn222 = IMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR;
            x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn222.key, dBMsgColumn222.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn42222 = IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn42222.key, dBConversationColumn42222.type);
            IMConversationMemberDao.DBParticipantColumn dBParticipantColumn22222 = IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_INFO_EXT;
            x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn22222.key, dBParticipantColumn22222.type);
            z3(iSQLiteDatabase, i, i2, v3().getCreator());
            IMBaseConversationDao.DBConversationColumn dBConversationColumn3222222 = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn3222222.key, dBConversationColumn3222222.type);
        }
        IMBaseConversationDao.DBConversationColumn dBConversationColumn7 = IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_VERSION;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn7.key, dBConversationColumn7.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn62 = IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn62.key, dBConversationColumn62.type);
        IMConversationMemberDao.DBParticipantColumn dBParticipantColumn32 = IMConversationMemberDao.DBParticipantColumn.COLUMN_MENTION_TIME;
        y3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn32.key, dBParticipantColumn32.type, "0");
        IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn322 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME;
        y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn322.key, dBConversationCoreColumn322.type, "0");
        IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn422 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE;
        y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn422.key, dBConversationCoreColumn422.type, "0");
        IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn2222 = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME;
        y3(iSQLiteDatabase, i, i2, "conversation_core", dBConversationCoreColumn2222.key, dBConversationCoreColumn2222.type, "0");
        IMBaseConversationDao.DBConversationColumn dBConversationColumn52222 = IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn52222.key, dBConversationColumn52222.type);
        IMMsgDao.DBMsgColumn dBMsgColumn2222 = IMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR;
        x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn2222.key, dBMsgColumn2222.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn422222 = IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn422222.key, dBConversationColumn422222.type);
        IMConversationMemberDao.DBParticipantColumn dBParticipantColumn222222 = IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_INFO_EXT;
        x3(iSQLiteDatabase, i, i2, "participant", dBParticipantColumn222222.key, dBParticipantColumn222222.type);
        z3(iSQLiteDatabase, i, i2, v3().getCreator());
        IMBaseConversationDao.DBConversationColumn dBConversationColumn32222222 = IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn32222222.key, dBConversationColumn32222222.type);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E3(com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.base.IMDBUpgradeHelper.E3(com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase, int, int):void");
    }

    public final void J3(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
        if (i < 61) {
            IMMsgDao.DBMsgColumn dBMsgColumn = IMMsgDao.DBMsgColumn.COLUMN_CONTENT_BYTE;
            x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn.key, dBMsgColumn.type);
        } else {
            if (i >= 63) {
                if (i >= 64) {
                    if (i >= 65) {
                        if (i >= 66) {
                            if (i >= 67) {
                                if (i >= 69) {
                                    if (i >= 70) {
                                        return;
                                    }
                                }
                                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_ai");
                                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_au");
                                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bu");
                            }
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_ad");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_au");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bd");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_au_name");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_ai_name");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ad");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_au");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ai");
                            z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_group_index_table");
                            z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_msg_index_table_new");
                            z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_search_msg_biz");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_ai");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_au");
                            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bu");
                        }
                        IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS;
                        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn.key, dBConversationColumn.type);
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_ad");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_au");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bd");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_au_name");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_ai_name");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ad");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_au");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ai");
                        z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_group_index_table");
                        z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_msg_index_table_new");
                        z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_search_msg_biz");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_ai");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_au");
                        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bu");
                    }
                    iSQLiteDatabase.execSQL(q3().getCreator());
                    IMBaseConversationDao.DBConversationColumn dBConversationColumn2 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS;
                    x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn2.key, dBConversationColumn2.type);
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_ad");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_au");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bd");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_au_name");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_ai_name");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ad");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_au");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ai");
                    z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_group_index_table");
                    z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_msg_index_table_new");
                    z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_search_msg_biz");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_ai");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_au");
                    z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bu");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CREATE INDEX IF NOT EXISTS msg_conversation_index_v2_index ON msg(");
                IMMsgDao.DBMsgColumn dBMsgColumn2 = IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID;
                sb.append(dBMsgColumn2.key);
                sb.append(", ");
                sb.append(IMMsgDao.DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
                sb.append(")");
                z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CREATE INDEX IF NOT EXISTS msg_conversation_sort_order_create_time ON msg(");
                sb2.append(dBMsgColumn2.key);
                sb2.append(", ");
                sb2.append(IMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb2.append(", ");
                sb2.append(IMMsgDao.DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb2.append(")");
                z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("CREATE INDEX IF NOT EXISTS conversation_list_deleted_stranger_sort_order_index ON conversation_list(");
                sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key);
                sb3.append(")");
                z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("CREATE INDEX IF NOT EXISTS msg_property_new_uuid_create_time ON msg_property_new(");
                sb4.append(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID.key);
                sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb4.append(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CREATE_TIME.key);
                sb4.append(")");
                z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("CREATE INDEX IF NOT EXISTS participant_conversation_sort_order_index ON participant(");
                sb5.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb5.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_SORT_ORDER.key);
                sb5.append(")");
                z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb5));
                iSQLiteDatabase.execSQL(q3().getCreator());
                IMBaseConversationDao.DBConversationColumn dBConversationColumn22 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS;
                x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn22.key, dBConversationColumn22.type);
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_ad");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_au");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bd");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_au_name");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_ai_name");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ad");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_au");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ai");
                z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_group_index_table");
                z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_msg_index_table_new");
                z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_search_msg_biz");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_ai");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_au");
                z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bu");
            }
            IMMsgDao.DBMsgColumn dBMsgColumn3 = IMMsgDao.DBMsgColumn.COLUMN_THREAD_ID;
            x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn3.key, dBMsgColumn3.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn3 = IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_UUID;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn3.key, dBConversationColumn3.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn4 = IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_ID;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn4.key, dBConversationColumn4.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn5 = IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn5.key, dBConversationColumn5.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn6 = IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn6.key, dBConversationColumn6.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn7 = IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn7.key, dBConversationColumn7.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn8 = IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn8.key, dBConversationColumn8.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn9 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn9.key, dBConversationColumn9.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn10 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn10.key, dBConversationColumn10.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn11 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn11.key, dBConversationColumn11.type);
            IMBaseConversationDao.DBConversationColumn dBConversationColumn12 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn12.key, dBConversationColumn12.type);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("CREATE INDEX IF NOT EXISTS msg_conversation_index_v2_index ON msg(");
            IMMsgDao.DBMsgColumn dBMsgColumn22 = IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID;
            sb6.append(dBMsgColumn22.key);
            sb6.append(", ");
            sb6.append(IMMsgDao.DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
            sb6.append(")");
            z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb6));
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("CREATE INDEX IF NOT EXISTS msg_conversation_sort_order_create_time ON msg(");
            sb22.append(dBMsgColumn22.key);
            sb22.append(", ");
            sb22.append(IMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb22.append(", ");
            sb22.append(IMMsgDao.DBMsgColumn.COLUMN_CREATE_TIME.key);
            sb22.append(")");
            z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb22));
            StringBuilder sb32 = StringBuilderCache.get();
            sb32.append("CREATE INDEX IF NOT EXISTS conversation_list_deleted_stranger_sort_order_index ON conversation_list(");
            sb32.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
            sb32.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb32.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
            sb32.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb32.append(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key);
            sb32.append(")");
            z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb32));
            StringBuilder sb42 = StringBuilderCache.get();
            sb42.append("CREATE INDEX IF NOT EXISTS msg_property_new_uuid_create_time ON msg_property_new(");
            sb42.append(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID.key);
            sb42.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb42.append(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CREATE_TIME.key);
            sb42.append(")");
            z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb42));
            StringBuilder sb52 = StringBuilderCache.get();
            sb52.append("CREATE INDEX IF NOT EXISTS participant_conversation_sort_order_index ON participant(");
            sb52.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
            sb52.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb52.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_SORT_ORDER.key);
            sb52.append(")");
            z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb52));
            iSQLiteDatabase.execSQL(q3().getCreator());
            IMBaseConversationDao.DBConversationColumn dBConversationColumn222 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS;
            x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn222.key, dBConversationColumn222.type);
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_ad");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_au");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bd");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_au_name");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_ai_name");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ad");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_au");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ai");
            z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_group_index_table");
            z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_msg_index_table_new");
            z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_search_msg_biz");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_ai");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_au");
            z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bu");
        }
        z3(iSQLiteDatabase, i, i2, g3().getCreator());
        z3(iSQLiteDatabase, i, i2, h3().getCreator());
        IMMsgDao.DBMsgColumn dBMsgColumn32 = IMMsgDao.DBMsgColumn.COLUMN_THREAD_ID;
        x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn32.key, dBMsgColumn32.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn32 = IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_UUID;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn32.key, dBConversationColumn32.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn42 = IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_ID;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn42.key, dBConversationColumn42.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn52 = IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn52.key, dBConversationColumn52.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn62 = IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn62.key, dBConversationColumn62.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn72 = IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn72.key, dBConversationColumn72.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn82 = IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn82.key, dBConversationColumn82.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn92 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn92.key, dBConversationColumn92.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn102 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn102.key, dBConversationColumn102.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn112 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn112.key, dBConversationColumn112.type);
        IMBaseConversationDao.DBConversationColumn dBConversationColumn122 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn122.key, dBConversationColumn122.type);
        StringBuilder sb62 = StringBuilderCache.get();
        sb62.append("CREATE INDEX IF NOT EXISTS msg_conversation_index_v2_index ON msg(");
        IMMsgDao.DBMsgColumn dBMsgColumn222 = IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID;
        sb62.append(dBMsgColumn222.key);
        sb62.append(", ");
        sb62.append(IMMsgDao.DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
        sb62.append(")");
        z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb62));
        StringBuilder sb222 = StringBuilderCache.get();
        sb222.append("CREATE INDEX IF NOT EXISTS msg_conversation_sort_order_create_time ON msg(");
        sb222.append(dBMsgColumn222.key);
        sb222.append(", ");
        sb222.append(IMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.key);
        sb222.append(", ");
        sb222.append(IMMsgDao.DBMsgColumn.COLUMN_CREATE_TIME.key);
        sb222.append(")");
        z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb222));
        StringBuilder sb322 = StringBuilderCache.get();
        sb322.append("CREATE INDEX IF NOT EXISTS conversation_list_deleted_stranger_sort_order_index ON conversation_list(");
        sb322.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
        sb322.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb322.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
        sb322.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb322.append(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key);
        sb322.append(")");
        z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb322));
        StringBuilder sb422 = StringBuilderCache.get();
        sb422.append("CREATE INDEX IF NOT EXISTS msg_property_new_uuid_create_time ON msg_property_new(");
        sb422.append(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID.key);
        sb422.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb422.append(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CREATE_TIME.key);
        sb422.append(")");
        z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb422));
        StringBuilder sb522 = StringBuilderCache.get();
        sb522.append("CREATE INDEX IF NOT EXISTS participant_conversation_sort_order_index ON participant(");
        sb522.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        sb522.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb522.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_SORT_ORDER.key);
        sb522.append(")");
        z3(iSQLiteDatabase, i, i2, StringBuilderCache.release(sb522));
        iSQLiteDatabase.execSQL(q3().getCreator());
        IMBaseConversationDao.DBConversationColumn dBConversationColumn2222 = IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS;
        x3(iSQLiteDatabase, i, i2, "conversation_list", dBConversationColumn2222.key, dBConversationColumn2222.type);
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_ad");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS msg_au");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bd");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_au_name");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_core_ai_name");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ad");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_au");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS fsmb_ai");
        z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_group_index_table");
        z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_msg_index_table_new");
        z3(iSQLiteDatabase, i, i2, "DROP TABLE IF EXISTS fts_search_msg_biz");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_ai");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_au");
        z3(iSQLiteDatabase, i, i2, "DROP TRIGGER IF EXISTS conversation_bu");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|2|(5:82|4|(3:6|(2:8|100)(2:9|99)|10)|98|11)(16:12|(15:14|(14:16|(0)|19|78|(6:90|26|80|27|28|(1:30)(1:38))(8:45|(7:47|(2:49|(1:102))|51|(1:53)|92|76|77)|75|51|(0)|92|76|77)|86|54|(6:88|56|(6:59|84|60|(3:94|62|97)(1:96)|95|57)|93|63|(1:65))|75|51|(0)|92|76|77)|18|19|78|(0)(0)|86|54|(0)|75|51|(0)|92|76|77)|25|18|19|78|(0)(0)|86|54|(0)|75|51|(0)|92|76|77)|24|25|18|19|78|(0)(0)|86|54|(0)|75|51|(0)|92|76|77|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01d6, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018c A[LOOP:0: B:52:0x018a->B:53:0x018c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H3(com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.base.IMDBUpgradeHelper.H3(com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase, int, int):void");
    }

    public final void z3(ISQLiteDatabase iSQLiteDatabase, final int i, final int i2, final String str) {
        try {
            iSQLiteDatabase.execSQL(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.ba.imd3", "exe1sqlsaf2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("execSQLSafety, ");
            sb.append(str);
            logi(StringBuilderCache.release(sb), th);
            B3(th);
            getExecutorFactory().LLIIIZ().execute(new Runnable() { // from class: X.14sI
                @Override // java.lang.Runnable
                public final void run() {
                    IMDBUpgradeHelper iMDBUpgradeHelper = this.a;
                    String str2 = str;
                    int i3 = i;
                    int i4 = i2;
                    Throwable th2 = th;
                    iMDBUpgradeHelper.getClass();
                    try {
                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMDBUpgradeHelper.imSdkContext);
                        teaEventMonitorBuilder.LIZ = "im_sdk_fatal_event";
                        teaEventMonitorBuilder.LIZ("execSQLSafety", Scene.SCENE_SERVICE);
                        teaEventMonitorBuilder.LIZ(str2, "sql");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(i3), "old_db_version");
                        teaEventMonitorBuilder.LIZ(Integer.valueOf(i4), "new_db_version");
                        teaEventMonitorBuilder.LIZ(th2.getMessage(), "error_msg");
                        teaEventMonitorBuilder.LIZ(IMMonitor.LIZ(th2), "error_stack");
                        teaEventMonitorBuilder.LJFF();
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.i.co.in.db.ba.imd3", "lam111sqlsaf8", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
            C20416214nt.LIZ(this.imSdkContext, th);
        }
    }

    public final void C3(ISQLiteDatabase iSQLiteDatabase, int i, int i2, boolean z) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMDBUpgradeHelperoldVersion:");
            sb.append(i);
            sb.append(", newVersion:");
            sb.append(i2);
            logi(StringBuilderCache.release(sb));
            D3(iSQLiteDatabase, i, i2);
            E3(iSQLiteDatabase, i, i2);
            F3(iSQLiteDatabase, i, i2);
            G3(iSQLiteDatabase, i, i2);
            H3(iSQLiteDatabase, i, i2);
            I3(iSQLiteDatabase, i, i2);
            J3(iSQLiteDatabase, i, i2);
            if (i < 71) {
                IMMsgDao.DBMsgColumn dBMsgColumn = IMMsgDao.DBMsgColumn.COLUMN_SUB_MSG_TYPE;
                x3(iSQLiteDatabase, i, i2, "msg", dBMsgColumn.key, dBMsgColumn.type);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.ba.imd3", "oupg", "java/lang/Throwable", ProfileManager.VERSION);
            B3(th);
            logi("upgrade", th);
            getIMPerfMonitor().C3("im_db_upgrade_fail", ProfileManager.VERSION, null, th.getMessage(), z);
            if (ImDbReconstructSettingV2Settings.LIZ(this.imSdkContext).getEnableReConstructWhenUpgradeFailed()) {
                getIMClient().recover(true, "onUpgrade recover");
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_fatal_event";
            teaEventMonitorBuilder.LIZ("upgrade", Scene.SCENE_SERVICE);
            teaEventMonitorBuilder.LIZ(th.getMessage(), "error_msg");
            teaEventMonitorBuilder.LIZ(IMMonitor.LIZ(th), "error_stack");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "old_db_version");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "new_db_version");
            teaEventMonitorBuilder.LJFF();
            C20416214nt.LIZ(this.imSdkContext, th);
        }
    }

    public final void x3(ISQLiteDatabase iSQLiteDatabase, int i, int i2, String str, String str2, String str3) {
        y3(iSQLiteDatabase, i, i2, str, str2, str3, "");
    }

    public final void y3(ISQLiteDatabase iSQLiteDatabase, int i, int i2, String str, String str2, String str3, String str4) {
        try {
            String strC = O.C("alter table ", str, " add column ", str2, " ", str3);
            if (!str4.isEmpty()) {
                new StringBuilder();
                strC = O.C(strC, " default ", str4);
            }
            iSQLiteDatabase.execSQL(strC);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.ba.imd3", "altsaf2", "java/lang/Throwable", ProfileManager.VERSION);
            logi(O.C("alterSafety ", str, ", ", str2), th);
            B3(th);
            try {
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_fatal_event";
                teaEventMonitorBuilder.LIZ("alterSafety", Scene.SCENE_SERVICE);
                teaEventMonitorBuilder.LIZ(str, "table_name");
                teaEventMonitorBuilder.LIZ(str2, "column");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "old_db_version");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "new_db_version");
                teaEventMonitorBuilder.LIZ(th.getMessage(), "error_msg");
                teaEventMonitorBuilder.LIZ(IMMonitor.LIZ(th), "error_stack");
                teaEventMonitorBuilder.LJFF();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.i.co.in.db.ba.imd3", "altsaf2", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C20416214nt.LIZ(this.imSdkContext, th);
        }
    }
}
