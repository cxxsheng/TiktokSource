package com.bytedance.android.livesdkapi.depend.model.live.pay;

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
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ContentInfo implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("content_id")
    public long a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("tag_type")
    public String c;

    @SerializedName("content_id_str")
    public String contentIdStr;

    @SerializedName("lastest")
    public int d;

    @SerializedName("total")
    public int e;

    @SerializedName("category")
    public String f;

    @SerializedName("view_right")
    public long g;
    public final transient ReflectiveFlexDataNode h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public ContentInfo() {
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("content_id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("tag_type", 3, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("lastest", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("total", 5, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("category", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("view_right", 7, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("content_id_str", 8, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk8, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ContentInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ContentInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 8);
        i = new C21247717yi(ContentInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
