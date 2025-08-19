package com.bytedance.im.core.dependency.dao.conversation;

import com.bytedance.im.core.model.Conversation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes37.dex */
public interface IIMConversationLabelDao {
    List<Conversation> batchGetUnreadConversationListSync(List<String> list, int[] iArr, int i, int i2);

    void batchUpdateConversationLabel(ArrayList<Conversation> arrayList);

    List<Conversation> getAllUnlabeledConversations2(ArrayList<HashSet<String>> arrayList, int i);

    int getLabeledConversationCount(ArrayList<HashSet<String>> arrayList);

    Conversation getLastUnreadConversationByTargetLabel(List<String> list);

    List<Conversation> getNewestConversationByLabels(List<String> list, int i);

    List<Conversation> getTargetLabeledConvs(List<String> list, boolean z, long j, long j2, int i, int i2);

    int getTargetLabeledConvsUnreadCount(List<String> list, boolean z, int i);
}
