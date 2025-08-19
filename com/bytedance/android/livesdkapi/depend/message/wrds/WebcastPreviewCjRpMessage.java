package com.bytedance.android.livesdkapi.depend.message.wrds;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263610AEq;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewCjRpMessage")
/* loaded from: classes51.dex */
public final class WebcastPreviewCjRpMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C263610AEq Companion = new C263610AEq();
    public static final InterfaceC21248117ym<WebcastPreviewCjRpMessage> META;
    public static final InterfaceC21252217zR meta_cjrp;
    public static final InterfaceC21252217zR meta_common;

    @SerializedName("cjrp")
    public FansRedPacket _fansRedPacket;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final FansRedPacket getFansRedPacket() {
        return this._fansRedPacket;
    }

    public final FansRedPacket get_fansRedPacket() {
        return this._fansRedPacket;
    }

    public final void setFansRedPacket(FansRedPacket fansRedPacket) {
        this._fansRedPacket = fansRedPacket;
    }

    public final void set_fansRedPacket(FansRedPacket fansRedPacket) {
        this._fansRedPacket = fansRedPacket;
    }

    public WebcastPreviewCjRpMessage() {
        this.type = MessageType.PREVIEW_FANS_RED_PACKET_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("cjrp", 1, new C21247617yh("webcast.im.PreviewCjRpMessage.CjRp"), AFLambdaS301S0000000_5.get$arr$(2489));
        meta_cjrp = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 2, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2490));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WebcastPreviewCjRpMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewCjRpMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(WebcastPreviewCjRpMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebcastPreviewCjRpMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.PREVIEW_FANS_RED_PACKET_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
