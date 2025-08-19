package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.BarStyle")
/* loaded from: classes51.dex */
public final class BarStyle implements InterfaceC2508409lX {
    public static final C21247717yi i;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("left_icon")
    public ImageModel b;

    @SerializedName("right_icon")
    public ImageModel c;

    @SerializedName("background_color")
    public String d;

    @SerializedName("text_color")
    public String e;

    @SerializedName("has_frame")
    public Boolean f;

    @SerializedName("frame_begin")
    public String g;

    @SerializedName("frame_end")
    public String h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BarStyle(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public BarStyle() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("left_icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1328));
        C21247917yk c21247917yk2 = new C21247917yk("right_icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1329));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("background_color", 2, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("text_color", 3, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("frame_begin", 5, c260390A2g, null), new C21247917yk("has_frame", 4, C260360A2d.LIZJ, null), c21247917yk3, c21247917yk2, c21247917yk4, new C21247917yk("frame_end", 6, c260390A2g, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BarStyle.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BarStyle");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(BarStyle.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
