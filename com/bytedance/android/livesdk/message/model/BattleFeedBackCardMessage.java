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
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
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

@ProtoMessage("webcast.im.BattleFeedBackCardMessage")
/* loaded from: classes51.dex */
public final class BattleFeedBackCardMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("rival_uid")
    public Long a;

    @SerializedName("battle_id")
    public Long b;

    @SerializedName("channel_id")
    public Long c;

    @SerializedName("feedback_card_type")
    public int d;

    @SerializedName("feedback_card")
    public FeedbackCard e;
    public final transient ReflectiveFlexDataNode f;

    @SerializedName("rival_open_id")
    public String g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public BattleFeedBackCardMessage() {
        this.type = MessageType.LINK_MIC_BATTLE_FEEDBACK;
        this.d = 1;
        this.f = new ReflectiveFlexDataNode(this);
        this.g = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rival_uid", 2, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("battle_id", 5, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("channel_id", 6, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("feedback_card_type", 3, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1335)), c21247917yk2, new C21247917yk("feedback_card", 4, new C21247617yh("webcast.data.FeedbackCard"), AFLambdaS301S0000000_5.get$arr$(1336)), c21247917yk4, new C21247917yk("rival_open_id", 5000, C260390A2g.LIZJ, null), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BattleFeedBackCardMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleFeedBackCardMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        h = new C21247717yi(BattleFeedBackCardMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BattleFeedBackCardMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LINK_MIC_BATTLE_FEEDBACK;
        this.d = 1;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        this.g = "";
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
