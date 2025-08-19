package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2470609fR;
import X.C260330A2a;
import X.C260360A2d;
import X.C260370A2e;
import X.C260390A2g;
import X.C262010A8m;
import X.C268450AXg;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import android.text.TextUtils;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;

@ProtoMessage("webcast.data.KtvSongStruct")
/* loaded from: classes51.dex */
public final class KtvMusic implements InterfaceC2508409lX {
    public static final Companion I = new Companion();

    /* renamed from: J, reason: collision with root package name */
    public static final C21247717yi f6879J;

    @SerializedName("total_order_with_cur_anchor")
    public int A;

    @SerializedName("challenge_info")
    public ChallengeInfo B;

    @SerializedName("song_copyright")
    public List<Integer> C;

    @SerializedName("real_time_chorus_info")
    public RealTimeChorusInfo D;

    @SerializedName("recommend_real_time_chorus_infos")
    public List<C262010A8m> E;

    @SerializedName("karaoke_copyrighted_app_ids")
    public List<Long> F;

    @SerializedName("global_copyright_region_info")
    public Map<Long, C2470609fR> G;
    public final transient ReflectiveFlexDataNode H;

    @SerializedName("id")
    public long a;

    @SerializedName("id_str")
    public String b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;

    @SerializedName("author")
    public String d;

    @SerializedName("lyric_type")
    public int e;

    @SerializedName("song_url")
    public String f;

    @SerializedName("lyric_url_list")
    public List<String> g;

    @SerializedName("duration")
    public long h;

    @SerializedName("preview_start_time")
    public float i;

    @SerializedName("personal_song_info")
    public PersonalSongInfo j;

    @SerializedName("want_listen_info")
    public WantListenInfo k;

    @SerializedName("new_cover_url")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("full_track")
    public C268450AXg f6880m;

    @SerializedName("accompaniment_track")
    public C268450AXg n;

    @SerializedName("midi_url")
    public String o;

    @SerializedName("is_favorite")
    public boolean p;

    @SerializedName("order_info")
    public OrderInfo q;

    @SerializedName("tags")
    public List<String> r;

    @SerializedName("ext")
    public Map<String, String> s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("extra_json")
    public String f6881t;

    @SerializedName("music_climax")
    public List<MusicInterval> u;

    @SerializedName("segments")
    public List<MusicInterval> v;

    @SerializedName("song_type")
    public int w;

    @SerializedName("add_song_source")
    public String x;

    @SerializedName("global_total_order")
    public long y;

