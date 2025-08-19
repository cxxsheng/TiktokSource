package com.bytedance.gamecp.cloudgame_impl.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2545709rY;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gameplay.cloudgaming.GetGameMapByItemIDResponse.Data")
/* loaded from: classes51.dex */
public final class GetGameMapByItemIdsResponse implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("game_map")
    public final C2545709rY a;
    public final transient ReflectiveFlexDataNode b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetGameMapByItemIdsResponse) && Intrinsics.areEqual(this.a, ((GetGameMapByItemIdsResponse) obj).a);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final int hashCode() {
        C2545709rY c2545709rY = this.a;
        if (c2545709rY == null) {
            return 0;
        }
        return c2545709rY.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetGameMapByItemIdsResponse(gameMap=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GetGameMapByItemIdsResponse() {
        this((C2545709rY) null);
    }

    static {
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("game_map", 1, new C21247617yh("webcast.gameplay.cloudgaming.GetGameMapByItemIDResponse.GameMap"), AFLambdaS301S0000000_5.get$arr$(3203))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetGameMapByItemIdsResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.cloudgaming.GetGameMapByItemIDResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        c = new C21247717yi(GetGameMapByItemIdsResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public GetGameMapByItemIdsResponse(C2545709rY c2545709rY) {
        this.a = c2545709rY;
        this.b = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetGameMapByItemIdsResponse(ProtoReader reader) {
        this((C2545709rY) null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
    }
}
