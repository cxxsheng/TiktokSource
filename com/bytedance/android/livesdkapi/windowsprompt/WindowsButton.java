package com.bytedance.android.livesdkapi.windowsprompt;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2557909tW;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class WindowsButton implements InterfaceC2508409lX {
    public static final C2557909tW Companion = new C2557909tW();
    public static final InterfaceC21248117ym<WindowsButton> META;
    public static final InterfaceC21252217zR meta_button_schema_url;
    public static final InterfaceC21252217zR meta_button_text;

    @SerializedName("button_schema_url")
    public String _buttonSchemaUrl;

    @SerializedName("button_text")
    public String _buttonText;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WindowsButton(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getButtonSchemaUrl() {
        return this._buttonSchemaUrl;
    }

    public final String getButtonText() {
        return this._buttonText;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String get_buttonSchemaUrl() {
        return this._buttonSchemaUrl;
    }

    public final String get_buttonText() {
        return this._buttonText;
    }

    public final void setButtonSchemaUrl(String str) {
        this._buttonSchemaUrl = str;
    }

    public final void setButtonText(String str) {
        this._buttonText = str;
    }

    public final void set_buttonSchemaUrl(String str) {
        this._buttonSchemaUrl = str;
    }

    public final void set_buttonText(String str) {
        this._buttonText = str;
    }

    public WindowsButton() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("button_text", 1, c260390A2g, null);
        meta_button_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("button_schema_url", 2, c260390A2g, null);
        meta_button_schema_url = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WindowsButton.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.WindowsPrompt.WindowsButton");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(WindowsButton.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
