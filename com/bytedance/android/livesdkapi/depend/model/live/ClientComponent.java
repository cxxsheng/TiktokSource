package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AFV;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ClientComponent implements InterfaceC2508409lX {
    public static final C0AFV Companion = new C0AFV();
    public static final InterfaceC21248117ym<ClientComponent> META;
    public static final InterfaceC21252217zR meta_is_open;
    public static final InterfaceC21252217zR meta_landscape_component_map;
    public static final InterfaceC21252217zR meta_portrait_component_map;
    public static final InterfaceC21252217zR meta_preview_default_component_map;
    public static final InterfaceC21252217zR meta_template_id;

    @SerializedName("is_open")
    public Boolean _isOpen;

    @SerializedName("landscape_component_map")
    public Map<String, ClientComponentInfo> _landscapeComponentMap;

    @SerializedName("portrait_component_map")
    public Map<String, ClientComponentInfo> _portraitComponentMap;

    @SerializedName("preview_default_component_map")
    public Map<String, ClientComponentInfo> _previewDefaultComponentMap;

    @SerializedName("template_id")
    public Integer _templateId;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Map<String, ClientComponentInfo> getLandscapeComponentMap() {
        return this._landscapeComponentMap;
    }

    public final Map<String, ClientComponentInfo> getPortraitComponentMap() {
        return this._portraitComponentMap;
    }

    public final Map<String, ClientComponentInfo> getPreviewDefaultComponentMap() {
        return this._previewDefaultComponentMap;
    }

    public final Integer getTemplateId() {
        return this._templateId;
    }

    public final Boolean get_isOpen() {
        return this._isOpen;
    }

    public final Map<String, ClientComponentInfo> get_landscapeComponentMap() {
        return this._landscapeComponentMap;
    }

    public final Map<String, ClientComponentInfo> get_portraitComponentMap() {
        return this._portraitComponentMap;
    }

    public final Map<String, ClientComponentInfo> get_previewDefaultComponentMap() {
        return this._previewDefaultComponentMap;
    }

    public final Integer get_templateId() {
        return this._templateId;
    }

    public final Boolean isOpen() {
        return this._isOpen;
    }

    public final void setLandscapeComponentMap(Map<String, ClientComponentInfo> map) {
        this._landscapeComponentMap = map;
    }

    public final void setOpen(Boolean bool) {
        this._isOpen = bool;
    }

    public final void setPortraitComponentMap(Map<String, ClientComponentInfo> map) {
        this._portraitComponentMap = map;
    }

    public final void setPreviewDefaultComponentMap(Map<String, ClientComponentInfo> map) {
        this._previewDefaultComponentMap = map;
    }

    public final void setTemplateId(Integer num) {
        this._templateId = num;
    }

    public final void set_isOpen(Boolean bool) {
        this._isOpen = bool;
    }

    public final void set_landscapeComponentMap(Map<String, ClientComponentInfo> map) {
        this._landscapeComponentMap = map;
    }

    public final void set_portraitComponentMap(Map<String, ClientComponentInfo> map) {
        this._portraitComponentMap = map;
    }

    public final void set_previewDefaultComponentMap(Map<String, ClientComponentInfo> map) {
        this._previewDefaultComponentMap = map;
    }

    public final void set_templateId(Integer num) {
        this._templateId = num;
    }

    public static final Type meta_landscape_component_map$_anonymous_$0() {
        ClientComponentInfo.Companion.getClass();
        return ClientComponentInfo.META;
    }

    public static final Type meta_portrait_component_map$_anonymous_() {
        ClientComponentInfo.Companion.getClass();
        return ClientComponentInfo.META;
    }

    public static final Type meta_preview_default_component_map$_anonymous_$1() {
        ClientComponentInfo.Companion.getClass();
        return ClientComponentInfo.META;
    }

    public ClientComponent() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._isOpen = Boolean.FALSE;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("portrait_component_map", 1, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ClientComponentInfo")), new AObjectS15S0000000_5(365));
        meta_portrait_component_map = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("landscape_component_map", 2, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ClientComponentInfo")), new AObjectS15S0000000_5(368));
        meta_landscape_component_map = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("preview_default_component_map", 5, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ClientComponentInfo")), new AObjectS15S0000000_5(371));
        meta_preview_default_component_map = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_open", 3, C260360A2d.LIZJ, null);
        meta_is_open = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("template_id", 4, C0A2Z.LIZJ, null);
        meta_template_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ClientComponent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ClientComponent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(ClientComponent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientComponent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._isOpen = Boolean.FALSE;
        getDataNode().initWith(reader, META);
        if (this._portraitComponentMap == null) {
            this._portraitComponentMap = new LinkedHashMap();
        }
        if (this._landscapeComponentMap == null) {
            this._landscapeComponentMap = new LinkedHashMap();
        }
        if (this._previewDefaultComponentMap == null) {
            this._previewDefaultComponentMap = new LinkedHashMap();
        }
    }
}
