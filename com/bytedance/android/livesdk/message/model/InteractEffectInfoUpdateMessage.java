package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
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

@ProtoMessage("webcast.im.InteractEffectMessage")
/* loaded from: classes51.dex */
public final class InteractEffectInfoUpdateMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("effect_id")
    public long a;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String b;

    @SerializedName("tea_log")
    public String c;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public long d;

    @SerializedName("arg1")
    public long e;

    @SerializedName("arg2")
    public long f;

    @SerializedName("arg3")
    public String g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public InteractEffectInfoUpdateMessage() {
        this.type = MessageType.INTERACT_EFFECT_INFO_UPDATE_MESSAGE;
        this.b = "";
        this.c = "";
        this.g = "";
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("effect_id", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 3, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("tea_log", 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 5, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("arg1", 6, c0a2z, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("arg3", 8, c260390A2g, null), new C21247917yk("arg2", 7, c0a2z, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1581)), c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractEffectInfoUpdateMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractEffectMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 8);
        i = new C21247717yi(InteractEffectInfoUpdateMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractEffectInfoUpdateMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.INTERACT_EFFECT_INFO_UPDATE_MESSAGE;
        this.b = "";
        this.c = "";
        this.g = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}
