package com.ss.android.ecom.pigeon.conv.model;

import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.conv.dto.HintContentModel;
import com.ss.android.ecom.pigeon.conv.model.impl.PigeonUnreadCountModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IConversationModel {
    IMessageDataSource<?, ?> createMessageDataSource();

    void deleteConversation(IOperationCallback<? super String> iOperationCallback);

    String getBizConversationId();

    String getBizExtValue(String str);

    String getConGroupId();

    StringBuilder getConversationDebugInfo();

    String getConversationIdIMCloud();

    long getConversationShortId();

    Map<String, String> getCopyOfBizExtMap();

    Map<String, String> getCopyOfOriginExt();

    String getDraftText();

    long getDraftTime();

    boolean getHasMore();

    int getInboxType();

    Map<String, String> getLocalExtMap();

    String getOriginExtValue(String str);

    List<IMParticipant> getOtherParticipants();

    String getPigeonBizType();

    long getReadIndex();

    long getStickOnTopTimestamp();

    long getUnreadCount();

    PigeonUnreadCountModel getUnreadCountBeanWithType(int i);

    long getUpdateTime();

    Map<Integer, HintContentModel> hintContentMap();

    boolean isMessageRead(IMessageModel iMessageModel);

    boolean isMuted();

    boolean isStickOnTop();

    void markConversationRead(IMessageModel iMessageModel);

    void reloadWithModel(IMProxyConversation iMProxyConversation);

    void saveDraft(String str);

    void saveLocalExt(Map<String, String> map);

    void setLocalExtValue(String str, String str2);

    void setMute(boolean z, IOperationCallback<? super String> iOperationCallback);

    void setStickOnTop(boolean z, IOperationCallback<? super String> iOperationCallback);

    public static final class DefaultImpls {
        public static /* synthetic */ void markConversationRead$default(IConversationModel iConversationModel, IMessageModel iMessageModel, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    iMessageModel = null;
                }
                iConversationModel.markConversationRead(iMessageModel);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markConversationRead");
        }
    }
}
