package com.ss.android.ecom.pigeon.forc.message;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRefMsgInfo;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonMessage implements IMessageBCModel {
    public final IMessageBCModel LIZ;

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LIZ(IMProxyRefMsgInfo iMProxyRefMsgInfo) {
        this.LIZ.LIZ(iMProxyRefMsgInfo);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LIZIZ(int i) {
        this.LIZ.LIZIZ(i);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final long LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ.LJ(str);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LJFF(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.LJFF(key, value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LJI() {
        this.LIZ.LJI();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LJII(long j) {
        this.LIZ.LJII(j);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getBizConversationId() {
        return this.LIZ.getBizConversationId();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public Map<String, String> getBizExt() {
        return this.LIZ.getBizExt();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getClientMsgId() {
        return this.LIZ.getClientMsgId();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getContent() {
        return this.LIZ.getContent();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getConversationShortId() {
        return this.LIZ.getConversationShortId();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getCreateTime() {
        return this.LIZ.getCreateTime();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getCustomerHint() {
        return this.LIZ.getCustomerHint();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public boolean getHideUpgrade() {
        return this.LIZ.getHideUpgrade();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getHintContent() {
        return this.LIZ.getHintContent();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getIndexInConversation() {
        return this.LIZ.getIndexInConversation();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getIndexInConversationV2() {
        return this.LIZ.getIndexInConversationV2();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public IMProxyMessage getInternalModel() {
        return this.LIZ.getInternalModel();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public int getInternalMsgType() {
        return this.LIZ.getInternalMsgType();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public Map<String, String> getLocalExt() {
        return this.LIZ.getLocalExt();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getLocalExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getLocalExtValue(key);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getOrderIndexInConversation() {
        return this.LIZ.getOrderIndexInConversation();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public Map<String, String> getOriginExt() {
        return this.LIZ.getOriginExt();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getOriginalExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getOriginalExtValue(key);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getPigeonBizType() {
        return this.LIZ.getPigeonBizType();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getPigeonMsgType() {
        return this.LIZ.getPigeonMsgType();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final List<Long> getReadUidList() {
        return this.LIZ.getReadUidList();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getRecallTime() {
        return this.LIZ.getRecallTime();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public IMProxyRefMsgInfo getRefMsgInfo() {
        return this.LIZ.getRefMsgInfo();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getRemoveTips() {
        return this.LIZ.getRemoveTips();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getRiskControlledContent() {
        return this.LIZ.getRiskControlledContent();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getSender() {
        return this.LIZ.getSender();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public int getSenderRole() {
        return this.LIZ.getSenderRole();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getServerMessageId() {
        return this.LIZ.getServerMessageId();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getShopId() {
        return this.LIZ.getShopId();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public int getSource() {
        return this.LIZ.getSource();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getSrc() {
        return this.LIZ.getSrc();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public int getStatus() {
        return this.LIZ.getStatus();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageBCModel
    public String getTalkId() {
        return this.LIZ.getTalkId();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public int getVisibleType() {
        return this.LIZ.getVisibleType();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public boolean isRecalled() {
        return this.LIZ.isRecalled();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public boolean isSelf() {
        return this.LIZ.isSelf();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void saveLocalExt(IOperationCallback<? super IMessageModel> iOperationCallback) {
        this.LIZ.saveLocalExt(iOperationCallback);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setBizExt(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZ.setBizExt(map);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ.setContent(str);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setLocalExtValue(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.setLocalExtValue(key, value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setOriginExtValue(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.setOriginExtValue(key, value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setPigeonBizType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ.setPigeonBizType(str);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setPigeonMsgType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ.setPigeonMsgType(str);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setRemoveTips(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ.setRemoveTips(str);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setSource(int i) {
        this.LIZ.setSource(i);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setSrc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ.setSrc(str);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setStatus(int i) {
        this.LIZ.setStatus(i);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void updateLocalExt(boolean z, IOperationCallback<? super IMessageModel> iOperationCallback) {
        this.LIZ.updateLocalExt(z, iOperationCallback);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonMessage(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PigeonMessage(IMessageBCModel impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ = impl;
    }
}
