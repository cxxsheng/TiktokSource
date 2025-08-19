package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262610AAu;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PlayerProgressBarSkin implements InterfaceC2508409lX {
    public static final C262610AAu Companion = new C262610AAu();
    public static final InterfaceC21248117ym<PlayerProgressBarSkin> META;
    public static final InterfaceC21252217zR meta_bar_color;
    public static final InterfaceC21252217zR meta_slider_dynamic_icon;
    public static final InterfaceC21252217zR meta_slider_static_icon;

    @SerializedName("bar_color")
    public String barColor;
    public transient FlexDataNode dataNode;

    @SerializedName("slider_dynamic_icon")
    public IImageModel sliderDynamicIcon;

    @SerializedName("slider_static_icon")
    public IImageModel sliderStaticIcon;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public PlayerProgressBarSkin() {
        this.barColor = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("bar_color", 1, C260390A2g.LIZJ, null);
        meta_bar_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("slider_static_icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2952));
        meta_slider_static_icon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("slider_dynamic_icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2951));
        meta_slider_dynamic_icon = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PlayerProgressBarSkin.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PlayerProgressBarSkin");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(PlayerProgressBarSkin.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerProgressBarSkin(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.barColor = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
