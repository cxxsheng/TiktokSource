package com.bytedance.android.livesdkapi.depend.model.broadcast;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class CommonDot implements InterfaceC2508409lX {
    public static final C21247717yi h;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("id")
    public long b;

    @SerializedName("priority")
    public long c;

    @SerializedName("style")
    public long d;

    @SerializedName("appear_mode")
    public int e;

    @SerializedName("disappear_mode")
    public int f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> g;

    public final int getAppearMode() {
        return this.e;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final int getDisappearMode() {
        return this.f;
    }

    public final long getId() {
        return this.b;
    }

    public CommonDot() {
        this.a = new ReflectiveFlexDataNode(this);
        this.g = new LinkedHashMap();
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("priority", 2, c0a2z, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("style", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("appear_mode", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("disappear_mode", 5, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk(MiPushMessage.KEY_EXTRA, 99, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommonDot.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommonDot");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(CommonDot.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonDot(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.g = new LinkedHashMap();
        reflectiveFlexDataNode.initWith(reader, h);
    }
}
