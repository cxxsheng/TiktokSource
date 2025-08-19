package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2485409hp;
import X.C260370A2e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class SandwichBorderInfo implements InterfaceC2508409lX {
    public static final C2485409hp Companion = new C2485409hp();
    public static final InterfaceC21248117ym<SandwichBorderInfo> META;
    public static final InterfaceC21252217zR meta_bottom;
    public static final InterfaceC21252217zR meta_left;
    public static final InterfaceC21252217zR meta_right;
    public static final InterfaceC21252217zR meta_top;

    @SerializedName("bottom")
    public double _bottom;

    @SerializedName("left")
    public double _left;

    @SerializedName("right")
    public double _right;

    @SerializedName("top")
    public double _top;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SandwichBorderInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final double getBottom() {
        return this._bottom;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final double getLeft() {
        return this._left;
    }

    public final double getRight() {
        return this._right;
    }

    public final double getTop() {
        return this._top;
    }

    public final double get_bottom() {
        return this._bottom;
    }

    public final double get_left() {
        return this._left;
    }

    public final double get_right() {
        return this._right;
    }

    public final double get_top() {
        return this._top;
    }

    public final void set_bottom(double d) {
        this._bottom = d;
    }

    public final void set_left(double d) {
        this._left = d;
    }

    public final void set_right(double d) {
        this._right = d;
    }

    public final void set_top(double d) {
        this._top = d;
    }

    public SandwichBorderInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("top", 1, c260370A2e, null);
        meta_top = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bottom", 2, c260370A2e, null);
        meta_bottom = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("left", 3, c260370A2e, null);
        meta_left = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("right", 4, c260370A2e, null);
        meta_right = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SandwichBorderInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SandwichBorderInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(SandwichBorderInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
