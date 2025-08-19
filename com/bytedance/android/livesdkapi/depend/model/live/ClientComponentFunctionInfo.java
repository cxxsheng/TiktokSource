package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2498609jx;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ClientComponentFunctionInfo implements InterfaceC2508409lX {
    public static final C2498609jx Companion = new C2498609jx();
    public static final InterfaceC21248117ym<ClientComponentFunctionInfo> META;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_function_id;

    @SerializedName("data")
    public Map<String, String> _data;

    @SerializedName("function_id")
    public String _functionId;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientComponentFunctionInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._data == null) {
            this._data = new LinkedHashMap();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Map<String, String> getData() {
        return this._data;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getFunctionId() {
        return this._functionId;
    }

    public final Map<String, String> get_data() {
        return this._data;
    }

    public final String get_functionId() {
        return this._functionId;
    }

    public final void setData(Map<String, String> map) {
        this._data = map;
    }

    public final void setFunctionId(String str) {
        this._functionId = str;
    }

    public final void set_data(Map<String, String> map) {
        this._data = map;
    }

    public final void set_functionId(String str) {
        this._functionId = str;
    }

    public ClientComponentFunctionInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("function_id", 1, c260390A2g, null);
        meta_function_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("data", 2, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_data = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ClientComponentFunctionInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ClientComponentFunctionInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ClientComponentFunctionInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
