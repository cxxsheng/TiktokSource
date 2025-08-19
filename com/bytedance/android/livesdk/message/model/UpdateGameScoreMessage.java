package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2579309wy;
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
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.UpdateGameScoreMessage")
/* loaded from: classes51.dex */
public final class UpdateGameScoreMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public static final int h;
    public static final int i;

    @SerializedName(Constants.APP_ID)
    public String a;

    @SerializedName("game_scores")
    public List<C2579309wy> b;

    @SerializedName("round_id")
    public long c;

    @SerializedName("game_status")
    public int d;

    @SerializedName("msg_time_stamp")
    public long e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public UpdateGameScoreMessage() {
        this.type = MessageType.UPDATE_GAME_SCORE_MESSAGE;
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 2, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("game_scores", 3, new C1607280rop(new C21247617yh("webcast.im.UpdateGameScoreMessage.GameScoreInfo")), AFLambdaS301S0000000_5.get$arr$(2266));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("round_id", 4, c0a2z, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("game_status", 5, C260330A2a.LIZJ, null), c21247917yk3, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2265)), new C21247917yk("msg_time_stamp", 6, c0a2z, null), c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UpdateGameScoreMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UpdateGameScoreMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 6);
        g = new C21247717yi(UpdateGameScoreMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        h = 1;
        i = 2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpdateGameScoreMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.UPDATE_GAME_SCORE_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }
}
