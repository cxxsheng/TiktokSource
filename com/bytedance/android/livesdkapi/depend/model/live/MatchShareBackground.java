package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A8B;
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
public final class MatchShareBackground implements InterfaceC2508409lX {
    public static final C0A8B Companion = new C0A8B();
    public static final InterfaceC21248117ym<MatchShareBackground> META;
    public static final InterfaceC21252217zR meta_horizontal_img;
    public static final InterfaceC21252217zR meta_vertical_img;

    @SerializedName("horizontal_img")
    public IImageModel _horizontalBackground;

    @SerializedName("vertical_img")
    public IImageModel _verticalBackground;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchShareBackground(ProtoReader reader) {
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

    public final IImageModel getHorizontalBackground() {
        return this._horizontalBackground;
    }

    public final IImageModel getVerticalBackground() {
        return this._verticalBackground;
    }

    public final IImageModel get_horizontalBackground() {
        return this._horizontalBackground;
    }

    public final IImageModel get_verticalBackground() {
        return this._verticalBackground;
    }

    public final void setHorizontalBackground(IImageModel iImageModel) {
        this._horizontalBackground = iImageModel;
    }

    public final void setVerticalBackground(IImageModel iImageModel) {
        this._verticalBackground = iImageModel;
    }

    public final void set_horizontalBackground(IImageModel iImageModel) {
        this._horizontalBackground = iImageModel;
    }

    public final void set_verticalBackground(IImageModel iImageModel) {
        this._verticalBackground = iImageModel;
    }

    public MatchShareBackground() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("vertical_img", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2603));
        meta_vertical_img = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("horizontal_img", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2602));
        meta_horizontal_img = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchShareBackground.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchShareBackground");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(MatchShareBackground.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
