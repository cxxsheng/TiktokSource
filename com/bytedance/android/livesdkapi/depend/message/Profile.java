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

@ProtoMessage("webcast.im.Profile")
/* loaded from: classes51.dex */
public final class Profile implements InterfaceC2508409lX {
    public static final C21247717yi n;

    @SerializedName("status")
    public int a;

    @SerializedName("avatar_url")
    public C2468109f2 b;

    @SerializedName("nick_name")
    public String c;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String d;

    @SerializedName("start_time")
    public long e;

    @SerializedName("src_id")
    public long f;

    @SerializedName("room_id")
    public String g;

    @SerializedName("uid")
    public String h;

    @SerializedName("reservation_id")
    public String i;

    @SerializedName("card_id")
    public String j;

    @SerializedName("follow_count")
    public Long k;

    @SerializedName("color")
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final transient ReflectiveFlexDataNode f6971m;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f6971m;
    }

    public Profile() {
        this.k = 0L;
        this.f6971m = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 1, c260330A2a, null);
        C21247917yk c21247917yk2 = new C21247917yk("avatar_url", 2, new C21247617yh("webcast.im.Avatar"), AFLambdaS301S0000000_5.get$arr$(2447));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_DESC, 4, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("start_time", 6, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("src_id", 14, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("room_id", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("uid", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("reservation_id", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("card_id", 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("follow_count", 12, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk9, c21247917yk5, c21247917yk8, c21247917yk2, c21247917yk6, new C21247917yk("color", 13, c260330A2a, null), c21247917yk11, c21247917yk3, c21247917yk4, c21247917yk10, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Profile.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.Profile");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        n = new C21247717yi(Profile.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Profile(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.k = 0L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f6971m = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, n);
    }
}
