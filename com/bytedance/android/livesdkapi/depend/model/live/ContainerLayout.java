package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AIH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ContainerLayout implements InterfaceC2508409lX {
    public static final C0AIH Companion = new C0AIH();
    public static final InterfaceC21248117ym<ContainerLayout> META;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_marginBottom;
    public static final InterfaceC21252217zR meta_marginLeft;
    public static final InterfaceC21252217zR meta_marginRight;
    public static final InterfaceC21252217zR meta_marginTop;
    public static final InterfaceC21252217zR meta_paddingBottom;
    public static final InterfaceC21252217zR meta_paddingLeft;
    public static final InterfaceC21252217zR meta_paddingRight;
    public static final InterfaceC21252217zR meta_paddingTop;
    public static final InterfaceC21252217zR meta_width;

    @SerializedName("height")
    public Integer _height;

    @SerializedName("marginBottom")
    public Integer _marginBottom;

    @SerializedName("marginLeft")
    public Integer _marginLeft;

    @SerializedName("marginRight")
    public Integer _marginRight;

    @SerializedName("marginTop")
    public Integer _marginTop;

    @SerializedName("paddingBottom")
    public Integer _paddingBottom;

    @SerializedName("paddingLeft")
    public Integer _paddingLeft;

    @SerializedName("paddingRight")
    public Integer _paddingRight;

    @SerializedName("paddingTop")
    public Integer _paddingTop;

    @SerializedName("width")
    public Integer _width;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContainerLayout(ProtoReader reader) {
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

    public final Integer getHeight() {
        return this._height;
    }

    public final Integer getMarginBottom() {
        return this._marginBottom;
    }

    public final Integer getMarginLeft() {
        return this._marginLeft;
    }

    public final Integer getMarginRight() {
        return this._marginRight;
    }

    public final Integer getMarginTop() {
        return this._marginTop;
    }

    public final Integer getPaddingBottom() {
        return this._paddingBottom;
    }

    public final Integer getPaddingLeft() {
        return this._paddingLeft;
    }

    public final Integer getPaddingRight() {
        return this._paddingRight;
    }

    public final Integer getPaddingTop() {
        return this._paddingTop;
    }

    public final Integer getWidth() {
        return this._width;
    }

    public final Integer get_height() {
        return this._height;
    }

    public final Integer get_marginBottom() {
        return this._marginBottom;
    }

    public final Integer get_marginLeft() {
        return this._marginLeft;
    }

    public final Integer get_marginRight() {
        return this._marginRight;
    }

    public final Integer get_marginTop() {
        return this._marginTop;
    }

    public final Integer get_paddingBottom() {
        return this._paddingBottom;
    }

    public final Integer get_paddingLeft() {
        return this._paddingLeft;
    }

    public final Integer get_paddingRight() {
        return this._paddingRight;
    }

    public final Integer get_paddingTop() {
        return this._paddingTop;
    }

    public final Integer get_width() {
        return this._width;
    }

    public final void setHeight(Integer num) {
        this._height = num;
    }

    public final void setMarginBottom(Integer num) {
        this._marginBottom = num;
    }

    public final void setMarginLeft(Integer num) {
        this._marginLeft = num;
    }

    public final void setMarginRight(Integer num) {
        this._marginRight = num;
    }

    public final void setMarginTop(Integer num) {
        this._marginTop = num;
    }

    public final void setPaddingBottom(Integer num) {
        this._paddingBottom = num;
    }

    public final void setPaddingLeft(Integer num) {
        this._paddingLeft = num;
    }

    public final void setPaddingRight(Integer num) {
        this._paddingRight = num;
    }

    public final void setPaddingTop(Integer num) {
        this._paddingTop = num;
    }

    public final void setWidth(Integer num) {
        this._width = num;
    }

    public final void set_height(Integer num) {
        this._height = num;
    }

    public final void set_marginBottom(Integer num) {
        this._marginBottom = num;
    }

    public final void set_marginLeft(Integer num) {
        this._marginLeft = num;
    }

    public final void set_marginRight(Integer num) {
        this._marginRight = num;
    }

    public final void set_marginTop(Integer num) {
        this._marginTop = num;
    }

    public final void set_paddingBottom(Integer num) {
        this._paddingBottom = num;
    }

    public final void set_paddingLeft(Integer num) {
        this._paddingLeft = num;
    }

    public final void set_paddingRight(Integer num) {
        this._paddingRight = num;
    }

    public final void set_paddingTop(Integer num) {
        this._paddingTop = num;
    }

    public final void set_width(Integer num) {
        this._width = num;
    }

    public ContainerLayout() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("width", 1, c260330A2a, null);
        meta_width = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("height", 2, c260330A2a, null);
        meta_height = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("paddingLeft", 7, c260330A2a, null);
        meta_paddingLeft = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("paddingRight", 8, c260330A2a, null);
        meta_paddingRight = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("paddingTop", 10, c260330A2a, null);
        meta_paddingTop = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("paddingBottom", 9, c260330A2a, null);
        meta_paddingBottom = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("marginTop", 4, c260330A2a, null);
        meta_marginTop = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("marginBottom", 5, c260330A2a, null);
        meta_marginBottom = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("marginLeft", 3, c260330A2a, null);
        meta_marginLeft = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("marginRight", 6, c260330A2a, null);
        meta_marginRight = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk6, c21247917yk4, c21247917yk, c21247917yk8, c21247917yk5, c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ContainerLayout.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ContainerLayout");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(ContainerLayout.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