    @SerializedName("artist_ids")
    public List<Long> z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvMusic)) {
            return false;
        }
        KtvMusic ktvMusic = (KtvMusic) obj;
        return this.a == ktvMusic.a && Intrinsics.areEqual(this.b, ktvMusic.b) && Intrinsics.areEqual(this.c, ktvMusic.c) && Intrinsics.areEqual(this.d, ktvMusic.d) && this.e == ktvMusic.e && Intrinsics.areEqual(this.f, ktvMusic.f) && Intrinsics.areEqual(this.g, ktvMusic.g) && this.h == ktvMusic.h && Float.compare(this.i, ktvMusic.i) == 0 && Intrinsics.areEqual(this.j, ktvMusic.j) && Intrinsics.areEqual(this.k, ktvMusic.k) && Intrinsics.areEqual(this.l, ktvMusic.l) && Intrinsics.areEqual(this.f6880m, ktvMusic.f6880m) && Intrinsics.areEqual(this.n, ktvMusic.n) && Intrinsics.areEqual(this.o, ktvMusic.o) && this.p == ktvMusic.p && Intrinsics.areEqual(this.q, ktvMusic.q) && Intrinsics.areEqual(this.r, ktvMusic.r) && Intrinsics.areEqual(this.s, ktvMusic.s) && Intrinsics.areEqual(this.f6881t, ktvMusic.f6881t) && Intrinsics.areEqual(this.u, ktvMusic.u) && Intrinsics.areEqual(this.v, ktvMusic.v) && this.w == ktvMusic.w && Intrinsics.areEqual(this.x, ktvMusic.x) && this.y == ktvMusic.y && Intrinsics.areEqual(this.z, ktvMusic.z) && this.A == ktvMusic.A && Intrinsics.areEqual(this.B, ktvMusic.B) && Intrinsics.areEqual(this.C, ktvMusic.C) && Intrinsics.areEqual(this.D, ktvMusic.D) && Intrinsics.areEqual(this.E, ktvMusic.E) && Intrinsics.areEqual(this.F, ktvMusic.F) && Intrinsics.areEqual(this.G, ktvMusic.G);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.H;
    }

    public final int hashCode() {
        long j = this.a;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.b.hashCode()) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.e) * 31;
        String str3 = this.f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.g;
        int iHashCode5 = list == null ? 0 : list.hashCode();
        long j2 = this.h;
        int iFloatToIntBits = (((((iHashCode4 + iHashCode5) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.i)) * 31;
        PersonalSongInfo personalSongInfo = this.j;
        int iHashCode6 = (iFloatToIntBits + (personalSongInfo == null ? 0 : personalSongInfo.hashCode())) * 31;
        WantListenInfo wantListenInfo = this.k;
        int iHashCode7 = (iHashCode6 + (wantListenInfo == null ? 0 : wantListenInfo.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C268450AXg c268450AXg = this.f6880m;
        int iHashCode9 = (iHashCode8 + (c268450AXg == null ? 0 : c268450AXg.hashCode())) * 31;
        C268450AXg c268450AXg2 = this.n;
        int iHashCode10 = (iHashCode9 + (c268450AXg2 == null ? 0 : c268450AXg2.hashCode())) * 31;
        String str5 = this.o;
        int iHashCode11 = (((iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.p ? 1231 : 1237)) * 31;
        OrderInfo orderInfo = this.q;
        int iHashCode12 = (iHashCode11 + (orderInfo == null ? 0 : orderInfo.hashCode())) * 31;
        List<String> list2 = this.r;
        int iHashCode13 = (iHashCode12 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, String> map = this.s;
        int iHashCode14 = (iHashCode13 + (map == null ? 0 : map.hashCode())) * 31;
        String str6 = this.f6881t;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<MusicInterval> list3 = this.u;
        int iHashCode16 = (iHashCode15 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<MusicInterval> list4 = this.v;
        int iHashCode17 = (((iHashCode16 + (list4 == null ? 0 : list4.hashCode())) * 31) + this.w) * 31;
        String str7 = this.x;
        int iHashCode18 = str7 == null ? 0 : str7.hashCode();
        long j3 = this.y;
        int i = (((iHashCode17 + iHashCode18) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        List<Long> list5 = this.z;
        int iHashCode19 = (((i + (list5 == null ? 0 : list5.hashCode())) * 31) + this.A) * 31;
        ChallengeInfo challengeInfo = this.B;
        int iHashCode20 = (iHashCode19 + (challengeInfo == null ? 0 : challengeInfo.hashCode())) * 31;
        List<Integer> list6 = this.C;
        int iHashCode21 = (iHashCode20 + (list6 == null ? 0 : list6.hashCode())) * 31;
        RealTimeChorusInfo realTimeChorusInfo = this.D;
        int iHashCode22 = (iHashCode21 + (realTimeChorusInfo == null ? 0 : realTimeChorusInfo.hashCode())) * 31;
        List<C262010A8m> list7 = this.E;
        int iHashCode23 = (iHashCode22 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<Long> list8 = this.F;
        int iHashCode24 = (iHashCode23 + (list8 == null ? 0 : list8.hashCode())) * 31;
        Map<Long, C2470609fR> map2 = this.G;
        return iHashCode24 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String LIZIZ() {
        return this.x;
    }

    public final List<Long> LIZJ() {
        return this.z;
    }

    public final ChallengeInfo LIZLLL() {
        return this.B;
    }

    public final List<Integer> LJ() {
        return this.C;
    }

    public final List<Long> LJFF() {
        return this.F;
    }

    public final Map<String, String> LJI() {
        return this.s;
    }

    public final Map<Long, C2470609fR> LJIIIIZZ() {
        return this.G;
    }

    public final C268450AXg LJIIIZ() {
        return this.n;
    }

    public final String LJIIJ() {
        return this.d;
    }

    public final long LJIIJJI() {
        return this.h;
    }

    public final C268450AXg LJIIL() {
        return this.f6880m;
    }

    public final long LJIILIIL() {
        return this.a;
    }

    public final String LJIILJJIL() {
        return this.b;
    }

    public final int LJIILL() {
        return this.e;
    }

    public final List<String> LJIILLIIL() {
        return this.g;
    }

    public final List<MusicInterval> LJIIZILJ() {
        return this.u;
    }

    public final String LJIJ() {
        return this.l;
    }

    public final float LJIJI() {
        return this.i;
    }

    public final String LJIJJ() {
        return this.c;
    }

    public final String LJIJJLI() {
        return this.o;
    }

    public final int LJIL() {
        return this.w;
    }

    public final OrderInfo LJJ() {
        return this.q;
    }

    public final OrderInfo LJJI() {
        return this.q;
    }

    public final PersonalSongInfo LJJII() {
        return this.j;
    }

    public final RealTimeChorusInfo LJJIII() {
        return this.D;
    }

    public final List<C262010A8m> LJJIIJ() {
        return this.E;
    }

    public final int LJJIIJZLJL() {
        return this.w;
    }

    public final WantListenInfo LJJIIZ() {
        return this.k;
    }

    public final boolean LJJIIZI() {
        return this.p;
    }

    public final String getExtraJson() {
        return this.f6881t;
    }

    public final long getId() {
        return this.a;
    }

    public final List<String> getTags() {
        return this.r;
    }

    public final String getCoverUrl() {
        String str = this.l;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getTitle() {
        String str = this.c;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final MusicInterval LJII() {
        List<MusicInterval> list = this.u;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                List<MusicInterval> list2 = this.u;
                Intrinsics.checkNotNull(list2);
                return list2.get(0);
            }
        }
        return new MusicInterval();
    }

    public final String LJJIFFI() {
        IInteractiveSongUserInfo topUserFlex;
        String idString;
        OrderInfo orderInfo = this.q;
        if (orderInfo == null || (topUserFlex = orderInfo.getTopUserFlex()) == null || (idString = topUserFlex.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    public KtvMusic() {
        this(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[id=");
        sb.append(this.a);
        sb.append(",title=");
        sb.append(this.c);
        sb.append(",lyrics_type=");
        sb.append(this.e);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("id_str", 33, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("author", 3, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("lyric_type", 4, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("song_url", 5, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("lyric_url_list", 6, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk8 = new C21247917yk("duration", 7, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("preview_start_time", 10, C260370A2e.LIZJ, null);
        C21247917yk c21247917yk10 = new C21247917yk("personal_song_info", 38, new C21247617yh("webcast.data.KtvSongStruct.PersonalSongInfo"), new AObjectS15S0000000_5(302));
        C21247917yk c21247917yk11 = new C21247917yk("want_listen_info", 41, new C21247617yh("webcast.data.KtvSongStruct.WantListenInfo"), new AObjectS15S0000000_5(312));
        C21247917yk c21247917yk12 = new C21247917yk("new_cover_url", 13, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("full_track", 11, new C21247617yh("webcast.data.KtvSongStruct.AudioInfo"), new AObjectS15S0000000_5(315));
        C21247917yk c21247917yk14 = new C21247917yk("accompaniment_track", 12, new C21247617yh("webcast.data.KtvSongStruct.AudioInfo"), new AObjectS15S0000000_5(318));
        C21247917yk c21247917yk15 = new C21247917yk("midi_url", 14, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("is_favorite", 15, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk17 = new C21247917yk("order_info", 16, new C21247617yh("webcast.data.KtvSongStruct.OrderInfo"), new AObjectS15S0000000_5(ReportExperiment.MASK_REPORT));
        C21247917yk c21247917yk18 = new C21247917yk("tags", 17, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk19 = new C21247917yk("ext", 18, new C1607300ror(c260390A2g, c260390A2g), null);
        C21247917yk c21247917yk20 = new C21247917yk("extra_json", 44, c260390A2g, null);
        C21247917yk c21247917yk21 = new C21247917yk("music_climax", 19, new C1607280rop(new C21247617yh("webcast.data.MusicInterval")), new AObjectS15S0000000_5(244));
        C21247917yk c21247917yk22 = new C21247917yk("segments", 22, new C1607280rop(new C21247617yh("webcast.data.MusicInterval")), new AObjectS15S0000000_5(247));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk23 = new C21247917yk("song_type", 28, c260330A2a, null);
        C21247917yk c21247917yk24 = new C21247917yk("add_song_source", 29, c260390A2g, null);
        C21247917yk c21247917yk25 = new C21247917yk("global_total_order", 31, c0a2z, null);
        C21247917yk c21247917yk26 = new C21247917yk("artist_ids", 32, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk27 = new C21247917yk("total_order_with_cur_anchor", 30, c0a2z, null);
        C21247917yk c21247917yk28 = new C21247917yk("challenge_info", 42, new C21247617yh("webcast.data.KtvSongStruct.ChallengeInfo"), new AObjectS15S0000000_5(250));
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk16, c21247917yk10, c21247917yk13, c21247917yk25, c21247917yk14, c21247917yk27, c21247917yk3, c21247917yk6, new C21247917yk("song_copyright", 34, new C1607280rop(c260330A2a), null), new C21247917yk("global_copyright_region_info", 47, new C1607300ror(c0a2z, new C21247617yh("webcast.data.KtvSongStruct.RegionList")), new AObjectS15S0000000_5(308)), c21247917yk22, c21247917yk8, c21247917yk26, c21247917yk21, c21247917yk24, c21247917yk7, new C21247917yk("recommend_real_time_chorus_infos", 45, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct.RecommendRealTimeChorusInfo")), new AObjectS15S0000000_5(306)), c21247917yk2, c21247917yk11, new C21247917yk("karaoke_copyrighted_app_ids", 46, new C1607280rop(c0a2z), null), c21247917yk, c21247917yk9, c21247917yk19, c21247917yk28, c21247917yk4, c21247917yk23, new C21247917yk("real_time_chorus_info", 43, new C21247617yh("webcast.data.KtvSongStruct.RealTimeChorusInfo"), new AObjectS15S0000000_5(253)), c21247917yk17, c21247917yk18, c21247917yk12, c21247917yk5, c21247917yk15, c21247917yk20};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvMusic.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvSongStruct");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 33);
        f6879J = new C21247717yi(KtvMusic.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void LIZ(int i) {
        this.e = i;
    }

    public final void LJJIJLIJ(String str) {
        this.x = str;
    }

    public final void LJJIL(List<Long> list) {
        this.F = list;
    }

    public final void LJJIZ(Map<String, String> map) {
        this.s = map;
    }

    public final void LJJJ(boolean z) {
        this.p = z;
    }

    public final void LJJJI(Map<Long, C2470609fR> map) {
        this.G = map;
    }

    public final void LJJJIL(String str) {
        this.d = str;
    }

    public final void LJJJJ(long j) {
        this.h = j;
    }

    public final void LJJJJI(long j) {
        this.a = j;
    }

    public final void LJJJJJ(int i) {
        this.e = i;
    }

    public final void LJJJJJL(List<String> list) {
        this.g = list;
    }

    public final void LJJJJL(String str) {
        this.c = str;
    }

    public final void LJJJJLI(String str) {
        this.o = str;
    }

    public final void LJJJJLL(OrderInfo orderInfo) {
        this.q = orderInfo;
    }

    public final void LJJJJZ(RealTimeChorusInfo realTimeChorusInfo) {
        this.D = realTimeChorusInfo;
    }

    public final void LJJJJZI(int i) {
        this.w = i;
    }

    public final void LJJJLIIL(WantListenInfo wantListenInfo) {
        this.k = wantListenInfo;
    }

    public final void setId(long j) {
        this.a = j;
    }

    public static final class Companion {
        public static C21247717yi LIZ() {
            return KtvMusic.f6879J;
        }

        public final long getCurrentMusicDuration(KtvMusic ktvMusic) {
            return LIZIZ(ktvMusic);
        }

        public static long LIZJ(KtvMusic ktvMusic) {
            MusicInterval musicIntervalLJII;
            if (LIZLLL(ktvMusic) && ktvMusic != null && (musicIntervalLJII = ktvMusic.LJII()) != null) {
                return musicIntervalLJII.getStartMs();
            }
            return 0L;
        }

        public static long LIZIZ(KtvMusic ktvMusic) {
            long j;
            MusicInterval musicIntervalLJII;
            if (LIZLLL(ktvMusic)) {
                if (ktvMusic != null && (musicIntervalLJII = ktvMusic.LJII()) != null) {
                    j = musicIntervalLJII.c;
                } else {
                    j = 60000;
                }
                return RangesKt___RangesKt.coerceAtMost(j, 60000L) / 1000;
            }
            if (ktvMusic != null) {
                return ktvMusic.LJIIJJI();
            }
            return 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[PHI: r2
          0x002b: PHI (r2v1 boolean) = (r2v0 boolean), (r2v3 boolean), (r2v3 boolean) binds: [B:22:0x0035, B:8:0x0017, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean LIZLLL(com.bytedance.android.livesdk.message.model.KtvMusic r4) {
            /*
                r3 = 0
                if (r4 == 0) goto L31
                java.util.List r1 = r4.LJ()
                if (r1 == 0) goto L34
                r0 = 5
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                boolean r2 = r1.contains(r0)
            L12:
                com.bytedance.android.livesdk.message.model.OrderInfo r0 = r4.LJJ()
                r1 = 1
                if (r0 == 0) goto L2b
                com.bytedance.android.livesdk.message.model.OrderInfo r0 = r4.LJJ()
                if (r0 == 0) goto L32
                com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo r0 = r0.getTopUserFlex()
                if (r0 == 0) goto L32
                boolean r0 = r0.isSupportHighRiskHandleVersion()
                if (r0 != r1) goto L32
            L2b:
                r0 = 1
            L2c:
                if (r2 == 0) goto L31
                if (r0 == 0) goto L31
                r3 = 1
            L31:
                return r3
            L32:
                r0 = 0
                goto L2c
            L34:
                r2 = 0
                if (r4 == 0) goto L2b
                goto L12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.message.model.KtvMusic.Companion.LIZLLL(com.bytedance.android.livesdk.message.model.KtvMusic):boolean");
        }

        public final long getRealProgress(KtvMusic ktvMusic, long j) {
            return RangesKt___RangesKt.coerceAtLeast(j - LIZJ(ktvMusic), 0L);
        }

        public final void mergeExtraInfo(KtvMusic target, KtvMusic other) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(other, "other");
            if (target.LJI() == null) {
                target.LJJIZ(new HashMap());
            }
            if (other.LJI() != null) {
                Map<String, String> mapLJI = other.LJI();
                Intrinsics.checkNotNull(mapLJI);
                for (Map.Entry<String, String> entry : mapLJI.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    Map<String, String> mapLJI2 = target.LJI();
                    Intrinsics.checkNotNull(mapLJI2);
                    if (!mapLJI2.containsKey(key)) {
                        Map<String, String> mapLJI3 = target.LJI();
                        Intrinsics.checkNotNull(mapLJI3);
                        mapLJI3.put(key, value);
                    }
                }
            }
        }
    }

    public final void LJJJJIZL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final boolean LJJIJIIJIL(KtvMusic ktvMusic) {
        if (ktvMusic != null && ktvMusic.a == this.a && Intrinsics.areEqual(LJJIFFI(), ktvMusic.LJJIFFI())) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIL(KtvMusic ktvMusic) {
        if (ktvMusic != null && Intrinsics.areEqual(ktvMusic.b, this.b) && Intrinsics.areEqual(LJJIFFI(), ktvMusic.LJJIFFI())) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJ(String str) {
        OrderInfo orderInfo = this.q;
        if (orderInfo != null) {
            Intrinsics.checkNotNull(orderInfo);
            if (orderInfo.getTopUserFlex() != null) {
                OrderInfo orderInfo2 = this.q;
                Intrinsics.checkNotNull(orderInfo2);
                IInteractiveSongUserInfo topUserFlex = orderInfo2.getTopUserFlex();
                Intrinsics.checkNotNull(topUserFlex);
                if (TextUtils.equals(topUserFlex.getIdString(), str)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJIJL(String currentUserId) {
        IInteractiveSongUserInfo topUserFlex;
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        OrderInfo orderInfo = this.q;
        if (orderInfo != null) {
            String idString = null;
            if (orderInfo.getTopUserFlex() != null) {
                OrderInfo orderInfo2 = this.q;
                if (orderInfo2 != null && (topUserFlex = orderInfo2.getTopUserFlex()) != null) {
                    idString = topUserFlex.getIdString();
                }
                return Intrinsics.areEqual(currentUserId, idString);
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvMusic(ProtoReader reader) {
        this(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.H = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f6879J);
    }

    public final boolean LJJIJIIJI(KtvMusic ktvMusic) {
        if (ktvMusic == null) {
            return false;
        }
        if (this == ktvMusic) {
            return true;
        }
        if (!Intrinsics.areEqual(KtvMusic.class, KtvMusic.class) || this.a != ktvMusic.a || !Intrinsics.areEqual(this.j, ktvMusic.j) || !Intrinsics.areEqual(this.k, ktvMusic.k) || !Intrinsics.areEqual(this.B, ktvMusic.B) || !Intrinsics.areEqual(this.E, ktvMusic.E)) {
            return false;
        }
        return true;
    }

    public KtvMusic(long j, String mIdStr, String str, String str2, int i, String str3, List<String> list, long j2, float f, PersonalSongInfo personalSongInfo, WantListenInfo wantListenInfo, String str4, C268450AXg c268450AXg, C268450AXg c268450AXg2, String str5, boolean z, OrderInfo orderInfo, List<String> list2, Map<String, String> map, String str6, List<MusicInterval> list3, List<MusicInterval> list4, int i2, String str7, long j3, List<Long> list5, int i3, ChallengeInfo challengeInfo, List<Integer> list6, RealTimeChorusInfo realTimeChorusInfo, List<C262010A8m> list7, List<Long> list8, Map<Long, C2470609fR> map2) {
        Intrinsics.checkNotNullParameter(mIdStr, "mIdStr");
        this.a = j;
        this.b = mIdStr;
        this.c = str;
        this.d = str2;
        this.e = i;
        this.f = str3;
        this.g = list;
        this.h = j2;
        this.i = f;
        this.j = personalSongInfo;
        this.k = wantListenInfo;
        this.l = str4;
        this.f6880m = c268450AXg;
        this.n = c268450AXg2;
        this.o = str5;
        this.p = z;
        this.q = orderInfo;
        this.r = list2;
        this.s = map;
        this.f6881t = str6;
        this.u = list3;
        this.v = list4;
        this.w = i2;
        this.x = str7;
        this.y = j3;
        this.z = list5;
        this.A = i3;
        this.B = challengeInfo;
        this.C = list6;
        this.D = realTimeChorusInfo;
        this.E = list7;
        this.F = list8;
        this.G = map2;
        this.H = new ReflectiveFlexDataNode(this);
    }
}
