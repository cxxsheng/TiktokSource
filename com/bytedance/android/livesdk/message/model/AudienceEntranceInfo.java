package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.AudienceEntranceInfo")
/* loaded from: classes51.dex */
public final class AudienceEntranceInfo implements InterfaceC2508409lX {
    public static final C21247717yi v;

    @SerializedName("interact_type")
    public long a;

    @SerializedName("elem_id")
    public String b;

    @SerializedName("start_id")
    public long c;

    @SerializedName("status")
    public long d;

    @SerializedName("name")
    public String e;

    @SerializedName("icon")
    public ImageModel f;

    @SerializedName("check_entrance_visitable")
    public boolean g;

    @SerializedName("schema_url")
    public String h;

    @SerializedName("source")
    public long i;

    @SerializedName("punish_status")
    public int j;

    @SerializedName("audience_join_enable")
    public boolean k;

    @SerializedName("score_enable")
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("im_extra")
    public String f6877m;

    @SerializedName("log_extra")
    public String n;

    @SerializedName("entrance_extra")
    public String o;

    @SerializedName("start_page_query")
    public Map<String, String> p;

    @SerializedName("visible_type")
    public int q;

    @SerializedName("entrance_schema_url")
    public String r;

    @IgnoreProtoFieldCheck
    @SerializedName(MiPushMessage.KEY_EXTRA)
    @IgnoreProtoDecode
    public String s;

    /* renamed from: t, reason: collision with root package name */
    @IgnoreProtoFieldCheck
    @SerializedName(Constants.APP_ID)
    @IgnoreProtoDecode
    public String f6878t;
    public final transient ReflectiveFlexDataNode u;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.u;
    }

    public AudienceEntranceInfo() {
        this.e = "";
        this.h = "";
        this.q = 2;
        this.u = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("interact_type", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("elem_id", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("start_id", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("status", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("name", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("icon", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1315));
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("check_entrance_visitable", 7, c260360A2d, null);
        C21247917yk c21247917yk8 = new C21247917yk("schema_url", 9, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("source", 10, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("punish_status", 11, c260330A2a, null);
        C21247917yk c21247917yk11 = new C21247917yk("audience_join_enable", 12, c260360A2d, null);
        C21247917yk c21247917yk12 = new C21247917yk("score_enable", 13, c260360A2d, null);
        C21247917yk c21247917yk13 = new C21247917yk("im_extra", 97, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("log_extra", 98, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("entrance_extra", 99, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("start_page_query", 100, new C1607300ror(c260390A2g, c260390A2g), null);
        C21247917yk c21247917yk17 = new C21247917yk("visible_type", 101, c260330A2a, null);
        C21247917yk c21247917yk18 = new C21247917yk("entrance_schema_url", 102, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk3, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk15, c21247917yk9, c21247917yk16, c21247917yk11, c21247917yk14, c21247917yk13, c21247917yk18, c21247917yk5, c21247917yk8, c21247917yk17, c21247917yk12, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AudienceEntranceInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AudienceEntranceInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 18);
        v = new C21247717yi(AudienceEntranceInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudienceEntranceInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.e = "";
        this.h = "";
        this.q = 2;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.u = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, v);
        if (this.p == null) {
            this.p = new LinkedHashMap();
        }
    }
}
