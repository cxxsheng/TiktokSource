package com.bytedance.android.livesdkapi.depend.message;

import X.C09Z2;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2485909hu;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.Against;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.MatchAgainstScoreMessage")
/* loaded from: classes51.dex */
public final class MatchAgainstScoreMessage extends C09Z2 implements InterfaceC2508409lX {
    public static final C2485909hu Companion = new C2485909hu();
    public static final InterfaceC21248117ym<MatchAgainstScoreMessage> META;
    public static final InterfaceC21252217zR meta_against;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_status;
    public static final InterfaceC21252217zR meta_match_id;
    public static final InterfaceC21252217zR meta_match_id_str;
    public static final InterfaceC21252217zR meta_match_status;

    @SerializedName("against")
    public Against _against;

    @SerializedName("display_status")
    public int _displayStatus;

    @SerializedName("match_id")
    public long _matchId;

    @SerializedName("match_id_str")
    public String _matchIdStr;

    @SerializedName("match_status")
    public int _matchStatus;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Against getAgainst() {
        return this._against;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getDisplayStatus() {
        return this._displayStatus;
    }

    public final long getMatchId() {
        return this._matchId;
    }

    public final String getMatchIdStr() {
        return this._matchIdStr;
    }

    public final int getMatchStatus() {
        return this._matchStatus;
    }

    public final Against get_against() {
        return this._against;
    }

    public final int get_displayStatus() {
        return this._displayStatus;
    }

    public final long get_matchId() {
        return this._matchId;
    }

    public final String get_matchIdStr() {
        return this._matchIdStr;
    }

    public final int get_matchStatus() {
        return this._matchStatus;
    }

    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public boolean isStreamMessage() {
        return true;
    }

    public final void setAgainst(Against against) {
        this._against = against;
    }

    public final void setDisplayStatus(int i) {
        this._displayStatus = i;
    }

    public final void setMatchId(long j) {
        this._matchId = j;
    }

    public final void setMatchIdStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._matchIdStr = str;
    }

    public final void setMatchStatus(int i) {
        this._matchStatus = i;
    }

    public final void set_against(Against against) {
        this._against = against;
    }

    public final void set_displayStatus(int i) {
        this._displayStatus = i;
    }

    public final void set_matchId(long j) {
        this._matchId = j;
    }

    public final void set_matchIdStr(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._matchIdStr = value;
    }

    public final void set_matchStatus(int i) {
        this._matchStatus = i;
    }

    public MatchAgainstScoreMessage() {
        this.type = MessageType.MATCH_AGAINST_SCORE_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._matchIdStr = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("against", 2, new C21247617yh("webcast.data.Against"), AFLambdaS301S0000000_5.get$arr$(2425));
        meta_against = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("display_status", 4, c260330A2a, null);
        meta_display_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("match_status", 3, c260330A2a, null);
        meta_match_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("match_id", 5, C0A2Z.LIZJ, null);
        meta_match_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("match_id_str", 6, C260390A2g.LIZJ, null);
        meta_match_id_str = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2426));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchAgainstScoreMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MatchAgainstScoreMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(MatchAgainstScoreMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchAgainstScoreMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.MATCH_AGAINST_SCORE_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._matchIdStr = "";
        getDataNode().initWith(reader, META);
    }
}
