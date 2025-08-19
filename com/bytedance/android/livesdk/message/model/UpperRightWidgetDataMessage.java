package com.bytedance.android.livesdk.message.model;

import X.C09XP;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.UpperRightWidgetDataMessage")
/* loaded from: classes51.dex */
public final class UpperRightWidgetDataMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("random_time")
    public Long a;

    @SerializedName("upper_right_widget_data_list")
    public List<C09XP> b;
    public final transient ReflectiveFlexDataNode c;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public UpperRightWidgetDataMessage() {
        this.type = MessageType.UPPER_RIGHT_WIDGET_DATA_MESSAGE;
        this.c = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpperRightWidgetDataMessage(upperRightWidgetDataList=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("random_time", 3, C0A2Z.LIZJ, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2267)), new C21247917yk("upper_right_widget_data_list", 2, new C1607280rop(new C21247617yh("webcast.data.UpperRightWidgetData")), AFLambdaS301S0000000_5.get$arr$(2268))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UpperRightWidgetDataMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UpperRightWidgetDataMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        d = new C21247717yi(UpperRightWidgetDataMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpperRightWidgetDataMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.UPPER_RIGHT_WIDGET_DATA_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }
}
