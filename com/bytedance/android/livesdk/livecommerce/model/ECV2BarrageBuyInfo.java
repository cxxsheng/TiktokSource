package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0A3T;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("live.BarrageBuyInfo")
/* loaded from: classes51.dex */
public final class ECV2BarrageBuyInfo implements InterfaceC2508409lX {
    public static final C0A3T Companion = new Object() { // from class: X.0A3T
    };
    public static final InterfaceC21248117ym<ECV2BarrageBuyInfo> META;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_purchase_cnt;
    public static final InterfaceC21252217zR meta_text;
    public transient FlexDataNode dataNode;

    @SerializedName("icon")
    public String icon;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("purchase_cnt")
    public long purchaseCnt;

    @SerializedName("text")
    public String text;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2BarrageBuyInfo(ProtoReader reader) {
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

    public ECV2BarrageBuyInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3T] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("nick_name", 1, c260390A2g, null);
        meta_nick_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("purchase_cnt", 2, C0A2Z.LIZJ, null);
        meta_purchase_cnt = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
        meta_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("icon", 4, c260390A2g, null);
        meta_icon = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2BarrageBuyInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.BarrageBuyInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ECV2BarrageBuyInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
