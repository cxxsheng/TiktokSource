package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260370A2e;
import X.C263700AEz;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomFeedData.StreamCutPosition")
/* loaded from: classes51.dex */
public final class StreamCutPosition implements InterfaceC2508409lX {
    public static final C263700AEz Companion = new C263700AEz();
    public static final InterfaceC21248117ym<StreamCutPosition> META;
    public static final InterfaceC21252217zR meta_source_height;
    public static final InterfaceC21252217zR meta_source_width;
    public static final InterfaceC21252217zR meta_x1;
    public static final InterfaceC21252217zR meta_x2;
    public static final InterfaceC21252217zR meta_y1;
    public static final InterfaceC21252217zR meta_y2;

    @SerializedName("source_height")
    public int _sourceHeight;

    @SerializedName("source_width")
    public int _sourceWidth;

    @SerializedName("x1")
    public double _x1;

    @SerializedName("x2")
    public double _x2;

    @SerializedName("y1")
    public double _y1;

    @SerializedName("y2")
    public double _y2;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StreamCutPosition(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getSourceHeight() {
        return this._sourceHeight;
    }

    public final int getSourceWidth() {
        return this._sourceWidth;
    }

    public final double getX1() {
        return this._x1;
    }

    public final double getX2() {
        return this._x2;
    }

    public final double getY1() {
        return this._y1;
    }

    public final double getY2() {
        return this._y2;
    }

    public final int get_sourceHeight() {
        return this._sourceHeight;
    }

    public final int get_sourceWidth() {
        return this._sourceWidth;
    }

    public final double get_x1() {
        return this._x1;
    }

    public final double get_x2() {
        return this._x2;
    }

    public final double get_y1() {
        return this._y1;
    }

    public final double get_y2() {
        return this._y2;
    }

    public final void set_sourceHeight(int i) {
        this._sourceHeight = i;
    }

    public final void set_sourceWidth(int i) {
        this._sourceWidth = i;
    }

    public final void set_x1(double d) {
        this._x1 = d;
    }

    public final void set_x2(double d) {
        this._x2 = d;
    }

    public final void set_y1(double d) {
        this._y1 = d;
    }

    public final void set_y2(double d) {
        this._y2 = d;
    }

    public StreamCutPosition() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("x1", 1, c260370A2e, null);
        meta_x1 = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("y1", 2, c260370A2e, null);
        meta_y1 = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("x2", 3, c260370A2e, null);
        meta_x2 = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("y2", 4, c260370A2e, null);
        meta_y2 = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("source_width", 5, c260330A2a, null);
        meta_source_width = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("source_height", 6, c260330A2a, null);
        meta_source_height = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk6, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(StreamCutPosition.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomFeedData.StreamCutPosition");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(StreamCutPosition.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
