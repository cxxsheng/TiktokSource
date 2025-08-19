package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0A3Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("live.PopProductInfo")
/* loaded from: classes51.dex */
public final class ECV2PopMsgProductInfo implements InterfaceC2508409lX {
    public static final C0A3Z Companion = new Object() { // from class: X.0A3Z
    };
    public static final InterfaceC21248117ym<ECV2PopMsgProductInfo> META;
    public static final InterfaceC21252217zR meta_explain_time;
    public static final InterfaceC21252217zR meta_product_id;
    public static final InterfaceC21252217zR meta_promotion_id;
    public transient FlexDataNode dataNode;

    @SerializedName("explain_time")
    public long explainTime;

    @SerializedName("product_id")
    public long productId;

    @SerializedName("promotion_id")
    public long promotionId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2PopMsgProductInfo(ProtoReader reader) {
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

    public ECV2PopMsgProductInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3Z] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("promotion_id", 1, c0a2z, null);
        meta_promotion_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("product_id", 2, c0a2z, null);
        meta_product_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("explain_time", 3, c0a2z, null);
        meta_explain_time = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2PopMsgProductInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.PopProductInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ECV2PopMsgProductInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
