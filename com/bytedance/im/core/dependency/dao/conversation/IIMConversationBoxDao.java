package com.bytedance.im.core.dependency.dao.conversation;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.stranger.StrangerBox;
import java.util.List;

/* loaded from: classes37.dex */
public interface IIMConversationBoxDao {
    List LJIIJJI(int i, long j, long j2, long j3, boolean z);

    void LJIIZILJ(Conversation conversation);

    int LJJJLZIJ();

    List LLLILZ(int i, long j, long j2, long j3, boolean z);

    boolean addOrRemoveConversationFromFoldBox(String str, int i);

    boolean deleteAllStranger(int i);

    List<Conversation> getConsultBoxConversation(int i, long j);

    Conversation getLatestConsultBoxConversation();

    Conversation getLatestStrangerConversation(int i);

    Conversation getLatestUserBoxConversation();

    StrangerBox getStrangerBox(int i);

    List<Conversation> getStrangerBoxNormalConversations(int i, long j);

    List<Conversation> getStrangerConversations(int i, int i2);

    List<Conversation> getStrangerConversations(int i, int i2, long j);

    List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z);

    List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z, long j3);

    List<Conversation> getUnReadStrangerBoxConversationList();

    List<Conversation> getUserBoxConversation(int i, long j);

    void markStrangerRead(int i);

    long mayTrimStranger();

    boolean moveOutConversationFromStrangerBox(String str, int i);

    boolean transferStrangerConversation(String str);
}
