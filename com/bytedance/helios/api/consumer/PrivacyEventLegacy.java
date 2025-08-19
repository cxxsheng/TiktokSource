package com.bytedance.helios.api.consumer;

import X.C025Z;
import X.C1247150iRy;
import X.C967330bAe;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use PrivacyEvent instead")
/* loaded from: classes21.dex */
public final class PrivacyEventLegacy extends PrivacyEvent {
    public String C1;
    public String H0;
    public List<? extends Object> H1;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public String f7554J;
    public int K;
    public String L;
    public int L0;
    public String L1;
    public String M;
    public Throwable N;

    /* renamed from: O, reason: collision with root package name */
    public String f7555O;
    public String P;
    public Set<String> P0;
    public List<String> P1;
    public boolean Q;
    public String R;
    public String S;
    public int T;
    public int T1;
    public long U;
    public final Map<String, Object> V;
    public String V0;
    public C1247150iRy V1;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public String f7556X;

    /* renamed from: Y, reason: collision with root package name */
    public long f7557Y;
    public boolean Z;
    public String b1;
    public Set<String> b2;
    public boolean g1;
    public String g2;
    public boolean p1;
    public String p2;
    public final ControlExtra u1;
    public Set<? extends Map<String, ?>> u2;
    public FrequencyExtra v1;
    public BPEAInfo v2;
    public AnchorExtra x1;
    public final List<C967330bAe> x2;
    public ClosureExtra y1;

