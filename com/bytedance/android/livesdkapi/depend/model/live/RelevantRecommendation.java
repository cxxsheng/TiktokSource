package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2565009uf;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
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

@ProtoMessage("webcast.data.RelevantRecommendation")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RelevantRecommendation extends FlexModelBase<IRelevantRecommendation> implements IRelevantRecommendation, InterfaceC2508409lX, C07WH {
    public static final C2565009uf Companion = new C2565009uf();
    public static final InterfaceC21248117ym<RelevantRecommendation> META;
    public static final InterfaceC21252217zR meta_bar_text_postfix;
    public static final InterfaceC21252217zR meta_bar_text_prefix;
    public static final InterfaceC21252217zR meta_bottom_bar_category;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_relevant_type;
    public static final InterfaceC21252217zR meta_vs_info;
    public static final InterfaceC21252217zR meta_white_category_info;

    @SerializedName("bottom_bar_category")
    public Integer bottomBarType;

    @SerializedName("icon")
    public ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("bar_text_postfix")
    public String nextText;

    @SerializedName("bar_text_prefix")
    public String preText;

    @SerializedName("relevant_type")
    public Integer relevantType;

    @SerializedName("vs_info")
    public VsInfo vsInfo;
    public NullableCachedModelProperty<VsInfo> vsInfoDelegate;

    @SerializedName("white_category_info")
    public WhiteCategoryInfo whiteCategoryInfo;
    public NullableCachedModelProperty<WhiteCategoryInfo> whiteCategoryInfoDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantRecommendation
    public Integer getBottomBarType() {
        return (Integer) getDataNode().get(meta_bottom_bar_category, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantRecommendation
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantRecommendation
    public String getNextText() {
        return (String) getDataNode().get(meta_bar_text_postfix, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantRecommendation
    public String getPreText() {
        return (String) getDataNode().get(meta_bar_text_prefix, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantRecommendation
    public Integer getRelevantType() {
        return (Integer) getDataNode().get(meta_relevant_type, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantRecommendation
    public VsInfo getVsInfo() {
        return this.vsInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantRecommendation
    public WhiteCategoryInfo getWhiteCategoryInfo() {
        return this.whiteCategoryInfoDelegate.getValue();
    }

    public void setBottomBarType(Integer num) {
        getDataNode().set(meta_bottom_bar_category, num);
    }

    public void setIcon(ImageModel imageModel) {
        this.iconDelegate.setValue(imageModel);
    }

    public void setNextText(String str) {
        getDataNode().set(meta_bar_text_postfix, str);
    }

    public void setPreText(String str) {
        getDataNode().set(meta_bar_text_prefix, str);
    }

    public void setRelevantType(Integer num) {
        getDataNode().set(meta_relevant_type, num);
    }

    public void setVsInfo(VsInfo vsInfo) {
        this.vsInfoDelegate.setValue(vsInfo);
    }

    public void setWhiteCategoryInfo(WhiteCategoryInfo whiteCategoryInfo) {
        this.whiteCategoryInfoDelegate.setValue(whiteCategoryInfo);
    }

    public RelevantRecommendation() {
        super(IRelevantRecommendation.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        this.vsInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_vs_info, null);
        this.whiteCategoryInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_white_category_info, null);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("relevant_type", 1, c260330A2a, null);
        meta_relevant_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bottom_bar_category", 2, c260330A2a, null);
        meta_bottom_bar_category = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2648));
        meta_icon = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("bar_text_prefix", 4, c260390A2g, null);
        meta_bar_text_prefix = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("bar_text_postfix", 5, c260390A2g, null);
        meta_bar_text_postfix = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("vs_info", 8, new C21247617yh("webcast.data.RelevantRecommendation.VsInfo"), AFLambdaS301S0000000_5.get$arr$(2649));
        meta_vs_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("white_category_info", 9, new C21247617yh("webcast.data.RelevantRecommendation.WhiteCategoryInfo"), AFLambdaS301S0000000_5.get$arr$(2650));
        meta_white_category_info = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk3, c21247917yk6, c21247917yk5, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RelevantRecommendation.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RelevantRecommendation");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(RelevantRecommendation.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RelevantRecommendation(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        this.vsInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_vs_info, null);
        this.whiteCategoryInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_white_category_info, null);
        getDataNode().initWith(reader, META);
    }
}
