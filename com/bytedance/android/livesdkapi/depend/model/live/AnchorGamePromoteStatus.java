package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GetPromotedGamesResponse.Data")
/* loaded from: classes51.dex */
public final class AnchorGamePromoteStatus implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("status")
    public String a;

    @SerializedName("has_prop_permission")
    public boolean b;

    @SerializedName("bubble_message")
    public String bubbleMessage;

    @SerializedName("is_agree_prop_protocol")
    public boolean c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public AnchorGamePromoteStatus() {
        this.a = GeckoXAdapter.INVALID_BUCKET_ID;
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 1, c260390A2g, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_agree_prop_protocol", 7, c260360A2d, null), new C21247917yk("bubble_message", 16, c260390A2g, null), new C21247917yk("has_prop_permission", 6, c260360A2d, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorGamePromoteStatus.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetPromotedGamesResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        e = new C21247717yi(AnchorGamePromoteStatus.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorGamePromoteStatus(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = GeckoXAdapter.INVALID_BUCKET_ID;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
