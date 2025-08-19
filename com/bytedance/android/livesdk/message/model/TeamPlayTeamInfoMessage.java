package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2423309Uu;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.TeamPlayTeamInfoMessage")
/* loaded from: classes51.dex */
public final class TeamPlayTeamInfoMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi l;

    @SerializedName("members")
    public List<TeamPlayMemberIm> a;

    @SerializedName("team_size")
    public int b;

    @SerializedName("play_id")
    public String c;

    @SerializedName("status")
    public int d;

    @SerializedName("toast")
    public String e;

    @SerializedName("popup")
    public C2423309Uu f;

    @SerializedName("anchor_id")
    public Long g;

    @SerializedName("room_id")
    public Long h;

    @SerializedName("promote_game_id")
    public String i;

    @SerializedName("team_join_mode")
    public Integer j;
    public final transient ReflectiveFlexDataNode k;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.k;
    }

    public TeamPlayTeamInfoMessage() {
        this.type = MessageType.TEAM_PLAY_INFO_MESSAGE;
        this.a = new ArrayList();
        this.c = "";
        this.e = "";
        this.i = "";
        this.k = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("members", 2, new C1607280rop(new C21247617yh("webcast.im.TeamPlayMember")), AFLambdaS301S0000000_5.get$arr$(2225));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("team_size", 3, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("play_id", 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("status", 5, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("toast", 6, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("popup", 8, new C21247617yh("webcast.im.TeamPlayPopup"), AFLambdaS301S0000000_5.get$arr$(2226));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("anchor_id", 9, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("room_id", 10, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("promote_game_id", 11, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("team_join_mode", 12, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk7, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2224)), c21247917yk2, c21247917yk9, c21247917yk, c21247917yk10, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamPlayTeamInfoMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TeamPlayTeamInfoMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        l = new C21247717yi(TeamPlayTeamInfoMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamPlayTeamInfoMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.TEAM_PLAY_INFO_MESSAGE;
        this.a = new ArrayList();
        this.c = "";
        this.e = "";
        this.i = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.k = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, l);
    }
}
