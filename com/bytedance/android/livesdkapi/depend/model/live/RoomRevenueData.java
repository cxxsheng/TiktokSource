package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260230A1q;
import X.C260250A1s;
import X.InterfaceC21248117ym;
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

@ProtoMessage("webcast.data.RoomRevenueData")
/* loaded from: classes51.dex */
public final class RoomRevenueData implements InterfaceC2508409lX {
    public static final C260250A1s Companion = new C260250A1s();
    public static final InterfaceC21248117ym<RoomRevenueData> META;
    public static final InterfaceC21252217zR meta_open_game;

    @SerializedName("open_game")
    public C260230A1q _openGame;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomRevenueData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final C260230A1q getOpenGame() {
        return this._openGame;
    }

    public final C260230A1q get_openGame() {
        return this._openGame;
    }

    public final void setOpenGame(C260230A1q c260230A1q) {
        this._openGame = c260230A1q;
    }

    public final void set_openGame(C260230A1q c260230A1q) {
        this._openGame = c260230A1q;
    }

    public RoomRevenueData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("open_game", 1, new C21247617yh("webcast.data.OpenGame"), AFLambdaS301S0000000_5.get$arr$(2697));
        meta_open_game = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomRevenueData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomRevenueData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(RoomRevenueData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
