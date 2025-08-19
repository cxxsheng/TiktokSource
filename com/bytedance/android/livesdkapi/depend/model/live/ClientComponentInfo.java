package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C264410AHs;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ClientComponentInfo implements InterfaceC2508409lX {
    public static final C264410AHs Companion = new C264410AHs();
    public static final InterfaceC21248117ym<ClientComponentInfo> META;
    public static final InterfaceC21252217zR meta_container_id;
    public static final InterfaceC21252217zR meta_container_layout;
    public static final InterfaceC21252217zR meta_dsl_detail;
    public static final InterfaceC21252217zR meta_dsl_layout;
    public static final InterfaceC21252217zR meta_function_detail;
    public static final InterfaceC21252217zR meta_is_open;

    @SerializedName("container_id")
    public String _containerId;

    @SerializedName("container_layout")
    public ContainerLayout _containerLayout;

    @SerializedName("dsl_detail")
    public LiveDSLModel _dslModel;

    @SerializedName("dsl_layout")
    public String _dslTarget;

    @SerializedName("function_detail")
    public ClientComponentFunctionInfo _functionDetail;

    @SerializedName("is_open")
    public Boolean _isOpen;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getContainerId() {
        return this._containerId;
    }

    public final ContainerLayout getContainerLayout() {
        return this._containerLayout;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final LiveDSLModel getDslModel() {
        return this._dslModel;
    }

    public final String getDslTarget() {
        return this._dslTarget;
    }

    public final ClientComponentFunctionInfo getFunctionDetail() {
        return this._functionDetail;
    }

    public final String get_containerId() {
        return this._containerId;
    }

    public final ContainerLayout get_containerLayout() {
        return this._containerLayout;
    }

    public final LiveDSLModel get_dslModel() {
        return this._dslModel;
    }

    public final String get_dslTarget() {
        return this._dslTarget;
    }

    public final ClientComponentFunctionInfo get_functionDetail() {
        return this._functionDetail;
    }

    public final Boolean get_isOpen() {
        return this._isOpen;
    }

    public final Boolean isOpen() {
        return this._isOpen;
    }

    public final void setContainerId(String str) {
        this._containerId = str;
    }

    public final void setContainerLayout(ContainerLayout containerLayout) {
        this._containerLayout = containerLayout;
    }

    public final void setDslModel(LiveDSLModel liveDSLModel) {
        this._dslModel = liveDSLModel;
    }

    public final void setDslTarget(String str) {
        this._dslTarget = str;
    }

    public final void setFunctionDetail(ClientComponentFunctionInfo clientComponentFunctionInfo) {
        this._functionDetail = clientComponentFunctionInfo;
    }

    public final void setOpen(Boolean bool) {
        this._isOpen = bool;
    }

    public final void set_containerId(String str) {
        this._containerId = str;
    }

    public final void set_containerLayout(ContainerLayout containerLayout) {
        this._containerLayout = containerLayout;
    }

    public final void set_dslModel(LiveDSLModel liveDSLModel) {
        this._dslModel = liveDSLModel;
    }

    public final void set_dslTarget(String str) {
        this._dslTarget = str;
    }

    public final void set_functionDetail(ClientComponentFunctionInfo clientComponentFunctionInfo) {
        this._functionDetail = clientComponentFunctionInfo;
    }

    public final void set_isOpen(Boolean bool) {
        this._isOpen = bool;
    }

    public static final Type meta_container_layout$_anonymous_$0() {
        ContainerLayout.Companion.getClass();
        return ContainerLayout.META;
    }

    public static final Type meta_dsl_detail$_anonymous_$1() {
        LiveDSLModel.Companion.getClass();
        return LiveDSLModel.META;
    }

    public static final Type meta_function_detail$_anonymous_() {
        ClientComponentFunctionInfo.Companion.getClass();
        return ClientComponentFunctionInfo.META;
    }

    public ClientComponentInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._isOpen = Boolean.FALSE;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("container_id", 1, c260390A2g, null);
        meta_container_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("function_detail", 2, new C21247617yh("webcast.data.ClientComponentFunctionInfo"), new AObjectS15S0000000_5(374));
        meta_function_detail = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("container_layout", 6, new C21247617yh("webcast.data.ContainerLayout"), new AObjectS15S0000000_5(376));
        meta_container_layout = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_open", 3, C260360A2d.LIZJ, null);
        meta_is_open = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("dsl_detail", 4, new C21247617yh("webcast.data.DSLDetail"), new AObjectS15S0000000_5(379));
        meta_dsl_detail = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("dsl_layout", 5, c260390A2g, null);
        meta_dsl_layout = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk6, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ClientComponentInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ClientComponentInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ClientComponentInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientComponentInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._isOpen = Boolean.FALSE;
        getDataNode().initWith(reader, META);
    }
}
