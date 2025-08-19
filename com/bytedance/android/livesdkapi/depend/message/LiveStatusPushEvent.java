package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LiveStatusPushEvent")
/* loaded from: classes51.dex */
public final class LiveStatusPushEvent implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("RoomID")
    public long a;

    @SerializedName("AnchorUID")
    public long anchor_uid;

    @SerializedName("LiveStatus")
    public long b;

    @SerializedName("NotifyType")
    public long c;

    @SerializedName("ExtraInfo")
    public Map<String, String> d;
    public final transient ReflectiveFlexDataNode e;

    @SerializedName("EventTimeMs")
    public long event_time_ms;

    @SerializedName("anchor_open_id")
    public String f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public LiveStatusPushEvent() {
        this.e = new ReflectiveFlexDataNode(this);
        this.f = "";
    }

    public final String LIZ() {
        return UserIdCompat.Companion.userId(Long.valueOf(this.anchor_uid), this.f);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("AnchorUID", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_open_id", 5000, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("RoomID", 2, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("LiveStatus", 3, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("NotifyType", 4, c0a2z, null), c21247917yk, new C21247917yk("EventTimeMs", 8, c0a2z, null), new C21247917yk("ExtraInfo", 6, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveStatusPushEvent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LiveStatusPushEvent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        g = new C21247717yi(LiveStatusPushEvent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveStatusPushEvent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        this.f = "";
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
    }
}
