package com.bytedance.gamecp.cloudgame_impl.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2546209rd;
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
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GetCGLoginInfoResponse.Data")
/* loaded from: classes51.dex */
public final class LoginInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("game_name")
    public String a;

    @SerializedName("game_icon")
    public String b;

    @SerializedName("login_status")
    public int c;

    @SerializedName("login_type")
    public int d;

    @SerializedName("jump_login_info")
    public CloudGameLoginInfo e;

    @SerializedName("cg_auth_info")
    public C2546209rd f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public LoginInfoResponse() {
        this.a = "";
        this.b = "";
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_name", 4, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("game_icon", 5, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("login_status", 2, c260330A2a, null), c21247917yk, c21247917yk2, new C21247917yk("login_type", 3, c260330A2a, null), new C21247917yk("cg_auth_info", 6, new C21247617yh("webcast.gamecp.api.CGAuthInfo"), AFLambdaS301S0000000_5.get$arr$(3208)), new C21247917yk("jump_login_info", 1, new C21247617yh("webcast.gamecp.api.CGLoginInfo"), AFLambdaS301S0000000_5.get$arr$(3209))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LoginInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetCGLoginInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(LoginInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoginInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
