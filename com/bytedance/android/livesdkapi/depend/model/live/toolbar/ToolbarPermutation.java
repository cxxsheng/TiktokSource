package com.bytedance.android.livesdkapi.depend.model.live.toolbar;

import X.C0A7O;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ToolbarPermutation implements InterfaceC2508409lX {
    public static final C0A7O Companion = new C0A7O();
    public static final InterfaceC21248117ym<ToolbarPermutation> META;
    public static final InterfaceC21252217zR meta_block_component_list;
    public static final InterfaceC21252217zR meta_general;
    public static final InterfaceC21252217zR meta_landscape;
    public static final InterfaceC21252217zR meta_on_demand_component_list;
    public static final InterfaceC21252217zR meta_vertical;

    @SerializedName("block_component_list")
    public List<BlockComponent> _blockList;

    @SerializedName("on_demand_component_list")
    public List<Integer> _demandList;

    @SerializedName("general")
    public ToolbarPermutationRule _general;

    @SerializedName("landscape")
    public ToolbarPermutationRule _landscape;

    @SerializedName("vertical")
    public ToolbarPermutationRule _vertical;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolbarPermutation(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._demandList == null) {
            this._demandList = new ArrayList();
        }
        if (this._blockList == null) {
            this._blockList = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final List<BlockComponent> getBlockList() {
        return this._blockList;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<Integer> getDemandList() {
        return this._demandList;
    }

    public final ToolbarPermutationRule getGeneral() {
        return this._general;
    }

    public final ToolbarPermutationRule getLandscape() {
        return this._landscape;
    }

    public final ToolbarPermutationRule getVertical() {
        return this._vertical;
    }

    public final List<BlockComponent> get_blockList() {
        return this._blockList;
    }

    public final List<Integer> get_demandList() {
        return this._demandList;
    }

    public final ToolbarPermutationRule get_general() {
        return this._general;
    }

    public final ToolbarPermutationRule get_landscape() {
        return this._landscape;
    }

    public final ToolbarPermutationRule get_vertical() {
        return this._vertical;
    }

    public final void setBlockList(List<BlockComponent> list) {
        this._blockList = list;
    }

    public final void setDemandList(List<Integer> list) {
        this._demandList = list;
    }

    public final void setGeneral(ToolbarPermutationRule toolbarPermutationRule) {
        this._general = toolbarPermutationRule;
    }

    public final void setLandscape(ToolbarPermutationRule toolbarPermutationRule) {
        this._landscape = toolbarPermutationRule;
    }

    public final void setVertical(ToolbarPermutationRule toolbarPermutationRule) {
        this._vertical = toolbarPermutationRule;
    }

    public final void set_blockList(List<BlockComponent> list) {
        this._blockList = list;
    }

    public final void set_demandList(List<Integer> list) {
        this._demandList = list;
    }

    public final void set_general(ToolbarPermutationRule toolbarPermutationRule) {
        this._general = toolbarPermutationRule;
    }

    public final void set_landscape(ToolbarPermutationRule toolbarPermutationRule) {
        this._landscape = toolbarPermutationRule;
    }

    public final void set_vertical(ToolbarPermutationRule toolbarPermutationRule) {
        this._vertical = toolbarPermutationRule;
    }

    public static final Type meta_block_component_list$_anonymous_$2() {
        BlockComponent.Companion.getClass();
        return BlockComponent.META;
    }

    public static final Type meta_general$_anonymous_$1() {
        ToolbarPermutationRule.Companion.getClass();
        return ToolbarPermutationRule.META;
    }

    public static final Type meta_landscape$_anonymous_$0() {
        ToolbarPermutationRule.Companion.getClass();
        return ToolbarPermutationRule.META;
    }

    public static final Type meta_vertical$_anonymous_() {
        ToolbarPermutationRule.Companion.getClass();
        return ToolbarPermutationRule.META;
    }

    public ToolbarPermutation() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("vertical", 1, new C21247617yh("webcast.data.ToolbarPermutation.Rule"), new AObjectS15S0000000_5(1049));
        meta_vertical = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("landscape", 2, new C21247617yh("webcast.data.ToolbarPermutation.Rule"), new AObjectS15S0000000_5(1050));
        meta_landscape = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("general", 3, new C21247617yh("webcast.data.ToolbarPermutation.Rule"), new AObjectS15S0000000_5(1051));
        meta_general = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("on_demand_component_list", 4, new C1607280rop(C260330A2a.LIZJ), null);
        meta_on_demand_component_list = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("block_component_list", 5, new C1607280rop(new C21247617yh("webcast.data.BlockComponent")), new AObjectS15S0000000_5(1052));
        meta_block_component_list = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ToolbarPermutation.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolbarPermutation");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(ToolbarPermutation.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
