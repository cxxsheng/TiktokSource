package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260380A2f;
import X.C262650AAy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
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

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ShowGeneralInfo extends FlexModelBase<IShowGeneralInfo> implements IShowGeneralInfo, InterfaceC2508409lX, C07WH {
    public static final C262650AAy Companion = new C262650AAy();
    public static final InterfaceC21248117ym<ShowGeneralInfo> META;
    public static final InterfaceC21252217zR meta_horizontal_cover_x2;
    public static final InterfaceC21252217zR meta_horizontal_cover_x3;
    public static final InterfaceC21252217zR meta_rating_score;
    public static final InterfaceC21252217zR meta_sync_from_xigua;
    public static final InterfaceC21252217zR meta_vertical_cover_x2;
    public static final InterfaceC21252217zR meta_vertical_cover_x3;

    @SerializedName("horizontal_cover_x2")
    public IImageModel horizontalCoverX2;
    public NullableCachedModelProperty<IImageModel> horizontalCoverX2Delegate;

    @SerializedName("horizontal_cover_x3")
    public IImageModel horizontalCoverX3;
    public NullableCachedModelProperty<IImageModel> horizontalCoverX3Delegate;

    @SerializedName("rating_score")
    public float ratingScore;

    @SerializedName("sync_from_xigua")
    public boolean syncFromXigua;

    @SerializedName("vertical_cover_x2")
    public IImageModel verticalCoverX2;
    public NullableCachedModelProperty<IImageModel> verticalCoverX2Delegate;

    @SerializedName("vertical_cover_x3")
    public IImageModel verticalCoverX3;
    public NullableCachedModelProperty<IImageModel> verticalCoverX3Delegate;

    public final IImageModel getHorizontalCoverX2() {
        return this.horizontalCoverX2Delegate.getValue();
    }

    public final IImageModel getHorizontalCoverX3() {
        return this.horizontalCoverX3Delegate.getValue();
    }

    public final float getRatingScore() {
        return ((Float) getDataNode().get(meta_rating_score, Float.valueOf(0.0f))).floatValue();
    }

    public final boolean getSyncFromXigua() {
        return ((Boolean) getDataNode().get(meta_sync_from_xigua, Boolean.FALSE)).booleanValue();
    }

    public final IImageModel getVerticalCoverX2() {
        return this.verticalCoverX2Delegate.getValue();
    }

    public final IImageModel getVerticalCoverX3() {
        return this.verticalCoverX3Delegate.getValue();
    }

    public final void setHorizontalCoverX2(IImageModel iImageModel) {
        this.horizontalCoverX2Delegate.setValue(iImageModel);
    }

    public final void setHorizontalCoverX3(IImageModel iImageModel) {
        this.horizontalCoverX3Delegate.setValue(iImageModel);
    }

    public final void setRatingScore(float f) {
        getDataNode().set(meta_rating_score, Float.valueOf(f));
    }

    public final void setSyncFromXigua(boolean z) {
        getDataNode().set(meta_sync_from_xigua, Boolean.valueOf(z));
    }

    public final void setVerticalCoverX2(IImageModel iImageModel) {
        this.verticalCoverX2Delegate.setValue(iImageModel);
    }

    public final void setVerticalCoverX3(IImageModel iImageModel) {
        this.verticalCoverX3Delegate.setValue(iImageModel);
    }

    public final IImageModel getFirstFrame() {
        IMainShowGeneralInfo iMainShowGeneralInfo = (IMainShowGeneralInfo) castToOrNull(IMainShowGeneralInfo.class);
        if (iMainShowGeneralInfo != null) {
            return iMainShowGeneralInfo.getFirstFrame();
        }
        return null;
    }

    public final Boolean isCommerceReplay() {
        IMainShowGeneralInfo iMainShowGeneralInfo = (IMainShowGeneralInfo) castToOrNull(IMainShowGeneralInfo.class);
        if (iMainShowGeneralInfo != null) {
            return Boolean.valueOf(iMainShowGeneralInfo.isCommerceReplay());
        }
        return null;
    }

    public ShowGeneralInfo() {
        super(IShowGeneralInfo.class);
        this.horizontalCoverX2Delegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_horizontal_cover_x2, null);
        this.verticalCoverX2Delegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_vertical_cover_x2, null);
        this.horizontalCoverX3Delegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_horizontal_cover_x3, null);
        this.verticalCoverX3Delegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_vertical_cover_x3, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("rating_score", 2, C260380A2f.LIZJ, null);
        meta_rating_score = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sync_from_xigua", 1000, C260360A2d.LIZJ, null);
        meta_sync_from_xigua = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("horizontal_cover_x2", 20, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2965));
        meta_horizontal_cover_x2 = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("vertical_cover_x2", 21, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2967));
        meta_vertical_cover_x2 = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("horizontal_cover_x3", 22, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2966));
        meta_horizontal_cover_x3 = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("vertical_cover_x3", 23, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2968));
        meta_vertical_cover_x3 = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShowGeneralInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShowGeneralInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(ShowGeneralInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShowGeneralInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.horizontalCoverX2Delegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_horizontal_cover_x2, null);
        this.verticalCoverX2Delegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_vertical_cover_x2, null);
        this.horizontalCoverX3Delegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_horizontal_cover_x3, null);
        this.verticalCoverX3Delegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_vertical_cover_x3, null);
        getDataNode().initWith(reader, META);
    }
}
