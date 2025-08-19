package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0AB3;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class VSWatermarkIcon extends FlexModelBase<IVSWatermarkIcon> implements IVSWatermarkIcon, InterfaceC2508409lX {
    public static final C0AB3 Companion = new C0AB3();
    public static final InterfaceC21248117ym<VSWatermarkIcon> META;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_icon_type;
    public static final InterfaceC21252217zR meta_icon_width;
    public static final InterfaceC21252217zR meta_landscape_dis;
    public static final InterfaceC21252217zR meta_vertical_dis;

    @SerializedName("icon")
    public IImageModel icon;

    @SerializedName("icon_type")
    public Long iconType;

    @SerializedName("icon_width")
    public Long iconWidth;

    @SerializedName("landscape_dis")
    public Long landscapeMargin;

    @SerializedName("vertical_dis")
    public Long portraitMargin;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSWatermarkIcon(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermarkIcon
    public IImageModel getIconFlex() {
        return this.icon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermarkIcon
    public Long getIconTypeFlex() {
        return this.iconType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermarkIcon
    public Long getIconWidthFlex() {
        return this.iconWidth;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermarkIcon
    public Long getLandscapeMarginFlex() {
        return this.landscapeMargin;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermarkIcon
    public Long getPortraitMarginFlex() {
        return this.portraitMargin;
    }

    public VSWatermarkIcon() {
        super(IVSWatermarkIcon.class);
    }

    public final Integer getIconWidth() {
        Long l = this.iconWidth;
        if (l != null) {
            return Integer.valueOf((int) l.longValue());
        }
        return null;
    }

    public final Integer getLandscapeMargin() {
        Long l = this.landscapeMargin;
        if (l != null) {
            return Integer.valueOf((int) l.longValue());
        }
        return null;
    }

    public final Integer getPortraitMargin() {
        Long l = this.portraitMargin;
        if (l != null) {
            return Integer.valueOf((int) l.longValue());
        }
        return null;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3009));
        meta_icon = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("icon_width", 2, c0a2z, null);
        meta_icon_width = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon_type", 3, c0a2z, null);
        meta_icon_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("landscape_dis", 4, c0a2z, null);
        meta_landscape_dis = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("vertical_dis", 5, c0a2z, null);
        meta_vertical_dis = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSWatermarkIcon.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSWatermarkIcon");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(VSWatermarkIcon.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
