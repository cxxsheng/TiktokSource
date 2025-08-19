package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0AB2;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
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
public final class VSWatermark extends FlexModelBase<IVSWatermark> implements IVSWatermark, InterfaceC2508409lX {
    public static final C0AB2 Companion = new C0AB2();
    public static final InterfaceC21248117ym<VSWatermark> META;
    public static final InterfaceC21252217zR meta_position;
    public static final InterfaceC21252217zR meta_watermark_icon;

    @SerializedName("position")
    public Long position;

    @SerializedName("watermark_icon")
    public List<VSWatermarkIcon> vsWatermarkIcon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSWatermark(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
        if (this.vsWatermarkIcon == null) {
            this.vsWatermarkIcon = new ArrayList();
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermark
    public Long getPositionFlex() {
        return this.position;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermark
    public List<IVSWatermarkIcon> getVsWatermarkIconFlex() {
        return this.vsWatermarkIcon;
    }

    public VSWatermark() {
        super(IVSWatermark.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("position", 1, C0A2Z.LIZJ, null);
        meta_position = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("watermark_icon", 4, new C1607280rop(new C21247617yh("webcast.data.VSWatermarkIcon")), AFLambdaS301S0000000_5.get$arr$(3008));
        meta_watermark_icon = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSWatermark.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSWatermark");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(VSWatermark.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermark
    public void setPositionFlex(Long l) {
        this.position = l;
    }
}
