package com.bytedance.android.livesdk.message.model.roomindicator;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2589809yf;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class BizContent implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("number")
    public long a;

    @SerializedName("text_content")
    public String b;

    @SerializedName("image_content")
    public IImageModel c;

    @SerializedName("hot_text_content")
    public C2589809yf d;

    @SerializedName("content_type")
    public int e;
    public final transient ReflectiveFlexDataNode f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BizContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public BizContent() {
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("number", 2, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("text_content", 3, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("image_content", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2333));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("content_type", 1, C260330A2a.LIZJ, null), c21247917yk2, new C21247917yk("hot_text_content", 5, new C21247617yh("webcast.im.HotText"), AFLambdaS301S0000000_5.get$arr$(2332)), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BizContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BizContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(BizContent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
