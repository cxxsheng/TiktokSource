package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2562109uC;
import X.C260360A2d;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.CastOttPermission")
/* loaded from: classes51.dex */
public final class CastOttPermission implements InterfaceC2508409lX {
    public static final C2562109uC Companion = new C2562109uC();
    public static final InterfaceC21248117ym<CastOttPermission> META;
    public static final InterfaceC21252217zR meta_enable;
    public static final InterfaceC21252217zR meta_failure_toast;

    @SerializedName("enable")
    public Boolean _enable;

    @SerializedName("failure_toast")
    public String _tips;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Boolean getEnable() {
        return this._enable;
    }

    public final String getTips() {
        return this._tips;
    }

    public final Boolean get_enable() {
        return this._enable;
    }

    public final String get_tips() {
        return this._tips;
    }

    public final void setEnable(Boolean bool) {
        this._enable = bool;
    }

    public final void setTips(String str) {
        this._tips = str;
    }

    public final void set_enable(Boolean bool) {
        this._enable = bool;
    }

    public final void set_tips(String str) {
        this._tips = str;
    }

    public CastOttPermission() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._enable = Boolean.FALSE;
        this._tips = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("enable", 1, C260360A2d.LIZJ, null);
        meta_enable = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("failure_toast", 2, C260390A2g.LIZJ, null);
        meta_failure_toast = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CastOttPermission.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CastOttPermission");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(CastOttPermission.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CastOttPermission(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._enable = Boolean.FALSE;
        this._tips = "";
        getDataNode().initWith(reader, META);
    }
}
