package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C0A9H;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.PreviewIMExtend")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewIMExtend extends FlexModelBase<IPreviewIMExtend> implements IPreviewIMExtend, InterfaceC2508409lX, C07WH {
    public static final C0A9H Companion = new C0A9H();
    public static final InterfaceC21248117ym<PreviewIMExtend> META;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_im_extend_type;
    public static final InterfaceC21252217zR meta_main_title;
    public static final InterfaceC21252217zR meta_sub_title;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("icon")
    public ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("im_extend_type")
    public int imExtendType;

    @SerializedName("main_title")
    public String mainTitle;

    @SerializedName("sub_title")
    public String subTitle;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewIMExtend
    public String getExtra() {
        return (String) getDataNode().get(meta_extra, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewIMExtend
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewIMExtend
    public int getImExtendType() {
        Long l = (Long) getDataNode().get(meta_im_extend_type, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewIMExtend
    public String getMainTitle() {
        return (String) getDataNode().get(meta_main_title, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewIMExtend
    public String getSubTitle() {
        return (String) getDataNode().get(meta_sub_title, "");
    }

    public void setExtra(String str) {
        getDataNode().set(meta_extra, str);
    }

    public void setIcon(ImageModel imageModel) {
        this.iconDelegate.setValue(imageModel);
    }

    public void setImExtendType(int i) {
        getDataNode().set(meta_im_extend_type, Long.valueOf(i));
    }

    public void setMainTitle(String str) {
        getDataNode().set(meta_main_title, str);
    }

    public void setSubTitle(String str) {
        getDataNode().set(meta_sub_title, str);
    }

    public PreviewIMExtend() {
        super(IPreviewIMExtend.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("im_extend_type", 1, C0A2Z.LIZJ, null);
        meta_im_extend_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2640));
        meta_icon = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("main_title", 3, c260390A2g, null);
        meta_main_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sub_title", 4, c260390A2g, null);
        meta_sub_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, c260390A2g, null);
        meta_extra = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewIMExtend.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.PreviewIMExtend");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(PreviewIMExtend.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewIMExtend(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
