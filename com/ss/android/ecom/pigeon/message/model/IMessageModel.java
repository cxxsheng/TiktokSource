package com.ss.android.ecom.pigeon.message.model;

import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRefMsgInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IMessageModel {
    void LIZ(IMProxyRefMsgInfo iMProxyRefMsgInfo);

    void LIZIZ(int i);

    long LIZJ();

    void LIZLLL();

    void LJ(String str);

    void LJFF(String str, String str2);

    void LJI();

    void LJII(long j);

    String getBizConversationId();

    Map<String, String> getBizExt();

    String getClientMsgId();

    String getContent();

    long getConversationShortId();

    long getCreateTime();

    String getCustomerHint();

    boolean getHideUpgrade();

    String getHintContent();

    long getIndexInConversation();

    long getIndexInConversationV2();

    IMProxyMessage getInternalModel();

    int getInternalMsgType();

    Map<String, String> getLocalExt();

    String getLocalExtValue(String str);

    long getOrderIndexInConversation();

    Map<String, String> getOriginExt();

    String getOriginalExtValue(String str);

    String getPigeonBizType();

    String getPigeonMsgType();

    List<Long> getReadUidList();

    long getRecallTime();

    IMProxyRefMsgInfo getRefMsgInfo();

    String getRemoveTips();

    String getRiskControlledContent();

    long getSender();

    int getSenderRole();

    long getServerMessageId();

    String getShopId();

    int getSource();

    String getSrc();

    int getStatus();

    int getVisibleType();

    boolean isRecalled();

    boolean isSelf();

    void saveLocalExt(IOperationCallback<? super IMessageModel> iOperationCallback);

    void setBizExt(Map<String, String> map);

    void setContent(String str);

    void setLocalExtValue(String str, String str2);

    void setOriginExtValue(String str, String str2);

    void setPigeonBizType(String str);

    void setPigeonMsgType(String str);

    void setRemoveTips(String str);

    void setSource(int i);

    void setSrc(String str);

    void setStatus(int i);

    void updateLocalExt(boolean z, IOperationCallback<? super IMessageModel> iOperationCallback);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void saveLocalExt$default(IMessageModel iMessageModel, IOperationCallback iOperationCallback, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    iOperationCallback = null;
                }
                iMessageModel.saveLocalExt(iOperationCallback);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveLocalExt");
        }
    }
}
