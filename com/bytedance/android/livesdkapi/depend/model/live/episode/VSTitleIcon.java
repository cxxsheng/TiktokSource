package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07WH;
import X.C0A84;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class VSTitleIcon extends FlexModelBase<IVSTitleIcon> implements IVSTitleIcon, InterfaceC2508409lX, C07WH {
    public static final C0A84 Companion = new C0A84();
    public static final InterfaceC21248117ym<VSTitleIcon> META;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_size_type;

    @SerializedName("icon")
    public IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;

    @SerializedName("size_type")
    public int sizeType;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSTitleIcon
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSTitleIcon
    public int getSizeType() {
        return ((Integer) getDataNode().get(meta_size_type, 0)).intValue();
    }

    public void setIcon(IImageModel iImageModel) {
        this.iconDelegate.setValue(iImageModel);
    }

    public void setSizeType(int i) {
        getDataNode().set(meta_size_type, Integer.valueOf(i));
    }

    public VSTitleIcon() {
        super(IVSTitleIcon.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSTitleIcon
    public boolean isAvailable() {
        IImageModel icon;
        List<String> urls;
        if (getIcon() == null || (icon = getIcon()) == null || (urls = icon.getUrls()) == null || !(!urls.isEmpty())) {
            return false;
        }
        if (getSizeType() != 1 && getSizeType() != 2) {
            return false;
        }
        return true;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("size_type", 2, C260330A2a.LIZJ, null);
        meta_size_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3001));
        meta_icon = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSTitleIcon.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TitleIcon");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(VSTitleIcon.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSTitleIcon(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
