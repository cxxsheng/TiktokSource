package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C0AIZ;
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
public final class FeedbackMaterial extends FlexModelBase<IFeedbackMaterial> implements IFeedbackMaterial, InterfaceC2508409lX, C07WH {
    public static final C0AIZ Companion = new C0AIZ();
    public static final InterfaceC21248117ym<FeedbackMaterial> META;
    public static final InterfaceC21252217zR meta_advan_perfect_bg;
    public static final InterfaceC21252217zR meta_advan_perfect_tx;
    public static final InterfaceC21252217zR meta_good;
    public static final InterfaceC21252217zR meta_nice;
    public static final InterfaceC21252217zR meta_perfect;

    @SerializedName("advan_perfect_bg")
    public IImageModel advanPerfectBg;
    public NullableCachedModelProperty<IImageModel> advanPerfectBgDelegate;

    @SerializedName("advan_perfect_tx")
    public IImageModel advanPerfectTx;
    public NullableCachedModelProperty<IImageModel> advanPerfectTxDelegate;

    @SerializedName("good")
    public IImageModel good;
    public NullableCachedModelProperty<IImageModel> goodDelegate;

    @SerializedName("nice")
    public IImageModel nice;
    public NullableCachedModelProperty<IImageModel> niceDelegate;

    @SerializedName("perfect")
    public IImageModel perfect;
    public NullableCachedModelProperty<IImageModel> perfectDelegate;

    public static final Type meta_advan_perfect_bg$_anonymous_$2() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_advan_perfect_tx$_anonymous_$3() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_good$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_nice$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_perfect$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IFeedbackMaterial
    public IImageModel getAdvanPerfectBg() {
        return this.advanPerfectBgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IFeedbackMaterial
    public IImageModel getAdvanPerfectTx() {
        return this.advanPerfectTxDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IFeedbackMaterial
    public IImageModel getGood() {
        return this.goodDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IFeedbackMaterial
    public IImageModel getNice() {
        return this.niceDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IFeedbackMaterial
    public IImageModel getPerfect() {
        return this.perfectDelegate.getValue();
    }

    public void setAdvanPerfectBg(IImageModel iImageModel) {
        this.advanPerfectBgDelegate.setValue(iImageModel);
    }

    public void setAdvanPerfectTx(IImageModel iImageModel) {
        this.advanPerfectTxDelegate.setValue(iImageModel);
    }

    public void setGood(IImageModel iImageModel) {
        this.goodDelegate.setValue(iImageModel);
    }

    public void setNice(IImageModel iImageModel) {
        this.niceDelegate.setValue(iImageModel);
    }

    public void setPerfect(IImageModel iImageModel) {
        this.perfectDelegate.setValue(iImageModel);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("nice", 1, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(116));
        meta_nice = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("good", 2, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(117));
        meta_good = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("perfect", 3, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(118));
        meta_perfect = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("advan_perfect_bg", 4, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(107));
        meta_advan_perfect_bg = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("advan_perfect_tx", 5, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(108));
        meta_advan_perfect_tx = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FeedbackMaterial.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FeedbackMaterial");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(FeedbackMaterial.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public FeedbackMaterial() {
        super(IFeedbackMaterial.class);
        this.niceDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_nice, null);
        this.goodDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_good, null);
        this.perfectDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_perfect, null);
        this.advanPerfectBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_advan_perfect_bg, null);
        this.advanPerfectTxDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_advan_perfect_tx, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackMaterial(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.niceDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_nice, null);
        this.goodDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_good, null);
        this.perfectDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_perfect, null);
        this.advanPerfectBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_advan_perfect_bg, null);
        this.advanPerfectTxDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_advan_perfect_tx, null);
        getDataNode().initWith(reader, META);
    }
}
