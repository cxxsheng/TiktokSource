package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2448809bv;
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

@ProtoMessage("webcast.data.DecotationDetail")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class DecorationDetail extends FlexModelBase<IDecorationDetail> implements IDecorationDetail, InterfaceC2508409lX, C07WH {
    public static final C2448809bv Companion = new C2448809bv();
    public static final InterfaceC21248117ym<DecorationDetail> META;
    public static final InterfaceC21252217zR meta_image_decoration;
    public static final InterfaceC21252217zR meta_text_decoration;

    @SerializedName("image_decoration")
    public RoomDecoration imageDecoration;
    public NullableCachedModelProperty<RoomDecoration> imageDecorationDelegate;

    @SerializedName("text_decoration")
    public RoomDecoration textDecoration;
    public NullableCachedModelProperty<RoomDecoration> textDecorationDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IDecorationDetail
    public RoomDecoration getImageDecoration() {
        return this.imageDecorationDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IDecorationDetail
    public RoomDecoration getTextDecoration() {
        return this.textDecorationDelegate.getValue();
    }

    public void setImageDecoration(RoomDecoration roomDecoration) {
        this.imageDecorationDelegate.setValue(roomDecoration);
    }

    public void setTextDecoration(RoomDecoration roomDecoration) {
        this.textDecorationDelegate.setValue(roomDecoration);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("text_decoration", 1, new C21247617yh("webcast.data.Decoration"), AFLambdaS301S0000000_5.get$arr$(2534));
        meta_text_decoration = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("image_decoration", 2, new C21247617yh("webcast.data.Decoration"), AFLambdaS301S0000000_5.get$arr$(2533));
        meta_image_decoration = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DecorationDetail.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DecotationDetail");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(DecorationDetail.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public DecorationDetail() {
        super(IDecorationDetail.class);
        this.textDecorationDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_text_decoration, null);
        this.imageDecorationDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_image_decoration, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DecorationDetail(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.textDecorationDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_text_decoration, null);
        this.imageDecorationDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_image_decoration, null);
        getDataNode().initWith(reader, META);
    }
}
