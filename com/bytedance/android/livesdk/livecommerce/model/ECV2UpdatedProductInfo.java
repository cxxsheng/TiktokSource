package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C260630A3e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.UpdatedProductInfo")
/* loaded from: classes51.dex */
public final class ECV2UpdatedProductInfo implements InterfaceC2508409lX {
    public static final C260630A3e Companion = new Object() { // from class: X.0A3e
    };
    public static final InterfaceC21248117ym<ECV2UpdatedProductInfo> META;
    public static final InterfaceC21252217zR meta_cover;
    public static final InterfaceC21252217zR meta_pop_upicon;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("cover")
    public String cover;
    public transient FlexDataNode dataNode;

    @SerializedName("pop_upicon")
    public String popUpIcon;

    @SerializedName("price")
    public long price;

    @SerializedName("status")
    public long status;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2UpdatedProductInfo(ProtoReader reader) {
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

    public ECV2UpdatedProductInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3e] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("price", 1, c0a2z, null);
        meta_price = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("cover", 3, c260390A2g, null);
        meta_cover = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("status", 4, c0a2z, null);
        meta_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pop_upicon", 5, c260390A2g, null);
        meta_pop_upicon = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2UpdatedProductInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.UpdatedProductInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(ECV2UpdatedProductInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
