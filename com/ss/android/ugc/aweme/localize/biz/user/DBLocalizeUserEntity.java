package com.ss.android.ugc.aweme.localize.biz.user;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DBLocalizeUserEntity implements TableBinding<LocalizeUserEntity> {
    public static final DBLocalizeUserEntity INSTANCE;
    public static final Field<LocalizeUserEntity> accountCertInfo;
    public static final Field<LocalizeUserEntity> avatarSmallString;
    public static final Field<LocalizeUserEntity> avatarThumbString;
    public static final Binding baseBinding;
    public static final Field<LocalizeUserEntity> commerceUserLevel;
    public static final Field<LocalizeUserEntity> customVerify;
    public static final Field<LocalizeUserEntity> deleted;
    public static final Field<LocalizeUserEntity> enterpriseVerifyReason;
    public static final Field<LocalizeUserEntity> followStatus;
    public static final Field<LocalizeUserEntity> followerStatus;
    public static final Field<LocalizeUserEntity> gender;
    public static final Field<LocalizeUserEntity> initialLetter;
    public static final Field<LocalizeUserEntity> mateAddPermission;
    public static final Field<LocalizeUserEntity> modifyTime;
    public static final Field<LocalizeUserEntity> needBuildFtsIndex;
    public static final Field<LocalizeUserEntity> nickNameInitial;
    public static final Field<LocalizeUserEntity> nickNamePinyin;
    public static final Field<LocalizeUserEntity> nickname;
    public static final Field<LocalizeUserEntity> remarkInitial;
    public static final Field<LocalizeUserEntity> remarkName;
    public static final Field<LocalizeUserEntity> remarkPinyin;
    public static final Field<LocalizeUserEntity> secUid;
    public static final Field<LocalizeUserEntity> secret;
    public static final Field<LocalizeUserEntity> shortId;
    public static final Field<LocalizeUserEntity> signature;
    public static final Field<LocalizeUserEntity> sortWeight;
    public static final Field<LocalizeUserEntity> syncTime;
    public static final Field<LocalizeUserEntity> uid;
    public static final Field<LocalizeUserEntity> uniqueId;
    public static final Field<LocalizeUserEntity> verificationType;

    @Override // com.tencent.wcdb.orm.TableBinding
    public boolean isAutoIncrement(LocalizeUserEntity object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void setLastInsertRowId(LocalizeUserEntity object, long j) {
        Intrinsics.checkNotNullParameter(object, "object");
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return baseBinding;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class<LocalizeUserEntity> bindingType() {
        return LocalizeUserEntity.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field<LocalizeUserEntity>[] allBindingFields() {
        return allFields();
    }

    @JvmStatic
    public static final Field<LocalizeUserEntity>[] allFields() {
        return new Field[]{uid, secUid, shortId, uniqueId, nickname, remarkName, sortWeight, initialLetter, remarkPinyin, remarkInitial, nickNamePinyin, nickNameInitial, followStatus, followerStatus, signature, customVerify, enterpriseVerifyReason, accountCertInfo, verificationType, secret, gender, commerceUserLevel, mateAddPermission, needBuildFtsIndex, avatarThumbString, avatarSmallString, deleted, syncTime, modifyTime};
    }

    static {
        DBLocalizeUserEntity dBLocalizeUserEntity = new DBLocalizeUserEntity();
        INSTANCE = dBLocalizeUserEntity;
        Binding binding = new Binding();
        baseBinding = binding;
        Field<LocalizeUserEntity> field = new Field<>("uid", dBLocalizeUserEntity, 1, false, true);
        uid = field;
        ColumnType columnType = ColumnType.Text;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.primaryKey();
        columnDef.constraint(columnConstraint);
        binding.addColumnDef(columnDef);
        Field<LocalizeUserEntity> field2 = new Field<>("sec_uid", dBLocalizeUserEntity, 2, false, false);
        secUid = field2;
        binding.addColumnDef(new ColumnDef(field2, columnType));
        StatementCreateIndex statementCreateIndex = new StatementCreateIndex();
        statementCreateIndex.ifNotExist();
        statementCreateIndex.indexedBy(field2);
        binding.addIndex("sec_uid_index", true, statementCreateIndex);
        Field<LocalizeUserEntity> field3 = new Field<>("short_id", dBLocalizeUserEntity, 3, false, false);
        shortId = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        Field<LocalizeUserEntity> field4 = new Field<>("unique_id", dBLocalizeUserEntity, 4, false, false);
        uniqueId = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType));
        Field<LocalizeUserEntity> field5 = new Field<>("nickname", dBLocalizeUserEntity, 5, false, false);
        nickname = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType));
        Field<LocalizeUserEntity> field6 = new Field<>("remark_name", dBLocalizeUserEntity, 6, false, false);
        remarkName = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType));
        Field<LocalizeUserEntity> field7 = new Field<>("sort_weight", dBLocalizeUserEntity, 7, false, false);
        sortWeight = field7;
        binding.addColumnDef(new ColumnDef(field7, columnType));
        Field<LocalizeUserEntity> field8 = new Field<>("init_letter", dBLocalizeUserEntity, 8, false, false);
        initialLetter = field8;
        binding.addColumnDef(new ColumnDef(field8, columnType));
        Field<LocalizeUserEntity> field9 = new Field<>("remark_py", dBLocalizeUserEntity, 9, false, false);
        remarkPinyin = field9;
        binding.addColumnDef(new ColumnDef(field9, columnType));
        Field<LocalizeUserEntity> field10 = new Field<>("remark_init_letter", dBLocalizeUserEntity, 10, false, false);
        remarkInitial = field10;
        binding.addColumnDef(new ColumnDef(field10, columnType));
        Field<LocalizeUserEntity> field11 = new Field<>("nickname_py", dBLocalizeUserEntity, 11, false, false);
        nickNamePinyin = field11;
        binding.addColumnDef(new ColumnDef(field11, columnType));
        Field<LocalizeUserEntity> field12 = new Field<>("nickname_init_letter", dBLocalizeUserEntity, 12, false, false);
        nickNameInitial = field12;
        binding.addColumnDef(new ColumnDef(field12, columnType));
        Field<LocalizeUserEntity> field13 = new Field<>("follow_status", dBLocalizeUserEntity, 13, false, false);
        followStatus = field13;
        ColumnType columnType2 = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field13, columnType2));
        Field<LocalizeUserEntity> field14 = new Field<>("follower_status", dBLocalizeUserEntity, 14, false, false);
        followerStatus = field14;
        binding.addColumnDef(new ColumnDef(field14, columnType2));
        Field<LocalizeUserEntity> field15 = new Field<>("signature", dBLocalizeUserEntity, 15, false, false);
        signature = field15;
        binding.addColumnDef(new ColumnDef(field15, columnType));
        Field<LocalizeUserEntity> field16 = new Field<>("custom_verify", dBLocalizeUserEntity, 16, false, false);
        customVerify = field16;
        binding.addColumnDef(new ColumnDef(field16, columnType));
        Field<LocalizeUserEntity> field17 = new Field<>("enterprise_verify_reason", dBLocalizeUserEntity, 17, false, false);
        enterpriseVerifyReason = field17;
        binding.addColumnDef(new ColumnDef(field17, columnType));
        Field<LocalizeUserEntity> field18 = new Field<>("account_cert_info", dBLocalizeUserEntity, 18, false, false);
        accountCertInfo = field18;
        binding.addColumnDef(new ColumnDef(field18, columnType));
        Field<LocalizeUserEntity> field19 = new Field<>("verification_type", dBLocalizeUserEntity, 19, false, false);
        verificationType = field19;
        binding.addColumnDef(new ColumnDef(field19, columnType2));
        Field<LocalizeUserEntity> field20 = new Field<>("secret", dBLocalizeUserEntity, 20, false, false);
        secret = field20;
        binding.addColumnDef(new ColumnDef(field20, columnType2));
        Field<LocalizeUserEntity> field21 = new Field<>("gender", dBLocalizeUserEntity, 21, false, false);
        gender = field21;
        binding.addColumnDef(new ColumnDef(field21, columnType2));
        Field<LocalizeUserEntity> field22 = new Field<>("commerce_user_level", dBLocalizeUserEntity, 22, false, false);
        commerceUserLevel = field22;
        binding.addColumnDef(new ColumnDef(field22, columnType2));
        Field<LocalizeUserEntity> field23 = new Field<>("mate_add_permission", dBLocalizeUserEntity, 23, false, false);
        mateAddPermission = field23;
        binding.addColumnDef(new ColumnDef(field23, columnType2));
        Field<LocalizeUserEntity> field24 = new Field<>("need_fts", dBLocalizeUserEntity, 24, false, false);
        needBuildFtsIndex = field24;
        binding.addColumnDef(new ColumnDef(field24, columnType2));
        Field<LocalizeUserEntity> field25 = new Field<>("avatar_thumb", dBLocalizeUserEntity, 25, false, false);
        avatarThumbString = field25;
        binding.addColumnDef(new ColumnDef(field25, columnType));
        Field<LocalizeUserEntity> field26 = new Field<>("avatar_small", dBLocalizeUserEntity, 26, false, false);
        avatarSmallString = field26;
        binding.addColumnDef(new ColumnDef(field26, columnType));
        Field<LocalizeUserEntity> field27 = new Field<>("deleted", dBLocalizeUserEntity, 27, false, false);
        deleted = field27;
        binding.addColumnDef(new ColumnDef(field27, columnType2));
        Field<LocalizeUserEntity> field28 = new Field<>("sync_time", dBLocalizeUserEntity, 28, false, false);
        syncTime = field28;
        binding.addColumnDef(new ColumnDef(field28, columnType2));
        Field<LocalizeUserEntity> field29 = new Field<>("modify_time", dBLocalizeUserEntity, 29, false, false);
        modifyTime = field29;
        binding.addColumnDef(new ColumnDef(field29, columnType2));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.wcdb.orm.TableBinding
    public <R extends LocalizeUserEntity> R extractObject(Field<LocalizeUserEntity>[] fields, PreparedStatement preparedStatement, Class<R> cls) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(preparedStatement, "preparedStatement");
        Intrinsics.checkNotNullParameter(cls, "cls");
        R rNewInstance = cls.newInstance();
        int i = 0;
        for (Field<LocalizeUserEntity> field : fields) {
            switch (field.getFieldId()) {
                case 1:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setUidValue(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setSecUidValue(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setShortId(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setUniqueId(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setNicknameValue(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setRemarkNameValue(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setSortWeight(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setInitialLetter(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setRemarkPinyin(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setRemarkInitial(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setNickNamePinyin(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setNickNameInitial(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    rNewInstance.setFollowStatusValue(preparedStatement.getInt(i));
                    break;
                case 14:
                    rNewInstance.setFollowerStatus(preparedStatement.getInt(i));
                    break;
                case 15:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setSignature(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setCustomVerify(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setEnterpriseVerifyReason(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setAccountCertInfo(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 19:
                    rNewInstance.setVerificationType(preparedStatement.getInt(i));
                    break;
                case 20:
                    rNewInstance.setSecret(preparedStatement.getInt(i));
                    break;
                case 21:
                    rNewInstance.setGender(preparedStatement.getInt(i));
                    break;
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    rNewInstance.setCommerceUserLevel(preparedStatement.getInt(i));
                    break;
                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                    rNewInstance.setMateAddPermission(preparedStatement.getInt(i));
                    break;
                case 24:
                    rNewInstance.setNeedBuildFtsIndex(preparedStatement.getInt(i));
                    break;
                case MotionEventCompat.AXIS_TILT /* 25 */:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setAvatarThumbString(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 26:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setAvatarSmallString(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                    rNewInstance.setDeleted(preparedStatement.getInt(i));
                    break;
                case 28:
                    rNewInstance.setSyncTime(preparedStatement.getLong(i));
                    break;
                case 29:
                    rNewInstance.setModifyTime(preparedStatement.getLong(i));
                    break;
            }
            i++;
        }
        Intrinsics.checkNotNull(rNewInstance);
        return rNewInstance;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(LocalizeUserEntity object, Field<LocalizeUserEntity> field, int i, PreparedStatement preparedStatement) {
        Intrinsics.checkNotNullParameter(object, "object");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(preparedStatement, "preparedStatement");
        switch (field.getFieldId()) {
            case 1:
                if (object.getUidValue() != null) {
                    preparedStatement.bindText(object.getUidValue(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 2:
                if (object.getSecUidValue() != null) {
                    preparedStatement.bindText(object.getSecUidValue(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 3:
                if (object.getShortId() != null) {
                    preparedStatement.bindText(object.getShortId(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 4:
                if (object.getUniqueId() != null) {
                    preparedStatement.bindText(object.getUniqueId(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 5:
                if (object.getNicknameValue() != null) {
                    preparedStatement.bindText(object.getNicknameValue(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 6:
                if (object.getRemarkNameValue() != null) {
                    preparedStatement.bindText(object.getRemarkNameValue(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 7:
                if (object.getSortWeight() != null) {
                    preparedStatement.bindText(object.getSortWeight(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 8:
                if (object.getInitialLetter() != null) {
                    preparedStatement.bindText(object.getInitialLetter(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 9:
                if (object.getRemarkPinyin() != null) {
                    preparedStatement.bindText(object.getRemarkPinyin(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 10:
                if (object.getRemarkInitial() != null) {
                    preparedStatement.bindText(object.getRemarkInitial(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 11:
                if (object.getNickNamePinyin() != null) {
                    preparedStatement.bindText(object.getNickNamePinyin(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 12:
                if (object.getNickNameInitial() != null) {
                    preparedStatement.bindText(object.getNickNameInitial(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 13:
                preparedStatement.bindInteger(object.getFollowStatusValue(), i);
                break;
            case 14:
                preparedStatement.bindInteger(object.getFollowerStatus(), i);
                break;
            case 15:
                if (object.getSignature() != null) {
                    preparedStatement.bindText(object.getSignature(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 16:
                if (object.getCustomVerify() != null) {
                    preparedStatement.bindText(object.getCustomVerify(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                if (object.getEnterpriseVerifyReason() != null) {
                    preparedStatement.bindText(object.getEnterpriseVerifyReason(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 18:
                if (object.getAccountCertInfo() != null) {
                    preparedStatement.bindText(object.getAccountCertInfo(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 19:
                preparedStatement.bindInteger(object.getVerificationType(), i);
                break;
            case 20:
                preparedStatement.bindInteger(object.getSecret(), i);
                break;
            case 21:
                preparedStatement.bindInteger(object.getGender(), i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                preparedStatement.bindInteger(object.getCommerceUserLevel(), i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                preparedStatement.bindInteger(object.getMateAddPermission(), i);
                break;
            case 24:
                preparedStatement.bindInteger(object.getNeedBuildFtsIndex(), i);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                if (object.getAvatarThumbString() != null) {
                    preparedStatement.bindText(object.getAvatarThumbString(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 26:
                if (object.getAvatarSmallString() != null) {
                    preparedStatement.bindText(object.getAvatarSmallString(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                preparedStatement.bindInteger(object.getDeleted(), i);
                break;
            case 28:
                preparedStatement.bindInteger(object.getSyncTime(), i);
                break;
            case 29:
                preparedStatement.bindInteger(object.getModifyTime(), i);
                break;
        }
    }
}
