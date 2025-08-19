package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2406609Oj;
import X.C2406709Ok;
import X.C2406809Ol;
import X.C2406909Om;
import X.C2407009On;
import X.C2407109Oo;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IHamletAvatarStartContent;
import com.bytedance.android.live.base.model.message.ILiveMatrixEntranceChangeContent;
import com.bytedance.android.live.base.model.message.INotifyMultiAvatarPublicStream;
import com.bytedance.android.live.base.model.message.IXplayHamletAvatarInitContent;
import com.bytedance.android.live.base.model.message.IXplayInitContent;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicEcologyMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicEcologyMessage extends BaseLiveMessage implements ILinkmicEcologyMessage, FlexModel.Delegated<ILinkmicEcologyMessage> {
    public static final C2407109Oo Companion = new C2407109Oo();
    public static final InterfaceC21248117ym<LinkmicEcologyMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_hamlet_avatar_start_content;
    public static final InterfaceC21252217zR meta_live_matrix_entrance_change_content;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_notify_multi_avatar_publick_stream;
    public static final InterfaceC21252217zR meta_xplay_init_content;

    @SerializedName("live_matrix_entrance_change_content")
    public LiveMatrixEntranceChangeContent _changeContent;

    @SerializedName("hamlet_avatar_start_content")
    public IHamletAvatarStartContent _hamletAvatarStartContent;

    @SerializedName("msg_type")
    public int _msg_type;

    @SerializedName("notify_multi_avatar_publick_stream")
    public INotifyMultiAvatarPublicStream _notifyMultiAvatarPublicStream;

    @SerializedName("xplay_init_content")
    public XPlayInitContent _xplayINitContent;
    public final transient FlexModelDelegate<ILinkmicEcologyMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicEcologyMessage
    public LiveMatrixEntranceChangeContent getChangeContent() {
        return this._changeContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicEcologyMessage
    public IHamletAvatarStartContent getHamletAvatarStartContent() {
        return this._hamletAvatarStartContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicEcologyMessage
    public int getMsg_type() {
        return this._msg_type;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicEcologyMessage
    public INotifyMultiAvatarPublicStream getNotifyMultiAvatarPublicStream() {
        return this._notifyMultiAvatarPublicStream;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicEcologyMessage
    public XPlayInitContent getXplayINitContent() {
        return this._xplayINitContent;
    }

    public final LiveMatrixEntranceChangeContent get_changeContent() {
        return this._changeContent;
    }

    public final IHamletAvatarStartContent get_hamletAvatarStartContent() {
        return this._hamletAvatarStartContent;
    }

    public final int get_msg_type() {
        return this._msg_type;
    }

    public final INotifyMultiAvatarPublicStream get_notifyMultiAvatarPublicStream() {
        return this._notifyMultiAvatarPublicStream;
    }

    public final XPlayInitContent get_xplayINitContent() {
        return this._xplayINitContent;
    }

    public void setChangeContent(LiveMatrixEntranceChangeContent liveMatrixEntranceChangeContent) {
        this._changeContent = liveMatrixEntranceChangeContent;
    }

    public void setMsg_type(int i) {
        this._msg_type = i;
    }

    public final void set_changeContent(LiveMatrixEntranceChangeContent liveMatrixEntranceChangeContent) {
        this._changeContent = liveMatrixEntranceChangeContent;
    }

    public final void set_hamletAvatarStartContent(IHamletAvatarStartContent iHamletAvatarStartContent) {
        this._hamletAvatarStartContent = iHamletAvatarStartContent;
    }

    public final void set_msg_type(int i) {
        this._msg_type = i;
    }

    public final void set_notifyMultiAvatarPublicStream(INotifyMultiAvatarPublicStream iNotifyMultiAvatarPublicStream) {
        this._notifyMultiAvatarPublicStream = iNotifyMultiAvatarPublicStream;
    }

    public final void set_xplayINitContent(XPlayInitContent xPlayInitContent) {
        this._xplayINitContent = xPlayInitContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkmicEcologyMessage> getDelegate() {
        return this.delegate;
    }

    @ProtoMessage("webcast.im.HamletAvatarStartContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class HamletAvatarStartContent extends FlexModelBase<IHamletAvatarStartContent> implements IHamletAvatarStartContent, InterfaceC2508409lX, C07WH {
        public static final C2406609Oj Companion = new C2406609Oj();
        public static final InterfaceC21248117ym<HamletAvatarStartContent> META;
        public static final InterfaceC21252217zR meta_multi_avatar_mode;

        @SerializedName("multi_avatar_mode")
        public final boolean multiAvatarMode;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public HamletAvatarStartContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.IHamletAvatarStartContent
        public boolean getMultiAvatarMode() {
            return ((Boolean) getDataNode().get(meta_multi_avatar_mode, Boolean.FALSE)).booleanValue();
        }

        public HamletAvatarStartContent() {
            super(IHamletAvatarStartContent.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("multi_avatar_mode", 1, C260360A2d.LIZJ, null);
            meta_multi_avatar_mode = c21247917yk;
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(HamletAvatarStartContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.HamletAvatarStartContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            META = new C21247817yj(HamletAvatarStartContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.LiveMatrixEntranceChangeContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LiveMatrixEntranceChangeContent extends FlexModelBase<ILiveMatrixEntranceChangeContent> implements ILiveMatrixEntranceChangeContent, InterfaceC2508409lX, C07WH {
        public static final C2406709Ok Companion = new C2406709Ok();
        public static final InterfaceC21248117ym<LiveMatrixEntranceChangeContent> META;
        public static final InterfaceC21252217zR meta_matrix_id;
        public static final InterfaceC21252217zR meta_name;
        public static final InterfaceC21252217zR meta_room_id;
        public static final InterfaceC21252217zR meta_show;

        @SerializedName("matrix_id")
        public long matrixId;

        @SerializedName("name")
        public String matrixName;

        @SerializedName("room_id")
        public int roomId;

        @SerializedName("show")
        public boolean show;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LiveMatrixEntranceChangeContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.ILiveMatrixEntranceChangeContent
        public long getMatrixId() {
            return ((Long) getDataNode().get(meta_matrix_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILiveMatrixEntranceChangeContent
        public String getMatrixName() {
            return (String) getDataNode().get(meta_name, "");
        }

        @Override // com.bytedance.android.live.base.model.message.ILiveMatrixEntranceChangeContent
        public int getRoomId() {
            Long l = (Long) getDataNode().get(meta_room_id, 0L);
            return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
        }

        @Override // com.bytedance.android.live.base.model.message.ILiveMatrixEntranceChangeContent
        public boolean getShow() {
            return ((Boolean) getDataNode().get(meta_show, Boolean.FALSE)).booleanValue();
        }

        public void setMatrixId(long j) {
            getDataNode().set(meta_matrix_id, Long.valueOf(j));
        }

        public void setMatrixName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_name, str);
        }

        public void setRoomId(int i) {
            getDataNode().set(meta_room_id, Long.valueOf(i));
        }

        public void setShow(boolean z) {
            getDataNode().set(meta_show, Boolean.valueOf(z));
        }

        public LiveMatrixEntranceChangeContent() {
            super(ILiveMatrixEntranceChangeContent.class);
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
            meta_room_id = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("matrix_id", 2, c0a2z, null);
            meta_matrix_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("name", 3, C260390A2g.LIZJ, null);
            meta_name = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("show", 4, C260360A2d.LIZJ, null);
            meta_show = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveMatrixEntranceChangeContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LiveMatrixEntranceChangeContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            META = new C21247817yj(LiveMatrixEntranceChangeContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.NotifyMultiAvatarPublicStream")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class NotifyMultiAvatarPublicStream extends FlexModelBase<INotifyMultiAvatarPublicStream> implements INotifyMultiAvatarPublicStream, InterfaceC2508409lX, C07WH {
        public static final C2406809Ol Companion = new C2406809Ol();
        public static final InterfaceC21248117ym<NotifyMultiAvatarPublicStream> META;
        public static final InterfaceC21252217zR meta_mix_stream_task_id;
        public static final InterfaceC21252217zR meta_prompt;
        public static final InterfaceC21252217zR meta_public_stream_id;
        public static final InterfaceC21252217zR meta_rtc_room_id;
        public static final InterfaceC21252217zR meta_rtc_user_id;
        public static final InterfaceC21252217zR meta_status;

        @SerializedName("mix_stream_task_id")
        public final String mixStreamTaskId;

        @SerializedName("prompt")
        public final String prompt;

        @SerializedName("public_stream_id")
        public final String publicStreamId;

        @SerializedName("rtc_room_id")
        public final String rtcRoomId;

        @SerializedName("rtc_user_id")
        public final String rtcUserId;

        @SerializedName("status")
        public long status;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public NotifyMultiAvatarPublicStream(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.INotifyMultiAvatarPublicStream
        public String getMixStreamTaskId() {
            return (String) getDataNode().get(meta_mix_stream_task_id, null);
        }

        @Override // com.bytedance.android.live.base.model.message.INotifyMultiAvatarPublicStream
        public String getPrompt() {
            return (String) getDataNode().get(meta_prompt, null);
        }

        @Override // com.bytedance.android.live.base.model.message.INotifyMultiAvatarPublicStream
        public String getPublicStreamId() {
            return (String) getDataNode().get(meta_public_stream_id, null);
        }

        @Override // com.bytedance.android.live.base.model.message.INotifyMultiAvatarPublicStream
        public String getRtcRoomId() {
            return (String) getDataNode().get(meta_rtc_room_id, null);
        }

        @Override // com.bytedance.android.live.base.model.message.INotifyMultiAvatarPublicStream
        public String getRtcUserId() {
            return (String) getDataNode().get(meta_rtc_user_id, null);
        }

        @Override // com.bytedance.android.live.base.model.message.INotifyMultiAvatarPublicStream
        public long getStatus() {
            return ((Long) getDataNode().get(meta_status, 0L)).longValue();
        }

        public void setStatus(long j) {
            getDataNode().set(meta_status, Long.valueOf(j));
        }

        public NotifyMultiAvatarPublicStream() {
            super(INotifyMultiAvatarPublicStream.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("status", 1, C0A2Z.LIZJ, null);
            meta_status = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("prompt", 2, c260390A2g, null);
            meta_prompt = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("rtc_room_id", 3, c260390A2g, null);
            meta_rtc_room_id = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("rtc_user_id", 4, c260390A2g, null);
            meta_rtc_user_id = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("mix_stream_task_id", 6, c260390A2g, null);
            meta_mix_stream_task_id = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("public_stream_id", 7, c260390A2g, null);
            meta_public_stream_id = c21247917yk6;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NotifyMultiAvatarPublicStream.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyMultiAvatarPublicStream");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 6);
            META = new C21247817yj(NotifyMultiAvatarPublicStream.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.XplayHamletAvatarInitContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class XplayHamletAvatarInitContent extends FlexModelBase<IXplayHamletAvatarInitContent> implements IXplayHamletAvatarInitContent, InterfaceC2508409lX, C07WH {
        public static final C2407009On Companion = new C2407009On();
        public static final InterfaceC21248117ym<XplayHamletAvatarInitContent> META;
        public static final InterfaceC21252217zR meta_all_avatar_ids;
        public static final InterfaceC21252217zR meta_avatar_id;
        public static final InterfaceC21252217zR meta_multi_avatar_mode;

        @SerializedName("all_avatar_ids")
        public final List<Long> allAvatarIds;

        @SerializedName("avatar_id")
        public long avatarId;

        @SerializedName("multi_avatar_mode")
        public boolean multiAvatarMode;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public XplayHamletAvatarInitContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayHamletAvatarInitContent
        public long getAvatarId() {
            return ((Long) getDataNode().get(meta_avatar_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayHamletAvatarInitContent
        public boolean getMultiAvatarMode() {
            return ((Boolean) getDataNode().get(meta_multi_avatar_mode, Boolean.FALSE)).booleanValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayHamletAvatarInitContent
        public void setAvatarId(long j) {
            getDataNode().set(meta_avatar_id, Long.valueOf(j));
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayHamletAvatarInitContent
        public void setMultiAvatarMode(boolean z) {
            getDataNode().set(meta_multi_avatar_mode, Boolean.valueOf(z));
        }

        public XplayHamletAvatarInitContent() {
            super(IXplayHamletAvatarInitContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayHamletAvatarInitContent
        public List<Long> getAllAvatarIds() {
            return (List) getDataNode().get(meta_all_avatar_ids, new ArrayList());
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("all_avatar_ids", 1, new C1607280rop(c0a2z), null);
            meta_all_avatar_ids = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("avatar_id", 2, c0a2z, null);
            meta_avatar_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("multi_avatar_mode", 3, C260360A2d.LIZJ, null);
            meta_multi_avatar_mode = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(XplayHamletAvatarInitContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.XplayHamletAvatarInitContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247817yj(XplayHamletAvatarInitContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XplayHamletAvatarInitContent(allAvatarIds=");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(getAllAvatarIds(), ", ", "[", "]", 0, null, null, 56, null));
            sb.append(", avatarId=");
            sb.append(getAvatarId());
            sb.append(", multiAvatarMode=");
            sb.append(getMultiAvatarMode());
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
    }

    @ProtoMessage("webcast.im.XplayInitContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class XPlayInitContent extends FlexModelBase<IXplayInitContent> implements IXplayInitContent, InterfaceC2508409lX, C07WH {
        public static final C2406909Om Companion = new C2406909Om();
        public static final InterfaceC21248117ym<XPlayInitContent> META;
        public static final InterfaceC21252217zR meta_channel;
        public static final InterfaceC21252217zR meta_game_id;
        public static final InterfaceC21252217zR meta_hamlet_avatar_init;
        public static final InterfaceC21252217zR meta_init_param;
        public static final InterfaceC21252217zR meta_init_type;
        public static final InterfaceC21252217zR meta_rtc_app_id;
        public static final InterfaceC21252217zR meta_video_simulcast;
        public static final InterfaceC21252217zR meta_video_simulcast_index;

        @SerializedName("channel")
        public String channel;

        @SerializedName("game_id")
        public String gameId;

        @SerializedName("hamlet_avatar_init")
        public final XplayHamletAvatarInitContent hamletAvatarInit;
        public NullableCachedModelProperty<XplayHamletAvatarInitContent> hamletAvatarInitDelegate;

        @SerializedName("init_param")
        public String initParam;

        @SerializedName("init_type")
        public final long initType;

        @SerializedName("rtc_app_id")
        public final String rtcAppId;

        @SerializedName("video_simulcast")
        public final String videoSimulcast;

        @SerializedName("video_simulcast_index")
        public final long videoSimulcastIndex;

        @Override // com.bytedance.android.live.base.model.message.IXplayInitContent
        public String getChannel() {
            return (String) getDataNode().get(meta_channel, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayInitContent
        public String getGameId() {
            return (String) getDataNode().get(meta_game_id, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayInitContent
        public XplayHamletAvatarInitContent getHamletAvatarInit() {
            return this.hamletAvatarInitDelegate.getValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayInitContent
        public String getInitParam() {
            return (String) getDataNode().get(meta_init_param, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayInitContent
        public long getInitType() {
            Integer num = (Integer) getDataNode().get(meta_init_type, Integer.valueOf((int) 0));
            return (num == null ? null : Long.valueOf(num.longValue())).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayInitContent
        public String getRtcAppId() {
            return (String) getDataNode().get(meta_rtc_app_id, null);
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayInitContent
        public String getVideoSimulcast() {
            return (String) getDataNode().get(meta_video_simulcast, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayInitContent
        public long getVideoSimulcastIndex() {
            return ((Long) getDataNode().get(meta_video_simulcast_index, 0L)).longValue();
        }

        public void setChannel(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_channel, str);
        }

        public void setGameId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_game_id, str);
        }

        @Override // com.bytedance.android.live.base.model.message.IXplayInitContent
        public void setInitParam(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_init_param, str);
        }

        public XPlayInitContent() {
            super(IXplayInitContent.class);
            this.hamletAvatarInitDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_hamlet_avatar_init, null);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XPlayInitContent(channel='");
            sb.append(getChannel());
            sb.append("', gameId='");
            sb.append(getGameId());
            sb.append("', initParam='");
            sb.append(getInitParam());
            sb.append("', initType=");
            sb.append(getInitType());
            sb.append(", videoSimulcast='");
            sb.append(getVideoSimulcast());
            sb.append("', videoSimulcastIndex=");
            sb.append(getVideoSimulcastIndex());
            sb.append(", hamletAvatarInit=");
            sb.append(getHamletAvatarInit());
            sb.append(", rtcAppId=");
            sb.append(getRtcAppId());
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("channel", 1, c260390A2g, null);
            meta_channel = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("game_id", 2, c260390A2g, null);
            meta_game_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("init_param", 5, c260390A2g, null);
            meta_init_param = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("init_type", 6, C260330A2a.LIZJ, null);
            meta_init_type = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("video_simulcast", 8, c260390A2g, null);
            meta_video_simulcast = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("video_simulcast_index", 9, C0A2Z.LIZJ, null);
            meta_video_simulcast_index = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("hamlet_avatar_init", 10, new C21247617yh("webcast.im.XplayHamletAvatarInitContent"), AFLambdaS301S0000000_5.get$arr$(1889));
            meta_hamlet_avatar_init = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("rtc_app_id", 7, c260390A2g, null);
            meta_rtc_app_id = c21247917yk8;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk8, c21247917yk7, c21247917yk4, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(XPlayInitContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.XplayInitContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            META = new C21247817yj(XPlayInitContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public XPlayInitContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.hamletAvatarInitDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_hamlet_avatar_init, null);
            getDataNode().initWith(reader, META);
        }
    }

    public LinkmicEcologyMessage() {
        this.type = MessageType.LIVE_MATRIX_ENTRANCE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicEcologyMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_matrix_entrance_change_content", 3, new C21247617yh("webcast.im.LiveMatrixEntranceChangeContent"), AFLambdaS301S0000000_5.get$arr$(1886));
        meta_live_matrix_entrance_change_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("xplay_init_content", 5, new C21247617yh("webcast.im.XplayInitContent"), AFLambdaS301S0000000_5.get$arr$(1888));
        meta_xplay_init_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("hamlet_avatar_start_content", 6, new C21247617yh("webcast.im.HamletAvatarStartContent"), AFLambdaS301S0000000_5.get$arr$(1885));
        meta_hamlet_avatar_start_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("notify_multi_avatar_publick_stream", 7, new C21247617yh("webcast.im.NotifyMultiAvatarPublicStream"), AFLambdaS301S0000000_5.get$arr$(1887));
        meta_notify_multi_avatar_publick_stream = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1884));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicEcologyMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicEcologyMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkmicEcologyMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicEcologyMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicEcologyMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicEcologyMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicEcologyMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicEcologyMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LIVE_MATRIX_ENTRANCE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicEcologyMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
