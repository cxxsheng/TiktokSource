package com.bytedance.android.livesdkapi.depend.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2468809f9;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.MatchCard")
/* loaded from: classes51.dex */
public final class MatchCard implements InterfaceC2508409lX {
    public static final C21247717yi p;

    @SerializedName("match_type")
    public int a;

    @SerializedName("status")
    public int b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String d;

    @SerializedName("start_time")
    public String e;

    @SerializedName("uid")
    public String f;

    @SerializedName("team_left")
    public C2468809f9 g;

    @SerializedName("team_right")
    public C2468809f9 h;

    @SerializedName("schema")
    public String i;

    @SerializedName("epid")
    public String j;

    @SerializedName("reservation_id")
    public String k;

    @SerializedName("card_id")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("room_id")
    public String f6969m;

    @SerializedName("match_id")
    public String n;
    public final transient ReflectiveFlexDataNode o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchCard(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.o = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, p);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.o;
    }

    public MatchCard() {
        this.o = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("match_type", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_DESC, 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("start_time", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("uid", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("team_left", 7, new C21247617yh("webcast.im.Team"), AFLambdaS301S0000000_5.get$arr$(2427));
        C21247917yk c21247917yk8 = new C21247917yk("team_right", 8, new C21247617yh("webcast.im.Team"), AFLambdaS301S0000000_5.get$arr$(2428));
        C21247917yk c21247917yk9 = new C21247917yk("schema", 10, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("epid", 11, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("reservation_id", 12, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, new C21247917yk("room_id", 14, c260390A2g, null), new C21247917yk("match_id", 15, c260390A2g, null), c21247917yk4, c21247917yk10, c21247917yk7, c21247917yk3, c21247917yk8, new C21247917yk("card_id", 13, c260390A2g, null), c21247917yk11, c21247917yk5, c21247917yk6, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchCard.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MatchCard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        p = new C21247717yi(MatchCard.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
