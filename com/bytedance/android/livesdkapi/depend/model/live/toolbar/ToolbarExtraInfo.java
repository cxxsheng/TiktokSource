package com.bytedance.android.livesdkapi.depend.model.live.toolbar;

import X.C0A2Z;
import X.C0A7M;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ToolbarExtraInfo implements InterfaceC2508409lX {
    public static final C0A7M Companion = new C0A7M();
    public static final InterfaceC21248117ym<ToolbarExtraInfo> META;
    public static final InterfaceC21252217zR meta_game_promotion_coexist;

    @SerializedName("game_promotion_coexist")
    public Integer _gamePromotionCoexist;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Integer getGamePromotionCoexist() {
        return this._gamePromotionCoexist;
    }

    public final Integer get_gamePromotionCoexist() {
        return this._gamePromotionCoexist;
    }

    public final void setGamePromotionCoexist(Integer num) {
        this._gamePromotionCoexist = num;
    }

    public final void set_gamePromotionCoexist(Integer num) {
        this._gamePromotionCoexist = num;
    }

    public ToolbarExtraInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._gamePromotionCoexist = 0;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("game_promotion_coexist", 1, C0A2Z.LIZJ, null);
        meta_game_promotion_coexist = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ToolbarExtraInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolbarExtraInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ToolbarExtraInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolbarExtraInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._gamePromotionCoexist = 0;
        getDataNode().initWith(reader, META);
    }
}
