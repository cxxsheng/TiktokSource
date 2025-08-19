package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2433109Yo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.OrderSingSyncData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class OrderSingSyncData extends FlexModelBase<IOrderSingSyncData> implements IOrderSingSyncData, InterfaceC2508409lX, C07WH {
    public static final C2433109Yo Companion = new C2433109Yo();
    public static final InterfaceC21248117ym<OrderSingSyncData> META;
    public static final InterfaceC21252217zR meta_mv_info;

    @SerializedName("mv_info")
    public final OrderSingMVInfo mvInfo;
    public NullableCachedModelProperty<OrderSingMVInfo> mvInfoDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.message.IOrderSingSyncData
    public OrderSingMVInfo getMvInfo() {
        return this.mvInfoDelegate.getValue();
    }

    public OrderSingSyncData() {
        super(IOrderSingSyncData.class);
        this.mvInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mv_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("mv_info", 1, new C21247617yh("webcast.data.OrderSingMVInfo"), AFLambdaS301S0000000_5.get$arr$(2443));
        meta_mv_info = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OrderSingSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OrderSingSyncData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(OrderSingSyncData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderSingSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.mvInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_mv_info, null);
        getDataNode().initWith(reader, META);
    }
}
