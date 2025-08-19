package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.GamePlayStatusMessage")
/* loaded from: classes51.dex */
public final class GamePlayStatusMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("status")
    public int a;

    @SerializedName("play_id")
    public long b;

    @SerializedName("audit_deny_toast")
    public String c;

    @SerializedName("toast")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public GamePlayStatusMessage() {
        this.type = MessageType.PLAY_TOGETHER_SERVICE_STATUS_CHANGED_MESSAGE;
        this.c = "";
        this.d = "";
        this.e = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePlayStatusMessage(status=");
        sb.append(this.a);
        sb.append(", playId=");
        sb.append(this.b);
        sb.append(", auditDenyToast='");
        sb.append(this.c);
        sb.append("', toast='");
        sb.append(this.d);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("status", 2, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("play_id", 3, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("toast", 5, c260390A2g, null), c21247917yk2, new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1492)), new C21247917yk("audit_deny_toast", 4, c260390A2g, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GamePlayStatusMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GamePlayStatusMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        f = new C21247717yi(GamePlayStatusMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GamePlayStatusMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.PLAY_TOGETHER_SERVICE_STATUS_CHANGED_MESSAGE;
        this.c = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
