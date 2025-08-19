package com.bytedance.android.livesdkapi.depend.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2483309hU;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.SportsRealTimeMatchDataMessage")
/* loaded from: classes51.dex */
public final class SportsRealTimeMatchDataMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C2483309hU Companion = new C2483309hU();
    public static final InterfaceC21248117ym<SportsRealTimeMatchDataMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_sports_match_data;

    @SerializedName("sports_match_data")
    public String _sportsMatchData;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getSportsMatchData() {
        return this._sportsMatchData;
    }

    public final String get_sportsMatchData() {
        return this._sportsMatchData;
    }

    public final void setSportsMatchData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._sportsMatchData = str;
    }

    public final void set_sportsMatchData(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._sportsMatchData = value;
    }

    public SportsRealTimeMatchDataMessage() {
        this.type = MessageType.SPORTS_REALTIME_MATCH_DATA_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._sportsMatchData = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("sports_match_data", 2, C260390A2g.LIZJ, null);
        meta_sports_match_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2458));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SportsRealTimeMatchDataMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SportsRealTimeMatchDataMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(SportsRealTimeMatchDataMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SportsRealTimeMatchDataMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.SPORTS_REALTIME_MATCH_DATA_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._sportsMatchData = "";
        getDataNode().initWith(reader, META);
    }
}
