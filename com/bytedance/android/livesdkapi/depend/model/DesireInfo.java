package com.bytedance.android.livesdkapi.depend.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C264530AIe;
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
public final class DesireInfo implements InterfaceC2508409lX {
    public static final C264530AIe Companion = new C264530AIe();
    public static final InterfaceC21248117ym<DesireInfo> META;
    public static final InterfaceC21252217zR meta_desire_id;
    public static final InterfaceC21252217zR meta_desire_id_str;
    public transient FlexDataNode dataNode;

    @SerializedName("desire_id")
    public long desireId;

    @SerializedName("desire_id_str")
    public String desireIdStr;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DesireInfo(ProtoReader reader) {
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

    public DesireInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("desire_id", 1, C0A2Z.LIZJ, null);
        meta_desire_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("desire_id_str", 2, C260390A2g.LIZJ, null);
        meta_desire_id_str = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DesireInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DesireInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(DesireInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
