package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0A3I;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.AtmosphereData")
/* loaded from: classes51.dex */
public final class AtmosphereData implements InterfaceC2508409lX {
    public static final C0A3I Companion = new Object() { // from class: X.0A3I
    };
    public static final InterfaceC21248117ym<AtmosphereData> META;
    public static final InterfaceC21252217zR meta_bg_color;
    public static final InterfaceC21252217zR meta_bg_colors;
    public static final InterfaceC21252217zR meta_border_color;
    public static final InterfaceC21252217zR meta_border_colors;
    public static final InterfaceC21252217zR meta_img;
    public static final InterfaceC21252217zR meta_left_margin;
    public static final InterfaceC21252217zR meta_num;
    public static final InterfaceC21252217zR meta_top_img;

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("bg_colors")
    public List<String> bgColors;

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("border_colors")
    public List<String> borderColors;
    public transient FlexDataNode dataNode;

    @SerializedName("img")
    public String img;

    @SerializedName("left_margin")
    public long leftMargin;

    @SerializedName("num")
    public String num;

    @SerializedName("top_img")
    public String topImg;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AtmosphereData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.bgColors == null) {
            this.bgColors = new ArrayList();
        }
        if (this.borderColors == null) {
            this.borderColors = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public AtmosphereData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3I] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("img", 1, c260390A2g, null);
        meta_img = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("num", 2, c260390A2g, null);
        meta_num = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bg_color", 3, c260390A2g, null);
        meta_bg_color = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("border_color", 4, c260390A2g, null);
        meta_border_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("left_margin", 5, C0A2Z.LIZJ, null);
        meta_left_margin = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("bg_colors", 6, new C1607280rop(c260390A2g), null);
        meta_bg_colors = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("border_colors", 7, new C1607280rop(c260390A2g), null);
        meta_border_colors = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("top_img", 8, c260390A2g, null);
        meta_top_img = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk3, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk7, c21247917yk8, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AtmosphereData.class));
        C21247617yh c21247617yh = new C21247617yh("live.AtmosphereData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(AtmosphereData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
