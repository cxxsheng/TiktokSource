package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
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

@ProtoMessage("webcast.im.PublicAreaHoverMessage")
/* loaded from: classes51.dex */
public final class PublicAreaHoverMessage extends BaseLiveMessage implements IPublicAreaHoverMessage, InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("hover_icon")
    public ImageModel a;

    @SerializedName("public_area_common")
    public PublicAreaCommon b;
    public final transient ReflectiveFlexDataNode c;

    @SerializedName(Scene.SCENE_SERVICE)
    public String d;

    @SerializedName("priority")
    public int e;

    @SerializedName("hover_height")
    public int f;

    @SerializedName("main_content")
    public String g;

    @SerializedName("secondary_content")
    public String h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final int getHeight() {
        return this.f;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final int getHoverPriority() {
        return this.e;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final String getMainContent() {
        return this.g;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final String getScene() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final String getSubContent() {
        return this.h;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final void setHeight(int i2) {
        this.f = i2;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final void setHoverPriority(int i2) {
        this.e = i2;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final void setMainContent(String str) {
        this.g = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final void setScene(String str) {
        this.d = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final void setSubContent(String str) {
        this.h = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicAreaHoverMessage
    public final IImageModel getHoverImage() {
        return this.a;
    }

    public PublicAreaHoverMessage() {
        this.type = MessageType.PUBLIC_AREA_HOVER;
        this.c = new ReflectiveFlexDataNode(this);
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        PublicAreaCommon publicAreaCommon = this.b;
        if (publicAreaCommon == null) {
            PublicAreaCommon publicAreaCommon2 = new PublicAreaCommon();
            this.b = publicAreaCommon2;
            return publicAreaCommon2;
        }
        return publicAreaCommon;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 7, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("priority", 8, c260330A2a, null);
        C21247917yk c21247917yk3 = new C21247917yk("hover_height", 6, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("main_content", 3, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("secondary_content", 4, c260390A2g, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2060)), c21247917yk3, c21247917yk4, new C21247917yk("hover_icon", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2061)), c21247917yk2, new C21247917yk("public_area_common", 2, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2062)), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PublicAreaHoverMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PublicAreaHoverMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 8);
        i = new C21247717yi(PublicAreaHoverMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PublicAreaHoverMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.PUBLIC_AREA_HOVER;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}
