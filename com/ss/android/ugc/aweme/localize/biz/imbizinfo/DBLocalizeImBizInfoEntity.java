package com.ss.android.ugc.aweme.localize.biz.imbizinfo;

import androidx.core.view.MotionEventCompat;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DBLocalizeImBizInfoEntity implements TableBinding<LocalizeImBizInfoEntity> {
    public static final DBLocalizeImBizInfoEntity INSTANCE;
    public static final Field<LocalizeImBizInfoEntity> aiAliasNickName;
    public static final Field<LocalizeImBizInfoEntity> aiDoubleAscriptionSecUid;
    public static final Field<LocalizeImBizInfoEntity> aiDoubleSecUid;
    public static final Field<LocalizeImBizInfoEntity> aiFormatDataString;
    public static final Field<LocalizeImBizInfoEntity> aiSignature;
    public static final Field<LocalizeImBizInfoEntity> aiSingleChat;
    public static final Binding baseBinding;
    public static final Field<LocalizeImBizInfoEntity> blessEndTime;
    public static final Field<LocalizeImBizInfoEntity> botExtraInfoStr;
    public static final Field<LocalizeImBizInfoEntity> deleted;
    public static final Field<LocalizeImBizInfoEntity> hasEAccountRole;
    public static final Field<LocalizeImBizInfoEntity> imActiveLevel;
    public static final Field<LocalizeImBizInfoEntity> imRoleIdListString;
    public static final Field<LocalizeImBizInfoEntity> isAiDoubleMain;
    public static final Field<LocalizeImBizInfoEntity> isImageExempt;
    public static final Field<LocalizeImBizInfoEntity> isOverSeaUser;
    public static final Field<LocalizeImBizInfoEntity> lastUpdateUserLabelInfoTime;
    public static final Field<LocalizeImBizInfoEntity> modifyTime;
    public static final Field<LocalizeImBizInfoEntity> roleTag;
    public static final Field<LocalizeImBizInfoEntity> shareStatus;
    public static final Field<LocalizeImBizInfoEntity> syncTime;
    public static final Field<LocalizeImBizInfoEntity> uid;
    public static final Field<LocalizeImBizInfoEntity> webcastSpInfoString;

    @Override // com.tencent.wcdb.orm.TableBinding
    public boolean isAutoIncrement(LocalizeImBizInfoEntity object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void setLastInsertRowId(LocalizeImBizInfoEntity object, long j) {
        Intrinsics.checkNotNullParameter(object, "object");
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return baseBinding;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class<LocalizeImBizInfoEntity> bindingType() {
        return LocalizeImBizInfoEntity.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field<LocalizeImBizInfoEntity>[] allBindingFields() {
        return allFields();
    }

    @JvmStatic
    public static final Field<LocalizeImBizInfoEntity>[] allFields() {
        return new Field[]{deleted, syncTime, modifyTime, uid, aiDoubleAscriptionSecUid, aiDoubleSecUid, imActiveLevel, aiSingleChat, hasEAccountRole, isImageExempt, roleTag, aiAliasNickName, shareStatus, isOverSeaUser, isAiDoubleMain, blessEndTime, lastUpdateUserLabelInfoTime, botExtraInfoStr, webcastSpInfoString, imRoleIdListString, aiSignature, aiFormatDataString};
    }

    static {
        DBLocalizeImBizInfoEntity dBLocalizeImBizInfoEntity = new DBLocalizeImBizInfoEntity();
        INSTANCE = dBLocalizeImBizInfoEntity;
        Binding binding = new Binding();
        baseBinding = binding;
        Field<LocalizeImBizInfoEntity> field = new Field<>("deleted", dBLocalizeImBizInfoEntity, 1, false, false);
        deleted = field;
        ColumnType columnType = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field, columnType));
        Field<LocalizeImBizInfoEntity> field2 = new Field<>("sync_time", dBLocalizeImBizInfoEntity, 2, false, false);
        syncTime = field2;
        binding.addColumnDef(new ColumnDef(field2, columnType));
        Field<LocalizeImBizInfoEntity> field3 = new Field<>("modify_time", dBLocalizeImBizInfoEntity, 3, false, false);
        modifyTime = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        Field<LocalizeImBizInfoEntity> field4 = new Field<>("uid", dBLocalizeImBizInfoEntity, 4, false, true);
        uid = field4;
        ColumnType columnType2 = ColumnType.Text;
        ColumnDef columnDef = new ColumnDef(field4, columnType2);
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.primaryKey();
        columnDef.constraint(columnConstraint);
        binding.addColumnDef(columnDef);
        Field<LocalizeImBizInfoEntity> field5 = new Field<>("ai_double_ascription_sec_uid", dBLocalizeImBizInfoEntity, 5, false, false);
        aiDoubleAscriptionSecUid = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType2));
        Field<LocalizeImBizInfoEntity> field6 = new Field<>("ai_double_sec_uid", dBLocalizeImBizInfoEntity, 6, false, false);
        aiDoubleSecUid = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType2));
        Field<LocalizeImBizInfoEntity> field7 = new Field<>("im_activeness", dBLocalizeImBizInfoEntity, 7, false, false);
        imActiveLevel = field7;
        binding.addColumnDef(new ColumnDef(field7, columnType));
        Field<LocalizeImBizInfoEntity> field8 = new Field<>("ai_single_chat", dBLocalizeImBizInfoEntity, 8, false, false);
        aiSingleChat = field8;
        binding.addColumnDef(new ColumnDef(field8, columnType));
        Field<LocalizeImBizInfoEntity> field9 = new Field<>("has_e_account_role", dBLocalizeImBizInfoEntity, 9, false, false);
        hasEAccountRole = field9;
        binding.addColumnDef(new ColumnDef(field9, columnType));
        Field<LocalizeImBizInfoEntity> field10 = new Field<>("image_send_exempt", dBLocalizeImBizInfoEntity, 10, false, false);
        isImageExempt = field10;
        binding.addColumnDef(new ColumnDef(field10, columnType));
        Field<LocalizeImBizInfoEntity> field11 = new Field<>("role_tag", dBLocalizeImBizInfoEntity, 11, false, false);
        roleTag = field11;
        binding.addColumnDef(new ColumnDef(field11, columnType2));
        Field<LocalizeImBizInfoEntity> field12 = new Field<>("alias_nickname", dBLocalizeImBizInfoEntity, 12, false, false);
        aiAliasNickName = field12;
        binding.addColumnDef(new ColumnDef(field12, columnType2));
        Field<LocalizeImBizInfoEntity> field13 = new Field<>("can_share_message", dBLocalizeImBizInfoEntity, 13, false, false);
        shareStatus = field13;
        binding.addColumnDef(new ColumnDef(field13, columnType));
        Field<LocalizeImBizInfoEntity> field14 = new Field<>("is_im_oversea_user", dBLocalizeImBizInfoEntity, 14, false, false);
        isOverSeaUser = field14;
        binding.addColumnDef(new ColumnDef(field14, columnType));
        Field<LocalizeImBizInfoEntity> field15 = new Field<>("main_ai_double", dBLocalizeImBizInfoEntity, 15, false, false);
        isAiDoubleMain = field15;
        binding.addColumnDef(new ColumnDef(field15, columnType));
        Field<LocalizeImBizInfoEntity> field16 = new Field<>("bless_end_time", dBLocalizeImBizInfoEntity, 16, false, false);
        blessEndTime = field16;
        binding.addColumnDef(new ColumnDef(field16, columnType));
        Field<LocalizeImBizInfoEntity> field17 = new Field<>("user_label_last_update_time", dBLocalizeImBizInfoEntity, 17, false, false);
        lastUpdateUserLabelInfoTime = field17;
        binding.addColumnDef(new ColumnDef(field17, columnType));
        Field<LocalizeImBizInfoEntity> field18 = new Field<>("bot_extra_info", dBLocalizeImBizInfoEntity, 18, false, false);
        botExtraInfoStr = field18;
        binding.addColumnDef(new ColumnDef(field18, columnType2));
        Field<LocalizeImBizInfoEntity> field19 = new Field<>("webcast_sp_info", dBLocalizeImBizInfoEntity, 19, false, false);
        webcastSpInfoString = field19;
        binding.addColumnDef(new ColumnDef(field19, columnType2));
        Field<LocalizeImBizInfoEntity> field20 = new Field<>("im_role_ids", dBLocalizeImBizInfoEntity, 20, false, false);
        imRoleIdListString = field20;
        binding.addColumnDef(new ColumnDef(field20, columnType2));
        Field<LocalizeImBizInfoEntity> field21 = new Field<>("avatar_signature", dBLocalizeImBizInfoEntity, 21, false, false);
        aiSignature = field21;
        binding.addColumnDef(new ColumnDef(field21, columnType2));
        Field<LocalizeImBizInfoEntity> field22 = new Field<>("avatar_format", dBLocalizeImBizInfoEntity, 22, false, false);
        aiFormatDataString = field22;
        binding.addColumnDef(new ColumnDef(field22, columnType2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.wcdb.orm.TableBinding
    public <R extends LocalizeImBizInfoEntity> R extractObject(Field<LocalizeImBizInfoEntity>[] fields, PreparedStatement preparedStatement, Class<R> cls) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(preparedStatement, "preparedStatement");
        Intrinsics.checkNotNullParameter(cls, "cls");
        R rNewInstance = cls.newInstance();
        int i = 0;
        for (Field<LocalizeImBizInfoEntity> field : fields) {
            switch (field.getFieldId()) {
                case 1:
                    rNewInstance.setDeleted(preparedStatement.getInt(i));
                    break;
                case 2:
                    rNewInstance.setSyncTime(preparedStatement.getLong(i));
                    break;
                case 3:
                    rNewInstance.setModifyTime(preparedStatement.getLong(i));
                    break;
                case 4:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setUid(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setAiDoubleAscriptionSecUid(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setAiDoubleSecUid(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    rNewInstance.setImActiveLevel(preparedStatement.getInt(i));
                    break;
                case 8:
                    rNewInstance.setAiSingleChat(preparedStatement.getInt(i));
                    break;
                case 9:
                    rNewInstance.setHasEAccountRole(preparedStatement.getBool(i));
                    break;
                case 10:
                    rNewInstance.setImageExempt(preparedStatement.getBool(i));
                    break;
                case 11:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setRoleTag(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setAiAliasNickName(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    rNewInstance.setShareStatus(preparedStatement.getInt(i));
                    break;
                case 14:
                    rNewInstance.setOverSeaUser(preparedStatement.getInt(i));
                    break;
                case 15:
                    rNewInstance.setAiDoubleMain(preparedStatement.getBool(i));
                    break;
                case 16:
                    rNewInstance.setBlessEndTime(preparedStatement.getLong(i));
                    break;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    rNewInstance.setLastUpdateUserLabelInfoTime(preparedStatement.getLong(i));
                    break;
                case 18:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setBotExtraInfoStr(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 19:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setWebcastSpInfoString(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 20:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setImRoleIdListString(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 21:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setAiSignature(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setAiFormatDataString(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
            }
            i++;
        }
        Intrinsics.checkNotNull(rNewInstance);
        return rNewInstance;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(LocalizeImBizInfoEntity object, Field<LocalizeImBizInfoEntity> field, int i, PreparedStatement preparedStatement) {
        Intrinsics.checkNotNullParameter(object, "object");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(preparedStatement, "preparedStatement");
        switch (field.getFieldId()) {
            case 1:
                preparedStatement.bindInteger(object.getDeleted(), i);
                break;
            case 2:
                preparedStatement.bindInteger(object.getSyncTime(), i);
                break;
            case 3:
                preparedStatement.bindInteger(object.getModifyTime(), i);
                break;
            case 4:
                if (object.getUid() != null) {
                    preparedStatement.bindText(object.getUid(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 5:
                if (object.getAiDoubleAscriptionSecUid() != null) {
                    preparedStatement.bindText(object.getAiDoubleAscriptionSecUid(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 6:
                if (object.getAiDoubleSecUid() != null) {
                    preparedStatement.bindText(object.getAiDoubleSecUid(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 7:
                preparedStatement.bindInteger(object.getImActiveLevel(), i);
                break;
            case 8:
                preparedStatement.bindInteger(object.getAiSingleChat(), i);
                break;
            case 9:
                preparedStatement.bindBool(object.getHasEAccountRole(), i);
                break;
            case 10:
                preparedStatement.bindBool(object.isImageExempt(), i);
                break;
            case 11:
                if (object.getRoleTag() != null) {
                    preparedStatement.bindText(object.getRoleTag(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 12:
                if (object.getAiAliasNickName() != null) {
                    preparedStatement.bindText(object.getAiAliasNickName(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 13:
                preparedStatement.bindInteger(object.getShareStatus(), i);
                break;
            case 14:
                preparedStatement.bindInteger(object.isOverSeaUser(), i);
                break;
            case 15:
                preparedStatement.bindBool(object.isAiDoubleMain(), i);
                break;
            case 16:
                preparedStatement.bindInteger(object.getBlessEndTime(), i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                preparedStatement.bindInteger(object.getLastUpdateUserLabelInfoTime(), i);
                break;
            case 18:
                if (object.getBotExtraInfoStr() != null) {
                    preparedStatement.bindText(object.getBotExtraInfoStr(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 19:
                if (object.getWebcastSpInfoString() != null) {
                    preparedStatement.bindText(object.getWebcastSpInfoString(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 20:
                if (object.getImRoleIdListString() != null) {
                    preparedStatement.bindText(object.getImRoleIdListString(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 21:
                if (object.getAiSignature() != null) {
                    preparedStatement.bindText(object.getAiSignature(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case MotionEventCompat.AXIS_GAS /* 22 */:
                if (object.getAiFormatDataString() != null) {
                    preparedStatement.bindText(object.getAiFormatDataString(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
        }
    }
}
