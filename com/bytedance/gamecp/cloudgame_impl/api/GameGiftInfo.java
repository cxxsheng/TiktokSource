package com.bytedance.gamecp.cloudgame_impl.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2477609gZ;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GameGiftInfo")
/* loaded from: classes51.dex */
public final class GameGiftInfo implements InterfaceC2508409lX {
    public static final C21247717yi v;

    @SerializedName("gift_name")
    public String a;

    @SerializedName("gift_id")
    public String b;

    @SerializedName("gift_image")
    public String c;

    @SerializedName("prop_items")
    public String d;

    @SerializedName("code_type")
    public long e;

    @SerializedName("gift_count")
    public long f;

    @SerializedName("use_description")
    public String g;

    @SerializedName("has_receive")
    public boolean h;

    @SerializedName("game_code")
    public String i;

    @SerializedName("effective_end_time")
    public long j;

    @SerializedName("status")
    public long k;

    @SerializedName("game_id")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("gift_type")
    public long f7530m;

    @SerializedName("play_info")
    public C2477609gZ n;

    @SerializedName("play_config_scene")
    public int o;

    @SerializedName("receive_status")
    public long p;

    @SerializedName("stock_text")
    public String q;

    @SerializedName("is_douyin_game_only")
    public boolean r;

    @SerializedName("can_repeat_receive")
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("activity_id")
    public String f7531t;
    public final transient ReflectiveFlexDataNode u;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.u;
    }

    public GameGiftInfo() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.g = "";
        this.i = "";
        this.l = "";
        this.q = "";
        this.f7531t = "";
        this.u = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("gift_name", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("gift_id", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("gift_image", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("prop_items", 4, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("code_type", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("gift_count", 6, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("use_description", 7, c260390A2g, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("has_receive", 8, c260360A2d, null);
        C21247917yk c21247917yk9 = new C21247917yk("game_code", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("effective_end_time", 10, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("status", 11, c0a2z, null);
        C21247917yk c21247917yk12 = new C21247917yk("game_id", 12, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("gift_type", 13, c0a2z, null);
        C21247917yk c21247917yk14 = new C21247917yk("play_info", 14, new C21247617yh("webcast.gamecp.api.GamePlayInfo"), AFLambdaS301S0000000_5.get$arr$(3202));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk15 = new C21247917yk("play_config_scene", 15, c260330A2a, null);
        C21247917yk c21247917yk16 = new C21247917yk("receive_status", 16, c260330A2a, null);
        C21247917yk c21247917yk17 = new C21247917yk("stock_text", 18, c260390A2g, null);
        C21247917yk c21247917yk18 = new C21247917yk("is_douyin_game_only", 19, c260360A2d, null);
        C21247917yk c21247917yk19 = new C21247917yk("can_repeat_receive", 20, c260360A2d, null);
        C21247917yk c21247917yk20 = new C21247917yk("activity_id", 21, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk17, c21247917yk10, c21247917yk15, c21247917yk2, c21247917yk13, c21247917yk18, c21247917yk14, c21247917yk6, c21247917yk16, c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk7, c21247917yk20, c21247917yk, c21247917yk9, c21247917yk5, c21247917yk11, c21247917yk12, c21247917yk19};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameGiftInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GameGiftInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 20);
        v = new C21247717yi(GameGiftInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameGiftInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.g = "";
        this.i = "";
        this.l = "";
        this.q = "";
        this.f7531t = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.u = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, v);
    }
}
