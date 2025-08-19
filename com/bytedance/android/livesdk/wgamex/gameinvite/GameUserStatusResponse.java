package com.bytedance.android.livesdk.wgamex.gameinvite;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2479009gn;
import X.C2518909nE;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.game.api.UserStatusResponse.Data")
/* loaded from: classes51.dex */
public final class GameUserStatusResponse implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("invite_item")
    public C2518909nE a;

    @SerializedName("candidate")
    public CandidateItem b;

    @SerializedName("switch")
    public C2479009gn c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameUserStatusResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public GameUserStatusResponse() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("invite_item", 1, new C21247617yh("webcast.data.GameInvite"), AFLambdaS301S0000000_5.get$arr$(2368)), new C21247917yk("candidate", 3, new C21247617yh("webcast.game.api.CandidateItem"), AFLambdaS301S0000000_5.get$arr$(2367)), new C21247917yk("switch", 2, new C21247617yh("webcast.data.InvitationSwitch"), AFLambdaS301S0000000_5.get$arr$(2369))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameUserStatusResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.game.api.UserStatusResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(GameUserStatusResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
