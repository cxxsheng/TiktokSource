package com.bytedance.android.livesdk.livecommerce.model;

import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260670A3i;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.ProductRefreshMessage.RequestInfo")
/* loaded from: classes51.dex */
public final class RequestInfo implements InterfaceC2508409lX {
    public static final C260670A3i Companion = new Object() { // from class: X.0A3i
    };
    public static final InterfaceC21248117ym<RequestInfo> META;
    public static final InterfaceC21252217zR meta_list;
    public static final InterfaceC21252217zR meta_pop;
    public transient FlexDataNode dataNode;

    @SerializedName("list")
    public Map<Integer, Request> list;

    @SerializedName("pop")
    public Map<Integer, Request> pop;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RequestInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.list == null) {
            this.list = new LinkedHashMap();
        }
        if (this.pop == null) {
            this.pop = new LinkedHashMap();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public RequestInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3i] */
    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("list", 1, new C1607300ror(c260330A2a, new C21247617yh("live.ProductRefreshMessage.RequestInfo.Request")), AFLambdaS301S0000000_5.get$arr$(1240));
        meta_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pop", 2, new C1607300ror(c260330A2a, new C21247617yh("live.ProductRefreshMessage.RequestInfo.Request")), AFLambdaS301S0000000_5.get$arr$(1241));
        meta_pop = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RequestInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.ProductRefreshMessage.RequestInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(RequestInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
