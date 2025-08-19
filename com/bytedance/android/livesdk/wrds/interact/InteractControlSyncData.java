package com.bytedance.android.livesdk.wrds.interact;

import X.C0ACE;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.WebcastInteractControlSyncData")
/* loaded from: classes51.dex */
public final class InteractControlSyncData implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("room_id")
    public String a;

    @SerializedName("time_stamp")
    public String b;

    @SerializedName("anchor_operation")
    public List<ClientOperation> c;

    @SerializedName("audience_operation")
    public List<ClientOperation> d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractControlSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    @ProtoMessage("webcast.im.ClientOperation")
    public static final class ClientOperation implements InterfaceC2508409lX {
        public static final C21247717yi f;

        @SerializedName(Constants.APP_ID)
        public String a;

        @SerializedName("operation_type")
        public Integer b;

        @SerializedName("pop_box_content")
        public C0ACE c;
        public final transient ReflectiveFlexDataNode d;

        @SerializedName("show_time")
        public Integer e;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ClientOperation(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.d = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, f);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.d;
        }

        public ClientOperation() {
            this.d = new ReflectiveFlexDataNode(this);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 1, C260390A2g.LIZJ, null);
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("operation_type", 2, c260330A2a, null);
            C21247917yk c21247917yk3 = new C21247917yk("pop_box_content", 3, new C21247617yh("webcast.im.PopBoxContent"), AFLambdaS301S0000000_5.get$arr$(2370));
            C21247917yk c21247917yk4 = new C21247917yk("show_time", 4, c260330A2a, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ClientOperation.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ClientOperation");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            f = new C21247717yi(ClientOperation.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public InteractControlSyncData() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("room_id", 2, c260390A2g, null), new C21247917yk("time_stamp", 3, c260390A2g, null), new C21247917yk("audience_operation", 5, new C1607280rop(new C21247617yh("webcast.im.ClientOperation")), AFLambdaS301S0000000_5.get$arr$(2372)), new C21247917yk("anchor_operation", 4, new C1607280rop(new C21247617yh("webcast.im.ClientOperation")), AFLambdaS301S0000000_5.get$arr$(2371))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractControlSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.WebcastInteractControlSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(InteractControlSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
