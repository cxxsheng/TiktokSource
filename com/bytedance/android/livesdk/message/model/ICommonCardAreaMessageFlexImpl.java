package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C0AE7;
import X.C0AE9;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.LiveMessageDelegate;
import com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes50.dex */
public class ICommonCardAreaMessageFlexImpl extends FlexModelBase<ICommonCardAreaMessage> implements ICommonCardAreaMessage, C07WH {
    public LiveMessageDelegate __com_bytedance_android_live_base_model_message_ILiveMessageDelegate;
    public int action;
    public BizPinArea bizPinArea;
    public NullableCachedModelProperty<BizPinArea> bizPinAreaDelegate;
    public C0AE9 bottomRightCardData;
    public NullableCachedModelProperty<C0AE9> bottomRightCardDataDelegate;
    public ICommonMessageData common;
    public C0AE7 commonCard;
    public NullableCachedModelProperty<C0AE7> commonCardDelegate;
    public NullableCachedModelProperty<ICommonMessageData> commonDelegate;

    @Override // com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage
    public BizPinArea getBizPinArea() {
        return this.bizPinAreaDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage
    public C0AE9 getBottomRightCardData() {
        return this.bottomRightCardDataDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessage
    public ICommonMessageData getCommon() {
        return this.commonDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage
    public C0AE7 getCommonCard() {
        return this.commonCardDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getConsumeTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getConsumeTime();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getDecodeEndTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getDecodeEndTime();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getDecodeStartTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getDecodeStartTime();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getDelayDispatchMs() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getDelayDispatchMs();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getEnqueueDispatchTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getEnqueueDispatchTime();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getGeneralMessageType() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getGeneralMessageType();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getHttpSendTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getHttpSendTime();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getIntType();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final Map<String, String> getMessageExtra() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getMessageExtra();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getMessageFrom() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getMessageFrom();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getMessageId() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getMessageId();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final String getMessageMethod() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getMessageMethod();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getPriority() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getPriority();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final byte[] getRawPayload() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getRawPayload();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getReceiveTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getReceiveTime();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getRoomId() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getRoomId();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getTimestamp() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getTimestamp();
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final String getWRDSKey() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getWRDSKey();
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final String getWRDSSubKey() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getWRDSSubKey();
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final long getWRDSVersion() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getWRDSVersion();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean isFromFirstRequest() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.isFromFirstRequest();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean isGlobalMessage() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.isGlobalMessage();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final boolean isTimeCostCanUse() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.isTimeCostCanUse();
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final boolean isWRDSMessage() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.isWRDSMessage();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean needMonitor() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.needMonitor();
    }

    @Override // com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage
    public void setBizPinArea(BizPinArea bizPinArea) {
        this.bizPinAreaDelegate.setValue(bizPinArea);
    }

    @Override // com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage
    public void setBottomRightCardData(C0AE9 c0ae9) {
        this.bottomRightCardDataDelegate.setValue(c0ae9);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessage
    public void setCommon(ICommonMessageData iCommonMessageData) {
        this.commonDelegate.setValue(iCommonMessageData);
    }

    @Override // com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage
    public void setCommonCard(C0AE7 c0ae7) {
        this.commonCardDelegate.setValue(c0ae7);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setCommonMessageData(ICommonMessageData iCommonMessageData) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setCommonMessageData(iCommonMessageData);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setConsumeTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setConsumeTime(j);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setDecodeEndTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setDecodeEndTime(j);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setDecodeStartTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setDecodeStartTime(j);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setEnqueueDispatchTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setEnqueueDispatchTime(j);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setGeneralMessageType(int i) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setGeneralMessageType(i);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setHttpSendTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setHttpSendTime(j);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setIsFromFirstRequest(boolean z) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setIsFromFirstRequest(z);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setIsInsert(boolean z) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setIsInsert(z);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setMessageExtra(Map<String, String> map) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setMessageExtra(map);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setMessageFrom(int i) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setMessageFrom(i);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setMessageMethod(String str) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setMessageMethod(str);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setRawPayload(byte[] bArr) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setRawPayload(bArr);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setReceiveTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setReceiveTime(j);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setTimestamp(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setTimestamp(j);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final void setWRDSMessage(boolean z) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setWRDSMessage(z);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final void setWRDSSubKey(String str) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setWRDSSubKey(str);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final void setWRDSVersion(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setWRDSVersion(j);
    }

    @Override // com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage
    public int getAction() {
        FlexDataNode dataNode = getDataNode();
        ICommonCardAreaMessage.ActionType.getClass();
        return ((Integer) dataNode.get(ICommonCardAreaMessage.ActionType.LIZIZ, 0)).intValue();
    }

    public ICommonCardAreaMessageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ICommonCardAreaMessage.class));
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        ICommonCardAreaMessage.ActionType.getClass();
        this.bottomRightCardDataDelegate = new NullableCachedModelProperty<>(getDataNode(), ICommonCardAreaMessage.ActionType.LIZJ, null);
        this.bizPinAreaDelegate = new NullableCachedModelProperty<>(getDataNode(), ICommonCardAreaMessage.ActionType.LIZLLL, null);
        this.commonCardDelegate = new NullableCachedModelProperty<>(getDataNode(), ICommonCardAreaMessage.ActionType.LJ, null);
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), ICommonCardAreaMessage.ActionType.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ICommonCardAreaMessage
    public void setAction(int i) {
        FlexDataNode dataNode = getDataNode();
        ICommonCardAreaMessage.ActionType.getClass();
        dataNode.set(ICommonCardAreaMessage.ActionType.LIZIZ, Integer.valueOf(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ICommonCardAreaMessageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        ICommonCardAreaMessage.ActionType.getClass();
        this.bottomRightCardDataDelegate = new NullableCachedModelProperty<>(getDataNode(), ICommonCardAreaMessage.ActionType.LIZJ, null);
        this.bizPinAreaDelegate = new NullableCachedModelProperty<>(getDataNode(), ICommonCardAreaMessage.ActionType.LIZLLL, null);
        this.commonCardDelegate = new NullableCachedModelProperty<>(getDataNode(), ICommonCardAreaMessage.ActionType.LJ, null);
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), ICommonCardAreaMessage.ActionType.LJFF, null);
        getDataNode().initWith(reader, ICommonCardAreaMessage.ActionType.LJI);
    }
}
