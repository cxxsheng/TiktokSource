package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.C09PZ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PictureTextStyle")
/* loaded from: classes51.dex */
public final class PictureTextStyle implements InterfaceC2508409lX {
    public static final C09PZ Companion = new C09PZ();
    public static final InterfaceC21248117ym<PictureTextStyle> META;
    public static final InterfaceC21252217zR meta_picture;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_sub_text;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("picture")
    public ImageModel _picture;

    @SerializedName("schema")
    public String _schema;

    @SerializedName("sub_text")
    public Text _subText;

    @SerializedName("text")
    public Text _text;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PictureTextStyle(ProtoReader reader) {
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

    public final ImageModel getPicture() {
        return this._picture;
    }

    public final String getSchema() {
        return this._schema;
    }

    public final Text getSubText() {
        return this._subText;
    }

    public final Text getText() {
        return this._text;
    }

    public final ImageModel get_picture() {
        return this._picture;
    }

    public final String get_schema() {
        return this._schema;
    }

    public final Text get_subText() {
        return this._subText;
    }

    public final Text get_text() {
        return this._text;
    }

    public final void setPicture(ImageModel imageModel) {
        this._picture = imageModel;
    }

    public final void setSchema(String str) {
        this._schema = str;
    }

    public final void setSubText(Text text) {
        this._subText = text;
    }

    public final void setText(Text text) {
        this._text = text;
    }

    public final void set_picture(ImageModel imageModel) {
        this._picture = imageModel;
    }

    public final void set_schema(String str) {
        this._schema = str;
    }

    public final void set_subText(Text text) {
        this._subText = text;
    }

    public final void set_text(Text text) {
        this._text = text;
    }

    public PictureTextStyle() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2396));
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sub_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2395));
        meta_sub_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("picture", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2394));
        meta_picture = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("schema", 4, C260390A2g.LIZJ, null);
        meta_schema = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PictureTextStyle.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PictureTextStyle");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(PictureTextStyle.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
