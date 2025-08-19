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
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PullStreamChangeMessage")
/* loaded from: classes51.dex */
public final class PullStreamChangeMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String a;

    @SerializedName("sub_scene")
    public final String b;

    @SerializedName("random_milliseconds")
    public final long c;
    public final transient ReflectiveFlexDataNode d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PullStreamChangeMessage)) {
            return false;
        }
        PullStreamChangeMessage pullStreamChangeMessage = (PullStreamChangeMessage) obj;
        return Intrinsics.areEqual(this.a, pullStreamChangeMessage.a) && Intrinsics.areEqual(this.b, pullStreamChangeMessage.b) && this.c == pullStreamChangeMessage.c;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.c;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PullStreamChangeMessage(scene=");
        sb.append(this.a);
        sb.append(", subScene=");
        sb.append(this.b);
        sb.append(", random=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LJIILJJIL() {
        return this.c;
    }

    public final String getScene() {
        return this.a;
    }

    public final String getSubScene() {
        return this.b;
    }

    public PullStreamChangeMessage() {
        this(null, null, 0L);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 2, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("sub_scene", 3, c260390A2g, null), new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2063)), new C21247917yk("random_milliseconds", 4, C260330A2a.LIZJ, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PullStreamChangeMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PullStreamChangeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        e = new C21247717yi(PullStreamChangeMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PullStreamChangeMessage(ProtoReader reader) {
        this(null, null, 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.PULL_STREAM_CHANGE;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public PullStreamChangeMessage(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.type = MessageType.PULL_STREAM_CHANGE;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
