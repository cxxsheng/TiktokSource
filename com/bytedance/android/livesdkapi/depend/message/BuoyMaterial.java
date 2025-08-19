package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C0AIV;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public final class BuoyMaterial extends FlexModelBase<IBuoyMaterial> implements IBuoyMaterial, InterfaceC2508409lX, C07WH {
    public static final C0AIV Companion = new C0AIV();
    public static final InterfaceC21248117ym<BuoyMaterial> META;
    public static final InterfaceC21252217zR meta_advan_scatter_deco_a;
    public static final InterfaceC21252217zR meta_advan_scatter_deco_b;
    public static final InterfaceC21252217zR meta_buoy_ball;
    public static final InterfaceC21252217zR meta_buoy_tailing;
    public static final InterfaceC21252217zR meta_univ_scatter_deco_a;
    public static final InterfaceC21252217zR meta_univ_scatter_deco_b;
    public static final InterfaceC21252217zR meta_univ_scatter_deco_c;

    @SerializedName("advan_scatter_deco_a")
    public IImageModel advanScatterDecoA;
    public NullableCachedModelProperty<IImageModel> advanScatterDecoADelegate;

    @SerializedName("advan_scatter_deco_b")
    public IImageModel advanScatterDecoB;
    public NullableCachedModelProperty<IImageModel> advanScatterDecoBDelegate;

    @SerializedName("buoy_ball")
    public IImageModel buoyBall;
    public NullableCachedModelProperty<IImageModel> buoyBallDelegate;

    @SerializedName("buoy_tailing")
    public IImageModel buoyTailing;
    public NullableCachedModelProperty<IImageModel> buoyTailingDelegate;

    @SerializedName("univ_scatter_deco_a")
    public IImageModel univScatterDecoA;
    public NullableCachedModelProperty<IImageModel> univScatterDecoADelegate;

    @SerializedName("univ_scatter_deco_b")
    public IImageModel univScatterDecoB;
    public NullableCachedModelProperty<IImageModel> univScatterDecoBDelegate;

    @SerializedName("univ_scatter_deco_c")
    public IImageModel univScatterDecoC;
    public NullableCachedModelProperty<IImageModel> univScatterDecoCDelegate;

    public static final Type meta_advan_scatter_deco_a$_anonymous_$4() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_advan_scatter_deco_b$_anonymous_$5() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_buoy_ball$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_buoy_tailing$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_univ_scatter_deco_a$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_univ_scatter_deco_b$_anonymous_$2() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_univ_scatter_deco_c$_anonymous_$3() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBuoyMaterial
    public IImageModel getAdvanScatterDecoA() {
        return this.advanScatterDecoADelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBuoyMaterial
    public IImageModel getAdvanScatterDecoB() {
        return this.advanScatterDecoBDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBuoyMaterial
    public IImageModel getBuoyBall() {
        return this.buoyBallDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBuoyMaterial
    public IImageModel getBuoyTailing() {
        return this.buoyTailingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBuoyMaterial
    public IImageModel getUnivScatterDecoA() {
        return this.univScatterDecoADelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBuoyMaterial
    public IImageModel getUnivScatterDecoB() {
        return this.univScatterDecoBDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBuoyMaterial
    public IImageModel getUnivScatterDecoC() {
        return this.univScatterDecoCDelegate.getValue();
    }

    public void setAdvanScatterDecoA(IImageModel iImageModel) {
        this.advanScatterDecoADelegate.setValue(iImageModel);
    }

    public void setAdvanScatterDecoB(IImageModel iImageModel) {
        this.advanScatterDecoBDelegate.setValue(iImageModel);
    }

    public void setBuoyBall(IImageModel iImageModel) {
        this.buoyBallDelegate.setValue(iImageModel);
    }

    public void setBuoyTailing(IImageModel iImageModel) {
        this.buoyTailingDelegate.setValue(iImageModel);
    }

    public void setUnivScatterDecoA(IImageModel iImageModel) {
        this.univScatterDecoADelegate.setValue(iImageModel);
    }

    public void setUnivScatterDecoB(IImageModel iImageModel) {
        this.univScatterDecoBDelegate.setValue(iImageModel);
    }

    public void setUnivScatterDecoC(IImageModel iImageModel) {
        this.univScatterDecoCDelegate.setValue(iImageModel);
    }

    public BuoyMaterial() {
        super(IBuoyMaterial.class);
        this.buoyBallDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_buoy_ball, null);
        this.buoyTailingDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_buoy_tailing, null);
        this.univScatterDecoADelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_univ_scatter_deco_a, null);
        this.univScatterDecoBDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_univ_scatter_deco_b, null);
        this.univScatterDecoCDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_univ_scatter_deco_c, null);
        this.advanScatterDecoADelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_advan_scatter_deco_a, null);
        this.advanScatterDecoBDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_advan_scatter_deco_b, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("buoy_ball", 1, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(109));
        meta_buoy_ball = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("buoy_tailing", 2, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(110));
        meta_buoy_tailing = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("univ_scatter_deco_a", 3, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(111));
        meta_univ_scatter_deco_a = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("univ_scatter_deco_b", 4, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(112));
        meta_univ_scatter_deco_b = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("univ_scatter_deco_c", 5, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(113));
        meta_univ_scatter_deco_c = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("advan_scatter_deco_a", 6, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(114));
        meta_advan_scatter_deco_a = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("advan_scatter_deco_b", 7, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(115));
        meta_advan_scatter_deco_b = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BuoyMaterial.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BuoyMaterial");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(BuoyMaterial.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuoyMaterial(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.buoyBallDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_buoy_ball, null);
        this.buoyTailingDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_buoy_tailing, null);
        this.univScatterDecoADelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_univ_scatter_deco_a, null);
        this.univScatterDecoBDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_univ_scatter_deco_b, null);
        this.univScatterDecoCDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_univ_scatter_deco_c, null);
        this.advanScatterDecoADelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_advan_scatter_deco_a, null);
        this.advanScatterDecoBDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_advan_scatter_deco_b, null);
        getDataNode().initWith(reader, META);
    }
}
