package com.ss.android.token;

import X.C0VYB;
import X.C0VYC;
import X.C0VYY;
import X.C0VZ8;
import X.C0VZB;
import X.C0VZD;
import X.C0VZK;
import X.C0VZL;
import X.C0VZO;
import X.C0VZT;
import X.C1278780jGz;
import X.C440300H8f;
import X.C443400HKd;
import X.C804610Vaa;
import X.C804620Vab;
import X.C804630Vac;
import X.C804660Vaf;
import X.C804680Vah;
import X.C804690Vai;
import X.InterfaceC801350VOw;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class TTTokenManager {
    public static volatile boolean LIZ = false;
    public static volatile boolean LIZIZ = true;
    public static Set<String> LIZJ = Collections.synchronizedSet(new HashSet());
    public static final List<C0VZO> LIZLLL = new ArrayList();

    public static InterfaceC801350VOw LIZLLL() {
        if (!LIZ) {
            return null;
        }
        C0VZ8 c0vz8LJII = C0VZ8.LJII();
        if (c0vz8LJII.i == null) {
            return null;
        }
        return c0vz8LJII.i.LJIIIIZZ;
    }

    public static String LJFF() {
        C443400HKd c443400HKdLJIIL;
        if (!LIZ || (c443400HKdLJIIL = C0VZ8.LJII().LJIIL()) == null) {
            return null;
        }
        return c443400HKdLJIIL.LIZ;
    }

    public static synchronized void LJIIIZ() {
        if (!LIZ) {
            C0VZ8.LJII().LJJIFFI(LIZIZ);
            if (!LIZJ.isEmpty()) {
                C0VZ8 c0vz8LJII = C0VZ8.LJII();
                Set<String> set = LIZJ;
                if (c0vz8LJII.i != null) {
                    c0vz8LJII.i.LIZIZ(set);
                }
                LIZJ.clear();
                LIZJ = null;
            }
            LIZ = true;
            TTTokenMonitor.LJI();
            C0VYC.LIZLLL("TTTokenManager", "TTTokenManager initialize finish");
        }
    }

    public static Map<String, String> addRequestHeader(String str) {
        C0VZK c0vzkLIZIZ = LIZIZ(str);
        if (c0vzkLIZIZ == null) {
            return null;
        }
        return c0vzkLIZIZ.LIZ;
    }

    public static void LIZ(Collection<String> collection) {
        if (LIZ) {
            C0VZ8 c0vz8LJII = C0VZ8.LJII();
            if (c0vz8LJII.i != null) {
                c0vz8LJII.i.LIZIZ(collection);
                return;
            }
            return;
        }
        Set<String> set = LIZJ;
        if (set == null) {
            return;
        }
        set.addAll(collection);
    }

    public static void LJ(C0VZL c0vzl) {
        C0VZ8 c0vz8LJII = C0VZ8.LJII();
        if (c0vz8LJII.i == null) {
            c0vzl.onError("not init TTTokenConfig");
            return;
        }
        final C0VZD c0vzd = new C0VZD(c0vz8LJII, c0vzl);
        if (TTAccountInit.LIZIZ != null && c0vz8LJII.i != null) {
            c0vzd.run();
        } else {
            C0VYC.LIZLLL("TokenFactory", "TTAccountConfig or TTTokenConfig is null, wait for init finish");
            C0VZ8.LIZ(new C0VZT() { // from class: X.0VZM
                @Override // X.C0VZT
                public final void onInitFinish() {
                    c0vzd.run();
                }
            });
        }
    }

    public static C0VZK LIZIZ(String str) throws JSONException {
        boolean z;
        Map<String, String> map = null;
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LIZJ(str, null, null);
        }
        C0VZK c0vzkLIZJ = LIZJ(str, null, null);
        if (c0vzkLIZJ != null) {
            map = c0vzkLIZJ.LIZ;
        }
        try {
            if (TextUtils.isEmpty(str) || !str.startsWith("http://") || map == null || map.isEmpty()) {
                return c0vzkLIZJ;
            }
            int i = C1278780jGz.LIZ;
            C804660Vaf c804660VafLIZ = C804680Vah.LIZ();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                hashSet.add(entry.getKey());
                if (c804660VafLIZ != null && c804660VafLIZ.LIZIZ() != null && c804660VafLIZ.LIZIZ().contains(entry.getKey().toLowerCase(Locale.ROOT)) && !C804680Vah.LIZIZ(c804660VafLIZ, str)) {
                    hashSet2.add(entry.getKey());
                }
            }
            if (!hashSet2.isEmpty()) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    map.remove((String) it.next());
                }
            }
            if (hashSet.isEmpty()) {
                return c0vzkLIZJ;
            }
            if (!hashSet2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            C804690Vai c804690Vai = new C804690Vai(z, null, str, null, hashSet, hashSet2, new HashSet(), new HashSet(), new HashSet(), new HashSet());
            int i2 = C1278780jGz.LIZ;
            C804680Vah.LIZJ(c804690Vai);
            return c0vzkLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.la.coo4", "oarehea", "java/lang/Exception", ProfileManager.VERSION);
            return c0vzkLIZJ;
        }
    }

    public static void LJII(Context context, C0VZB c0vzb) {
        if (!C804630Vac.LIZ(C804610Vaa.LIZ.LJ)) {
            C804610Vaa.LIZ = C804620Vab.LIZ(C804610Vaa.LIZ, 0L, 0L, 0L, 0L, System.currentTimeMillis(), 0L, 239);
        }
        C0VZ8.LJJI(context, c0vzb);
        C0VYB.LIZ();
        C0VYY.LIZ();
        if (C0VYY.LJJIJIIJIL.LIZIZ) {
            C440300H8f.LIZJ();
        }
        C0VYC.LIZLLL("TokenFactory", "TokenFactory.preInit");
        LJIIIZ();
    }

    public static void LJI(Context context, C0VZB c0vzb) {
        if (!C804630Vac.LIZ(C804610Vaa.LIZ.LIZJ)) {
            C804610Vaa.LIZ = C804620Vab.LIZ(C804610Vaa.LIZ, 0L, 0L, System.currentTimeMillis(), 0L, 0L, 0L, 251);
        }
        C0VZ8 c0vz8 = C0VZ8.H;
        C0VYC.LIZLLL("TokenFactory", "TokenFactory.initialize start");
        C0VZ8.LJJI(context, c0vzb);
        C0VZ8 c0vz8LJII = C0VZ8.LJII();
        c0vz8LJII.LJIIZILJ("TokenFactory.initialize", false);
        if (!c0vz8LJII.f2339m && C0VZ8.M) {
            String str = c0vz8LJII.f.LIZ;
            c0vz8LJII.LJ();
            if (!TextUtils.isEmpty(str)) {
                TTTokenMonitor.LIZIZ("token_disabled", c0vz8LJII.f.LIZ);
            }
        }
        C0VYC.LIZLLL("TokenFactory", "TokenFactory.initialize finish");
        LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0VZK LIZJ(java.lang.String r54, java.lang.String r55, java.util.List<X.C0VXG> r56) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.token.TTTokenManager.LIZJ(java.lang.String, java.lang.String, java.util.List):X.0VZK");
    }

    public static void LJIIJ(Object obj, String str, String str2, String str3) {
        if (LIZ) {
            C0VYC.LIZ("TTTokenManager", String.format("session expired, requestHost=%s, requestPath=%s, responseLogid=%s", str, str2, str3));
            C0VZ8.LJII().LJJIIJ(false, "frontier", str, str2, str3, obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(java.lang.String r18, X.C0VZK r19, java.util.List<X.C0VXG> r20, java.util.List<X.C0VXG> r21, long r22) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.token.TTTokenManager.LJIIIIZZ(java.lang.String, X.0VZK, java.util.List, java.util.List, long):void");
    }
}
