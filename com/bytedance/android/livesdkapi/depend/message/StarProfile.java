package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2468109f2;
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

@ProtoMessage("webcast.im.StarProfile")
/* loaded from: classes51.dex */
public final class StarProfile implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f6973m;

    @SerializedName("status")
    public int a;

    @SerializedName("avatar_url")
    public C2468109f2 b;

    @SerializedName("nick_name")
    public String c;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String d;

    @SerializedName("room_id")
    public String e;

    @SerializedName("uid")
    public String f;

    @SerializedName("start_time")
    public long g;

    @SerializedName("reservation_id")
    public String h;

    @SerializedName("card_id")
    public String i;

    @SerializedName("follow_count")
    public long j;

    @SerializedName("color")
    public Integer k;
    public final transient ReflectiveFlexDataNode l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StarProfile(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f6973m);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public StarProfile() {
        this.l = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("avatar_url", 2, new C21247617yh("webcast.im.Avatar"), AFLambdaS301S0000000_5.get$arr$(2459));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_DESC, 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("room_id", 6, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("uid", 7, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("start_time", 8, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("reservation_id", 9, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("card_id", 10, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk8, c21247917yk6, c21247917yk7, c21247917yk2, new C21247917yk("color", 12, c260330A2a, null), new C21247917yk("follow_count", 11, c0a2z, null), c21247917yk3, c21247917yk4, c21247917yk9, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(StarProfile.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.StarProfile");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        f6973m = new C21247717yi(StarProfile.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
