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
public final class BubbleDotPanelInfo implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("show_path")
    public String b;

    @SerializedName("item_dots")
    public Map<String, ItemDotInfo> c;

    @SerializedName("item_bubbles")
    public Map<String, ItemBubbleInfo> d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final Map<String, ItemBubbleInfo> getItemBubbles() {
        return this.d;
    }

    public final Map<String, ItemDotInfo> getItemDots() {
        return this.c;
    }

    public BubbleDotPanelInfo() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_path", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("item_dots", 2, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ItemDotInfo")), new AObjectS15S0000000_5(474));
        C21247917yk c21247917yk3 = new C21247917yk("item_bubbles", 3, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ItemBubbleInfo")), new AObjectS15S0000000_5(475));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BubbleDotPanelInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PanelInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(BubbleDotPanelInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BubbleDotPanelInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
