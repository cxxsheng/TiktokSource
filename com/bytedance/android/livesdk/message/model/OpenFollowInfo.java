package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2423709Uy;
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
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.InteractOpenFollowingMessage.FollowItem")
/* loaded from: classes51.dex */
public final class OpenFollowInfo implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("app_user_info")
    public List<C2423709Uy> a;

    @SerializedName("sec_nick_name")
    public String b;

    @SerializedName("sec_avatar_url")
    public String c;

    @SerializedName("action")
    public int d;

    @SerializedName("timestamp")
    public int e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public OpenFollowInfo() {
        this.a = CollectionsKt__CollectionsKt.emptyList();
        this.b = "";
        this.c = "";
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("app_user_info", 1, new C1607280rop(new C21247617yh("webcast.data.AppUserInfo")), AFLambdaS301S0000000_5.get$arr$(2003));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("sec_nick_name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("sec_avatar_url", 3, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, new C21247917yk("action", 4, c260330A2a, null), c21247917yk2, new C21247917yk("timestamp", 5, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OpenFollowInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractOpenFollowingMessage.FollowItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(OpenFollowInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenFollowInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = CollectionsKt__CollectionsKt.emptyList();
        this.b = "";
        this.c = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
