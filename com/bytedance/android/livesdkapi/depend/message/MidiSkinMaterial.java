package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C264500AIb;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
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
public final class MidiSkinMaterial extends FlexModelBase<IMidiSkinMaterial> implements IMidiSkinMaterial, InterfaceC2508409lX, C07WH {
    public static final C264500AIb Companion = new C264500AIb();
    public static final InterfaceC21248117ym<MidiSkinMaterial> META;
    public static final InterfaceC21252217zR meta_bg;
    public static final InterfaceC21252217zR meta_buoy;
    public static final InterfaceC21252217zR meta_feedback;
    public static final InterfaceC21252217zR meta_lyric_color_value;

    @SerializedName("bg")
    public BackgroundMaterial bg;
    public NullableCachedModelProperty<BackgroundMaterial> bgDelegate;

    @SerializedName("buoy")
    public BuoyMaterial buoy;
    public NullableCachedModelProperty<BuoyMaterial> buoyDelegate;

    @SerializedName("feedback")
    public FeedbackMaterial feedback;
    public NullableCachedModelProperty<FeedbackMaterial> feedbackDelegate;

    @SerializedName("lyric_color_value")
    public String lyricColorValue;
    public String scoreColor;

    @Override // com.bytedance.android.livesdkapi.depend.message.IMidiSkinMaterial
    public BackgroundMaterial getBg() {
        return this.bgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IMidiSkinMaterial
    public BuoyMaterial getBuoy() {
        return this.buoyDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IMidiSkinMaterial
    public FeedbackMaterial getFeedback() {
        return this.feedbackDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IMidiSkinMaterial
    public String getLyricColorValue() {
        return (String) getDataNode().get(meta_lyric_color_value, null);
    }

    public void setBg(BackgroundMaterial backgroundMaterial) {
        this.bgDelegate.setValue(backgroundMaterial);
    }

    public void setBuoy(BuoyMaterial buoyMaterial) {
        this.buoyDelegate.setValue(buoyMaterial);
    }

    public void setFeedback(FeedbackMaterial feedbackMaterial) {
        this.feedbackDelegate.setValue(feedbackMaterial);
    }

    public void setLyricColorValue(String str) {
        getDataNode().set(meta_lyric_color_value, str);
    }

    public final String getScoreColor() {
        return this.scoreColor;
    }

    public static final Type meta_bg$_anonymous_$0() {
        BackgroundMaterial.Companion.getClass();
        return BackgroundMaterial.META;
    }

    public static final Type meta_buoy$_anonymous_() {
        BuoyMaterial.Companion.getClass();
        return BuoyMaterial.META;
    }

    public static final Type meta_feedback$_anonymous_$1() {
        FeedbackMaterial.Companion.getClass();
        return FeedbackMaterial.META;
    }

    public MidiSkinMaterial() {
        super(IMidiSkinMaterial.class);
        this.buoyDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_buoy, null);
        this.bgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_bg, null);
        this.feedbackDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_feedback, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("buoy", 1, new C21247617yh("webcast.data.BuoyMaterial"), new AObjectS15S0000000_5(340));
        meta_buoy = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bg", 2, new C21247617yh("webcast.data.BackgroundMaterial"), new AObjectS15S0000000_5(342));
        meta_bg = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("feedback", 3, new C21247617yh("webcast.data.FeedbackMaterial"), new AObjectS15S0000000_5(344));
        meta_feedback = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("lyric_color_value", 4, C260390A2g.LIZJ, null);
        meta_lyric_color_value = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MidiSkinMaterial.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MidiSkinMaterial");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(MidiSkinMaterial.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setScoreColor(String str) {
        this.scoreColor = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MidiSkinMaterial(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.buoyDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_buoy, null);
        this.bgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_bg, null);
        this.feedbackDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_feedback, null);
        getDataNode().initWith(reader, META);
    }
}
