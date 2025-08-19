package com.bytedance.android.livesdk.vipim;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2439209aN;
import X.C260360A2d;
import X.C260390A2g;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.nabob.NabobCustomerServiceEntranceResult.Data")
/* loaded from: classes51.dex */
public final class VipIMResult implements InterfaceC2508409lX {
    public static final C2439209aN Companion = new Object() { // from class: X.09aN
    };
    public static final InterfaceC21248117ym<VipIMResult> META;
    public static final InterfaceC21252217zR meta_button_text;
    public static final InterfaceC21252217zR meta_entrance;
    public static final InterfaceC21252217zR meta_schema;

    @SerializedName("button_text")
    public String buttonText;
    public transient FlexDataNode dataNode;

    @SerializedName("entrance")
    public boolean entrance;

    @SerializedName("schema")
    public String schema;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public VipIMResult() {
        this.schema = "";
        this.buttonText = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09aN] */
    static {
        C21247917yk c21247917yk = new C21247917yk("entrance", 1, C260360A2d.LIZJ, null);
        meta_entrance = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("schema", 2, c260390A2g, null);
        meta_schema = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("button_text", 3, c260390A2g, null);
        meta_button_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VipIMResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.nabob.NabobCustomerServiceEntranceResult.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(VipIMResult.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VipIMResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.schema = "";
        this.buttonText = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
