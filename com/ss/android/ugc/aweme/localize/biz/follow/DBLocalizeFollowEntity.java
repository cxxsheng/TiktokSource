package com.ss.android.ugc.aweme.localize.biz.follow;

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
public final class DBLocalizeFollowEntity implements TableBinding<LocalizeFollowEntity> {
    public static final DBLocalizeFollowEntity INSTANCE;
    public static final Binding baseBinding;
    public static final Field<LocalizeFollowEntity> deleted;
    public static final Field<LocalizeFollowEntity> followStatus;
    public static final Field<LocalizeFollowEntity> followSubType;
    public static final Field<LocalizeFollowEntity> followType;
    public static final Field<LocalizeFollowEntity> modifyTime;
    public static final Field<LocalizeFollowEntity> syncTime;
    public static final Field<LocalizeFollowEntity> uid;

    @Override // com.tencent.wcdb.orm.TableBinding
    public boolean isAutoIncrement(LocalizeFollowEntity object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void setLastInsertRowId(LocalizeFollowEntity object, long j) {
        Intrinsics.checkNotNullParameter(object, "object");
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return baseBinding;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class<LocalizeFollowEntity> bindingType() {
        return LocalizeFollowEntity.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field<LocalizeFollowEntity>[] allBindingFields() {
        return allFields();
    }

    @JvmStatic
    public static final Field<LocalizeFollowEntity>[] allFields() {
        return new Field[]{uid, followStatus, followType, followSubType, deleted, syncTime, modifyTime};
    }

    static {
        DBLocalizeFollowEntity dBLocalizeFollowEntity = new DBLocalizeFollowEntity();
        INSTANCE = dBLocalizeFollowEntity;
        Binding binding = new Binding();
        baseBinding = binding;
        Field<LocalizeFollowEntity> field = new Field<>("uid", dBLocalizeFollowEntity, 1, false, true);
        uid = field;
        ColumnDef columnDef = new ColumnDef(field, ColumnType.Text);
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.primaryKey();
        columnDef.constraint(columnConstraint);
        binding.addColumnDef(columnDef);
        Field<LocalizeFollowEntity> field2 = new Field<>("follow_status", dBLocalizeFollowEntity, 2, false, false);
        followStatus = field2;
        ColumnType columnType = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field2, columnType));
        StatementCreateIndex statementCreateIndex = new StatementCreateIndex();
        statementCreateIndex.ifNotExist();
        statementCreateIndex.indexedBy(field2);
        binding.addIndex("follow_status_index", true, statementCreateIndex);
        Field<LocalizeFollowEntity> field3 = new Field<>("follow_type", dBLocalizeFollowEntity, 3, false, false);
        followType = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        Field<LocalizeFollowEntity> field4 = new Field<>("follow_sub_type", dBLocalizeFollowEntity, 4, false, false);
        followSubType = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType));
        Field<LocalizeFollowEntity> field5 = new Field<>("deleted", dBLocalizeFollowEntity, 5, false, false);
        deleted = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType));
        Field<LocalizeFollowEntity> field6 = new Field<>("sync_time", dBLocalizeFollowEntity, 6, false, false);
        syncTime = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType));
        Field<LocalizeFollowEntity> field7 = new Field<>("modify_time", dBLocalizeFollowEntity, 7, false, false);
        modifyTime = field7;
        binding.addColumnDef(new ColumnDef(field7, columnType));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.wcdb.orm.TableBinding
    public <R extends LocalizeFollowEntity> R extractObject(Field<LocalizeFollowEntity>[] fields, PreparedStatement preparedStatement, Class<R> cls) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(preparedStatement, "preparedStatement");
        Intrinsics.checkNotNullParameter(cls, "cls");
        R rNewInstance = cls.newInstance();
        int i = 0;
        for (Field<LocalizeFollowEntity> field : fields) {
            switch (field.getFieldId()) {
                case 1:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setUid(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    rNewInstance.setFollowStatus(preparedStatement.getInt(i));
                    break;
                case 3:
                    rNewInstance.setFollowType(preparedStatement.getInt(i));
                    break;
                case 4:
                    rNewInstance.setFollowSubType(preparedStatement.getInt(i));
                    break;
                case 5:
                    rNewInstance.setDeleted(preparedStatement.getInt(i));
                    break;
                case 6:
                    rNewInstance.setSyncTime(preparedStatement.getLong(i));
                    break;
                case 7:
                    rNewInstance.setModifyTime(preparedStatement.getLong(i));
                    break;
            }
            i++;
        }
        Intrinsics.checkNotNull(rNewInstance);
        return rNewInstance;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(LocalizeFollowEntity object, Field<LocalizeFollowEntity> field, int i, PreparedStatement preparedStatement) {
        Intrinsics.checkNotNullParameter(object, "object");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(preparedStatement, "preparedStatement");
        switch (field.getFieldId()) {
            case 1:
                if (object.getUid() != null) {
                    preparedStatement.bindText(object.getUid(), i);
                    break;
                } else {
                    preparedStatement.bindNull(i);
                    break;
                }
            case 2:
                preparedStatement.bindInteger(object.getFollowStatus(), i);
                break;
            case 3:
                preparedStatement.bindInteger(object.getFollowType(), i);
                break;
            case 4:
                preparedStatement.bindInteger(object.getFollowSubType(), i);
                break;
            case 5:
                preparedStatement.bindInteger(object.getDeleted(), i);
                break;
            case 6:
                preparedStatement.bindInteger(object.getSyncTime(), i);
                break;
            case 7:
                preparedStatement.bindInteger(object.getModifyTime(), i);
                break;
        }
    }
}
