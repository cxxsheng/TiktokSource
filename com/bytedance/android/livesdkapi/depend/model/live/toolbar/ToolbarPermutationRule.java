package com.bytedance.android.livesdkapi.depend.model.live.toolbar;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260940A4j;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ToolbarPermutationRule implements InterfaceC2508409lX {
    public static final C260940A4j Companion = new C260940A4j();
    public static final InterfaceC21248117ym<ToolbarPermutationRule> META;
    public static final InterfaceC21252217zR meta_ComponentSequence;
    public static final InterfaceC21252217zR meta_GroupPriority;

    @SerializedName("ComponentSequence")
    public List<Integer> _componentSequence;

    @SerializedName("GroupPriority")
    public List<Integer> _groupPriority;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolbarPermutationRule(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._groupPriority == null) {
            this._groupPriority = new ArrayList();
        }
        if (this._componentSequence == null) {
            this._componentSequence = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final List<Integer> getComponentSequence() {
        return this._componentSequence;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<Integer> getGroupPriority() {
        return this._groupPriority;
    }

    public final List<Integer> get_componentSequence() {
        return this._componentSequence;
    }

    public final List<Integer> get_groupPriority() {
        return this._groupPriority;
    }

    public final void setComponentSequence(List<Integer> list) {
        this._componentSequence = list;
    }

    public final void setGroupPriority(List<Integer> list) {
        this._groupPriority = list;
    }

    public final void set_componentSequence(List<Integer> list) {
        this._componentSequence = list;
    }

    public final void set_groupPriority(List<Integer> list) {
        this._groupPriority = list;
    }

    public ToolbarPermutationRule() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("GroupPriority", 1, new C1607280rop(c260330A2a), null);
        meta_GroupPriority = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ComponentSequence", 2, new C1607280rop(c260330A2a), null);
        meta_ComponentSequence = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ToolbarPermutationRule.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolbarPermutation.Rule");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ToolbarPermutationRule.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
