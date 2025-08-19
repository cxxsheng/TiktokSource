package com.bytedance.android.livesdkapi.depend.model.live.imagerecognition;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.RecognitionBox")
/* loaded from: classes51.dex */
public final class RecognitionBox implements InterfaceC2508409lX {
    public static final C21247717yi b;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("binding_id")
    public int bindingId;

    @SerializedName("bounding_box")
    public BoundingBox boundingBox;

    @SerializedName("detail_payload")
    public String detail;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecognitionBox(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public RecognitionBox() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("bounding_box", 1, new C21247617yh("webcast.data.BoundingBox"), AFLambdaS301S0000000_5.get$arr$(3017));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("detail_payload", 4, C260390A2g.LIZJ, null), new C21247917yk(Scene.SCENE_SERVICE, 2, c260330A2a, null), new C21247917yk("binding_id", 3, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RecognitionBox.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.RecognitionBox");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        b = new C21247717yi(RecognitionBox.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
