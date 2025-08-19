package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2470909fU;
import X.C260330A2a;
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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewExtendAreaSyncData.ActionConfig")
/* loaded from: classes51.dex */
public final class PreviewAreaActionConfig implements InterfaceC2508409lX {
    public static final C2470909fU Companion = new C2470909fU();
    public static final InterfaceC21248117ym<PreviewAreaActionConfig> META;
    public static final InterfaceC21252217zR meta_actionPrams;
    public static final InterfaceC21252217zR meta_areaAction;

    @SerializedName("actionPrams")
    public Map<String, String> _actionParam;

    @SerializedName("areaAction")
    public Integer _areaAction;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Map<String, String> getActionParam() {
        return this._actionParam;
    }

    public final Integer getAreaAction() {
        return this._areaAction;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Map<String, String> get_actionParam() {
        return this._actionParam;
    }

    public final Integer get_areaAction() {
        return this._areaAction;
    }

    public final void setActionParam(Map<String, String> map) {
        this._actionParam = map;
    }

    public final void setAreaAction(Integer num) {
        this._areaAction = num;
    }

    public final void set_actionParam(Map<String, String> map) {
        this._actionParam = map;
    }

    public final void set_areaAction(Integer num) {
        this._areaAction = num;
    }

    public PreviewAreaActionConfig() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._areaAction = 0;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("areaAction", 1, C260330A2a.LIZJ, null);
        meta_areaAction = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("actionPrams", 2, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_actionPrams = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewAreaActionConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewExtendAreaSyncData.ActionConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(PreviewAreaActionConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewAreaActionConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._areaAction = 0;
        getDataNode().initWith(reader, META);
        if (this._actionParam == null) {
            this._actionParam = new LinkedHashMap();
        }
    }
}
