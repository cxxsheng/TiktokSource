package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GamePlayTeamStatusMessage")
/* loaded from: classes51.dex */
public final class GamePlayTeamStatusMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("member_list")
    public List<PlayTeamMember> a;

    @SerializedName("total_num")
    public int b;

    @SerializedName("play_id")
    public long c;

    @SerializedName("toast")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public GamePlayTeamStatusMessage() {
        this.type = MessageType.PLAY_TOGETHER_AUDIENCE_CHANGED_MESSAGE;
        this.e = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePlayTeamStatusMessage(memberList=");
        List<PlayTeamMember> list = this.a;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", totalNum=");
        sb.append(this.b);
        sb.append(", playId=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("member_list", 2, new C1607280rop(new C21247617yh("webcast.data.PlayTeamMember")), AFLambdaS301S0000000_5.get$arr$(1494));
        C21247917yk c21247917yk2 = new C21247917yk("total_num", 3, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("toast", 5, C260390A2g.LIZJ, null), new C21247917yk("play_id", 4, C0A2Z.LIZJ, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1493)), c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GamePlayTeamStatusMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GamePlayTeamStatusMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        f = new C21247717yi(GamePlayTeamStatusMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GamePlayTeamStatusMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.PLAY_TOGETHER_AUDIENCE_CHANGED_MESSAGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.a == null) {
            this.a = new ArrayList();
        }
    }
}
