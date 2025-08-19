package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2548009rv;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.model.GameIntroduceCardItem;
import com.bytedance.android.livesdkapi.model.ReserveIntroduceCardItem;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GetGameIntroduceCardResponse.Data")
/* loaded from: classes51.dex */
public final class GetGameIntroduceCardResponse implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("item")
    public GameIntroduceCardItem a;

    @SerializedName("prop_item")
    public C2548009rv b;

    @SerializedName("introduce_type")
    public int c;

    @SerializedName("reserve_item")
    public ReserveIntroduceCardItem d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetGameIntroduceCardResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public GetGameIntroduceCardResponse() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("introduce_type", 1, C260330A2a.LIZJ, null), new C21247917yk("item", 2, new C21247617yh("webcast.gamecp.api.AnchorIntroduceItem"), AFLambdaS301S0000000_5.get$arr$(1501)), new C21247917yk("reserve_item", 4, new C21247617yh("webcast.gamecp.api.ReserveIntroduceItem"), AFLambdaS301S0000000_5.get$arr$(1503)), new C21247917yk("prop_item", 3, new C21247617yh("webcast.gamecp.api.AnchorIntroducePropItem"), AFLambdaS301S0000000_5.get$arr$(1502))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetGameIntroduceCardResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetGameIntroduceCardResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(GetGameIntroduceCardResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
