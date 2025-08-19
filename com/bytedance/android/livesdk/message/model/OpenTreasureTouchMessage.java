package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.ContentOpenTreasureTouchMessage")
/* loaded from: classes51.dex */
public final class OpenTreasureTouchMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("items")
    public List<OpenTreasureTouchItem> a;

    @SerializedName("event_type")
    public int b;

    @SerializedName("payload")
    public String c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public OpenTreasureTouchMessage() {
        this.type = MessageType.OPEN_TREASURE_TOUCH_ENTRANCE_MESSAGE;
        this.c = "";
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("items", 2, new C1607280rop(new C21247617yh("webcast.data.ContentOpenTreasureTouchItem")), AFLambdaS301S0000000_5.get$arr$(2029));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("event_type", 3, C260330A2a.LIZJ, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2028)), new C21247917yk("payload", 4, C260390A2g.LIZJ, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OpenTreasureTouchMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ContentOpenTreasureTouchMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        e = new C21247717yi(OpenTreasureTouchMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenTreasureTouchMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.OPEN_TREASURE_TOUCH_ENTRANCE_MESSAGE;
        this.c = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.a == null) {
            this.a = new ArrayList();
        }
    }
}
