package com.bytedance.salamander.anniex;

import X.C1F60;
import X.C1F63;
import X.C1F67;
import X.C1F6A;
import X.C21286518Bw;
import X.C21286618Bx;
import X.C2236441CYl;
import X.C2236451CYm;
import X.C2305281F5f;
import X.C2305311F5i;
import X.C2305361F5n;
import X.C2305381F5p;
import X.C2305391F5q;
import X.C2305401F5r;
import X.C2305711F6w;
import X.C471200ITb;
import X.C948920agx;
import X.C950360ajH;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.rts.foundation.RTSStringKt;
import com.bytedance.salamander.adapter.SLThread;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class AnnieXRedirectImplProcessor {
    public static final C2305711F6w LJFF = new C2305711F6w();
    public final ArrayList<C1F60> LIZ = C948920agx.LJIIJJI(new C1F60[0]);
    public final int LIZIZ = 3;
    public boolean LIZJ;
    public C2305311F5i LIZLLL;
    public GeckoCDNInterceptor LJ;

    public final void LJI(C2305311F5i settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.LIZLLL = settings;
        GeckoCDNInterceptor geckoCDNInterceptor = this.LJ;
        if (geckoCDNInterceptor != null) {
            Intrinsics.checkNotNull(geckoCDNInterceptor);
            C2305311F5i c2305311F5i = this.LIZLLL;
            Intrinsics.checkNotNull(c2305311F5i);
            if (c2305311F5i != null) {
                Long l = c2305311F5i.LIZIZ;
                if (l != null) {
                    if (l.longValue() > 0 && !geckoCDNInterceptor.LIZJ) {
                        geckoCDNInterceptor.LIZJ = true;
                        geckoCDNInterceptor.LJFF = l;
                        geckoCDNInterceptor.LIZLLL(true);
                        return;
                    } else if (l.longValue() > 0 && geckoCDNInterceptor.LIZJ) {
                        geckoCDNInterceptor.LJFF = l;
                        return;
                    }
                }
                if (geckoCDNInterceptor.LIZJ) {
                    return;
                }
                geckoCDNInterceptor.LIZJ = false;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.1F6C] */
    public final void LIZ(C2305361F5n initInfo) {
        Intrinsics.checkNotNullParameter(initInfo, "initInfo");
        if (this.LIZJ) {
            return;
        }
        C2305711F6w c2305711F6w = LJFF;
        c2305711F6w.LIZ();
        C1F6A.LIZ.LIZIZ("AnnieXRedirectTag", "AnnieX redirect init start");
        this.LIZJ = true;
        if (initInfo.LIZ != null) {
            C2236441CYl c2236441CYl = C2236451CYm.LIZ;
            final String str = initInfo.LIZ;
            Intrinsics.checkNotNull(str);
            C1F63 c1f63 = new C1F63(str) { // from class: X.1F5w
                public final int LIZJ;
                public final int LIZLLL;
                public final int LJ;
                public final int LJFF;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                    Intrinsics.checkNotNullParameter(str, "appVersion");
                    C1F62 c1f62LIZIZ = LIZIZ(str);
                    this.LIZJ = ((Number) c1f62LIZIZ.LIZ).intValue();
                    this.LIZLLL = ((Number) c1f62LIZIZ.LIZIZ).intValue();
                    this.LJ = ((Number) c1f62LIZIZ.LIZJ).intValue();
                    this.LJFF = ((Number) c1f62LIZIZ.LIZJ).intValue() + (((Number) c1f62LIZIZ.LIZIZ).intValue() * 1000) + (((Number) c1f62LIZIZ.LIZ).intValue() * 1000000);
                }

                public static C1F62 LIZIZ(String version) {
                    Intrinsics.checkNotNullParameter(version, "version");
                    ArrayList arrayListSplit = RTSStringKt.split(0, version, ".");
                    if (C948920agx.LJ(arrayListSplit) != 3) {
                        return new C1F62(-1, -1, -1);
                    }
                    IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
                    Object obj = arrayListSplit.get(0);
                    Intrinsics.checkNotNullExpressionValue(obj, "split[0]");
                    Integer numValueOf = Integer.valueOf(C1701250uGO.LIZ(intCompanionObject, (String) obj));
                    Object obj2 = arrayListSplit.get(1);
                    Intrinsics.checkNotNullExpressionValue(obj2, "split[1]");
                    Integer numValueOf2 = Integer.valueOf(C1701250uGO.LIZ(intCompanionObject, (String) obj2));
                    Object obj3 = arrayListSplit.get(2);
                    Intrinsics.checkNotNullExpressionValue(obj3, "split[2]");
                    return new C1F62(numValueOf, numValueOf2, Integer.valueOf(C1701250uGO.LIZ(intCompanionObject, (String) obj3)));
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1F63
                public final boolean LIZ(C2305411F5s redirectRule) {
                    Intrinsics.checkNotNullParameter(redirectRule, "redirectRule");
                    String strLJIIJ = C1F6D.LJIIJ(redirectRule.LIZLLL, "targetValue");
                    int iLJFF = C1F6D.LJFF(redirectRule.LIZLLL, "rule", -1);
                    if (iLJFF == -1 || strLJIIJ.length() == 0 || this.LIZJ == -1 || this.LIZLLL == -1 || this.LJ == -1) {
                        return false;
                    }
                    C1F62 c1f62LIZIZ = LIZIZ(strLJIIJ);
                    int iIntValue = ((Number) c1f62LIZIZ.LIZJ).intValue() + (((Number) c1f62LIZIZ.LIZIZ).intValue() * 1000) + (((Number) c1f62LIZIZ.LIZ).intValue() * 1000000);
                    if (iLJFF != 0) {
                        if (iLJFF != 1) {
                            if (iLJFF != 2) {
                                if (iLJFF != 3) {
                                    if (iLJFF != 4) {
                                        if (iLJFF != 5 || this.LJFF == iIntValue) {
                                            return false;
                                        }
                                        return true;
                                    }
                                    if (this.LJFF - iIntValue > 0) {
                                        return false;
                                    }
                                    return true;
                                }
                                if (this.LJFF - iIntValue < 0) {
                                    return false;
                                }
                                return true;
                            }
                            if (this.LJFF - iIntValue >= 0) {
                                return false;
                            }
                            return true;
                        }
                        if (this.LJFF - iIntValue <= 0) {
                            return false;
                        }
                        return true;
                    }
                    if (this.LJFF != iIntValue) {
                        return false;
                    }
                    return true;
                }
            };
            c2236441CYl.getClass();
            C950360ajH.LJ(c2236441CYl.LIZ, Integer.valueOf(c1f63.LIZ), c1f63);
        }
        C2236441CYl c2236441CYl2 = C2236451CYm.LIZ;
        C1F63 c1f632 = new C1F63() { // from class: X.1F5y
            @Override // X.C1F63
            public final boolean LIZ(C2305411F5s redirectRule) {
                Intrinsics.checkNotNullParameter(redirectRule, "redirectRule");
                long jLJIIIZ = C1F6D.LJIIIZ(0L, "startTime", redirectRule.LIZLLL);
                long jLJIIIZ2 = C1F6D.LJIIIZ(Long.MAX_VALUE, "endTime", redirectRule.LIZLLL);
                if ((jLJIIIZ == ((long) 0.0d) && jLJIIIZ2 == Long.MAX_VALUE) || jLJIIIZ >= jLJIIIZ2) {
                    return false;
                }
                if (jCurrentTimeMillis < jLJIIIZ || jCurrentTimeMillis >= jLJIIIZ2) {
                    return false;
                }
                return true;
            }
        };
        c2236441CYl2.getClass();
        C950360ajH.LJ(c2236441CYl2.LIZ, Integer.valueOf(c1f632.LIZ), c1f632);
        GeckoCDNInterceptor geckoCDNInterceptor = new GeckoCDNInterceptor(new Object() { // from class: X.1F6C
        }, initInfo.LIZIZ);
        this.LJ = geckoCDNInterceptor;
        C948920agx.LJIIJ(geckoCDNInterceptor, this.LIZ);
        if (Intrinsics.areEqual(initInfo.LIZJ, Boolean.TRUE)) {
            SLThread.Companion companion = SLThread.LIZ;
            ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 104);
            C471200ITb c471200ITb = C471200ITb.LJ;
            Intrinsics.checkNotNull(c471200ITb, "null cannot be cast to non-null type com.bytedance.salamander.adapter.Queue");
            companion.runOnThread(0.0d, c471200ITb, aLambdaS934S0100000_50);
        }
        c2305711F6w.LIZIZ();
    }

    public static void LIZJ(RedirectException redirectException, ArrayList arrayList) {
        if (redirectException == null) {
            return;
        }
        if (redirectException.getMessage() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" | ");
            sb.append(redirectException.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            arrayList.add(strRelease);
        }
        LIZJ((RedirectException) redirectException.getException(), arrayList);
    }

    public final boolean LJ(String schema, C2305281F5f c2305281F5f) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C21286518Bw c21286518BwLIZ = C21286618Bx.LIZ(schema);
        if (c21286518BwLIZ != null && c21286518BwLIZ.LIZ() != null && !Intrinsics.areEqual(c21286518BwLIZ.LIZ(), "annie_redirect") && !Intrinsics.areEqual(c21286518BwLIZ.LIZ(), "webcast_redirect")) {
            if (c2305281F5f != null) {
                c2305281F5f.onSuccess(schema);
            }
            return true;
        }
        C2305381F5p c2305381F5pLIZIZ = LIZIZ(schema, true);
        if (c2305381F5pLIZIZ == null) {
            return false;
        }
        return LJFF(c2305381F5pLIZIZ, c2305281F5f, 1);
    }

    public static C2305381F5p LIZIZ(String str, boolean z) throws IOException {
        String str2;
        C21286518Bw c21286518BwLIZ = C21286618Bx.LIZ(str);
        C2305391F5q c2305391F5q = new C2305391F5q();
        C2305401F5r c2305401F5r = c2305391F5q.LIZ;
        c2305401F5r.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c2305401F5r.LIZIZ = str;
        C2305401F5r c2305401F5r2 = c2305391F5q.LIZ;
        c2305401F5r2.getClass();
        c2305401F5r2.LJFF = "";
        if (c21286518BwLIZ == null) {
            RedirectException.Companion.getClass();
            c2305391F5q.LIZ(RedirectException.NO_ENTRY, "The short link is invalid");
            return null;
        }
        String strLIZIZ = c21286518BwLIZ.LIZIZ("entry");
        C2305401F5r c2305401F5r3 = c2305391F5q.LIZ;
        if (strLIZIZ == null) {
            str2 = "";
        } else {
            str2 = strLIZIZ;
        }
        c2305401F5r3.getClass();
        c2305401F5r3.LJFF = str2;
        if (strLIZIZ != null && !Intrinsics.areEqual(strLIZIZ, "")) {
            String strLIZ = c21286518BwLIZ.LIZ();
            if (strLIZ == null || (!Intrinsics.areEqual(strLIZ, "annie_redirect") && !Intrinsics.areEqual(strLIZ, "webcast_redirect"))) {
                return null;
            }
            return new C2305381F5p(str, strLIZIZ, c21286518BwLIZ.LIZIZ("scheme_query"), c21286518BwLIZ.LIZIZ("url_query"), c21286518BwLIZ.LIZIZ("default_schema"), c2305391F5q, Intrinsics.areEqual(c21286518BwLIZ.LIZIZ("decode_query_value"), ProfileManager.VERSION));
        }
        if (z) {
            RedirectException.Companion.getClass();
            c2305391F5q.LIZ(RedirectException.NO_ENTRY, "There is no entry field on the Schema link");
        }
        return null;
    }

    public static String LIZLLL(C2305381F5p c2305381F5p, String str) throws IOException {
        UriQueryView uriQueryViewLIZLLL;
        UriQueryView uriQueryViewLIZLLL2;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderClearQuery;
        C21286518Bw c21286518BwLIZ = C21286618Bx.LIZ(c2305381F5p.LIZ);
        Intrinsics.checkNotNull(c21286518BwLIZ);
        C21286518Bw c21286518BwLIZ2 = C21286618Bx.LIZ(str);
        Intrinsics.checkNotNull(c21286518BwLIZ2);
        C21286518Bw c21286518BwLIZ3 = C21286618Bx.LIZ(str);
        Intrinsics.checkNotNull(c21286518BwLIZ3);
        UriQueryView uriQueryViewLIZLLL3 = null;
        uriBuild = null;
        uriBuild = null;
        Uri uriBuild = null;
        uriQueryViewLIZLLL3 = null;
        if (c21286518BwLIZ2 != null && Intrinsics.areEqual(c21286518BwLIZ2.LIZ(), "annie_redirect")) {
            Intrinsics.checkNotNull(c21286518BwLIZ3);
            Uri uri = c21286518BwLIZ3.LIZ;
            if (uri != null && (builderBuildUpon = uri.buildUpon()) != null && (builderClearQuery = builderBuildUpon.clearQuery()) != null) {
                uriBuild = builderClearQuery.build();
            }
            c21286518BwLIZ3.LIZ = uriBuild;
            Intrinsics.checkNotNull(c21286518BwLIZ3);
            Map<String, String> mapLIZJ = c21286518BwLIZ2.LIZJ();
            Intrinsics.checkNotNull(mapLIZJ);
            ArrayList arrayListLIZLLL = C950360ajH.LIZLLL(mapLIZJ);
            Intrinsics.checkNotNull(arrayListLIZLLL);
            ArrayList arrayListLIZJ = C948920agx.LIZJ(arrayListLIZLLL, AFLambdaS380S0000000_22.get$arr$(132));
            Intrinsics.checkNotNull(arrayListLIZJ);
            Iterator it = arrayListLIZJ.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String strLIZIZ = c21286518BwLIZ2.LIZIZ(str2);
                Intrinsics.checkNotNull(strLIZIZ);
                c21286518BwLIZ3.LJ(str2, strLIZIZ);
            }
            Intrinsics.checkNotNull(c21286518BwLIZ);
            Map<String, String> mapLIZJ2 = c21286518BwLIZ.LIZJ();
            Intrinsics.checkNotNull(mapLIZJ2);
            ArrayList arrayListLIZLLL2 = C950360ajH.LIZLLL(mapLIZJ2);
            Intrinsics.checkNotNull(arrayListLIZLLL2);
            ArrayList arrayListLIZJ2 = C948920agx.LIZJ(arrayListLIZLLL2, AFLambdaS380S0000000_22.get$arr$(133));
            Intrinsics.checkNotNull(arrayListLIZJ2);
            Iterator it2 = arrayListLIZJ2.iterator();
            while (it2.hasNext()) {
                String str3 = (String) it2.next();
                String strLIZIZ2 = c21286518BwLIZ.LIZIZ(str3);
                Intrinsics.checkNotNull(strLIZIZ2);
                c21286518BwLIZ3.LJ(str3, strLIZIZ2);
            }
            String strLIZLLL = c21286518BwLIZ3.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL);
            return strLIZLLL;
        }
        UriQueryView uriQueryView = new UriQueryView(str);
        if (uriQueryView.LIZ("url") != null) {
            uriQueryViewLIZLLL = uriQueryView.LIZLLL("url");
        } else {
            uriQueryViewLIZLLL = null;
        }
        if (uriQueryView.LIZ("fallback_url") != null) {
            uriQueryViewLIZLLL2 = uriQueryView.LIZLLL("fallback_url");
            Intrinsics.checkNotNull(uriQueryViewLIZLLL2);
            if (uriQueryViewLIZLLL2.LIZ("url") != null) {
                uriQueryViewLIZLLL3 = uriQueryViewLIZLLL2.LIZLLL("url");
            }
        } else {
            uriQueryViewLIZLLL2 = null;
        }
        Intrinsics.checkNotNull(c21286518BwLIZ);
        Map<String, String> mapLIZJ3 = c21286518BwLIZ.LIZJ();
        Intrinsics.checkNotNull(mapLIZJ3);
        ArrayList arrayListLIZLLL3 = C950360ajH.LIZLLL(mapLIZJ3);
        Intrinsics.checkNotNull(arrayListLIZLLL3);
        ArrayList arrayListLIZJ3 = C948920agx.LIZJ(arrayListLIZLLL3, AFLambdaS380S0000000_22.get$arr$(134));
        Intrinsics.checkNotNull(arrayListLIZJ3);
        Iterator it3 = arrayListLIZJ3.iterator();
        while (it3.hasNext()) {
            String str4 = (String) it3.next();
            String strLIZIZ3 = c21286518BwLIZ.LIZIZ(str4);
            Intrinsics.checkNotNull(strLIZIZ3);
            uriQueryView.LIZIZ(str4, strLIZIZ3);
            if (uriQueryViewLIZLLL2 != null) {
                String strLIZIZ4 = c21286518BwLIZ.LIZIZ(str4);
                Intrinsics.checkNotNull(strLIZIZ4);
                uriQueryViewLIZLLL2.LIZIZ(str4, strLIZIZ4);
            }
        }
        String str5 = c2305381F5p.LIZJ;
        int i = 0;
        if (str5 != null) {
            Intrinsics.checkNotNull(str5);
            ArrayList arrayListSplit = RTSStringKt.split(0, str5, "&");
            int i2 = 0;
            while (i2 < C948920agx.LJ(arrayListSplit)) {
                Object obj = arrayListSplit.get(i2);
                Intrinsics.checkNotNullExpressionValue(obj, "pairs[i]");
                ArrayList arrayListSplit2 = RTSStringKt.split(i, (String) obj, "=");
                if (C948920agx.LJ(arrayListSplit2) == 2) {
                    Object obj2 = arrayListSplit2.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj2, "keyValuePair[0]");
                    String str6 = (String) obj2;
                    Object obj3 = arrayListSplit2.get(1);
                    Intrinsics.checkNotNullExpressionValue(obj3, "keyValuePair[1]");
                    String encodedURIComponent = (String) obj3;
                    if (c2305381F5p.LJI) {
                        Intrinsics.checkNotNullParameter(encodedURIComponent, "encodedURIComponent");
                        encodedURIComponent = URLDecoder.decode(encodedURIComponent, StandardCharsets.UTF_8.name());
                        Intrinsics.checkNotNullExpressionValue(encodedURIComponent, "decode(encodedURICompone…ardCharsets.UTF_8.name())");
                    }
                    uriQueryView.LIZIZ(str6, encodedURIComponent);
                    if (uriQueryViewLIZLLL2 != null) {
                        uriQueryViewLIZLLL2.LIZIZ(str6, encodedURIComponent);
                    }
                }
                i2++;
                i = 0;
            }
        }
        String str7 = c2305381F5p.LIZLLL;
        if (str7 != null) {
            Intrinsics.checkNotNull(str7);
            int i3 = 2;
            ArrayList arrayListSplit3 = RTSStringKt.split(i, str7, "&");
            int i4 = 0;
            while (i4 < C948920agx.LJ(arrayListSplit3)) {
                Object obj4 = arrayListSplit3.get(i4);
                Intrinsics.checkNotNullExpressionValue(obj4, "urlPairs[i]");
                ArrayList arrayListSplit4 = RTSStringKt.split(0, (String) obj4, "=");
                if (C948920agx.LJ(arrayListSplit4) == i3) {
                    Object obj5 = arrayListSplit4.get(0);
                    Intrinsics.checkNotNullExpressionValue(obj5, "keyValuePair[0]");
                    String str8 = (String) obj5;
                    Object obj6 = arrayListSplit4.get(1);
                    Intrinsics.checkNotNullExpressionValue(obj6, "keyValuePair[1]");
                    String encodedURIComponent2 = (String) obj6;
                    if (c2305381F5p.LJI) {
                        Intrinsics.checkNotNullParameter(encodedURIComponent2, "encodedURIComponent");
                        encodedURIComponent2 = URLDecoder.decode(encodedURIComponent2, StandardCharsets.UTF_8.name());
                        Intrinsics.checkNotNullExpressionValue(encodedURIComponent2, "decode(encodedURICompone…ardCharsets.UTF_8.name())");
                        Intrinsics.checkNotNull(encodedURIComponent2);
                    }
                    if (uriQueryViewLIZLLL != null) {
                        uriQueryViewLIZLLL.LIZIZ(str8, encodedURIComponent2);
                    }
                    if (uriQueryViewLIZLLL3 != null) {
                        uriQueryViewLIZLLL3.LIZIZ(str8, encodedURIComponent2);
                    }
                }
                i4++;
                i3 = 2;
            }
        }
        String strLIZLLL2 = uriQueryView.LIZJ().LIZLLL();
        Intrinsics.checkNotNull(strLIZLLL2);
        return strLIZLLL2;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.bytedance.salamander.anniex.AnnieXRedirectImplProcessor$redirectRecursive$1] */
    public final boolean LJFF(final C2305381F5p c2305381F5p, final C1F67 c1f67, final int i) {
        String str;
        if (!this.LIZJ) {
            String str2 = BulletEnv.Companion.getInstance().LJFF;
            C2305311F5i c2305311F5i = this.LIZLLL;
            if (c2305311F5i != null) {
                str = c2305311F5i.LIZ;
            } else {
                str = null;
            }
            LIZ(new C2305361F5n(str2, str, Boolean.FALSE));
        }
        if (i >= this.LIZIZ) {
            return false;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final AFLambdaS364S0000000_11 aFLambdaS364S0000000_11 = AFLambdaS364S0000000_11.get$arr$(54);
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        ?? r3 = new Function1<Integer, Unit>() { // from class: com.bytedance.salamander.anniex.AnnieXRedirectImplProcessor$redirectRecursive$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x013d  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x0140  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x01bf  */
            /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.salamander.anniex.RedirectException] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Integer r15) {
                /*
                    Method dump skipped, instructions count: 608
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.salamander.anniex.AnnieXRedirectImplProcessor$redirectRecursive$1.invoke(java.lang.Object):java.lang.Object");
            }
        };
        objectRef3.element = r3;
        r3.invoke(0);
        return true;
    }
}
