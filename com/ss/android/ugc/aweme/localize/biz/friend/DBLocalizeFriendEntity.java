package com.ss.android.ugc.aweme.localize.biz.friend;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DBLocalizeFriendEntity implements TableBinding<LocalizeFriendEntity> {
    public static final DBLocalizeFriendEntity INSTANCE;
    public static final Field<LocalizeFriendEntity> affinityIdx;
    public static final Binding baseBinding;
    public static final Field<LocalizeFriendEntity> createTimeIdx;
    public static final Field<LocalizeFriendEntity> deleted;
    public static final Field<LocalizeFriendEntity> modifyTime;
    public static final Field<LocalizeFriendEntity> syncTime;
    public static final Field<LocalizeFriendEntity> uid;

    @Override // com.tencent.wcdb.orm.TableBinding
    public boolean isAutoIncrement(LocalizeFriendEntity object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void setLastInsertRowId(LocalizeFriendEntity object, long j) {
        Intrinsics.checkNotNullParameter(object, "object");
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return baseBinding;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class<LocalizeFriendEntity> bindingType() {
        return LocalizeFriendEntity.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field<LocalizeFriendEntity>[] allBindingFields() {
        return allFields();
    }

    @JvmStatic
    public static final Field<LocalizeFriendEntity>[] allFields() {
        return new Field[]{uid, createTimeIdx, affinityIdx, deleted, syncTime, modifyTime};
    }

    static {
        DBLocalizeFriendEntity dBLocalizeFriendEntity = new DBLocalizeFriendEntity();
        INSTANCE = dBLocalizeFriendEntity;
        Binding binding = new Binding();
        baseBinding = binding;
        Field<LocalizeFriendEntity> field = new Field<>("uid", dBLocalizeFriendEntity, 1, false, true);
        uid = field;
        ColumnDef columnDef = new ColumnDef(field, ColumnType.Text);
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.primaryKey();
        columnDef.constraint(columnConstraint);
        binding.addColumnDef(columnDef);
        Field<LocalizeFriendEntity> field2 = new Field<>("create_time_idx", dBLocalizeFriendEntity, 2, false, false);
        createTimeIdx = field2;
        ColumnType columnType = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field2, columnType));
        Field<LocalizeFriendEntity> field3 = new Field<>("affinity_idx", dBLocalizeFriendEntity, 3, false, false);
        affinityIdx = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        Field<LocalizeFriendEntity> field4 = new Field<>("deleted", dBLocalizeFriendEntity, 4, false, false);
        deleted = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType));
        Field<LocalizeFriendEntity> field5 = new Field<>("sync_time", dBLocalizeFriendEntity, 5, false, false);
        syncTime = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType));
        Field<LocalizeFriendEntity> field6 = new Field<>("modify_time", dBLocalizeFriendEntity, 6, false, false);
        modifyTime = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.wcdb.orm.TableBinding
    public <R extends LocalizeFriendEntity> R extractObject(Field<LocalizeFriendEntity>[] fields, PreparedStatement preparedStatement, Class<R> cls) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(preparedStatement, "preparedStatement");
        Intrinsics.checkNotNullParameter(cls, "cls");
        R rNewInstance = cls.newInstance();
        int i = 0;
        for (Field<LocalizeFriendEntity> field : fields) {
            switch (field.getFieldId()) {
                case 1:
                    if (preparedStatement.getColumnType(i) != ColumnType.Null) {
                        rNewInstance.setUid(preparedStatement.getText(i));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    rNewInstance.setCreateTimeIdx(preparedStatement.getInt(i));
                    break;
                case 3:
                    rNewInstance.setAffinityIdx(preparedStatement.getInt(i));
                    break;
                case 4:
                    rNewInstance.setDeleted(preparedStatement.getInt(i));
                    break;
                case 5:
                    rNewInstance.setSyncTime(preparedStatement.getLong(i));
                    break;
                case 6:
                    rNewInstance.setModifyTime(preparedStatement.getLong(i));
                    break;
            }
            i++;
        }
        Intrinsics.checkNotNull(rNewInstance);
        return rNewInstance;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(LocalizeFriendEntity object, Field<LocalizeFriendEntity> field, int i, PreparedStatement preparedStatement) {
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
                preparedStatement.bindInteger(object.getCreateTimeIdx(), i);
                break;
            case 3:
                preparedStatement.bindInteger(object.getAffinityIdx(), i);
                break;
            case 4:
                preparedStatement.bindInteger(object.getDeleted(), i);
                break;
            case 5:
                preparedStatement.bindInteger(object.getSyncTime(), i);
                break;
            case 6:
                preparedStatement.bindInteger(object.getModifyTime(), i);
                break;
        }
    }
}
