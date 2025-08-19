package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C262660AAz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class VSGiftPannel extends FlexModelBase<IVSGiftPanel> implements IVSGiftPanel, InterfaceC2508409lX {
    public static final C262660AAz Companion = new C262660AAz();
    public static final InterfaceC21248117ym<VSGiftPannel> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_background_bottom;
    public static final InterfaceC21252217zR meta_background_colors;
    public static final InterfaceC21252217zR meta_background_top;
    public static final InterfaceC21252217zR meta_selected;
    public static final InterfaceC21252217zR meta_top_title;

    @SerializedName("background_bottom")
    public IImageModel _backgroundBottom;

    @SerializedName("background_top")
    public IImageModel _backgroundTop;

    @SerializedName("selected")
    public IImageModel _selectedImage;

    @SerializedName("top_title")
    public IImageModel _topTitle;

    @SerializedName("background")
    public IImageModel background;

    @SerializedName("background_colors")
    public List<String> colors;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSGiftPannel(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
        if (this.colors == null) {
            this.colors = new ArrayList();
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSGiftPanel
    public IImageModel getBackgroundBottom() {
        return this._backgroundBottom;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSGiftPanel
    public IImageModel getBackgroundTop() {
        return this._backgroundTop;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSGiftPanel
    public IImageModel getSelectedImage() {
        return this._selectedImage;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSGiftPanel
    public IImageModel getTopTitle() {
        return this._topTitle;
    }

    public final IImageModel get_backgroundBottom() {
        return this._backgroundBottom;
    }

    public final IImageModel get_backgroundTop() {
        return this._backgroundTop;
    }

    public final IImageModel get_selectedImage() {
        return this._selectedImage;
    }

    public final IImageModel get_topTitle() {
        return this._topTitle;
    }

    public final void set_backgroundBottom(IImageModel iImageModel) {
        this._backgroundBottom = iImageModel;
    }

    public final void set_backgroundTop(IImageModel iImageModel) {
        this._backgroundTop = iImageModel;
    }

    public final void set_selectedImage(IImageModel iImageModel) {
        this._selectedImage = iImageModel;
    }

    public final void set_topTitle(IImageModel iImageModel) {
        this._topTitle = iImageModel;
    }

    public VSGiftPannel() {
        super(IVSGiftPanel.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("background_colors", 1, new C1607280rop(C260390A2g.LIZJ), null);
        meta_background_colors = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("background", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2981));
        meta_background = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("selected", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2984));
        meta_selected = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("top_title", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2985));
        meta_top_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("background_bottom", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2982));
        meta_background_bottom = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("background_top", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2983));
        meta_background_top = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSGiftPannel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSGiftPannel");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(VSGiftPannel.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
