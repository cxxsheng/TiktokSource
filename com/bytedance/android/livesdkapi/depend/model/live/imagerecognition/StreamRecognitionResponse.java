package com.bytedance.android.livesdkapi.depend.model.live.imagerecognition;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.StreamRecognitionResponseData")
/* loaded from: classes51.dex */
public final class StreamRecognitionResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("request_id")
    public long a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("container_schema")
    public String containerSchema;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("bbox_list")
    public List<RecognitionBox> results;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StreamRecognitionResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
        if (this.results == null) {
            this.results = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public StreamRecognitionResponse() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("request_id", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("container_schema", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("bbox_list", 3, new C1607280rop(new C21247617yh("webcast.api.room.RecognitionBox")), AFLambdaS301S0000000_5.get$arr$(3018));
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 4, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(StreamRecognitionResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.StreamRecognitionResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        c = new C21247717yi(StreamRecognitionResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
