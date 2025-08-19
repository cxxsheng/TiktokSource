package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C09PW;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("webcast.im.CarouselInfo")
/* loaded from: classes51.dex */
public final class CarouselInfo implements InterfaceC2508409lX {
    public static final C09PW Companion = new C09PW();
    public static final InterfaceC21248117ym<CarouselInfo> META;
    public static final InterfaceC21252217zR meta_item_group;
    public static final InterfaceC21252217zR meta_time;

    @SerializedName("item_group")
    public List<Long> _itemGroup;

    @SerializedName("time")
    public long _time;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarouselInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._itemGroup == null) {
            this._itemGroup = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final List<Long> getItemGroup() {
        return this._itemGroup;
    }

    public final long getTime() {
        return this._time;
    }

    public final List<Long> get_itemGroup() {
        return this._itemGroup;
    }

    public final long get_time() {
        return this._time;
    }

    public final void setItemGroup(List<Long> list) {
        this._itemGroup = list;
    }

    public final void setTime(long j) {
        this._time = j;
    }

    public final void set_itemGroup(List<Long> list) {
        this._itemGroup = list;
    }

    public final void set_time(long j) {
        this._time = j;
    }

    public CarouselInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("time", 1, c0a2z, null);
        meta_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("item_group", 2, new C1607280rop(c0a2z), null);
        meta_item_group = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CarouselInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CarouselInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(CarouselInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
