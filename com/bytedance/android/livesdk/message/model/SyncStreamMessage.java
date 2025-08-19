package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09PP;
import X.C09PQ;
import X.C09XH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ISyncStreamInfoMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.live.sdk.message.stream.IComposeStreamMessage;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.SyncStreamMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class SyncStreamMessage extends BaseStreamLiveMessage implements IComposeStreamMessage, ISyncStreamMessage, FlexModel.Delegated<ISyncStreamMessage> {
    public static final C09PQ Companion = new C09PQ();
    public static final InterfaceC21248117ym<SyncStreamMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_info_list;

    @SerializedName("info_list")
    public List<SyncStreamInfoMessage> _info_list;
    public final transient FlexModelDelegate<ISyncStreamMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ISyncStreamMessage
    public List<SyncStreamInfoMessage> getInfo_list() {
        return this._info_list;
    }

    public final List<SyncStreamInfoMessage> get_info_list() {
        return this._info_list;
    }

    public final void set_info_list(List<SyncStreamInfoMessage> list) {
        this._info_list = list;
    }

    @ProtoMessage("webcast.im.SyncStreamInfoMessage")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class SyncStreamInfoMessage extends C09XH implements ISyncStreamInfoMessage, FlexModel.Delegated<ISyncStreamInfoMessage>, C07WH {
        public static final C09PP Companion = new C09PP();
        public static final InterfaceC21248117ym<SyncStreamInfoMessage> META;
        public static final InterfaceC21252217zR meta_info;
        public static final InterfaceC21252217zR meta_key;
        public static final InterfaceC21252217zR meta_timestamp;
        public IStreamMessage.DelayMode delay_Mode;
        public final transient FlexModelDelegate<ISyncStreamInfoMessage> delegate;

        @SerializedName("info")
        public String info;
        public boolean isStream;

        @SerializedName("key")
        public String key;

        @SerializedName("timestamp")
        public long timestamp;

        @Override // com.bytedance.android.live.base.model.message.ISyncStreamInfoMessage
        public String getInfo() {
            return (String) getDelegate().getDataNode().get(meta_info, "");
        }

        @Override // com.bytedance.android.live.base.model.message.ISyncStreamInfoMessage
        public String getKey() {
            return (String) getDelegate().getDataNode().get(meta_key, "");
        }

        @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
        public long getServerDelay() {
            return 0L;
        }

        @Override // com.bytedance.android.live.base.model.message.ISyncStreamInfoMessage
        public long getTimestamp() {
            return ((Long) getDelegate().getDataNode().get(meta_timestamp, 0L)).longValue();
        }

        public void setInfo(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDelegate().getDataNode().set(meta_info, str);
        }

        public void setKey(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDelegate().getDataNode().set(meta_key, str);
        }

        public void setTimestamp(long j) {
            getDelegate().getDataNode().set(meta_timestamp, Long.valueOf(j));
        }

        @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
        public IStreamMessage.DelayMode getDelayMode() {
            return this.delay_Mode;
        }

        public final IStreamMessage.DelayMode getDelay_Mode() {
            return this.delay_Mode;
        }

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
        public FlexModelDelegate<ISyncStreamInfoMessage> getDelegate() {
            return this.delegate;
        }

        public final boolean isStream() {
            return this.isStream;
        }

        @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
        public boolean isStreamMessage() {
            return this.isStream;
        }

        @Override // X.C09XH, com.ss.ugc.live.sdk.message.data.IMessage
        public int getIntType() {
            return MessageType.STREAM_SYNC_MESSAGE.getIntType();
        }

        @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
        public long getProcessAtSeiTs() {
            return getTimestamp();
        }

        @Override // X.C09XH, com.ss.ugc.live.sdk.message.data.IMessage
        public String getMessageMethod() {
            String wsMethod = MessageType.STREAM_SYNC_MESSAGE.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
            return wsMethod;
        }

        public SyncStreamInfoMessage() {
            this.delay_Mode = IStreamMessage.DelayMode.DEFAULT;
            this.delegate = new FlexModelDelegate<>(ISyncStreamInfoMessage.class, this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("timestamp", 1, C0A2Z.LIZJ, null);
            meta_timestamp = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("key", 2, c260390A2g, null);
            meta_key = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("info", 3, c260390A2g, null);
            meta_info = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SyncStreamInfoMessage.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.SyncStreamInfoMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247817yj(SyncStreamInfoMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        public final void setStream(boolean z) {
            this.isStream = z;
        }

        public final void setDelay_Mode(IStreamMessage.DelayMode delayMode) {
            Intrinsics.checkNotNullParameter(delayMode, "<set-?>");
            this.delay_Mode = delayMode;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.android.live.base.model.message.ISyncStreamInfoMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        public <R extends InterfaceC21248217yn<ISyncStreamInfoMessage>> R castTo(Class<R> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return (R) getDelegate().castTo(type);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.android.live.base.model.message.ISyncStreamInfoMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        public <R extends InterfaceC21248217yn<ISyncStreamInfoMessage>> R castToOrNull(Class<R> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return (R) getDelegate().castToOrNull(type);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SyncStreamInfoMessage(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.delay_Mode = IStreamMessage.DelayMode.DEFAULT;
            this.delegate = new FlexModelDelegate<>(ISyncStreamInfoMessage.class, this);
            getDelegate().getDataNode().initWith(reader, META);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public IStreamMessage.DelayMode getDelayMode() {
        return IStreamMessage.DelayMode.DEFAULT;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ISyncStreamMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IComposeStreamMessage
    public List<IStreamMessage> getStreamMessageList() {
        List<SyncStreamInfoMessage> syncStreamInfoMessages = getSyncStreamInfoMessages();
        if (syncStreamInfoMessages == null) {
            return new ArrayList();
        }
        return syncStreamInfoMessages;
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public boolean isStreamMessage() {
        CommonMessageData commonMessageData = this.baseMessage;
        if (commonMessageData != null && commonMessageData.process_at_sei_time_ms > 0) {
            return true;
        }
        return false;
    }

    public SyncStreamMessage() {
        this.type = MessageType.STREAM_SYNC_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ISyncStreamMessage.class, this);
    }

    public final List<SyncStreamInfoMessage> getSyncStreamInfoMessages() {
        if (getInfo_list() == null) {
            return null;
        }
        List<SyncStreamInfoMessage> info_list = getInfo_list();
        for (SyncStreamInfoMessage syncStreamInfoMessage : info_list) {
            syncStreamInfoMessage.setDelay_Mode(getDelayMode());
            syncStreamInfoMessage.setStream(isStreamMessage());
        }
        return info_list;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("info_list", 2, new C1607280rop(new C21247617yh("webcast.im.SyncStreamInfoMessage")), AFLambdaS301S0000000_5.get$arr$(2205));
        meta_info_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2204));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SyncStreamMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SyncStreamMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(SyncStreamMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ISyncStreamMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISyncStreamMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ISyncStreamMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ISyncStreamMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SyncStreamMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.STREAM_SYNC_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ISyncStreamMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
        if (this._info_list == null) {
            this._info_list = new ArrayList();
        }
    }
}
