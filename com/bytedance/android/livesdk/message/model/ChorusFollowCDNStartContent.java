package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2566809ux;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ChorusFollowCDNStartContent implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("room_id")
    public long b;

    @SerializedName("task_id")
    public String c;

    @SerializedName("cdn_info")
    public C2566809ux d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public ChorusFollowCDNStartContent() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = "";
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("room_id", 1, C0A2Z.LIZJ, null), new C21247917yk("cdn_info", 3, new C21247617yh("webcast.data.ChorusCDNInfo"), AFLambdaS301S0000000_5.get$arr$(1379)), new C21247917yk("task_id", 2, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusFollowCDNStartContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChorusFollowCDNStartContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(ChorusFollowCDNStartContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusFollowCDNStartContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = "";
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
