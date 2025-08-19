package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2405309Nw;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.AnchorLinkmicAudioPunishMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AnchorLinkAudioPunishMessage extends BaseLiveMessage implements FlexModel.Delegated<IAnchorLinkAudioPunishMessageBridge>, IAnchorLinkAudioPunishMessageBridge {
    public static final C2405309Nw Companion = new C2405309Nw();
    public static final InterfaceC21248117ym<AnchorLinkAudioPunishMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public final transient FlexModelDelegate<IAnchorLinkAudioPunishMessageBridge> delegate;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IAnchorLinkAudioPunishMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge, X.InterfaceC1638720sdX
    public ICommonMessageData getCommonData() {
        return getBaseMessage();
    }

    public AnchorLinkAudioPunishMessage() {
        this.delegate = new FlexModelDelegate<>(IAnchorLinkAudioPunishMessageBridge.class, this);
        this.type = MessageType.ANCHOR_LINK_MIC_AUDIO_PUNISH;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1285));
        meta_common = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorLinkAudioPunishMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorLinkmicAudioPunishMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(AnchorLinkAudioPunishMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkAudioPunishMessageBridge
    public void setCommonData(ICommonMessageData iCommonMessageData) {
        setBaseMessage(iCommonMessageData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAnchorLinkAudioPunishMessageBridge>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAnchorLinkAudioPunishMessageBridge>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorLinkAudioPunishMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.delegate = new FlexModelDelegate<>(IAnchorLinkAudioPunishMessageBridge.class, this);
        this.type = MessageType.ANCHOR_LINK_MIC_AUDIO_PUNISH;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
