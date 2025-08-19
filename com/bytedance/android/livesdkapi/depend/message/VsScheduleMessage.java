package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2485809ht;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IVsScheduleMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.VsScheduleMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class VsScheduleMessage extends BaseLiveMessage implements IVsScheduleMessage, FlexModel.Delegated<IVsScheduleMessage> {
    public static final C2485809ht Companion = new C2485809ht();
    public static final InterfaceC21248117ym<VsScheduleMessage> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content_id;
    public static final InterfaceC21252217zR meta_content_id_str;
    public static final InterfaceC21252217zR meta_event_ids;
    public static final InterfaceC21252217zR meta_match_id;
    public static final InterfaceC21252217zR meta_match_id_str;

    @SerializedName("action")
    public int _action;

    @SerializedName("content_id")
    public long _contentId;

    @SerializedName("content_id_str")
    public String _contentIdStr;

    @SerializedName("event_ids")
    public List<Long> _eventId;

    @SerializedName("match_id")
    public long _matchId;

    @SerializedName("match_id_str")
    public String _matchIdStr;
    public final transient FlexModelDelegate<IVsScheduleMessage> delegate;

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public int getAction() {
        return this._action;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public long getContentId() {
        return this._contentId;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public String getContentIdStr() {
        return this._contentIdStr;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public List<Long> getEventId() {
        return this._eventId;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public long getMatchId() {
        return this._matchId;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public String getMatchIdStr() {
        return this._matchIdStr;
    }

    public final int get_action() {
        return this._action;
    }

    public final long get_contentId() {
        return this._contentId;
    }

    public final String get_contentIdStr() {
        return this._contentIdStr;
    }

    public final List<Long> get_eventId() {
        return this._eventId;
    }

    public final long get_matchId() {
        return this._matchId;
    }

    public final String get_matchIdStr() {
        return this._matchIdStr;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public void setAction(int i) {
        this._action = i;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public void setContentId(long j) {
        this._contentId = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public void setContentIdStr(String str) {
        this._contentIdStr = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public void setEventId(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._eventId = list;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public void setMatchId(long j) {
        this._matchId = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage
    public void setMatchIdStr(String str) {
        this._matchIdStr = str;
    }

    public final void set_action(int i) {
        this._action = i;
    }

    public final void set_contentId(long j) {
        this._contentId = j;
    }

    public final void set_contentIdStr(String str) {
        this._contentIdStr = str;
    }

    public final void set_eventId(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._eventId = value;
    }

    public final void set_matchId(long j) {
        this._matchId = j;
    }

    public final void set_matchIdStr(String str) {
        this._matchIdStr = str;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IVsScheduleMessage> getDelegate() {
        return this.delegate;
    }

    public VsScheduleMessage() {
        this.type = MessageType.VS_SCHEDULE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IVsScheduleMessage.class, this);
        this._eventId = CollectionsKt__CollectionsKt.emptyList();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("action", 2, C260330A2a.LIZJ, null);
        meta_action = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("match_id", 3, c0a2z, null);
        meta_match_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("match_id_str", 6, c260390A2g, null);
        meta_match_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("event_ids", 4, new C1607280rop(c0a2z), null);
        meta_event_ids = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("content_id", 5, c0a2z, null);
        meta_content_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("content_id_str", 7, c260390A2g, null);
        meta_content_id_str = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2466));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VsScheduleMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VsScheduleMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(VsScheduleMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVsScheduleMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.IVsScheduleMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVsScheduleMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VsScheduleMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.VS_SCHEDULE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IVsScheduleMessage.class, this);
        this._eventId = CollectionsKt__CollectionsKt.emptyList();
        getDelegate().getDataNode().initWith(reader, META);
    }
}
