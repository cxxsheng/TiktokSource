package com.bytedance.android.livesdkapi.depend.model.live.matchroom;

import X.C0AB4;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MultiCameraBasicInfo implements InterfaceC2508409lX {
    public static final C0AB4 Companion = new C0AB4();
    public static final InterfaceC21248117ym<MultiCameraBasicInfo> META;
    public static final InterfaceC21252217zR meta_default_display_duration;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_icon_background_color;
    public static final InterfaceC21252217zR meta_icon_pad;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_panel_background_color;
    public static final InterfaceC21252217zR meta_support_vs_core;

    @SerializedName("default_display_duration")
    public int _defaultDisplayDuration;

    @SerializedName("icon")
    public IImageModel _icon;

    @SerializedName("icon_background_color")
    public String _iconBgColor;

    @SerializedName("icon_pad")
    public IImageModel _iconPad;

    @SerializedName("name")
    public String _name;

    @SerializedName("panel_background_color")
    public String _panelBgColor;

    @SerializedName("support_vs_core")
    public boolean _supportVSCore;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiCameraBasicInfo(ProtoReader reader) {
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

    public final int getDefaultDisplayDuration() {
        return this._defaultDisplayDuration;
    }

    public final IImageModel getIcon() {
        return this._icon;
    }

    public final String getIconBgColor() {
        return this._iconBgColor;
    }

    public final IImageModel getIconPad() {
        return this._iconPad;
    }

    public final String getName() {
        return this._name;
    }

    public final String getPanelBgColor() {
        return this._panelBgColor;
    }

    public final boolean getSupportVSCore() {
        return this._supportVSCore;
    }

    public final int get_defaultDisplayDuration() {
        return this._defaultDisplayDuration;
    }

    public final IImageModel get_icon() {
        return this._icon;
    }

    public final String get_iconBgColor() {
        return this._iconBgColor;
    }

    public final IImageModel get_iconPad() {
        return this._iconPad;
    }

    public final String get_name() {
        return this._name;
    }

    public final String get_panelBgColor() {
        return this._panelBgColor;
    }

    public final boolean get_supportVSCore() {
        return this._supportVSCore;
    }

    public final void setDefaultDisplayDuration(int i) {
        this._defaultDisplayDuration = i;
    }

    public final void setIcon(IImageModel iImageModel) {
        this._icon = iImageModel;
    }

    public final void setIconBgColor(String str) {
        this._iconBgColor = str;
    }

    public final void setIconPad(IImageModel iImageModel) {
        this._iconPad = iImageModel;
    }

    public final void setName(String str) {
        this._name = str;
    }

    public final void setPanelBgColor(String str) {
        this._panelBgColor = str;
    }

    public final void setSupportVSCore(boolean z) {
        this._supportVSCore = z;
    }

    public final void set_defaultDisplayDuration(int i) {
        this._defaultDisplayDuration = i;
    }

    public final void set_icon(IImageModel iImageModel) {
        this._icon = iImageModel;
    }

    public final void set_iconBgColor(String str) {
        this._iconBgColor = str;
    }

    public final void set_iconPad(IImageModel iImageModel) {
        this._iconPad = iImageModel;
    }

    public final void set_name(String str) {
        this._name = str;
    }

    public final void set_panelBgColor(String str) {
        this._panelBgColor = str;
    }

    public final void set_supportVSCore(boolean z) {
        this._supportVSCore = z;
    }

    public MultiCameraBasicInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3091));
        meta_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("icon_background_color", 2, c260390A2g, null);
        meta_icon_background_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("panel_background_color", 3, c260390A2g, null);
        meta_panel_background_color = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("icon_pad", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3092));
        meta_icon_pad = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("support_vs_core", 6, C260360A2d.LIZJ, null);
        meta_support_vs_core = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("name", 7, c260390A2g, null);
        meta_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("default_display_duration", 8, C260330A2a.LIZJ, null);
        meta_default_display_duration = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk, c21247917yk6, c21247917yk3, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MultiCameraBasicInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiCameraBasicInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(MultiCameraBasicInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
