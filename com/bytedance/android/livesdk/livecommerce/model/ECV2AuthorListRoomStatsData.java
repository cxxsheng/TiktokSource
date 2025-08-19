package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A3Q;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.StatsData")
/* loaded from: classes51.dex */
public final class ECV2AuthorListRoomStatsData implements InterfaceC2508409lX {
    public static final C0A3Q Companion = new Object() { // from class: X.0A3Q
    };
    public static final InterfaceC21248117ym<ECV2AuthorListRoomStatsData> META;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_unit;
    public static final InterfaceC21252217zR meta_value;
    public transient FlexDataNode dataNode;

    @SerializedName("type")
    public int type;

    @SerializedName("unit")
    public String unit;

    @SerializedName("value")
    public String value;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2AuthorListRoomStatsData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2AuthorListRoomStatsData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3Q] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("value", 1, c260390A2g, null);
        meta_value = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("unit", 2, c260390A2g, null);
        meta_unit = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("type", 3, C260330A2a.LIZJ, null);
        meta_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2AuthorListRoomStatsData.class));
        C21247617yh c21247617yh = new C21247617yh("live.StatsData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ECV2AuthorListRoomStatsData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
