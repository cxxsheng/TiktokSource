package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMMsgPropertyDao {
    int LJJIJLIJ();

    Collection<ModifyMsgPropertyMsg> collectResendProperties();

    void deleteConversation(String str);

    String getCreator();

    String[] getIndexCreator();

    Map<String, Map<String, List<LocalPropertyItem>>> getMessagePropertiesMap(List<String> list);

    Map<String, Map<String, List<LocalPropertyItem>>> getMessagePropertiesMapInner(List<String> list);

    TableSchema getTableSchema();

    List<String> getUuidList();

    void injectMessageProperties(Message message);

    void updateMessageProperty(Message message);

    void updatePropertySending(LocalPropertyItem localPropertyItem);

    LocalPropertyItem updateSendingProperty(LocalPropertyItem localPropertyItem, boolean z);

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static TableSchema $default$getTableSchema(IIMMsgPropertyDao iIMMsgPropertyDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }
    }
}
