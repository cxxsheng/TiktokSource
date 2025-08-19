package com.bytedance.android.livesdkapi.depend.model.broadcast;

import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class BubbleDotListData implements InterfaceC2508409lX {
    public static final C21247717yi c;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("panels")
    public Map<String, BubbleDotPanelInfo> b;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final Map<String, BubbleDotPanelInfo> getListData() {
        return this.b;
    }

    public BubbleDotListData() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = new LinkedHashMap();
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("panels", 1, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.api.room.PanelInfo")), new AObjectS15S0000000_5(472))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BubbleDotListData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.BubbleDotListResponse.BubbleDotListData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(BubbleDotListData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BubbleDotListData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = new LinkedHashMap();
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
