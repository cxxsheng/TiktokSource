package com.bytedance.android.livesdkapi.depend.model.live.toolbar;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C261060A4v;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class BlockComponent implements InterfaceC2508409lX {
    public static final C261060A4v Companion = new C261060A4v();
    public static final InterfaceC21248117ym<BlockComponent> META;
    public static final InterfaceC21252217zR meta_component_type;
    public static final InterfaceC21252217zR meta_reason;

    @SerializedName("component_type")
    public Integer _componentType;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public Integer _reason;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlockComponent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Integer getComponentType() {
        return this._componentType;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Integer getReason() {
        return this._reason;
    }

    public final Integer get_componentType() {
        return this._componentType;
    }

    public final Integer get_reason() {
        return this._reason;
    }

    public final void setComponentType(Integer num) {
        this._componentType = num;
    }

    public final void setReason(Integer num) {
        this._reason = num;
    }

    public final void set_componentType(Integer num) {
        this._componentType = num;
    }

    public final void set_reason(Integer num) {
        this._reason = num;
    }

    public BlockComponent() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("component_type", 1, c260330A2a, null);
        meta_component_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushCommandMessage.KEY_REASON, 2, c260330A2a, null);
        meta_reason = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BlockComponent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BlockComponent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(BlockComponent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
