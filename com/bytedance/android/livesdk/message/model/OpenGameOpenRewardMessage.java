package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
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
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.InteractOpenRewardMessage")
/* loaded from: classes51.dex */
public final class OpenGameOpenRewardMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName(Constants.APP_ID)
    public String a;

    @SerializedName("start_id")
    public long b;

    @SerializedName("reward_id")
    public int c;

    @SerializedName("reward_count")
    public int d;

    @SerializedName("reward_diamonds")
    public int e;

    @SerializedName("reward_name")
    public String f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public OpenGameOpenRewardMessage() {
        this.type = MessageType.OPEN_GAME_OPEN_REWARD_MESSAGE;
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 2, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("start_id", 3, C0A2Z.LIZJ, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("reward_id", 4, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("reward_count", 5, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("reward_diamonds", 6, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("reward_name", 7, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2011)), c21247917yk5, c21247917yk6, c21247917yk3, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OpenGameOpenRewardMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractOpenRewardMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        h = new C21247717yi(OpenGameOpenRewardMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenGameOpenRewardMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.OPEN_GAME_OPEN_REWARD_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
