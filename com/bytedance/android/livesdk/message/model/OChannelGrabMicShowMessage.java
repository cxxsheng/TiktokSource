package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.OChannelGrabMicShowMessage")
/* loaded from: classes51.dex */
public final class OChannelGrabMicShowMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("show_id")
    public long b;

    @SerializedName("text")
    public String c;

    @SerializedName("start_timestamp")
    public long d;

    @SerializedName("end_timestamp")
    public long e;

    @SerializedName("channel_user")
    public User f;

    @SerializedName("showlist_name")
    public String g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public OChannelGrabMicShowMessage() {
        this.type = MessageType.OFFICIAL_CHANNEL_GRAB_MIC_SHOW_MESSAGE;
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_id", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("text", 3, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("start_timestamp", 4, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("end_timestamp", 5, c0a2z, null), new C21247917yk("showlist_name", 7, c260390A2g, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1993)), c21247917yk, c21247917yk3, c21247917yk2, new C21247917yk("channel_user", 6, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1992))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OChannelGrabMicShowMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OChannelGrabMicShowMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        h = new C21247717yi(OChannelGrabMicShowMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OChannelGrabMicShowMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.OFFICIAL_CHANNEL_GRAB_MIC_SHOW_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
