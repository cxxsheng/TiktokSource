package com.bytedance.gamecp.cloudgame_impl.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.game.video_component.GetVideoAnchorInfoResponse.Data")
/* loaded from: classes51.dex */
public final class GetVideoAnchorInfoResponse implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("anchor_business_type")
    public Integer a;

    @SerializedName("anchor_content")
    public String b;

    @SerializedName("anchor_id")
    public String c;

    @SerializedName("anchor_title")
    public String d;

    @SerializedName("point_icon")
    public ImageModel e;

    @SerializedName("source")
    public Integer f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public GetVideoAnchorInfoResponse() {
        this.b = "";
        this.c = "";
        this.d = "";
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_business_type", 1, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_content", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("anchor_id", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("anchor_title", 4, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk, new C21247917yk("source", 6, c260330A2a, null), new C21247917yk("point_icon", 5, new C21247617yh("webcast.data.GameImage"), AFLambdaS301S0000000_5.get$arr$(3204)), c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetVideoAnchorInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.game.video_component.GetVideoAnchorInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(GetVideoAnchorInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetVideoAnchorInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "";
        this.c = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
