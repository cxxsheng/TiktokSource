package com.bytedance.android.livesdkapi.windowsprompt;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2558009tX;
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
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class WindowsPrompt implements InterfaceC2508409lX {
    public static final C2558009tX Companion = new C2558009tX();
    public static final InterfaceC21248117ym<WindowsPrompt> META;
    public static final InterfaceC21252217zR meta_body_text;
    public static final InterfaceC21252217zR meta_button_info;
    public static final InterfaceC21252217zR meta_title_text;

    @SerializedName("body_text")
    public String _bodyText;

    @SerializedName("button_info")
    public List<WindowsButton> _buttonInfo;

    @SerializedName("title_text")
    public String _titleText;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WindowsPrompt(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._buttonInfo == null) {
            this._buttonInfo = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getBodyText() {
        return this._bodyText;
    }

    public final List<WindowsButton> getButtonInfo() {
        return this._buttonInfo;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getTitleText() {
        return this._titleText;
    }

    public final String get_bodyText() {
        return this._bodyText;
    }

    public final List<WindowsButton> get_buttonInfo() {
        return this._buttonInfo;
    }

    public final String get_titleText() {
        return this._titleText;
    }

    public final void setBodyText(String str) {
        this._bodyText = str;
    }

    public final void setButtonInfo(List<WindowsButton> list) {
        this._buttonInfo = list;
    }

    public final void setTitleText(String str) {
        this._titleText = str;
    }

    public final void set_bodyText(String str) {
        this._bodyText = str;
    }

    public final void set_buttonInfo(List<WindowsButton> list) {
        this._buttonInfo = list;
    }

    public final void set_titleText(String str) {
        this._titleText = str;
    }

    public static final Type meta_button_info$_anonymous_() {
        WindowsButton.Companion.getClass();
        return WindowsButton.META;
    }

    public WindowsPrompt() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("title_text", 1, c260390A2g, null);
        meta_title_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("body_text", 2, c260390A2g, null);
        meta_body_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("button_info", 3, new C1607280rop(new C21247617yh("webcast.api.interaction.WindowsPrompt.WindowsButton")), new AObjectS15S0000000_5(955));
        meta_button_info = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WindowsPrompt.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.WindowsPrompt");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(WindowsPrompt.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