    public static final class Companion {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public PrivacyEventLegacy() {
        long j = 0;
        int i = MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME;
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        Object[] objArr7 = 0 == true ? 1 : 0;
        Object[] objArr8 = 0 == true ? 1 : 0;
        Object[] objArr9 = 0 == true ? 1 : 0;
        Object[] objArr10 = 0 == true ? 1 : 0;
        Object[] objArr11 = 0 == true ? 1 : 0;
        Object[] objArr12 = 0 == true ? 1 : 0;
        Object[] objArr13 = 0 == true ? 1 : 0;
        Object[] objArr14 = 0 == true ? 1 : 0;
        Object[] objArr15 = 0 == true ? 1 : 0;
        Object[] objArr16 = 0 == true ? 1 : 0;
        Object[] objArr17 = 0 == true ? 1 : 0;
        Object[] objArr18 = 0 == true ? 1 : 0;
        this(null, objArr, 0, objArr2, objArr3, objArr4, 0 == true ? 1 : 0, objArr5, objArr6, 0 == true ? 1 : 0, j, objArr7, objArr8, j, 0 == true ? 1 : 0, objArr9, 0 == true ? 1 : 0, objArr10, objArr11, objArr12, objArr13, objArr14, objArr15, objArr16, objArr17, objArr18, -1, i);
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent, X.InterfaceC1247650iSm
    public final String getTag() {
        return "PrivacyEvent";
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final BPEAInfo LIZIZ() {
        return this.v2;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final Set<String> LIZJ() {
        return this.b2;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final List<C967330bAe> LIZLLL() {
        return this.x2;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final Throwable LJ() {
        return this.N;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJFF() {
        return this.S;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final int LJI() {
        return this.K;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJII() {
        return this.W;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJIIIIZZ() {
        return this.L;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJIIIZ() {
        return this.I;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJIIJ() {
        return this.M;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJIIJJI() {
        return this.H0;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJIIL() {
        return this.R;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJIILIIL() {
        return this.f7556X;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final FrequencyExtra LJIILJJIL() {
        return this.v1;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final Set<Map<String, ?>> LJIILL() {
        return this.u2;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJIILLIIL() {
        return this.p2;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final int LJIIZILJ() {
        return this.T1;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJIJ() {
        return this.L1;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final String LJIJI() {
        return this.f7554J;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final long LJIJJ() {
        return this.U;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final Set<String> LJIJJLI() {
        return this.P0;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final boolean LJIL() {
        return this.Z;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJIII() {
        this.f7556X = "SensitiveApiInterceptException";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyEvent(eventSource=");
        sb.append(this.I);
        sb.append(", eventId=");
        sb.append(this.K);
        sb.append(", resourceId=");
        sb.append(this.f7554J);
        sb.append(", eventName=");
        sb.append(this.L);
        sb.append(", eventSubType=");
        sb.append(this.M);
        sb.append(", startTime=");
        sb.append(this.U);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    /* renamed from: LJJIJIIJI, reason: merged with bridge method [inline-methods] */
    public final PrivacyEventLegacy LIZ() {
        return new PrivacyEventLegacy(this.I, this.f7554J, this.K, this.L, this.M, this.P, this.Q, this.R, this.S, this.T, this.U, new HashMap(this.V), this.f7556X, this.f7557Y, this.Z, this.H0, this.L0, this.V0, this.b1, this.u1, this.L1, this.b2, this.g2, this.p2, this.u2, this.v2, 2106605664, 263);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int iHashCode19;
        int iHashCode20;
        int iHashCode21;
        int iHashCode22;
        int iHashCode23;
        int iHashCode24;
        int iHashCode25;
        int iHashCode26;
        int iHashCode27;
        int iHashCode28;
        int iHashCode29;
        int iHashCode30;
        String str = this.I;
        int iHashCode31 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.f7554J;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (((i + iHashCode2) * 31) + this.K) * 31;
        String str3 = this.L;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.M;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        Throwable th = this.N;
        if (th != null) {
            iHashCode5 = th.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        String str5 = this.f7555O;
        if (str5 != null) {
            iHashCode6 = str5.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        String str6 = this.P;
        if (str6 != null) {
            iHashCode7 = str6.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        boolean z = this.Q;
        int i8 = 1;
        int i9 = z;
        if (z != 0) {
            i9 = 1;
        }
        int i10 = (i7 + i9) * 31;
        String str7 = this.R;
        if (str7 != null) {
            iHashCode8 = str7.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i11 = (i10 + iHashCode8) * 31;
        String str8 = this.S;
        if (str8 != null) {
            iHashCode9 = str8.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i12 = (((i11 + iHashCode9) * 31) + this.T) * 31;
        long j = this.U;
        int i13 = (i12 + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, Object> map = this.V;
        if (map != null) {
            iHashCode10 = map.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i14 = (i13 + iHashCode10) * 31;
        String str9 = this.W;
        if (str9 != null) {
            iHashCode11 = str9.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i15 = (i14 + iHashCode11) * 31;
        String str10 = this.f7556X;
        if (str10 != null) {
            iHashCode12 = str10.hashCode();
        } else {
            iHashCode12 = 0;
        }
        long j2 = this.f7557Y;
        int i16 = (((i15 + iHashCode12) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        boolean z2 = this.Z;
        int i17 = z2;
        if (z2 != 0) {
            i17 = 1;
        }
        int i18 = (i16 + i17) * 31;
        String str11 = this.H0;
        if (str11 != null) {
            iHashCode13 = str11.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int i19 = (((i18 + iHashCode13) * 31) + this.L0) * 31;
        Set<String> set = this.P0;
        if (set != null) {
            iHashCode14 = set.hashCode();
        } else {
            iHashCode14 = 0;
        }
        int i20 = (i19 + iHashCode14) * 31;
        String str12 = this.V0;
        if (str12 != null) {
            iHashCode15 = str12.hashCode();
        } else {
            iHashCode15 = 0;
        }
        int i21 = (i20 + iHashCode15) * 31;
        String str13 = this.b1;
        if (str13 != null) {
            iHashCode16 = str13.hashCode();
        } else {
            iHashCode16 = 0;
        }
        int i22 = (i21 + iHashCode16) * 31;
        boolean z3 = this.g1;
        int i23 = z3;
        if (z3 != 0) {
            i23 = 1;
        }
        int i24 = (i22 + i23) * 31;
        if (!this.p1) {
            i8 = 0;
        }
        int i25 = (i24 + i8) * 31;
        ControlExtra controlExtra = this.u1;
        if (controlExtra != null) {
            iHashCode17 = controlExtra.hashCode();
        } else {
            iHashCode17 = 0;
        }
        int i26 = (i25 + iHashCode17) * 31;
        FrequencyExtra frequencyExtra = this.v1;
        if (frequencyExtra != null) {
            iHashCode18 = frequencyExtra.hashCode();
        } else {
            iHashCode18 = 0;
        }
        int i27 = (i26 + iHashCode18) * 31;
        AnchorExtra anchorExtra = this.x1;
        if (anchorExtra != null) {
            iHashCode19 = anchorExtra.hashCode();
        } else {
            iHashCode19 = 0;
        }
        int i28 = (i27 + iHashCode19) * 31;
        ClosureExtra closureExtra = this.y1;
        if (closureExtra != null) {
            iHashCode20 = closureExtra.hashCode();
        } else {
            iHashCode20 = 0;
        }
        int i29 = (i28 + iHashCode20) * 31;
        String str14 = this.C1;
        if (str14 != null) {
            iHashCode21 = str14.hashCode();
        } else {
            iHashCode21 = 0;
        }
        int i30 = (i29 + iHashCode21) * 31;
        List<? extends Object> list = this.H1;
        if (list != null) {
            iHashCode22 = list.hashCode();
        } else {
            iHashCode22 = 0;
        }
        int i31 = (i30 + iHashCode22) * 31;
        String str15 = this.L1;
        if (str15 != null) {
            iHashCode23 = str15.hashCode();
        } else {
            iHashCode23 = 0;
        }
        int i32 = (i31 + iHashCode23) * 31;
        List<String> list2 = this.P1;
        if (list2 != null) {
            iHashCode24 = list2.hashCode();
        } else {
            iHashCode24 = 0;
        }
        int i33 = (((i32 + iHashCode24) * 31) + this.T1) * 31;
        C1247150iRy c1247150iRy = this.V1;
        if (c1247150iRy != null) {
            iHashCode25 = c1247150iRy.hashCode();
        } else {
            iHashCode25 = 0;
        }
        int i34 = (i33 + iHashCode25) * 31;
        Set<String> set2 = this.b2;
        if (set2 != null) {
            iHashCode26 = set2.hashCode();
        } else {
            iHashCode26 = 0;
        }
        int i35 = (i34 + iHashCode26) * 31;
        String str16 = this.g2;
        if (str16 != null) {
            iHashCode27 = str16.hashCode();
        } else {
            iHashCode27 = 0;
        }
        int i36 = (i35 + iHashCode27) * 31;
        String str17 = this.p2;
        if (str17 != null) {
            iHashCode28 = str17.hashCode();
        } else {
            iHashCode28 = 0;
        }
        int i37 = (i36 + iHashCode28) * 31;
        Set<? extends Map<String, ?>> set3 = this.u2;
        if (set3 != null) {
            iHashCode29 = set3.hashCode();
        } else {
            iHashCode29 = 0;
        }
        int i38 = (i37 + iHashCode29) * 31;
        BPEAInfo bPEAInfo = this.v2;
        if (bPEAInfo != null) {
            iHashCode30 = bPEAInfo.hashCode();
        } else {
            iHashCode30 = 0;
        }
        int i39 = (i38 + iHashCode30) * 31;
        List<C967330bAe> list3 = this.x2;
        if (list3 != null) {
            iHashCode31 = list3.hashCode();
        }
        return i39 + iHashCode31;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJ(BPEAInfo bPEAInfo) {
        this.v2 = bPEAInfo;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJI(Throwable th) {
        this.N = th;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJIFFI(String str) {
        this.W = str;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJII(String str) {
        this.M = str;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJIIJ(FrequencyExtra frequencyExtra) {
        this.v1 = frequencyExtra;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJIIJZLJL(Set<? extends Map<String, ?>> set) {
        this.u2 = set;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJIIZ(int i) {
        this.T1 = i;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJIJ(Set<String> set) {
        this.P0 = set;
    }

    @Override // com.bytedance.helios.api.consumer.PrivacyEvent
    public final void LJJIIZI(Throwable th) {
        if (th != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            this.f7555O = C025Z.LIZ(message, th);
            this.N = th;
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PrivacyEventLegacy) {
                PrivacyEventLegacy privacyEventLegacy = (PrivacyEventLegacy) obj;
                if (Intrinsics.areEqual(this.I, privacyEventLegacy.I) && Intrinsics.areEqual(this.f7554J, privacyEventLegacy.f7554J) && this.K == privacyEventLegacy.K && Intrinsics.areEqual(this.L, privacyEventLegacy.L) && Intrinsics.areEqual(this.M, privacyEventLegacy.M) && Intrinsics.areEqual(this.N, privacyEventLegacy.N) && Intrinsics.areEqual(this.f7555O, privacyEventLegacy.f7555O) && Intrinsics.areEqual(this.P, privacyEventLegacy.P) && this.Q == privacyEventLegacy.Q && Intrinsics.areEqual(this.R, privacyEventLegacy.R) && Intrinsics.areEqual(this.S, privacyEventLegacy.S) && this.T == privacyEventLegacy.T && this.U == privacyEventLegacy.U && Intrinsics.areEqual(this.V, privacyEventLegacy.V) && Intrinsics.areEqual(this.W, privacyEventLegacy.W) && Intrinsics.areEqual(this.f7556X, privacyEventLegacy.f7556X) && this.f7557Y == privacyEventLegacy.f7557Y && this.Z == privacyEventLegacy.Z && Intrinsics.areEqual(this.H0, privacyEventLegacy.H0) && this.L0 == privacyEventLegacy.L0 && Intrinsics.areEqual(this.P0, privacyEventLegacy.P0) && Intrinsics.areEqual(this.V0, privacyEventLegacy.V0) && Intrinsics.areEqual(this.b1, privacyEventLegacy.b1) && this.g1 == privacyEventLegacy.g1 && this.p1 == privacyEventLegacy.p1 && Intrinsics.areEqual(this.u1, privacyEventLegacy.u1) && Intrinsics.areEqual(this.v1, privacyEventLegacy.v1) && Intrinsics.areEqual(this.x1, privacyEventLegacy.x1) && Intrinsics.areEqual(this.y1, privacyEventLegacy.y1) && Intrinsics.areEqual(this.C1, privacyEventLegacy.C1) && Intrinsics.areEqual(this.H1, privacyEventLegacy.H1) && Intrinsics.areEqual(this.L1, privacyEventLegacy.L1) && Intrinsics.areEqual(this.P1, privacyEventLegacy.P1) && this.T1 == privacyEventLegacy.T1 && Intrinsics.areEqual(this.V1, privacyEventLegacy.V1) && Intrinsics.areEqual(this.b2, privacyEventLegacy.b2) && Intrinsics.areEqual(this.g2, privacyEventLegacy.g2) && Intrinsics.areEqual(this.p2, privacyEventLegacy.p2) && Intrinsics.areEqual(this.u2, privacyEventLegacy.u2) && Intrinsics.areEqual(this.v2, privacyEventLegacy.v2) && Intrinsics.areEqual(this.x2, privacyEventLegacy.x2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public /* synthetic */ PrivacyEventLegacy(String str, String str2, int i, String str3, String str4, String str5, boolean z, String str6, String str7, int i2, long j, Map map, String str8, long j2, boolean z2, String str9, int i3, String str10, String str11, ControlExtra controlExtra, String str12, Set set, String str13, String str14, Set set2, BPEAInfo bPEAInfo, int i4, int i5) {
        String str15;
        String str16;
        LinkedHashSet linkedHashSet;
        int i6;
        ArrayList arrayList;
        BPEAInfo bPEAInfo2 = bPEAInfo;
        Set linkedHashSet2 = set2;
        String str17 = str13;
        Map linkedHashMap = map;
        Set linkedHashSet3 = set;
        String str18 = str9;
        String str19 = str10;
        int i7 = i3;
        String str20 = str12;
        long j3 = j2;
        String str21 = str11;
        String str22 = str8;
        int i8 = i2;
        String str23 = str7;
        String str24 = str4;
        String str25 = str3;
        String str26 = str6;
        int i9 = i;
        String str27 = str2;
        boolean z3 = z;
        boolean z4 = z2;
        ControlExtra controlExtra2 = controlExtra;
        String str28 = str5;
        long j4 = j;
        String str29 = (i4 & 1) != 0 ? "bytex" : str;
        str27 = (i4 & 2) != 0 ? "" : str27;
        i9 = (i4 & 4) != 0 ? 0 : i9;
        str25 = (i4 & 8) != 0 ? "" : str25;
        str24 = (i4 & 16) != 0 ? "" : str24;
        if ((i4 & 64) != 0) {
            str15 = "";
        } else {
            str15 = null;
        }
        str28 = (i4 & 128) != 0 ? "" : str28;
        z3 = (i4 & 256) != 0 ? false : z3;
        str26 = (i4 & 512) != 0 ? "" : str26;
        str23 = (i4 & 1024) != 0 ? "" : str23;
        i8 = (i4 & 2048) != 0 ? 0 : i8;
        j4 = (i4 & 4096) != 0 ? 0L : j4;
        linkedHashMap = (i4 & 8192) != 0 ? new LinkedHashMap() : linkedHashMap;
        if ((i4 & 16384) != 0) {
            str16 = "";
        } else {
            str16 = null;
        }
        str22 = (32768 & i4) != 0 ? "" : str22;
        j3 = (65536 & i4) != 0 ? 0L : j3;
        z4 = (131072 & i4) != 0 ? false : z4;
        str18 = (262144 & i4) != 0 ? "" : str18;
        i7 = (524288 & i4) != 0 ? 2 : i7;
        if ((1048576 & i4) != 0) {
            linkedHashSet = new LinkedHashSet();
        } else {
            linkedHashSet = null;
        }
        str19 = (2097152 & i4) != 0 ? "" : str19;
        str21 = (4194304 & i4) != 0 ? "" : str21;
        controlExtra2 = (33554432 & i4) != 0 ? new ControlExtra(null, null, new Pair(Boolean.FALSE, null), null, null, new LinkedHashSet(), new LinkedHashSet(), new LinkedHashSet(), false, null, null, new LinkedHashMap()) : controlExtra2;
        str20 = (i4 & Integer.MIN_VALUE) != 0 ? "" : str20;
        if ((i5 & 2) != 0) {
            i6 = -3;
        } else {
            i6 = 0;
        }
        linkedHashSet3 = (i5 & 8) != 0 ? new LinkedHashSet() : linkedHashSet3;
        str17 = (i5 & 16) != 0 ? "" : str17;
        String str30 = (i5 & 32) == 0 ? str14 : "";
        linkedHashSet2 = (i5 & 64) != 0 ? new LinkedHashSet() : linkedHashSet2;
        bPEAInfo2 = (i5 & 128) != 0 ? null : bPEAInfo2;
        if ((i5 & 256) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        this(str29, str27, i9, str25, str24, null, str15, str28, z3, str26, str23, i8, j4, linkedHashMap, str16, str22, j3, z4, str18, i7, linkedHashSet, str19, str21, false, false, controlExtra2, null, null, null, null, null, str20, null, i6, null, linkedHashSet3, str17, str30, linkedHashSet2, bPEAInfo2, arrayList);
    }

    public PrivacyEventLegacy(String str, String str2, int i, String str3, String str4, Throwable th, String str5, String str6, boolean z, String str7, String str8, int i2, long j, Map<String, Object> map, String str9, String str10, long j2, boolean z2, String str11, int i3, Set<String> set, String str12, String str13, boolean z3, boolean z4, ControlExtra controlExtra, FrequencyExtra frequencyExtra, AnchorExtra anchorExtra, ClosureExtra closureExtra, String str14, List<? extends Object> list, String str15, List<String> list2, int i4, C1247150iRy c1247150iRy, Set<String> set2, String str16, String str17, Set<? extends Map<String, ?>> set3, BPEAInfo bPEAInfo, List<C967330bAe> list3) {
        super(null, 31);
        this.I = str;
        this.f7554J = str2;
        this.K = i;
        this.L = str3;
        this.M = str4;
        this.N = th;
        this.f7555O = str5;
        this.P = str6;
        this.Q = z;
        this.R = str7;
        this.S = str8;
        this.T = i2;
        this.U = j;
        this.V = map;
        this.W = str9;
        this.f7556X = str10;
        this.f7557Y = j2;
        this.Z = z2;
        this.H0 = str11;
        this.L0 = i3;
        this.P0 = set;
        this.V0 = str12;
        this.b1 = str13;
        this.g1 = z3;
        this.p1 = z4;
        this.u1 = controlExtra;
        this.v1 = frequencyExtra;
        this.x1 = anchorExtra;
        this.y1 = closureExtra;
        this.C1 = str14;
        this.H1 = list;
        this.L1 = str15;
        this.P1 = list2;
        this.T1 = i4;
        this.V1 = c1247150iRy;
        this.b2 = set2;
        this.g2 = str16;
        this.p2 = str17;
        this.u2 = set3;
        this.v2 = bPEAInfo;
        this.x2 = list3;
    }
}
