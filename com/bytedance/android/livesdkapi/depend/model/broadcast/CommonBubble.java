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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class CommonBubble implements InterfaceC2508409lX {
    public static final C21247717yi k;
    public Function0<Unit> a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("id")
    public long c;

    @SerializedName("priority")
    public long d;

    @SerializedName("text")
    public String e;

    @SerializedName("icon")
    public String f;

    @SerializedName("schema")
    public String g;

    @SerializedName("appear_mode")
    public int h;

    @SerializedName("disappear_mode")
    public int i;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> j;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public final Map<String, String> getExtra() {
        return this.j;
    }

    public final String getIcon() {
        return this.f;
    }

    public final long getId() {
        return this.c;
    }

    public final long getPriority() {
        return this.d;
    }

    public final String getSchema() {
        return this.g;
    }

    public final String getText() {
        return this.e;
    }

    public final String getSubItemName() {
        return getExtra().get("sub_item_name");
    }

    public CommonBubble() {
        this.b = new ReflectiveFlexDataNode(this);
        this.e = "";
        this.f = "";
        this.g = "";
        this.j = new LinkedHashMap();
    }

    public final int getDuration() {
        String str = getExtra().get("delay_time");
        if (str != null) {
            return Integer.parseInt(str);
        }
        return 5;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("priority", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("icon", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("schema", 5, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("appear_mode", 6, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("disappear_mode", 7, c260330A2a, null);
        C21247917yk c21247917yk8 = new C21247917yk(MiPushMessage.KEY_EXTRA, 99, new C1607300ror(c260390A2g, c260390A2g), null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk8, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommonBubble.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommonBubble");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        k = new C21247717yi(CommonBubble.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setOnClickAction(Function0<Unit> function0) {
        this.a = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonBubble(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        this.e = "";
        this.f = "";
        this.g = "";
        this.j = new LinkedHashMap();
        reflectiveFlexDataNode.initWith(reader, k);
    }
}
