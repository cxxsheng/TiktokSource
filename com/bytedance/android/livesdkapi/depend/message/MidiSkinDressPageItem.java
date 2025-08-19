package com.bytedance.android.livesdkapi.depend.message;

import X.C0AIF;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MidiSkinDressPageItem implements InterfaceC2508409lX {
    public static final C0AIF Companion = new C0AIF();
    public static final InterfaceC21248117ym<MidiSkinDressPageItem> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_owner_degree;
    public static final InterfaceC21252217zR meta_thumbnail;
    public static final InterfaceC21252217zR meta_top_right_image;

    @SerializedName("common")
    public DressPageItemCommon common;
    public transient FlexDataNode dataNode;

    @SerializedName("owner_degree")
    public Integer ownerDegree;

    @SerializedName("thumbnail")
    public IImageModel thumbnail;

    @SerializedName("top_right_image")
    public IImageModel topRightImage;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MidiSkinDressPageItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static final Type meta_thumbnail$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_top_right_image$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public static final Type meta_common$_anonymous_() {
        DressPageItemCommon.Companion.getClass();
        return DressPageItemCommon.META;
    }

    public MidiSkinDressPageItem() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("common", 1, new C21247617yh("webcast.data.DressPageItemCommon"), new AObjectS15S0000000_5(335));
        meta_common = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("thumbnail", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(336));
        meta_thumbnail = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("top_right_image", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(338));
        meta_top_right_image = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("owner_degree", 4, C260330A2a.LIZJ, null);
        meta_owner_degree = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MidiSkinDressPageItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MidiSkinDressPageItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(MidiSkinDressPageItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
