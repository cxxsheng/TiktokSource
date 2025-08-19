package com.bytedance.helios.api.consumer;

import X.C0ITF;
import X.C967330bAe;
import X.InterfaceC1247650iSm;
import android.util.Pair;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes21.dex */
public class PrivacyEvent implements InterfaceC1247650iSm, C0ITF {
    public String A;
    public final List<C967330bAe> B;
    public final Lazy C;
    public final String D;
    public String E;
    public int F;
    public String G;
    public String H;
    public Set<? extends Map<String, ?>> a;
    public String b;
    public String c;
    public String d;
    public long e;
    public Set<String> f;
    public BPEAInfo g;
    public Set<String> h;
    public transient Object i;
    public Set<String> j;
    public List<String> k;
    public Set<? extends Object> l;

    /* renamed from: m, reason: collision with root package name */
    public FrequencyExtra f7552m;
    public Object[] n;
    public Map<String, ? extends Object> o;
    public boolean p;
    public Pair<Boolean, Object> q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f7553t;
    public String u;
    public String v;
    public Throwable w;
    public String x;
    public String y;
    public int z;

    public PrivacyEvent() {
        this(null, 31);
    }

    @Override // X.InterfaceC1247650iSm
    public String getTag() {
        return "PrivacyEvent";
    }

    public BPEAInfo LIZIZ() {
        return this.g;
    }

    public Set<String> LIZJ() {
        return this.f;
    }

    public List<C967330bAe> LIZLLL() {
        return this.B;
    }

    public Throwable LJ() {
        return this.w;
    }

    public String LJFF() {
        return this.u;
    }

    public int LJI() {
        return this.F;
    }

    public String LJII() {
        return this.f7553t;
    }

    public String LJIIIIZZ() {
        return this.G;
    }

    public String LJIIIZ() {
        return this.D;
    }

    public String LJIIJ() {
        return this.H;
    }

    public String LJIIJJI() {
        return this.b;
    }

    public String LJIIL() {
        return this.v;
    }

    public String LJIILIIL() {
        return this.c;
    }

    public FrequencyExtra LJIILJJIL() {
        return this.f7552m;
    }

    public Set<Map<String, ?>> LJIILL() {
        return this.a;
    }

    public String LJIILLIIL() {
        return this.d;
    }

    public int LJIIZILJ() {
        return this.z;
    }

    public String LJIJ() {
        return this.y;
    }

    public String LJIJI() {
        return this.E;
    }

    public long LJIJJ() {
        return this.e;
    }

    public Set<String> LJIJJLI() {
        return this.h;
    }

    public boolean LJIL() {
        return this.p;
    }

    public void LJJIII() {
        this.c = "SensitiveApiInterceptException";
    }

    public PrivacyEvent LIZ() {
        PrivacyEvent privacyEvent = new PrivacyEvent(LJIIIZ(), LJIJI(), LJI(), LJIIIIZZ(), LJIIJ());
        privacyEvent.v = LJIIL();
        privacyEvent.u = LJFF();
        privacyEvent.e = LJIJJ();
        privacyEvent.f7552m = LJIILJJIL();
        privacyEvent.c = LJIILIIL();
        privacyEvent.p = LJIL();
        privacyEvent.b = LJIIJJI();
        privacyEvent.k = this.k;
        privacyEvent.i = this.i;
        privacyEvent.r = this.r;
        privacyEvent.l = this.l;
        privacyEvent.n = this.n;
        privacyEvent.q = this.q;
        privacyEvent.y = LJIJ();
        privacyEvent.f = LIZJ();
        privacyEvent.d = LJIILLIIL();
        privacyEvent.a = LJIILL();
        privacyEvent.g = LIZIZ();
        return privacyEvent;
    }

    public void LJJ(BPEAInfo bPEAInfo) {
        this.g = bPEAInfo;
    }

    public void LJJI(Throwable th) {
        this.w = th;
    }

    public void LJJIFFI(String str) {
        this.f7553t = str;
    }

    public void LJJII(String str) {
        this.H = str;
    }

    public void LJJIIJ(FrequencyExtra frequencyExtra) {
        this.f7552m = frequencyExtra;
    }

    public void LJJIIJZLJL(Set<? extends Map<String, ?>> set) {
        this.a = set;
    }

    public void LJJIIZ(int i) {
        this.z = i;
    }

    public void LJJIJ(Set<String> set) {
        this.h = set;
    }

    public void LJJIIZI(Throwable th) {
        if (th != null) {
            LJJI(th);
            this.x = null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PrivacyEvent(String str, int i) {
        String str2;
        String str3;
        String str4 = (i & 1) != 0 ? "bytex" : str;
        if ((i & 2) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        this(str4, str2, 0, str3, (i & 16) == 0 ? null : "");
    }

    public PrivacyEvent(String str, String str2, int i, String str3, String str4) {
        this.D = str;
        this.E = str2;
        this.F = i;
        this.G = str3;
        this.H = str4;
        this.a = SetsKt__SetsKt.emptySet();
        this.b = "";
        this.c = "";
        this.d = "";
        this.f = SetsKt__SetsKt.emptySet();
        this.h = new LinkedHashSet();
        this.f7553t = "";
        this.u = "";
        this.v = "";
        this.y = "";
        this.z = -3;
        this.A = "";
        this.B = new ArrayList();
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(40));
    }
}
