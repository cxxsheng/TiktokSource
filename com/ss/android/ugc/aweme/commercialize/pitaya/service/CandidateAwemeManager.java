package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import X.C13FP;
import X.C20020813Fb;
import X.InterfaceC20022213Fp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@Deprecated(message = "旧版本广告候选池，仅保留线上业务逻辑", replaceWith = @ReplaceWith(expression = "CandidateAwemeManagerV2", imports = {}))
/* loaded from: classes36.dex */
public final class CandidateAwemeManager implements InterfaceC20022213Fp {
    public static final CandidateAwemeManager LIZ = new CandidateAwemeManager();
    public static final Lazy LIZIZ;
    public static final CandidateAwemeManager$candidateInfoMap$1 LIZJ;
    public static final Lazy LIZLLL;

    public final boolean LIZJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(213));
        LIZIZ = lazy;
        LIZJ = new CandidateAwemeManager$candidateInfoMap$1(((C13FP) lazy.getValue()).LIZIZ());
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(214));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    @Override // X.InterfaceC20022213Fp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L65
            java.util.Iterator r6 = r8.iterator()
        L6:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            java.lang.String r4 = r5.getAid()
            if (r4 != 0) goto L1a
            java.lang.String r4 = ""
        L1a:
            int r0 = r4.length()
            if (r0 != 0) goto L25
            java.lang.String r0 = "slotId is empty"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
        L25:
            r5.setSlotId(r4)
            java.util.List r0 = r5.getAdCandidatesList()
            if (r0 == 0) goto L48
            java.util.List r2 = kotlin.collections.CollectionsKt.filterNotNull(r0)
            if (r2 == 0) goto L48
            java.util.Iterator r1 = r2.iterator()
        L38:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r0.setSlotId(r4)
            goto L38
        L48:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            goto L56
        L4e:
            java.util.List r2 = (java.util.List) r2
            java.util.List r3 = kotlin.collections.CollectionsKt.toMutableList(r2)
            if (r3 == 0) goto L48
        L56:
            r3.add(r5)
            com.ss.android.ugc.aweme.commercialize.pitaya.service.CandidateAwemeManager$candidateInfoMap$1 r2 = com.ss.android.ugc.aweme.commercialize.pitaya.service.CandidateAwemeManager.LIZJ
            X.13Fb r1 = new X.13Fb
            r0 = 0
            r1.<init>(r5, r0, r3)
            r2.put(r4, r1)
            goto L6
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.service.CandidateAwemeManager.LIZ(java.util.List):void");
    }

    public final C20020813Fb LIZIZ(String str, String str2) {
        String str3;
        boolean z;
        if (!LIZJ()) {
            return null;
        }
        CandidateAwemeManager$candidateInfoMap$1 candidateAwemeManager$candidateInfoMap$1 = LIZJ;
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        C20020813Fb c20020813Fb = (C20020813Fb) candidateAwemeManager$candidateInfoMap$1.get((Object) str3);
        if (c20020813Fb == null) {
            if (str2 == null) {
                str2 = "";
            }
            c20020813Fb = (C20020813Fb) candidateAwemeManager$candidateInfoMap$1.get((Object) str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("candidateInfo == null, slotId: ");
            sb.append(str);
            sb.append(", fallback: ");
            if (c20020813Fb != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        return c20020813Fb;
    }
}
