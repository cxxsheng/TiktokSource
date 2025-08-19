package com.bytedance.android.livesdkapi.depend.model.live.matchroom;

import X.C09ZT;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C261010A4q;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MatchTabFrame implements InterfaceC2508409lX {
    public static final C261010A4q Companion = new C261010A4q();
    public static final InterfaceC21248117ym<MatchTabFrame> META;
    public static final InterfaceC21252217zR meta_background_color;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_tabs;

    @SerializedName("background_color")
    public String _backgroundColor;

    @SerializedName("color")
    public String color;
    public transient FlexDataNode dataNode;

    @SerializedName("tabs")
    public List<C09ZT> tabs;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getBackgroundColor() {
        return this._backgroundColor;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String get_backgroundColor() {
        return this._backgroundColor;
    }

    public final void setBackgroundColor(String str) {
        this._backgroundColor = str;
    }

    public final void set_backgroundColor(String str) {
        this._backgroundColor = str;
    }

    public MatchTabFrame() {
        this.tabs = new ArrayList();
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("background_color", 4, c260390A2g, null);
        meta_background_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tabs", 1, new C1607280rop(new C21247617yh("webcast.data.MatchTab")), AFLambdaS301S0000000_5.get$arr$(3089));
        meta_tabs = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("color", 3, c260390A2g, null);
        meta_color = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchTabFrame.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchTabFrame");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(MatchTabFrame.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchTabFrame(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.tabs = new ArrayList();
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.tabs == null) {
            this.tabs = new ArrayList();
        }
    }
}
