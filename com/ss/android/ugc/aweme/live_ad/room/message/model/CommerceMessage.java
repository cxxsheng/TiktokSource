package com.ss.android.ugc.aweme.live_ad.room.message.model;

import X.AbstractC2572609vt;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2419709Tk;
import X.C260390A2g;
import X.InterfaceC1427060n89;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.CommerceMessage")
/* loaded from: classes51.dex */
public final class CommerceMessage extends AbstractC2572609vt implements InterfaceC1427060n89, InterfaceC2508409lX {
    public static final C2419709Tk Companion = new Object() { // from class: X.09Tk
    };
    public static final InterfaceC21248117ym<CommerceMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_message_type;
    public transient FlexDataNode dataNode;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String msgContent;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public long msgType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommerceMessage(ProtoReader reader) {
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

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getIntType() {
        return 2001;
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.EXTERNAL_COMMERCE;
    }

    @Override // X.InterfaceC1427060n89
    public String getMessageContent() {
        return this.msgContent;
    }

    @Override // X.InterfaceC1427060n89
    public long getMessageType() {
        return this.msgType;
    }

    public CommerceMessage() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09Tk] */
    static {
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C0A2Z.LIZJ, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, C260390A2g.LIZJ, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(3214));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommerceMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommerceMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(CommerceMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
