package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A8E;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IShareResource;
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

@ProtoMessage("webcast.data.ShareResource")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ShareResource extends FlexModelBase<IShareResource> implements IShareResource, InterfaceC2508409lX, C07WH {
    public static final C0A8E Companion = new C0A8E();
    public static final InterfaceC21248117ym<ShareResource> META;
    public static final InterfaceC21252217zR meta_toast_background;
    public static final InterfaceC21252217zR meta_ug_share_info;

    @SerializedName("toast_background")
    public ImageModel toastBackground;
    public NullableCachedModelProperty<ImageModel> toastBackgroundDelegate;

    @SerializedName("ug_share_info")
    public String ugShareInfo;

    @Override // com.bytedance.android.live.api.IShareResource
    public final ImageModel getToastBackground() {
        return this.toastBackgroundDelegate.getValue();
    }

    public final String getUgShareInfo() {
        return (String) getDataNode().get(meta_ug_share_info, null);
    }

    public final void setToastBackground(ImageModel imageModel) {
        this.toastBackgroundDelegate.setValue(imageModel);
    }

    public final void setUgShareInfo(String str) {
        getDataNode().set(meta_ug_share_info, str);
    }

    @Override // com.bytedance.android.live.api.IShareResource
    public IImageModel getToastBackground() {
        return getToastBackground();
    }

    public ShareResource() {
        super(IShareResource.class);
        this.toastBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_toast_background, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("toast_background", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2792));
        meta_toast_background = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ug_share_info", 3, C260390A2g.LIZJ, null);
        meta_ug_share_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShareResource.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShareResource");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ShareResource.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareResource(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.toastBackgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_toast_background, null);
        getDataNode().initWith(reader, META);
    }
}
