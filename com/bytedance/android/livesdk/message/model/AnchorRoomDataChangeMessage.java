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
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.AnchorRoomDataChangeMessage")
/* loaded from: classes51.dex */
public final class AnchorRoomDataChangeMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public long a;

    @SerializedName("top_text")
    public Text b;

    @SerializedName("bottom_text")
    public Text c;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public AnchorRoomDataChangeMessage() {
        this.type = MessageType.ANCHOR_ROOM_DATA_CHANGE_MESSAGE;
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 4, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("top_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1291));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1290)), new C21247917yk("bottom_text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1289)), new C21247917yk(MiPushMessage.KEY_EXTRA, 5, C260390A2g.LIZJ, null), c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorRoomDataChangeMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorRoomDataChangeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        f = new C21247717yi(AnchorRoomDataChangeMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorRoomDataChangeMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ANCHOR_ROOM_DATA_CHANGE_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
