package com.ss.android.ecom.pigeon.message.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyError;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageReadStatusModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRefMsgInfo;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes19.dex */
public abstract class AbsMessage implements IMessageModel {
    public final IMProxyClient LIZ;
    public final IMProxyMessage LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final IMProxyMessage getInternalModel() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long LIZJ() {
        return this.LIZIZ.getCreateAt();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getBizConversationId() {
        return this.LIZIZ.getConversationId();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getClientMsgId() {
        return this.LIZIZ.getUUID();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getContent() {
        return this.LIZIZ.getContent();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final long getConversationShortId() {
        return this.LIZIZ.getConversationShortId();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getCreateTime() {
        return LIZJ();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getCustomerHint() {
        return getOriginalExtValue("customer_hint");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getHintContent() {
        return getOriginalExtValue("hint_content");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getIndexInConversation() {
        return this.LIZIZ.getIndex();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final long getIndexInConversationV2() {
        return this.LIZIZ.getIndexV2();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final int getInternalMsgType() {
        return this.LIZIZ.getMsgType();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getOrderIndexInConversation() {
        return this.LIZIZ.getOrderIndex();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public Map<String, String> getOriginExt() {
        return this.LIZIZ.getExt();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getPigeonMsgType() {
        return getOriginalExtValue("type");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final IMProxyRefMsgInfo getRefMsgInfo() {
        return this.LIZIZ.getRefMsgInfo();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getRemoveTips() {
        return getOriginalExtValue("remove_tips");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getSender() {
        return this.LIZIZ.getSender();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public long getServerMessageId() {
        return this.LIZIZ.getMsgId();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getSrc() {
        return getOriginalExtValue("src");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public int getStatus() {
        return this.LIZIZ.getMsgStatus();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public boolean isSelf() {
        return this.LIZIZ.isSelf();
    }

    public final Map<String, String> LJIIIIZZ() {
        return (Map) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public Map<String, String> getBizExt() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LJIIIIZZ());
        return linkedHashMap;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public boolean getHideUpgrade() {
        return Intrinsics.areEqual(getOriginalExtValue("hide_upgrade"), "0");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public Map<String, String> getLocalExt() {
        return (Map) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final boolean isRecalled() {
        return Intrinsics.areEqual(getOriginalExtValue("is_recalled"), "true");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LIZLLL() {
        Map<String, String> localExt = this.LIZIZ.getLocalExt();
        String json = GsonProtectorUtils.toJson(new Gson(), this.LIZLLL.getValue());
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(localExtCache)");
        localExt.put("biz_local_ext", json);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LJI() {
        Map<String, String> ext = this.LIZIZ.getExt();
        String json = GsonProtectorUtils.toJson(new Gson(), LJIIIIZZ());
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(bizExtCache)");
        ext.put("biz_ext", json);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final List<Long> getReadUidList() {
        List<Long> readUidList;
        IMProxyMessageReadStatusModel msgReadInfo = this.LIZ.getConvReadInfoHelper().getMsgReadInfo(this.LIZIZ);
        if (msgReadInfo == null || (readUidList = msgReadInfo.getReadUidList()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return readUidList;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final long getRecallTime() {
        long jLongValue;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(getOriginalExtValue("recalled_time"));
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        return jLongValue * 1000;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final int getSenderRole() {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(getOriginalExtValue("sender_role"));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public int getSource() {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(getOriginalExtValue("source"));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return -1;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public int getVisibleType() {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(getOriginalExtValue("visibility_type"));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public String getRiskControlledContent() {
        String originalExtValue;
        if (isSelf()) {
            originalExtValue = getOriginalExtValue("s:sender_notice_text");
        } else {
            originalExtValue = getOriginalExtValue("s:notice_text");
        }
        if (originalExtValue != null && originalExtValue.length() != 0) {
            return originalExtValue;
        }
        return getLocalExtValue("p:local_notice_text");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsMessage(message=");
        sb.append(this.LIZIZ);
        sb.append(", bizExtCache=");
        sb.append(LJIIIIZZ());
        sb.append(", localExtCache=");
        sb.append(this.LIZLLL.getValue());
        sb.append(") ");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LIZ(IMProxyRefMsgInfo iMProxyRefMsgInfo) {
        this.LIZIZ.LIZ(iMProxyRefMsgInfo);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void LJII(long j) {
        this.LIZIZ.setCreatedAt(j);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void setStatus(int i) {
        this.LIZIZ.setMsgStatus(i);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LIZIZ(int i) {
        setOriginExtValue("sender_role", String.valueOf(i));
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void LJ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.setConversationId(value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setContent(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.setContent(value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setPigeonMsgType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOriginExtValue("type", value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setRemoveTips(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOriginExtValue("remove_tips", value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setSource(int i) {
        setOriginExtValue("source", String.valueOf(i));
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setSrc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOriginExtValue("src", value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final String getLocalExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = (String) ((Map) this.LIZLLL.getValue()).get(key);
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final String getOriginalExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = getOriginExt().get(key);
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void saveLocalExt(final IOperationCallback<? super IMessageModel> iOperationCallback) {
        LIZLLL();
        this.LIZ.updateMessageLocalExtOnly(getClientMsgId(), this.LIZIZ.getLocalExt(), new IMProxyCallback<IMProxyMessage>() { // from class: X.0ecT
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(IMProxyMessage result) {
                Intrinsics.checkNotNullParameter(result, "result");
                IOperationCallback<IMessageModel> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    iOperationCallback2.onSuccess(this);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<IMessageModel> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZJ(error));
                }
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setBizExt(Map<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LJIIIIZZ().clear();
        LJIIIIZZ().putAll(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ecU] */
    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void updateLocalExt(boolean z, final IOperationCallback<? super IMessageModel> iOperationCallback) {
        LIZLLL();
        this.LIZ.LIZ(this.LIZIZ, z, new IMProxyCallback<IMProxyMessage>() { // from class: X.0ecU
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onSuccess(IMProxyMessage result) {
                Intrinsics.checkNotNullParameter(result, "result");
                IOperationCallback<IMessageModel> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    iOperationCallback2.onSuccess(this);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback
            public final void onFailure(IMProxyError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                IOperationCallback<IMessageModel> iOperationCallback2 = iOperationCallback;
                if (iOperationCallback2 != null) {
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZJ(error));
                }
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LJFF(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LJIIIIZZ().put(key, value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void setLocalExtValue(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((Map) this.LIZLLL.getValue()).put(key, value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public void setOriginExtValue(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.getExt().put(key, value);
    }

    public AbsMessage(IMProxyClient proxyClient, IMProxyMessage message) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = proxyClient;
        this.LIZIZ = message;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 112));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 113));
    }
}
