package com.bytedance.android.livesdkapi.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2552209sb;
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
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameImage")
/* loaded from: classes51.dex */
public final class GameImage implements InterfaceC2508409lX {
    public static final C2552209sb Companion = new C2552209sb();
    public static final InterfaceC21248117ym<GameImage> META;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_rotation;
    public static final InterfaceC21252217zR meta_uri;
    public static final InterfaceC21252217zR meta_url_list;
    public static final InterfaceC21252217zR meta_width;

    @SerializedName("height")
    public int _height;

    @SerializedName("rotation")
    public int _rotation;

    @SerializedName("uri")
    public String _uri;

    @SerializedName("url_list")
    public List<String> _urls;

    @SerializedName("width")
    public int _width;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameImage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._urls == null) {
            this._urls = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getHeight() {
        return this._height;
    }

    public final int getRotation() {
        return this._rotation;
    }

    public final String getUri() {
        return this._uri;
    }

    public final List<String> getUrls() {
        return this._urls;
    }

    public final int getWidth() {
        return this._width;
    }

    public final int get_height() {
        return this._height;
    }

    public final int get_rotation() {
        return this._rotation;
    }

    public final String get_uri() {
        return this._uri;
    }

    public final List<String> get_urls() {
        return this._urls;
    }

    public final int get_width() {
        return this._width;
    }

    public final void setHeight(int i) {
        this._height = i;
    }

    public final void setRotation(int i) {
        this._rotation = i;
    }

    public final void setUri(String str) {
        this._uri = str;
    }

    public final void setUrls(List<String> list) {
        this._urls = list;
    }

    public final void setWidth(int i) {
        this._width = i;
    }

    public final void set_height(int i) {
        this._height = i;
    }

    public final void set_rotation(int i) {
        this._rotation = i;
    }

    public final void set_uri(String str) {
        this._uri = str;
    }

    public final void set_urls(List<String> list) {
        this._urls = list;
    }

    public final void set_width(int i) {
        this._width = i;
    }

    public GameImage() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("url_list", 1, new C1607280rop(c260390A2g), null);
        meta_url_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("uri", 2, c260390A2g, null);
        meta_uri = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("width", 4, c0a2z, null);
        meta_width = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("height", 3, c0a2z, null);
        meta_height = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rotation", 5, c0a2z, null);
        meta_rotation = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameImage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameImage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(GameImage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
