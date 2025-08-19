package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.LiveMessageDelegate;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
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
public class RoomStatsMessageFlexImpl extends FlexModelBase<RoomStatsMessage> implements RoomStatsMessage, C07WH {
    public LiveMessageDelegate __com_bytedance_android_live_base_model_message_ILiveMessageDelegate;
    public ICommonMessageData common;
    public NullableCachedModelProperty<ICommonMessageData> commonDelegate;
    public String displayLong;
    public String displayMiddle;
    public String displayShort;
    public long displayType;
    public long displayValue;
    public long displayVersion;
    public boolean incremental;
    public boolean is_hidden;
    public long total;

    @Override // com.bytedance.android.live.base.model.message.ILiveMessage
    public ICommonMessageData getCommon() {
        return this.commonDelegate.getValue();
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

    @Override // com.bytedance.android.live.base.model.message.ILiveMessage
    public void setCommon(ICommonMessageData iCommonMessageData) {
        this.commonDelegate.setValue(iCommonMessageData);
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

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public String getDisplayLong() {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        return (String) dataNode.get(RoomStatsMessage.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public String getDisplayMiddle() {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        return (String) dataNode.get(RoomStatsMessage.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public String getDisplayShort() {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        return (String) dataNode.get(RoomStatsMessage.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public long getDisplayType() {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        return ((Long) dataNode.get(RoomStatsMessage.Companion.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public long getDisplayValue() {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        return ((Long) dataNode.get(RoomStatsMessage.Companion.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public long getDisplayVersion() {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        return ((Long) dataNode.get(RoomStatsMessage.Companion.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public boolean getIncremental() {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        return ((Boolean) dataNode.get(RoomStatsMessage.Companion.LJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public long getTotal() {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        return ((Long) dataNode.get(RoomStatsMessage.Companion.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public boolean is_hidden() {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        return ((Boolean) dataNode.get(RoomStatsMessage.Companion.LJII, Boolean.FALSE)).booleanValue();
    }

    public RoomStatsMessageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(RoomStatsMessage.class));
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        RoomStatsMessage.Companion.getClass();
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), RoomStatsMessage.Companion.LJIIJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public void setDisplayLong(String str) {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        dataNode.set(RoomStatsMessage.Companion.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public void setDisplayMiddle(String str) {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        dataNode.set(RoomStatsMessage.Companion.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public void setDisplayShort(String str) {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        dataNode.set(RoomStatsMessage.Companion.LIZIZ, str);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public void setDisplayType(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        dataNode.set(RoomStatsMessage.Companion.LJIIIIZZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public void setDisplayValue(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        dataNode.set(RoomStatsMessage.Companion.LJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public void setDisplayVersion(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        dataNode.set(RoomStatsMessage.Companion.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public void setIncremental(boolean z) {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        dataNode.set(RoomStatsMessage.Companion.LJI, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public void setTotal(long j) {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        dataNode.set(RoomStatsMessage.Companion.LJIIIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomStatsMessage
    public void set_hidden(boolean z) {
        FlexDataNode dataNode = getDataNode();
        RoomStatsMessage.Companion.getClass();
        dataNode.set(RoomStatsMessage.Companion.LJII, Boolean.valueOf(z));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomStatsMessageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        RoomStatsMessage.Companion.getClass();
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), RoomStatsMessage.Companion.LJIIJ, null);
        getDataNode().initWith(reader, RoomStatsMessage.Companion.LJIIJJI);
    }
}
