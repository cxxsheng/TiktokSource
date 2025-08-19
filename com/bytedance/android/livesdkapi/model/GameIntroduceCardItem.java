package com.bytedance.android.livesdkapi.model;

import X.C0A2Z;
import X.C1607280rop;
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
import com.bytedance.android.livesdkapi.depend.IntroduceCardType;
import com.bytedance.android.livesdkapi.depend.IntroduceShowType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.AnchorIntroduceItem")
/* loaded from: classes51.dex */
public final class GameIntroduceCardItem implements InterfaceC2508409lX {
    public static final C21247717yi C;

    @SerializedName("game_introduction_url")
    public String A;
    public final transient ReflectiveFlexDataNode B;

    @SerializedName("introduce_download_info")
    public Text a;

    @SerializedName("game_image")
    public String b;

    @SerializedName("game_name")
    public String c;

    @SerializedName("game_download_url")
    public String d;

    @SerializedName("game_trace_info")
    public String e;

    @SerializedName("game_tag_names")
    public List<String> f;

    @SerializedName("android_sale_point")
    public String g;

    @SerializedName("game_background_color")
    public String h;

    @SerializedName("introduce_time_limit")
    public int i;

    @SerializedName("introduce_start_time")
    public long j;

    @SerializedName("introduce_stop_type")
    public int k;

    @SerializedName("introduce_stop_message")
    public Text l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("game_id")
    public String f6983m;

    @SerializedName("android_version")
    public String n;

    @SerializedName("company_name")
    public String o;

    @SerializedName("android_authorization_url")
    public String p;

    @SerializedName("android_privacy_url")
    public String q;

    @SerializedName("download_extra")
    public String r;

    @SerializedName("download_count")
    public Long s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("animate_start_time")
    public int f6984t;

    @SerializedName("animate_duration")
    public int u;

    @SerializedName("is_show_animate")
    public boolean v;

    @SerializedName("anti_hijack_content")
    public String w;

    @SerializedName("anti_hijack_image")
    public String x;

    @SerializedName("has_platform_gift")
    public boolean y;

    @SerializedName("has_group_task")
    public boolean z;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.B;
    }

    public GameIntroduceCardItem() {
        IntroduceCardType introduceCardType = IntroduceCardType.GAME;
        IntroduceShowType introduceShowType = IntroduceShowType.MANUAL;
        this.i = -1;
        this.j = -1L;
        this.k = -1;
        this.s = 0L;
        this.f6984t = 3;
        this.u = 5;
        this.A = "";
        this.B = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("introduce_download_info", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(3188));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("game_image", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("game_name", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("game_download_url", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("game_trace_info", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("game_tag_names", 6, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk7 = new C21247917yk("android_sale_point", 37, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("game_background_color", 7, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("introduce_time_limit", 8, c260330A2a, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("introduce_start_time", 9, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("introduce_stop_type", 10, c260330A2a, null);
        C21247917yk c21247917yk12 = new C21247917yk("introduce_stop_message", 11, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(3189));
        C21247917yk c21247917yk13 = new C21247917yk("game_id", 12, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("android_version", 20, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("company_name", 14, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("android_authorization_url", 17, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("android_privacy_url", 16, c260390A2g, null);
        C21247917yk c21247917yk18 = new C21247917yk("download_extra", 15, c260390A2g, null);
        C21247917yk c21247917yk19 = new C21247917yk("download_count", 23, c0a2z, null);
        C21247917yk c21247917yk20 = new C21247917yk("animate_start_time", 25, c0a2z, null);
        C21247917yk c21247917yk21 = new C21247917yk("animate_duration", 26, c0a2z, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk22 = new C21247917yk("is_show_animate", 24, c260360A2d, null);
        C21247917yk c21247917yk23 = new C21247917yk("anti_hijack_content", 27, c260390A2g, null);
        C21247917yk c21247917yk24 = new C21247917yk("anti_hijack_image", 28, c260390A2g, null);
        C21247917yk c21247917yk25 = new C21247917yk("has_platform_gift", 31, c260360A2d, null);
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk16, c21247917yk18, new C21247917yk("game_introduction_url", 43, c260390A2g, null), c21247917yk2, c21247917yk11, c21247917yk14, c21247917yk17, c21247917yk22, c21247917yk3, c21247917yk12, c21247917yk21, new C21247917yk("has_group_task", 33, c260360A2d, null), c21247917yk6, c21247917yk8, c21247917yk23, c21247917yk13, c21247917yk5, c21247917yk25, c21247917yk10, c21247917yk4, c21247917yk19, c21247917yk7, c21247917yk, c21247917yk20, c21247917yk15, c21247917yk24, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameIntroduceCardItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.AnchorIntroduceItem");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 27);
        C = new C21247717yi(GameIntroduceCardItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameIntroduceCardItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IntroduceCardType introduceCardType = IntroduceCardType.GAME;
        IntroduceShowType introduceShowType = IntroduceShowType.MANUAL;
        this.i = -1;
        this.j = -1L;
        this.k = -1;
        this.s = 0L;
        this.f6984t = 3;
        this.u = 5;
        this.A = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.B = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, C);
        if (this.f == null) {
            this.f = new ArrayList();
        }
    }
}
