package com.bytedance.android.livesdkapi.depend.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2469109fC;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.VideoCard")
/* loaded from: classes51.dex */
public final class VideoCard implements InterfaceC2508409lX {
    public static final C21247717yi r;

    @SerializedName("card_type")
    public int a;

    @SerializedName("cover_url")
    public String b;

    @SerializedName("schema")
    public String c;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String d;

    @SerializedName("sub_title")
    public String e;

    @SerializedName("uid")
    public String f;

    @SerializedName("rid")
    public String g;

    @SerializedName("epid")
    public String h;

    @SerializedName("tag")
    public String i;

    @SerializedName("creator_id")
    public String j;

    @SerializedName("size")
    public C2469109fC k;

    @SerializedName("background_url")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("card_id")
    public String f6974m;

    @SerializedName("video_resource")
    public String n;

    @SerializedName("link_type")
    public int o;
    public final transient ReflectiveFlexDataNode p;

    @SerializedName("creator_open_id")
    public String q;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.p;
    }

    public VideoCard() {
        this.p = new ReflectiveFlexDataNode(this);
        this.q = "";
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("card_type", 1, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("cover_url", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("schema", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("sub_title", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("uid", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("rid", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("epid", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("tag", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("creator_id", 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("size", 11, new C21247617yh("webcast.im.VideoSize"), AFLambdaS301S0000000_5.get$arr$(2464));
        C21247917yk c21247917yk12 = new C21247917yk("background_url", 12, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("card_id", 13, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("video_resource", 14, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("link_type", 15, c260330A2a, null);
        C21247917yk c21247917yk16 = new C21247917yk("creator_open_id", 5001, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk12, c21247917yk8, c21247917yk16, c21247917yk, c21247917yk4, c21247917yk7, c21247917yk13, c21247917yk15, c21247917yk6, c21247917yk14, c21247917yk11, c21247917yk10, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VideoCard.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VideoCard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        r = new C21247717yi(VideoCard.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoCard(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.p = reflectiveFlexDataNode;
        this.q = "";
        reflectiveFlexDataNode.initWith(reader, r);
    }
}
