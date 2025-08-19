package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C263100ACr;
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

@ProtoMessage("webcast.data.BeautifyInfo")
/* loaded from: classes51.dex */
public final class RoomBeautifyInfo implements InterfaceC2508409lX {
    public static final C263100ACr Companion = new C263100ACr();
    public static final InterfaceC21248117ym<RoomBeautifyInfo> META;
    public static final InterfaceC21252217zR meta_commerce_use_filter;
    public static final InterfaceC21252217zR meta_use_filter;

    @SerializedName("commerce_use_filter")
    public Boolean _commerceUseFilter;

    @SerializedName("use_filter")
    public Boolean _useFilter;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Boolean getCommerceUseFilter() {
        return this._commerceUseFilter;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Boolean getUseFilter() {
        return this._useFilter;
    }

    public final Boolean get_commerceUseFilter() {
        return this._commerceUseFilter;
    }

    public final Boolean get_useFilter() {
        return this._useFilter;
    }

    public final void setCommerceUseFilter(Boolean bool) {
        this._commerceUseFilter = bool;
    }

    public final void setUseFilter(Boolean bool) {
        this._useFilter = bool;
    }

    public final void set_commerceUseFilter(Boolean bool) {
        this._commerceUseFilter = bool;
    }

    public final void set_useFilter(Boolean bool) {
        this._useFilter = bool;
    }

    public RoomBeautifyInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        Boolean bool = Boolean.FALSE;
        this._useFilter = bool;
        this._commerceUseFilter = bool;
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("use_filter", 1, c260360A2d, null);
        meta_use_filter = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("commerce_use_filter", 2, c260360A2d, null);
        meta_commerce_use_filter = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBeautifyInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BeautifyInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(RoomBeautifyInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBeautifyInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        Boolean bool = Boolean.FALSE;
        this._useFilter = bool;
        this._commerceUseFilter = bool;
        getDataNode().initWith(reader, META);
    }
}
