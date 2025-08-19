package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class LiveInfo implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f6977m;

    @SerializedName("room_id")
    public long a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("episode_stage")
    public int c;

    @SerializedName("room_start_time")
    public long d;

    @SerializedName("live_status")
    public int e;

    @SerializedName("vid")
    public String f;

    @SerializedName("replay_id_str")
    public String g;

    @SerializedName("is_replay")
    public boolean h;

    @SerializedName("delivery")
    public int i;

    @SerializedName("view_right")
    public long j;

    @SerializedName("anchor_sign_tag_content")
    public String k;
    public final transient ReflectiveFlexDataNode l;

    @SerializedName("room_id_str")
    public String roomIdStr;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f6977m);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public LiveInfo() {
        this.l = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("episode_stage", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("room_start_time", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("live_status", 5, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("vid", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("replay_id_str", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("is_replay", 8, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk9 = new C21247917yk("delivery", 9, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("view_right", 10, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("anchor_sign_tag_content", 11, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("room_id_str", 12, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk9, c21247917yk4, c21247917yk7, c21247917yk12, c21247917yk8, c21247917yk3, c21247917yk11, c21247917yk2, c21247917yk10, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LiveInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        f6977m = new C21247717yi(LiveInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
