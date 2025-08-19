package com.bytedance.android.livesdk.wrds.syncdata.highlight;

import X.AbstractC1595250rVQ;
import X.C09PX;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.HighlightDataCommonPictureText")
/* loaded from: classes51.dex */
public final class HighlightDataCommonPictureText extends AbstractC1595250rVQ implements InterfaceC2508409lX {
    public static final C09PX Companion = new C09PX();
    public static final InterfaceC21248117ym<HighlightDataCommonPictureText> META;
    public static final InterfaceC21252217zR meta_content_id;
    public static final InterfaceC21252217zR meta_picture_text_style;
    public static final InterfaceC21252217zR meta_pin_common;
    public static final InterfaceC21252217zR meta_pin_id;
    public static final InterfaceC21252217zR meta_scene;

    @SerializedName("content_id")
    public String _contentId;

    @SerializedName("picture_text_style")
    public PictureTextStyle _pictureTextStyle;

    @SerializedName("pin_common")
    public PinCommon _pinCommon;

    @SerializedName("pin_id")
    public long _pinId;

    @SerializedName(Scene.SCENE_SERVICE)
    public String _scene;
    public final String commentContent;
    public transient FlexDataNode dataNode;
    public final long messageId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HighlightDataCommonPictureText(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getContentId() {
        return this._contentId;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final PictureTextStyle getPictureTextStyle() {
        return this._pictureTextStyle;
    }

    public final PinCommon getPinCommon() {
        return this._pinCommon;
    }

    public final long getPinId() {
        return this._pinId;
    }

    public final String getScene() {
        return this._scene;
    }

    public final String get_contentId() {
        return this._contentId;
    }

    public final PictureTextStyle get_pictureTextStyle() {
        return this._pictureTextStyle;
    }

    public final PinCommon get_pinCommon() {
        return this._pinCommon;
    }

    public final long get_pinId() {
        return this._pinId;
    }

    public final String get_scene() {
        return this._scene;
    }

    public final void setContentId(String str) {
        this._contentId = str;
    }

    public final void setPictureTextStyle(PictureTextStyle pictureTextStyle) {
        this._pictureTextStyle = pictureTextStyle;
    }

    public final void setPinCommon(PinCommon pinCommon) {
        this._pinCommon = pinCommon;
    }

    public final void setPinId(long j) {
        this._pinId = j;
    }

    public final void setScene(String str) {
        this._scene = str;
    }

    public final void set_contentId(String str) {
        this._contentId = str;
    }

    public final void set_pictureTextStyle(PictureTextStyle pictureTextStyle) {
        this._pictureTextStyle = pictureTextStyle;
    }

    public final void set_pinCommon(PinCommon pinCommon) {
        this._pinCommon = pinCommon;
    }

    public final void set_pinId(long j) {
        this._pinId = j;
    }

    public final void set_scene(String str) {
        this._scene = str;
    }

    @Override // X.InterfaceC1595370rVc
    public String getCommentContent() {
        return this.commentContent;
    }

    @Override // X.InterfaceC1595370rVc
    public long getMessageId() {
        return this.messageId;
    }

    public HighlightDataCommonPictureText() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public String getUniqueKey() {
        return String.valueOf(getPinId());
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260390A2g, null);
        meta_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pin_id", 2, C0A2Z.LIZJ, null);
        meta_pin_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("content_id", 3, c260390A2g, null);
        meta_content_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("picture_text_style", 10, new C21247617yh("webcast.im.PictureTextStyle"), AFLambdaS301S0000000_5.get$arr$(2375));
        meta_picture_text_style = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pin_common", 255, new C21247617yh("webcast.im.PinCommon"), AFLambdaS301S0000000_5.get$arr$(2376));
        meta_pin_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(HighlightDataCommonPictureText.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HighlightDataCommonPictureText");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(HighlightDataCommonPictureText.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
