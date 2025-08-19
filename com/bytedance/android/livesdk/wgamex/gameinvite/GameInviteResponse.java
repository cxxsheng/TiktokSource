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

@ProtoMessage("webcast.game.api.InviteResponse.Data")
/* loaded from: classes51.dex */
public final class GameInviteResponse implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("invite_item")
    public C2518909nE a;

    @SerializedName("switch")
    public C2479009gn b;
    public final transient ReflectiveFlexDataNode c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameInviteResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public GameInviteResponse() {
        this.c = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("invite_item", 1, new C21247617yh("webcast.data.GameInvite"), AFLambdaS301S0000000_5.get$arr$(2362)), new C21247917yk("switch", 2, new C21247617yh("webcast.data.InvitationSwitch"), AFLambdaS301S0000000_5.get$arr$(2363))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameInviteResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.game.api.InviteResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(GameInviteResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
