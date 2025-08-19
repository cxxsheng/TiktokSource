package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2470509fQ;
import X.C260330A2a;
import X.InterfaceC21248117ym;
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
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.ProductInfo")
/* loaded from: classes51.dex */
public final class ECV2ProductInfo implements InterfaceC2508409lX {
    public static final C2470509fQ Companion = new Object() { // from class: X.09fQ
    };
    public static final InterfaceC21248117ym<ECV2ProductInfo> META;
    public static final InterfaceC21252217zR meta_explain_type;
    public static final InterfaceC21252217zR meta_index;
    public static final InterfaceC21252217zR meta_promotion_id;
    public static final InterfaceC21252217zR meta_target_flash_uids;
    public transient FlexDataNode dataNode;

    @SerializedName("explain_type")
    public int explainType;

    @SerializedName("index")
    public int index;

    @SerializedName("promotion_id")
    public long promotionId;

    @SerializedName("target_flash_uids")
    public List<Long> targetFlashUids;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2ProductInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.targetFlashUids == null) {
            this.targetFlashUids = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ECV2ProductInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final String getUniTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.promotionId);
        sb.append(this.explainType);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09fQ] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("promotion_id", 1, c0a2z, null);
        meta_promotion_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("index", 2, C260330A2a.LIZJ, null);
        meta_index = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("explain_type", 4, c0a2z, null);
        meta_explain_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("target_flash_uids", 3, new C1607280rop(c0a2z), null);
        meta_target_flash_uids = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2ProductInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.ProductInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ECV2ProductInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
