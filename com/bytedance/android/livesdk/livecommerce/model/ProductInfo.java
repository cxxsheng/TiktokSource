package com.bytedance.android.livesdk.livecommerce.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C260650A3g;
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

@ProtoMessage("live.ProductRefreshMessage.ProductInfo")
/* loaded from: classes51.dex */
public final class ProductInfo implements InterfaceC2508409lX {
    public static final C260650A3g Companion = new Object() { // from class: X.0A3g
    };
    public static final InterfaceC21248117ym<ProductInfo> META;
    public static final InterfaceC21252217zR meta_cover;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("cover")
    public String cover;
    public transient FlexDataNode dataNode;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductInfo(ProtoReader reader) {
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

    public ProductInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3g] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("cover", 2, c260390A2g, null);
        meta_cover = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProductInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.ProductRefreshMessage.ProductInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ProductInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
