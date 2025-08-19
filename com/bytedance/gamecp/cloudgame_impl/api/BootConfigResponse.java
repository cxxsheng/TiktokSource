package com.bytedance.gamecp.cloudgame_impl.api;

import X.C125K;
import X.C126Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2459009dZ;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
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

@ProtoMessage("webcast.gameplay.cloudgaming.CloudgamingBootConfigResponse.Data")
/* loaded from: classes35.dex */
public final class BootConfigResponse implements InterfaceC2508409lX {
    public static final C21247717yi B;
    public final transient ReflectiveFlexDataNode A;

    @SerializedName("not_allowed")
    public boolean a;

    @SerializedName("not_allowed_reason")
    public String b;

    @SerializedName("use_time_s")
    public int c;

    @SerializedName("limit_time_s")
    public int d;

    @SerializedName("map_play_config")
    public C2459009dZ e;

    @SerializedName("has_full_game")
    public boolean f;

    @SerializedName("hume_channel_id")
    public String g;

    @SerializedName("click_id_nature")
    public String h;

    @SerializedName("promote_game_id")
    public String i;

    @SerializedName("cg_gameid")
    public String j;

    @SerializedName("announcement_popup")
    public List<AnnouncementPopup> k;

    @SerializedName("if_new_launch")
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("play_time")
    public int f7528m;

    @SerializedName("hit_sidebar_ab_test")
    public boolean n;

    @IgnoreProtoFieldCheck
    @SerializedName("expect_kbps")
    public int o;

    @IgnoreProtoFieldCheck
    @SerializedName("expect_resolution")
    public String p;

    @IgnoreProtoFieldCheck
    @SerializedName("expect_fps")
    public int q;

    @IgnoreProtoFieldCheck
    @SerializedName("expect_pod_type")
    public String r;

    @IgnoreProtoFieldCheck
    @SerializedName("cg_user_type_v2")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    @IgnoreProtoFieldCheck
    @SerializedName("have_new_gift")
    public boolean f7529t;

    @IgnoreProtoFieldCheck
    @SerializedName("welfare_reminder")
    public List<Object> u;

    @IgnoreProtoFieldCheck
    @SerializedName("related_pkg_names")
    public List<String> v;

    @IgnoreProtoFieldCheck
    @SerializedName("game_popup")
    public List<C125K> w;

    @IgnoreProtoFieldCheck
    @SerializedName("block_init_type")
    public Integer x;

    @IgnoreProtoFieldCheck
    @SerializedName("client_key")
    public String y;

