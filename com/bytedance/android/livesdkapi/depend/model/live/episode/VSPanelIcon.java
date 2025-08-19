package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0AB1;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public class VSPanelIcon implements InterfaceC2508409lX {
    public static final C0AB1 Companion = new C0AB1();
    public static final InterfaceC21248117ym<VSPanelIcon> META;
    public static final InterfaceC21252217zR meta_landscape_comment_icon;
    public static final InterfaceC21252217zR meta_landscape_more_icon;
    public static final InterfaceC21252217zR meta_landscape_vertical_switch_icon;
    public static final InterfaceC21252217zR meta_lock_screen_icon;
    public static final InterfaceC21252217zR meta_sp_landscape_icon;
    public static final InterfaceC21252217zR meta_sp_vertical_icon;
    public static final InterfaceC21252217zR meta_vertical_comment_icon;
    public static final InterfaceC21252217zR meta_vertical_more_icon;

    @SerializedName("vertical_more_icon")
    public IImageModel _verticalMoreIcon;
    public transient FlexDataNode dataNode;

    @SerializedName("landscape_comment_icon")
    public IImageModel landscapeCommentIcon;

    @SerializedName("landscape_more_icon")
    public IImageModel landscapeMoreIcon;

    @SerializedName("lock_screen_icon")
    public IImageModel lockScreenIcon;

    @SerializedName("landscape_vertical_switch_icon")
    public IImageModel lvSwitchIcon;

    @SerializedName("sp_landscape_icon")
    public IImageModel spLandscapeIcon;

    @SerializedName("sp_vertical_icon")
    public IImageModel spVerticalIcon;

    @SerializedName("vertical_comment_icon")
    public IImageModel verticalCommentIcon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSPanelIcon(ProtoReader reader) {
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

    public IImageModel getVerticalMoreIcon() {
        return this._verticalMoreIcon;
    }

    public final IImageModel get_verticalMoreIcon() {
        return this._verticalMoreIcon;
    }

    public void setVerticalMoreIcon(IImageModel iImageModel) {
        this._verticalMoreIcon = iImageModel;
    }

    public final void set_verticalMoreIcon(IImageModel iImageModel) {
        this._verticalMoreIcon = iImageModel;
    }

    public VSPanelIcon() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("sp_landscape_icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2994));
        meta_sp_landscape_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sp_vertical_icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2995));
        meta_sp_vertical_icon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("landscape_vertical_switch_icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2992));
        meta_landscape_vertical_switch_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("lock_screen_icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2993));
        meta_lock_screen_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("landscape_more_icon", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2991));
        meta_landscape_more_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("vertical_more_icon", 10, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2997));
        meta_vertical_more_icon = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("landscape_comment_icon", 11, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2990));
        meta_landscape_comment_icon = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("vertical_comment_icon", 12, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2996));
        meta_vertical_comment_icon = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk8, c21247917yk, c21247917yk6, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSPanelIcon.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSPannelIcon");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(VSPanelIcon.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
