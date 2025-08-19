package com.bytedance.android.livesdk.livecommerce.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C260640A3f;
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

@ProtoMessage("live.JumpUrl")
/* loaded from: classes51.dex */
public final class JumpUrl implements InterfaceC2508409lX {
    public static final C260640A3f Companion = new Object() { // from class: X.0A3f
    };
    public static final InterfaceC21248117ym<JumpUrl> META;
    public static final InterfaceC21252217zR meta_key;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_url;

    @SerializedName("key")
    public String _key;

    @SerializedName("text")
    public String _text;

    @SerializedName("url")
    public String _url;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JumpUrl(ProtoReader reader) {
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

    public final String getKey() {
        return this._key;
    }

    public final String getText() {
        return this._text;
    }

    public final String getUrl() {
        return this._url;
    }

    public final String get_key() {
        return this._key;
    }

    public final String get_text() {
        return this._text;
    }

    public final String get_url() {
        return this._url;
    }

    public final void setKey(String str) {
        this._key = str;
    }

    public final void setText(String str) {
        this._text = str;
    }

    public final void setUrl(String str) {
        this._url = str;
    }

    public final void set_key(String str) {
        this._key = str;
    }

    public final void set_text(String str) {
        this._text = str;
    }

    public final void set_url(String str) {
        this._url = str;
    }

    public JumpUrl() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3f] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("key", 1, c260390A2g, null);
        meta_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text", 2, c260390A2g, null);
        meta_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("url", 3, c260390A2g, null);
        meta_url = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(JumpUrl.class));
        C21247617yh c21247617yh = new C21247617yh("live.JumpUrl");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(JumpUrl.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
