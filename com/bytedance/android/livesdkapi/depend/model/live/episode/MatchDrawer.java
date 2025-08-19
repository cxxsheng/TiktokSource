package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0AAZ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class MatchDrawer implements InterfaceC2508409lX {
    public static final C0AAZ Companion = new C0AAZ();
    public static final InterfaceC21248117ym<MatchDrawer> META;
    public static final InterfaceC21252217zR meta_display_mode;
    public static final InterfaceC21252217zR meta_drawer_background;
    public static final InterfaceC21252217zR meta_drawer_title;
    public static final InterfaceC21252217zR meta_entry_icon;
    public static final InterfaceC21252217zR meta_entry_name;
    public static final InterfaceC21252217zR meta_return_btn_text;

    @SerializedName("display_mode")
    public Integer _displayMode;

    @SerializedName("drawer_background")
    public IImageModel _drawerBackground;

    @SerializedName("drawer_title")
    public String _drawerTitle;

    @SerializedName("entry_icon")
    public IImageModel _entranceIcon;

    @SerializedName("entry_name")
    public String _entranceName;

    @SerializedName("return_btn_text")
    public String _returnEntryText;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Integer getDisplayMode() {
        return this._displayMode;
    }

    public final IImageModel getDrawerBackground() {
        return this._drawerBackground;
    }

    public final String getDrawerTitle() {
        return this._drawerTitle;
    }

    public final IImageModel getEntranceIcon() {
        return this._entranceIcon;
    }

    public final String getEntranceName() {
        return this._entranceName;
    }

    public final String getReturnEntryText() {
        return this._returnEntryText;
    }

    public final Integer get_displayMode() {
        return this._displayMode;
    }

    public final IImageModel get_drawerBackground() {
        return this._drawerBackground;
    }

    public final String get_drawerTitle() {
        return this._drawerTitle;
    }

    public final IImageModel get_entranceIcon() {
        return this._entranceIcon;
    }

    public final String get_entranceName() {
        return this._entranceName;
    }

    public final String get_returnEntryText() {
        return this._returnEntryText;
    }

    public final void setDisplayMode(Integer num) {
        this._displayMode = num;
    }

    public final void setDrawerBackground(IImageModel iImageModel) {
        this._drawerBackground = iImageModel;
    }

    public final void setDrawerTitle(String str) {
        this._drawerTitle = str;
    }

    public final void setEntranceIcon(IImageModel iImageModel) {
        this._entranceIcon = iImageModel;
    }

    public final void setEntranceName(String str) {
        this._entranceName = str;
    }

    public final void setReturnEntryText(String str) {
        this._returnEntryText = str;
    }

    public final void set_displayMode(Integer num) {
        this._displayMode = num;
    }

    public final void set_drawerBackground(IImageModel iImageModel) {
        this._drawerBackground = iImageModel;
    }

    public final void set_drawerTitle(String str) {
        this._drawerTitle = str;
    }

    public final void set_entranceIcon(IImageModel iImageModel) {
        this._entranceIcon = iImageModel;
    }

    public final void set_entranceName(String str) {
        this._entranceName = str;
    }

    public final void set_returnEntryText(String str) {
        this._returnEntryText = str;
    }

    public MatchDrawer() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._displayMode = 0;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("entry_name", 1, c260390A2g, null);
        meta_entry_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("entry_icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2945));
        meta_entry_icon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("drawer_title", 3, c260390A2g, null);
        meta_drawer_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("drawer_background", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2944));
        meta_drawer_background = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("return_btn_text", 5, c260390A2g, null);
        meta_return_btn_text = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("display_mode", 6, C260330A2a.LIZJ, null);
        meta_display_mode = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchDrawer.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchDrawer");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(MatchDrawer.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchDrawer(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._displayMode = 0;
        getDataNode().initWith(reader, META);
    }
}