    @IgnoreProtoFieldCheck
    @SerializedName("enjoy_pay_info")
    public C126Z z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BootConfigResponse)) {
            return false;
        }
        BootConfigResponse bootConfigResponse = (BootConfigResponse) obj;
        return this.a == bootConfigResponse.a && Intrinsics.areEqual(this.b, bootConfigResponse.b) && this.c == bootConfigResponse.c && this.d == bootConfigResponse.d && Intrinsics.areEqual(this.e, bootConfigResponse.e) && this.f == bootConfigResponse.f && Intrinsics.areEqual(this.g, bootConfigResponse.g) && Intrinsics.areEqual(this.h, bootConfigResponse.h) && Intrinsics.areEqual(this.i, bootConfigResponse.i) && Intrinsics.areEqual(this.j, bootConfigResponse.j) && Intrinsics.areEqual(this.k, bootConfigResponse.k) && this.l == bootConfigResponse.l && this.f7528m == bootConfigResponse.f7528m && this.n == bootConfigResponse.n && this.o == bootConfigResponse.o && Intrinsics.areEqual(this.p, bootConfigResponse.p) && this.q == bootConfigResponse.q && Intrinsics.areEqual(this.r, bootConfigResponse.r) && Intrinsics.areEqual(this.s, bootConfigResponse.s) && this.f7529t == bootConfigResponse.f7529t && Intrinsics.areEqual(this.u, bootConfigResponse.u) && Intrinsics.areEqual(this.v, bootConfigResponse.v) && Intrinsics.areEqual(this.w, bootConfigResponse.w) && Intrinsics.areEqual(this.x, bootConfigResponse.x) && Intrinsics.areEqual(this.y, bootConfigResponse.y) && Intrinsics.areEqual(this.z, bootConfigResponse.z);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.A;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a ? 1231 : 1237) * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d) * 31;
        C2459009dZ c2459009dZ = this.e;
        int iHashCode2 = (((iHashCode + (c2459009dZ == null ? 0 : c2459009dZ.hashCode())) * 31) + (this.f ? 1231 : 1237)) * 31;
        String str = this.g;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<AnnouncementPopup> list = this.k;
        int iHashCode7 = (((((((((((((((iHashCode6 + (list == null ? 0 : list.hashCode())) * 31) + (this.l ? 1231 : 1237)) * 31) + this.f7528m) * 31) + (this.n ? 1231 : 1237)) * 31) + this.o) * 31) + this.p.hashCode()) * 31) + this.q) * 31) + this.r.hashCode()) * 31;
        String str5 = this.s;
        int iHashCode8 = (((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.f7529t ? 1231 : 1237)) * 31;
        List<Object> list2 = this.u;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.v;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C125K> list4 = this.w;
        int iHashCode11 = (iHashCode10 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num = this.x;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.y;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        C126Z c126z = this.z;
        return iHashCode13 + (c126z != null ? c126z.hashCode() : 0);
    }

    public final String toString() {
        return "BootConfigResponse(notAllowed=" + this.a + ", notAllowedReason=" + this.b + ", useTime=" + this.c + ", limitTime=" + this.d + ", mapPlayConfig=" + this.e + ", hasFullGame=" + this.f + ", humeChannelId=" + this.g + ", clickIdNature=" + this.h + ", unifiedGameId=" + this.i + ", cgGameId=" + this.j + ", announcementPopup=" + this.k + ", isNewLaunch=" + this.l + ", historyGameDuration=" + this.f7528m + ", inSidebarRevisitAbTest=" + this.n + ", expectKbps=" + this.o + ", expectResolution=" + this.p + ", expectFps=" + this.q + ", expectPodType=" + this.r + ", userTypeV2=" + this.s + ", haveNewGift=" + this.f7529t + ", welfareReminderConfig=" + this.u + ", relatedPkgList=" + this.v + ", gamePopup=" + this.w + ", blockInitType=" + this.x + ", clientKey=" + this.y + ", enjoyPlayInfo=" + this.z + ')';
    }

    public BootConfigResponse() {
        this(false, "", 0, 0, null, false, null, null, null, null, null, false, 0, false, 0, "", 0, "", null, false, null, null, null, null, null, null);
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("not_allowed", 1, c260360A2d, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("not_allowed_reason", 2, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("use_time_s", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("limit_time_s", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("map_play_config", 5, new C21247617yh("webcast.gameplay.cloudgaming.MapPlayConfig"), AFLambdaS301S0000000_5.get$arr$(3199));
        C21247917yk c21247917yk6 = new C21247917yk("has_full_game", 6, c260360A2d, null);
        C21247917yk c21247917yk7 = new C21247917yk("hume_channel_id", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("click_id_nature", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("promote_game_id", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("cg_gameid", 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("announcement_popup", 14, new C1607280rop(new C21247617yh("webcast.gameplay.cloudgaming.AnnouncementPopup")), AFLambdaS301S0000000_5.get$arr$(3198));
        C21247917yk c21247917yk12 = new C21247917yk("if_new_launch", 11, c260360A2d, null);
        C21247917yk c21247917yk13 = new C21247917yk("play_time", 12, c260330A2a, null);
        C21247917yk c21247917yk14 = new C21247917yk("hit_sidebar_ab_test", 13, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk9, c21247917yk10, c21247917yk14, c21247917yk11, c21247917yk13, c21247917yk6, c21247917yk2, c21247917yk12, c21247917yk8, c21247917yk7, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BootConfigResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.cloudgaming.CloudgamingBootConfigResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        B = new C21247717yi(BootConfigResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BootConfigResponse(ProtoReader reader) {
        this(false, "", 0, 0, null, false, null, null, null, null, null, false, 0, false, 0, "", 0, "", null, false, null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.A = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, B);
    }

    public BootConfigResponse(boolean z, String notAllowedReason, int i, int i2, C2459009dZ c2459009dZ, boolean z2, String str, String str2, String str3, String str4, List<AnnouncementPopup> list, boolean z3, int i3, boolean z4, int i4, String expectResolution, int i5, String expectPodType, String str5, boolean z5, List<Object> list2, List<String> list3, List<C125K> list4, Integer num, String str6, C126Z c126z) {
        Intrinsics.checkNotNullParameter(notAllowedReason, "notAllowedReason");
        Intrinsics.checkNotNullParameter(expectResolution, "expectResolution");
        Intrinsics.checkNotNullParameter(expectPodType, "expectPodType");
        this.a = z;
        this.b = notAllowedReason;
        this.c = i;
        this.d = i2;
        this.e = c2459009dZ;
        this.f = z2;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = list;
        this.l = z3;
        this.f7528m = i3;
        this.n = z4;
        this.o = i4;
        this.p = expectResolution;
        this.q = i5;
        this.r = expectPodType;
        this.s = str5;
        this.f7529t = z5;
        this.u = list2;
        this.v = list3;
        this.w = list4;
        this.x = num;
        this.y = str6;
        this.z = c126z;
        this.A = new ReflectiveFlexDataNode(this);
    }
}
