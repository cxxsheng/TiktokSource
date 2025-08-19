package com.ss.android.ecom.pigeon.forc.conversation;

import X.C1100710edm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.conv.dto.CanEvaluateResp;
import com.ss.android.ecom.pigeon.conv.dto.CommentConversationReqParams;
import com.ss.android.ecom.pigeon.conv.dto.CommentResult;
import com.ss.android.ecom.pigeon.conv.dto.HintContentModel;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.conv.model.impl.PigeonUnreadCountModel;
import com.ss.android.ecom.pigeon.forc.message.PigeonMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class PigeonConversation implements IConversationBCModel {
    public final IConversationBCModel LIZ;
    public final C1100710edm LIZIZ;

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public IMessageDataSource<?, ?> createMessageDataSource() {
        return this.LIZ.createMessageDataSource();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void deleteConversation(IOperationCallback<? super String> iOperationCallback) {
        this.LIZ.deleteConversation(iOperationCallback);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getBizConversationId() {
        return this.LIZ.getBizConversationId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getBizExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getBizExtValue(key);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public String getBizStatus() {
        return this.LIZ.getBizStatus();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public IMParticipant getBuyer() {
        return this.LIZ.getBuyer();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getConGroupId() {
        return this.LIZ.getConGroupId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public StringBuilder getConversationDebugInfo() {
        return this.LIZ.getConversationDebugInfo();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getConversationIdIMCloud() {
        return this.LIZ.getConversationIdIMCloud();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getConversationShortId() {
        return this.LIZ.getConversationShortId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public Map<String, String> getCopyOfBizExtMap() {
        return this.LIZ.getCopyOfBizExtMap();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public Map<String, String> getCopyOfOriginExt() {
        return this.LIZ.getCopyOfOriginExt();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getDraftText() {
        return this.LIZ.getDraftText();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getDraftTime() {
        return this.LIZ.getDraftTime();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final boolean getHasMore() {
        return this.LIZ.getHasMore();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public int getInboxType() {
        return this.LIZ.getInboxType();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public IMParticipant getLastServer() {
        return this.LIZ.getLastServer();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public Map<String, String> getLocalExtMap() {
        return this.LIZ.getLocalExtMap();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getOriginExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getOriginExtValue(key);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final List<IMParticipant> getOtherParticipants() {
        return this.LIZ.getOtherParticipants();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public String getPigeonBizType() {
        return this.LIZ.getPigeonBizType();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public String getPigeonShopId() {
        return this.LIZ.getPigeonShopId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public String getPigeonUserId() {
        return this.LIZ.getPigeonUserId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getReadIndex() {
        return this.LIZ.getReadIndex();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getStickOnTopTimestamp() {
        return this.LIZ.getStickOnTopTimestamp();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public String getTalkId() {
        return this.LIZ.getTalkId();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getUnreadCount() {
        return this.LIZ.getUnreadCount();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public PigeonUnreadCountModel getUnreadCountBeanWithType(int i) {
        return this.LIZ.getUnreadCountBeanWithType(i);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public long getUpdateTime() {
        return this.LIZ.getUpdateTime();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public Map<Integer, HintContentModel> hintContentMap() {
        return this.LIZ.hintContentMap();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public boolean isCurrentConversation() {
        return this.LIZ.isCurrentConversation();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public boolean isMessageRead(IMessageModel imMessage) {
        Intrinsics.checkNotNullParameter(imMessage, "imMessage");
        return this.LIZ.isMessageRead(imMessage);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public boolean isMuted() {
        return this.LIZ.isMuted();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public boolean isStickOnTop() {
        return this.LIZ.isStickOnTop();
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void markConversationRead(IMessageModel iMessageModel) {
        this.LIZ.markConversationRead(iMessageModel);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public void queryReadIndex(boolean z) {
        this.LIZ.queryReadIndex(z);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void reloadWithModel(IMProxyConversation proxyConv) {
        Intrinsics.checkNotNullParameter(proxyConv, "proxyConv");
        this.LIZ.reloadWithModel(proxyConv);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void saveDraft(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ.saveDraft(content);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void saveLocalExt(Map<String, String> localExt) {
        Intrinsics.checkNotNullParameter(localExt, "localExt");
        this.LIZ.saveLocalExt(localExt);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void setLocalExtValue(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.setLocalExtValue(key, str);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void setMute(boolean z, IOperationCallback<? super String> iOperationCallback) {
        this.LIZ.setMute(z, iOperationCallback);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public void setStickOnTop(boolean z, IOperationCallback<? super String> iOperationCallback) {
        this.LIZ.setStickOnTop(z, iOperationCallback);
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public PigeonMessage getLastMessage() {
        IMessageBCModel lastMessage = this.LIZ.getLastMessage();
        if (lastMessage != null) {
            return new PigeonMessage(lastMessage);
        }
        return null;
    }

    public int hashCode() {
        return getBizConversationId().hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonConversation(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void canCommentConversation(IOperationCallback<? super CanEvaluateResp> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LJIIIIZZ(getPigeonBizType(), getBizConversationId(), null, callback);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(PigeonConversation.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ecom.pigeon.forb.conv.PigeonConversation");
        getBizConversationId();
        obj.getClass();
        throw null;
    }

    public PigeonConversation(IConversationBCModel impl, C1100710edm convApiCenter) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(convApiCenter, "convApiCenter");
        this.LIZ = impl;
        this.LIZIZ = convApiCenter;
    }

    public void canCommentConversationV2(String str, IOperationCallback<? super CanEvaluateResp> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LJIIIIZZ(getPigeonBizType(), getBizConversationId(), str, callback);
    }

    public void commentConversationFromSystemInviteV2(CommentConversationReqParams reqParams, IOperationCallback<? super CommentResult> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LJII(reqParams, true, callback);
    }

    public void commentConversationV2(CommentConversationReqParams reqParams, IOperationCallback<? super CommentResult> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ.LJII(reqParams, false, callback);
    }
}
