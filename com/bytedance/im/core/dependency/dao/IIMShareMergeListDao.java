package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes37.dex */
public interface IIMShareMergeListDao {
    int LIZIZ();

    String getCreator();

    TableSchema getTableSchema();

    boolean insertOrUpdate(ShareMergeMsgDbModel shareMergeMsgDbModel);

    List<ShareMergeMsgDbModel> query(String str, List<Long> list);

    boolean updateMsg(Message message);

    public static final class DefaultImpls {
        public static TableSchema getTableSchema(IIMShareMergeListDao iIMShareMergeListDao) {
            return new TableSchema("", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), "");
        }
    }
}
