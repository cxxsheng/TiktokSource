package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IMProxyMessage {
    void LIZ(IMProxyRefMsgInfo iMProxyRefMsgInfo);

    void addExt(String str, String str2);

    void addLocalExt(String str, String str2);

    IMProxyMessage clone();

    List<IMProxyAttachment> getAttachmentList();

    String getContent();

    String getConversationId();

    long getConversationShortId();

    int getConversationType();

    long getCreateAt();

    Map<String, String> getExt();

    long getIndex();

    long getIndexV2();

    Map<String, String> getLocalExt();

    long getMsgId();

    int getMsgStatus();

    int getMsgType();

    long getOrderIndex();

    IMProxyRefMsgInfo getRefMsgInfo();

    long getSender();

    long getSubConversationShortId();

    int getSvrStatus();

    String getUUID();

    boolean isSelf();

    void putExt(Map<String, String> map);

    void setAttachmentList(List<? extends IMProxyAttachment> list);

    void setContent(String str);

    void setConversationId(String str);

    void setConversationType(int i);

    void setCreatedAt(long j);

    void setExt(Map<String, String> map);

    void setIndex(long j);

    void setMsgId(long j);

    void setMsgStatus(int i);

    void setMsgType(int i);

    void setSender(long j);

    void setSubConversationShortId(long j);

    void setUUID(String str);
}
