package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2406509Oi;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicSelfDisciplineMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicSelfDisciplineMessage extends BaseLiveMessage implements ILinkMicSelfDisciplineMessage, FlexModel.Delegated<ILinkMicSelfDisciplineMessage> {
    public static final C2406509Oi Companion = new C2406509Oi();
    public static final InterfaceC21248117ym<LinkMicSelfDisciplineMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_config_content;
    public static final InterfaceC21252217zR meta_like_content;
    public static final InterfaceC21252217zR meta_msg_type;

    @SerializedName("config_content")
    public LinkMicSelfDisciplineConfigContent _configContent;

    @SerializedName("like_content")
    public LinkMicSelfDisciplineLikeContent _likeContent;

    @SerializedName("msg_type")
    public int _msgType;
    public final transient FlexModelDelegate<ILinkMicSelfDisciplineMessage> delegate;

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineMessage
    public LinkMicSelfDisciplineConfigContent getConfigContent() {
        return this._configContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineMessage
    public LinkMicSelfDisciplineLikeContent getLikeContent() {
        return this._likeContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineMessage
    public int getMsgType() {
        return this._msgType;
    }

    public final LinkMicSelfDisciplineConfigContent get_configContent() {
        return this._configContent;
    }

    public final LinkMicSelfDisciplineLikeContent get_likeContent() {
        return this._likeContent;
    }

    public final int get_msgType() {
        return this._msgType;
    }

    public void setConfigContent(LinkMicSelfDisciplineConfigContent linkMicSelfDisciplineConfigContent) {
        this._configContent = linkMicSelfDisciplineConfigContent;
    }

    public void setLikeContent(LinkMicSelfDisciplineLikeContent linkMicSelfDisciplineLikeContent) {
        this._likeContent = linkMicSelfDisciplineLikeContent;
    }

    public void setMsgType(int i) {
        this._msgType = i;
    }

    public final void set_configContent(LinkMicSelfDisciplineConfigContent linkMicSelfDisciplineConfigContent) {
        this._configContent = linkMicSelfDisciplineConfigContent;
    }

    public final void set_likeContent(LinkMicSelfDisciplineLikeContent linkMicSelfDisciplineLikeContent) {
        this._likeContent = linkMicSelfDisciplineLikeContent;
    }

    public final void set_msgType(int i) {
        this._msgType = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicSelfDisciplineMessage> getDelegate() {
        return this.delegate;
    }

    public LinkMicSelfDisciplineMessage() {
        this.type = MessageType.SELF_DISCIPLINE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkMicSelfDisciplineMessage.class, this);
        this._msgType = -1;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message msgType=");
        sb.append(getMsgType());
        sb.append(" config=");
        sb.append(getConfigContent());
        sb.append(" like=");
        sb.append(getLikeContent());
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("config_content", 21, new C21247617yh("webcast.im.LinkmicSelfDisciplineConfigContent"), AFLambdaS301S0000000_5.get$arr$(1805));
        meta_config_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("like_content", 22, new C21247617yh("webcast.im.LinkmicSelfDisciplineLikeContent"), AFLambdaS301S0000000_5.get$arr$(1806));
        meta_like_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1804));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicSelfDisciplineMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicSelfDisciplineMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkMicSelfDisciplineMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicSelfDisciplineMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicSelfDisciplineMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicSelfDisciplineMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.SELF_DISCIPLINE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkMicSelfDisciplineMessage.class, this);
        this._msgType = -1;
        getDelegate().getDataNode().initWith(reader, META);
    }
}
