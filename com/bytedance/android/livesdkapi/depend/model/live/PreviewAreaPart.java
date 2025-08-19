package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AF6;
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
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewExtendAreaSyncData.Part")
/* loaded from: classes51.dex */
public final class PreviewAreaPart implements InterfaceC2508409lX {
    public static final C0AF6 Companion = new C0AF6();
    public static final InterfaceC21248117ym<PreviewAreaPart> META;
    public static final InterfaceC21252217zR meta_bold;
    public static final InterfaceC21252217zR meta_cuttable;
    public static final InterfaceC21252217zR meta_deleted;
    public static final InterfaceC21252217zR meta_fontSize;
    public static final InterfaceC21252217zR meta_font_color;
    public static final InterfaceC21252217zR meta_interval;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("bold")
    public Boolean _bold;

    @SerializedName("cuttable")
    public boolean _cuttable;

    @SerializedName("deleted")
    public boolean _deleted;

    @SerializedName("font_color")
    public String _fontColor;

    @SerializedName("fontSize")
    public Integer _fontSize;

    @SerializedName("interval")
    public Integer _interval;

    @SerializedName("text")
    public String _text;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Boolean getBold() {
        return this._bold;
    }

    public final boolean getCuttable() {
        return this._cuttable;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final boolean getDeleted() {
        return this._deleted;
    }

    public final String getFontColor() {
        return this._fontColor;
    }

    public final Integer getFontSize() {
        return this._fontSize;
    }

    public final Integer getInterval() {
        return this._interval;
    }

    public final String getText() {
        return this._text;
    }

    public final Boolean get_bold() {
        return this._bold;
    }

    public final boolean get_cuttable() {
        return this._cuttable;
    }

    public final boolean get_deleted() {
        return this._deleted;
    }

    public final String get_fontColor() {
        return this._fontColor;
    }

    public final Integer get_fontSize() {
        return this._fontSize;
    }

    public final Integer get_interval() {
        return this._interval;
    }

    public final String get_text() {
        return this._text;
    }

    public final void setBold(Boolean bool) {
        this._bold = bool;
    }

    public final void setCuttable(boolean z) {
        this._cuttable = z;
    }

    public final void setDeleted(boolean z) {
        this._deleted = z;
    }

    public final void setFontColor(String str) {
        this._fontColor = str;
    }

    public final void setFontSize(Integer num) {
        this._fontSize = num;
    }

    public final void setInterval(Integer num) {
        this._interval = num;
    }

    public final void setText(String str) {
        this._text = str;
    }

    public final void set_bold(Boolean bool) {
        this._bold = bool;
    }

    public final void set_cuttable(boolean z) {
        this._cuttable = z;
    }

    public final void set_deleted(boolean z) {
        this._deleted = z;
    }

    public final void set_fontColor(String str) {
        this._fontColor = str;
    }

    public final void set_fontSize(Integer num) {
        this._fontSize = num;
    }

    public final void set_interval(Integer num) {
        this._interval = num;
    }

    public final void set_text(String str) {
        this._text = str;
    }

    public PreviewAreaPart() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._fontSize = 0;
        this._interval = 0;
        this._bold = Boolean.FALSE;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("fontSize", 1, c260330A2a, null);
        meta_fontSize = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("interval", 2, c260330A2a, null);
        meta_interval = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
        meta_text = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("cuttable", 4, c260360A2d, null);
        meta_cuttable = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("deleted", 5, c260360A2d, null);
        meta_deleted = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("font_color", 6, c260390A2g, null);
        meta_font_color = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("bold", 7, c260360A2d, null);
        meta_bold = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewAreaPart.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewExtendAreaSyncData.Part");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(PreviewAreaPart.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewAreaPart(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._fontSize = 0;
        this._interval = 0;
        this._bold = Boolean.FALSE;
        getDataNode().initWith(reader, META);
    }
}
