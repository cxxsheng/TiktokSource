package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2590209yj;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ChorusMessage extends BaseLiveMessage implements FlexModel.Delegated<IChorusMessageBridge>, IChorusMessageBridge {
    public static final C2590209yj Companion = new C2590209yj();
    public static final InterfaceC21248117ym<ChorusMessage> META;
    public static final InterfaceC21252217zR meta_chorus_ordered_song_list_change_content;
    public static final InterfaceC21252217zR meta_close_chorus_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_open_chorus_content;

    @SerializedName("chorus_ordered_song_list_change_content")
    public ChorusOrderedSongListChangeContent _chorusOrderedSongListChangeContent;

    @SerializedName("close_chorus_content")
    public CloseChorusContent _closeChorusContent;

    @SerializedName("msg_type")
    public int _msgType;

    @SerializedName("open_chorus_content")
    public OpenChorusContent _openChorusContent;
    public final transient FlexModelDelegate<IChorusMessageBridge> delegate;

    public final ChorusOrderedSongListChangeContent getChorusOrderedSongListChangeContent() {
        return this._chorusOrderedSongListChangeContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge
    public CloseChorusContent getCloseChorusContent() {
        return this._closeChorusContent;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge
    public int getMsgType() {
        return this._msgType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge
    public OpenChorusContent getOpenChorusContent() {
        return this._openChorusContent;
    }

    public final ChorusOrderedSongListChangeContent get_chorusOrderedSongListChangeContent() {
        return this._chorusOrderedSongListChangeContent;
    }

    public final CloseChorusContent get_closeChorusContent() {
        return this._closeChorusContent;
    }

    public final int get_msgType() {
        return this._msgType;
    }

    public final OpenChorusContent get_openChorusContent() {
        return this._openChorusContent;
    }

    public final void setChorusOrderedSongListChangeContent(ChorusOrderedSongListChangeContent chorusOrderedSongListChangeContent) {
        this._chorusOrderedSongListChangeContent = chorusOrderedSongListChangeContent;
    }

    public void setCloseChorusContent(CloseChorusContent closeChorusContent) {
        this._closeChorusContent = closeChorusContent;
    }

    public void setMsgType(int i) {
        this._msgType = i;
    }

    public void setOpenChorusContent(OpenChorusContent openChorusContent) {
        this._openChorusContent = openChorusContent;
    }

    public final void set_chorusOrderedSongListChangeContent(ChorusOrderedSongListChangeContent chorusOrderedSongListChangeContent) {
        this._chorusOrderedSongListChangeContent = chorusOrderedSongListChangeContent;
    }

    public final void set_closeChorusContent(CloseChorusContent closeChorusContent) {
        this._closeChorusContent = closeChorusContent;
    }

    public final void set_msgType(int i) {
        this._msgType = i;
    }

    public final void set_openChorusContent(OpenChorusContent openChorusContent) {
        this._openChorusContent = openChorusContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IChorusMessageBridge> getDelegate() {
        return this.delegate;
    }

    public ChorusMessage() {
        this.delegate = new FlexModelDelegate<>(IChorusMessageBridge.class, this);
        this.type = MessageType.CHORUS_MESSAGE;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_chorus_content", 100, new C21247617yh("webcast.im.OpenChorusContent"), AFLambdaS301S0000000_5.get$arr$(1385));
        meta_open_chorus_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("close_chorus_content", 101, new C21247617yh("webcast.im.CloseChorusContent"), AFLambdaS301S0000000_5.get$arr$(1383));
        meta_close_chorus_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("chorus_ordered_song_list_change_content", 102, new C21247617yh("webcast.im.ChorusOrderedSongListChangeContent"), AFLambdaS301S0000000_5.get$arr$(1382));
        meta_chorus_ordered_song_list_change_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1384));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChorusMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(ChorusMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IChorusMessageBridge>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IChorusMessageBridge>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.delegate = new FlexModelDelegate<>(IChorusMessageBridge.class, this);
        this.type = MessageType.CHORUS_MESSAGE;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
