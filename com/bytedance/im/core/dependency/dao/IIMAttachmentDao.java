package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.model.Attachment;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMAttachmentDao {
    int LJJIIJ();

    List<String> LJJIL(List<String> list);

    boolean addAttachments(List<Attachment> list);

    List<Attachment> getAttachments(String str);

    Map<String, List<Attachment>> getAttachmentsMap(List<String> list);

    String getCreator();

    String getIndexCreator();

    TableSchema getTableSchema();

    List<String> getUuidList();

    boolean updateAttachments(List<Attachment> list);

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMAttachmentDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static TableSchema $default$getTableSchema(IIMAttachmentDao iIMAttachmentDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }
    }
}
