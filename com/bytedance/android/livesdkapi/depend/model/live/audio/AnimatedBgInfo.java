package com.bytedance.android.livesdkapi.depend.model.live.audio;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C264580AIj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.audio.AnimatedBgInfo;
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
/* loaded from: classes51.dex */
public final class AnimatedBgInfo extends FlexModelBase<IAnimatedBgInfo> implements Parcelable, IAnimatedBgInfo, InterfaceC2508409lX, C07WH {
    public static final InterfaceC21248117ym<AnimatedBgInfo> META;
    public static final InterfaceC21252217zR meta_animatedBg;
    public static final InterfaceC21252217zR meta_fileFormat;
    public static final InterfaceC21252217zR meta_showArea;

    @SerializedName("animatedBg")
    public IImageModel animatedBg;
    public NullableCachedModelProperty<IImageModel> animatedBgDelegate;

    @SerializedName("fileFormat")
    public String fileFormat;

    @SerializedName("showArea")
    public IThemeShowArea themeShowArea;
    public NullableCachedModelProperty<IThemeShowArea> themeShowAreaDelegate;
    public static final C264580AIj Companion = new C264580AIj();
    public static final Parcelable.Creator<AnimatedBgInfo> CREATOR = new Parcelable.Creator<AnimatedBgInfo>() { // from class: X.0AKE
        @Override // android.os.Parcelable.Creator
        public final AnimatedBgInfo[] newArray(int i) {
            return new AnimatedBgInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AnimatedBgInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new AnimatedBgInfo();
        }
    };

    public static final Type meta_animatedBg$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_showArea$_anonymous_() {
        return C21247217yd.LIZJ(IThemeShowArea.class);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo
    public IImageModel getAnimatedBg() {
        return this.animatedBgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo
    public String getFileFormat() {
        return (String) getDataNode().get(meta_fileFormat, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo
    public IThemeShowArea getThemeShowArea() {
        return this.themeShowAreaDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo
    public void setAnimatedBg(IImageModel iImageModel) {
        this.animatedBgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo
    public void setFileFormat(String str) {
        getDataNode().set(meta_fileFormat, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo
    public void setThemeShowArea(IThemeShowArea iThemeShowArea) {
        this.themeShowAreaDelegate.setValue(iThemeShowArea);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public AnimatedBgInfo() {
        super(IAnimatedBgInfo.class);
        this.themeShowAreaDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_showArea, null);
        this.animatedBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_animatedBg, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("showArea", 1, new C21247617yh("webcast.data.ShowArea"), new AObjectS15S0000000_5(959));
        meta_showArea = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("animatedBg", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(960));
        meta_animatedBg = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("fileFormat", 2, C260390A2g.LIZJ, null);
        meta_fileFormat = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnimatedBgInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnimatedBgInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(AnimatedBgInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimatedBgInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.themeShowAreaDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_showArea, null);
        this.animatedBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_animatedBg, null);
        getDataNode().initWith(reader, META);
    }
}
