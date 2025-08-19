package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C260760A3r;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.HotAtmosphere")
/* loaded from: classes51.dex */
public final class ECV2HotAtmosphere extends ECHotAtmosphere implements InterfaceC2508409lX {
    public static final C260760A3r Companion = new Object() { // from class: X.0A3r
    };
    public static final InterfaceC21248117ym<ECV2HotAtmosphere> META;
    public static final InterfaceC21252217zR meta_bg_color;
    public static final InterfaceC21252217zR meta_bg_colors;
    public static final InterfaceC21252217zR meta_border_color;
    public static final InterfaceC21252217zR meta_border_colors;
    public static final InterfaceC21252217zR meta_img;
    public static final InterfaceC21252217zR meta_left_margin;
    public static final InterfaceC21252217zR meta_num;
    public static final InterfaceC21252217zR meta_top_img;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_ui_type;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2HotAtmosphere(ProtoReader reader) {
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

    public ECV2HotAtmosphere() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3r] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("img", 1, c260390A2g, null);
        meta_img = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("type", 3, c0a2z, null);
        meta_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("num", 4, c260390A2g, null);
        meta_num = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("bg_color", 5, c260390A2g, null);
        meta_bg_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("border_color", 6, c260390A2g, null);
        meta_border_color = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("left_margin", 7, c0a2z, null);
        meta_left_margin = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("ui_type", 8, c0a2z, null);
        meta_ui_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("bg_colors", 9, new C1607280rop(c260390A2g), null);
        meta_bg_colors = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("border_colors", 10, new C1607280rop(c260390A2g), null);
        meta_border_colors = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("top_img", 11, c260390A2g, null);
        meta_top_img = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk4, c21247917yk, c21247917yk7, c21247917yk3, c21247917yk6, c21247917yk9, c21247917yk10, c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2HotAtmosphere.class));
        C21247617yh c21247617yh = new C21247617yh("live.HotAtmosphere");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(ECV2HotAtmosphere.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
