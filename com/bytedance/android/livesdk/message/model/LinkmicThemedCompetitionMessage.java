package com.bytedance.android.livesdk.message.model;

import X.C09P8;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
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

@ProtoMessage("webcast.im.LinkmicThemedCompetitionMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicThemedCompetitionMessage extends BaseLiveMessage implements ILinkmicThemedCompetitionMessage, FlexModel.Delegated<ILinkmicThemedCompetitionMessage> {
    public static final C09P8 Companion = new C09P8();
    public static final InterfaceC21248117ym<LinkmicThemedCompetitionMessage> META;
    public static final InterfaceC21252217zR meta_close_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_once_more_content;
    public static final InterfaceC21252217zR meta_score_change_content;
    public static final InterfaceC21252217zR meta_show_time_finish_content;
    public static final InterfaceC21252217zR meta_show_time_start_content;
    public static final InterfaceC21252217zR meta_start_content;

    @SerializedName("close_content")
    public LinkmicThemedCompetitionCloseContent _closeContent;

    @SerializedName("msg_type")
    public int _msgType;

    @SerializedName("once_more_content")
    public LinkmicThemedCompetitionOnceMoreContent _onceMoreContent;

    @SerializedName("score_change_content")
    public LinkmicThemedCompetitionScoreChangeContent _scoreChangeContent;

    @SerializedName("show_time_finish_content")
    public LinkmicThemedCompetitionShowTimeFinishContent _showTimeFinishContent;

    @SerializedName("show_time_start_content")
    public LinkmicThemedCompetitionShowTimeStartContent _showTimeStartContent;

    @SerializedName("start_content")
    public LinkmicThemedCompetitionStartContent _startContent;
    public final transient FlexModelDelegate<ILinkmicThemedCompetitionMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage
    public LinkmicThemedCompetitionCloseContent getCloseContent() {
        return this._closeContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage
    public int getMsgType() {
        return this._msgType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage
    public LinkmicThemedCompetitionOnceMoreContent getOnceMoreContent() {
        return this._onceMoreContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage
    public LinkmicThemedCompetitionScoreChangeContent getScoreChangeContent() {
        return this._scoreChangeContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage
    public LinkmicThemedCompetitionShowTimeFinishContent getShowTimeFinishContent() {
        return this._showTimeFinishContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage
    public LinkmicThemedCompetitionShowTimeStartContent getShowTimeStartContent() {
        return this._showTimeStartContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage
    public LinkmicThemedCompetitionStartContent getStartContent() {
        return this._startContent;
    }

    public final LinkmicThemedCompetitionCloseContent get_closeContent() {
        return this._closeContent;
    }

    public final int get_msgType() {
        return this._msgType;
    }

    public final LinkmicThemedCompetitionOnceMoreContent get_onceMoreContent() {
        return this._onceMoreContent;
    }

    public final LinkmicThemedCompetitionScoreChangeContent get_scoreChangeContent() {
        return this._scoreChangeContent;
    }

    public final LinkmicThemedCompetitionShowTimeFinishContent get_showTimeFinishContent() {
        return this._showTimeFinishContent;
    }

    public final LinkmicThemedCompetitionShowTimeStartContent get_showTimeStartContent() {
        return this._showTimeStartContent;
    }

    public final LinkmicThemedCompetitionStartContent get_startContent() {
        return this._startContent;
    }

    public void setCloseContent(LinkmicThemedCompetitionCloseContent linkmicThemedCompetitionCloseContent) {
        this._closeContent = linkmicThemedCompetitionCloseContent;
    }

    public void setMsgType(int i) {
        this._msgType = i;
    }

    public void setOnceMoreContent(LinkmicThemedCompetitionOnceMoreContent linkmicThemedCompetitionOnceMoreContent) {
        this._onceMoreContent = linkmicThemedCompetitionOnceMoreContent;
    }

    public void setScoreChangeContent(LinkmicThemedCompetitionScoreChangeContent linkmicThemedCompetitionScoreChangeContent) {
        this._scoreChangeContent = linkmicThemedCompetitionScoreChangeContent;
    }

    public void setShowTimeFinishContent(LinkmicThemedCompetitionShowTimeFinishContent linkmicThemedCompetitionShowTimeFinishContent) {
        this._showTimeFinishContent = linkmicThemedCompetitionShowTimeFinishContent;
    }

    public void setShowTimeStartContent(LinkmicThemedCompetitionShowTimeStartContent linkmicThemedCompetitionShowTimeStartContent) {
        this._showTimeStartContent = linkmicThemedCompetitionShowTimeStartContent;
    }

    public void setStartContent(LinkmicThemedCompetitionStartContent linkmicThemedCompetitionStartContent) {
        this._startContent = linkmicThemedCompetitionStartContent;
    }

    public final void set_closeContent(LinkmicThemedCompetitionCloseContent linkmicThemedCompetitionCloseContent) {
        this._closeContent = linkmicThemedCompetitionCloseContent;
    }

    public final void set_msgType(int i) {
        this._msgType = i;
    }

    public final void set_onceMoreContent(LinkmicThemedCompetitionOnceMoreContent linkmicThemedCompetitionOnceMoreContent) {
        this._onceMoreContent = linkmicThemedCompetitionOnceMoreContent;
    }

    public final void set_scoreChangeContent(LinkmicThemedCompetitionScoreChangeContent linkmicThemedCompetitionScoreChangeContent) {
        this._scoreChangeContent = linkmicThemedCompetitionScoreChangeContent;
    }

    public final void set_showTimeFinishContent(LinkmicThemedCompetitionShowTimeFinishContent linkmicThemedCompetitionShowTimeFinishContent) {
        this._showTimeFinishContent = linkmicThemedCompetitionShowTimeFinishContent;
    }

    public final void set_showTimeStartContent(LinkmicThemedCompetitionShowTimeStartContent linkmicThemedCompetitionShowTimeStartContent) {
        this._showTimeStartContent = linkmicThemedCompetitionShowTimeStartContent;
    }

    public final void set_startContent(LinkmicThemedCompetitionStartContent linkmicThemedCompetitionStartContent) {
        this._startContent = linkmicThemedCompetitionStartContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkmicThemedCompetitionMessage> getDelegate() {
        return this.delegate;
    }

    public LinkmicThemedCompetitionMessage() {
        this.type = MessageType.THEMED_COMPETITION_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicThemedCompetitionMessage.class, this);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkmicThemedCompetitionMessage msgType=");
        sb.append(getMsgType());
        sb.append(",startContent = ");
        sb.append(getStartContent());
        sb.append(",closeContent = ");
        sb.append(getCloseContent());
        sb.append(",scoreChangeContent = ");
        sb.append(getScoreChangeContent());
        sb.append(",onceMoreContent = ");
        sb.append(getOnceMoreContent());
        sb.append(",showTimeStartContent = ");
        sb.append(getShowTimeStartContent());
        sb.append(",showTimeFinishContent = ");
        sb.append(getShowTimeFinishContent());
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_content", 100, new C21247617yh("webcast.im.LinkmicThemedCompetitionStartContent"), AFLambdaS301S0000000_5.get$arr$(1945));
        meta_start_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("close_content", 101, new C21247617yh("webcast.im.LinkmicThemedCompetitionCloseContent"), AFLambdaS301S0000000_5.get$arr$(1939));
        meta_close_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("score_change_content", 102, new C21247617yh("webcast.im.LinkmicThemedCompetitionScoreChangeContent"), AFLambdaS301S0000000_5.get$arr$(1942));
        meta_score_change_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("once_more_content", 103, new C21247617yh("webcast.im.LinkmicThemedCompetitionOnceMoreContent"), AFLambdaS301S0000000_5.get$arr$(1941));
        meta_once_more_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("show_time_start_content", 104, new C21247617yh("webcast.im.LinkmicThemedCompetitionShowTimeStartContent"), AFLambdaS301S0000000_5.get$arr$(1944));
        meta_show_time_start_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("show_time_finish_content", 105, new C21247617yh("webcast.im.LinkmicThemedCompetitionShowTimeFinishContent"), AFLambdaS301S0000000_5.get$arr$(1943));
        meta_show_time_finish_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1940));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk, c21247917yk3, c21247917yk7, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicThemedCompetitionMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicThemedCompetitionMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(LinkmicThemedCompetitionMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicThemedCompetitionMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicThemedCompetitionMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicThemedCompetitionMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.THEMED_COMPETITION_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicThemedCompetitionMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
