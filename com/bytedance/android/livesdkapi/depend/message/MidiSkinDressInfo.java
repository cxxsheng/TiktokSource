package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C261180A5h;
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
public final class MidiSkinDressInfo extends FlexModelBase<IMidiSkinDressInfo> implements IMidiSkinDressInfo, InterfaceC2508409lX, C07WH {
    public static final C261180A5h Companion = new C261180A5h();
    public static final InterfaceC21248117ym<MidiSkinDressInfo> META;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_material;

    @SerializedName("dress_id")
    public String dressId;

    @SerializedName("material")
    public MidiSkinMaterial material;
    public NullableCachedModelProperty<MidiSkinMaterial> materialDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.message.IMidiSkinDressInfo
    public String getDressId() {
        return (String) getDataNode().get(meta_dress_id, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.IMidiSkinDressInfo
    public MidiSkinMaterial getMaterial() {
        return this.materialDelegate.getValue();
    }

    public void setDressId(String str) {
        getDataNode().set(meta_dress_id, str);
    }

    public void setMaterial(MidiSkinMaterial midiSkinMaterial) {
        this.materialDelegate.setValue(midiSkinMaterial);
    }

    public static final Type meta_material$_anonymous_() {
        MidiSkinMaterial.Companion.getClass();
        return MidiSkinMaterial.META;
    }

    public MidiSkinDressInfo() {
        super(IMidiSkinDressInfo.class);
        this.materialDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_material, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("dress_id", 1, C260390A2g.LIZJ, null);
        meta_dress_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("material", 2, new C21247617yh("webcast.data.MidiSkinMaterial"), new AObjectS15S0000000_5(334));
        meta_material = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MidiSkinDressInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MidiSkinDressInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MidiSkinDressInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MidiSkinDressInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.materialDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_material, null);
        getDataNode().initWith(reader, META);
    }
}
