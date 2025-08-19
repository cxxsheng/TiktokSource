package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2533409pZ;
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

@ProtoMessage("webcast.data.PreviewExposeData.Meta.Host")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MetaHostInfo extends FlexModelBase<IMetaHostInfo> implements IMetaHostInfo, InterfaceC2508409lX, C07WH {
    public static final C2533409pZ Companion = new C2533409pZ();
    public static final InterfaceC21248117ym<MetaHostInfo> META;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_tip;

    @SerializedName("color")
    public String color;

    @SerializedName("icon")
    public ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("tip")
    public String tip;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IMetaHostInfo
    public String getColor() {
        return (String) getDataNode().get(meta_color, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IMetaHostInfo
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IMetaHostInfo
    public String getTip() {
        return (String) getDataNode().get(meta_tip, null);
    }

    public void setColor(String str) {
        getDataNode().set(meta_color, str);
    }

    public void setIcon(ImageModel imageModel) {
        this.iconDelegate.setValue(imageModel);
    }

    public void setTip(String str) {
        getDataNode().set(meta_tip, str);
    }

    public MetaHostInfo() {
        super(IMetaHostInfo.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2604));
        meta_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("tip", 2, c260390A2g, null);
        meta_tip = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("color", 3, c260390A2g, null);
        meta_color = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MetaHostInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.Meta.Host");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(MetaHostInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MetaHostInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
