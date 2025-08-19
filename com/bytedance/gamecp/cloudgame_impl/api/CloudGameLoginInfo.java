package com.bytedance.gamecp.cloudgame_impl.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2546409rf;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.CGLoginInfo")
/* loaded from: classes51.dex */
public final class CloudGameLoginInfo implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("tx_login_schema")
    public List<C2546409rf> a;

    @SerializedName("tx_real_name_schema")
    public C2546409rf b;
    public final transient ReflectiveFlexDataNode c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public CloudGameLoginInfo() {
        this.a = new ArrayList();
        this.c = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("tx_real_name_schema", 2, new C21247617yh("webcast.gamecp.api.JumpTxInfo"), AFLambdaS301S0000000_5.get$arr$(3201)), new C21247917yk("tx_login_schema", 1, new C1607280rop(new C21247617yh("webcast.gamecp.api.JumpTxInfo")), AFLambdaS301S0000000_5.get$arr$(3200))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CloudGameLoginInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.CGLoginInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(CloudGameLoginInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CloudGameLoginInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = new ArrayList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.a == null) {
            this.a = new ArrayList();
        }
    }
}
