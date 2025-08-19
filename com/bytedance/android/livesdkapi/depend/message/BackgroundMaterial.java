package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C0AIU;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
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
public final class BackgroundMaterial extends FlexModelBase<IBackgroundMaterial> implements IBackgroundMaterial, InterfaceC2508409lX, C07WH {
    public static final C0AIU Companion = new C0AIU();
    public static final InterfaceC21248117ym<BackgroundMaterial> META;
    public static final InterfaceC21252217zR meta_buoy_area_bg;
    public static final InterfaceC21252217zR meta_global_bg;
    public static final InterfaceC21252217zR meta_scoreboard_bg;
    public static final InterfaceC21252217zR meta_tone_line_end;
    public static final InterfaceC21252217zR meta_tone_line_start;

    @SerializedName("buoy_area_bg")
    public IImageModel buoyAreaBg;
    public NullableCachedModelProperty<IImageModel> buoyAreaBgDelegate;

    @SerializedName("global_bg")
    public IImageModel globalBg;
    public NullableCachedModelProperty<IImageModel> globalBgDelegate;

    @SerializedName("scoreboard_bg")
    public IImageModel scoreboardBg;
    public NullableCachedModelProperty<IImageModel> scoreboardBgDelegate;
    public IImageModel songTitleBgImage;

    @SerializedName("tone_line_end")
    public String toneLineEnd;

    @SerializedName("tone_line_start")
    public String toneLineStart;

    public static final Type meta_buoy_area_bg$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_global_bg$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_scoreboard_bg$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBackgroundMaterial
    public IImageModel getBuoyAreaBg() {
        return this.buoyAreaBgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBackgroundMaterial
    public IImageModel getGlobalBg() {
        return this.globalBgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBackgroundMaterial
    public IImageModel getScoreboardBg() {
        return this.scoreboardBgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBackgroundMaterial
    public String getToneLineEnd() {
        return (String) getDataNode().get(meta_tone_line_end, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IBackgroundMaterial
    public String getToneLineStart() {
        return (String) getDataNode().get(meta_tone_line_start, null);
    }

    public void setBuoyAreaBg(IImageModel iImageModel) {
        this.buoyAreaBgDelegate.setValue(iImageModel);
    }

    public void setGlobalBg(IImageModel iImageModel) {
        this.globalBgDelegate.setValue(iImageModel);
    }

    public void setScoreboardBg(IImageModel iImageModel) {
        this.scoreboardBgDelegate.setValue(iImageModel);
    }

    public void setToneLineEnd(String str) {
        getDataNode().set(meta_tone_line_end, str);
    }

    public void setToneLineStart(String str) {
        getDataNode().set(meta_tone_line_start, str);
    }

    public final IImageModel getSongTitleBgImage() {
        return this.songTitleBgImage;
    }

    public BackgroundMaterial() {
        super(IBackgroundMaterial.class);
        this.buoyAreaBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_buoy_area_bg, null);
        this.globalBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_global_bg, null);
        this.scoreboardBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_scoreboard_bg, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("buoy_area_bg", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(323));
        meta_buoy_area_bg = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("global_bg", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(325));
        meta_global_bg = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("scoreboard_bg", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(328));
        meta_scoreboard_bg = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("tone_line_start", 4, c260390A2g, null);
        meta_tone_line_start = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tone_line_end", 5, c260390A2g, null);
        meta_tone_line_end = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BackgroundMaterial.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BackgroundMaterial");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(BackgroundMaterial.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setSongTitleBgImage(IImageModel iImageModel) {
        this.songTitleBgImage = iImageModel;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BackgroundMaterial(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.buoyAreaBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_buoy_area_bg, null);
        this.globalBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_global_bg, null);
        this.scoreboardBgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_scoreboard_bg, null);
        getDataNode().initWith(reader, META);
    }
}
