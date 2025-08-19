package com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray;

import X.C1BTA;
import X.C20281014Hd;
import X.C20281114He;
import X.C561660Lth;
import X.InterfaceC21678519m0;
import X.InterfaceC561550LtW;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.ConfigMode;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class GrayConfigManager implements InterfaceC21678519m0 {
    public final ConfigMode LIZ;
    public volatile C20281114He LIZIZ;
    public C20281114He LIZJ;
    public final Set<String> LIZLLL;
    public final Lazy LJ;

    public final String toString() {
        return String.valueOf(this.LIZIZ);
    }

    @Override // X.InterfaceC21678519m0
    public final boolean LIZ() {
        C20281114He c20281114He = this.LIZIZ;
        if (c20281114He != null) {
            return c20281114He.LJ();
        }
        return false;
    }

    @Override // X.InterfaceC21678519m0
    public final String LIZIZ() {
        C20281114He c20281114He = this.LIZIZ;
        if (c20281114He != null) {
            return c20281114He.LJFF();
        }
        return null;
    }

    @Override // X.InterfaceC21678519m0
    public final long LJ() {
        C20281114He c20281114He = this.LIZIZ;
        if (c20281114He != null) {
            return c20281114He.LIZLLL();
        }
        return 0L;
    }

    @Override // X.InterfaceC21678519m0
    public final float LJFF() {
        C20281114He c20281114He = this.LIZIZ;
        if (c20281114He != null) {
            return c20281114He.LJI();
        }
        return 1.0f;
    }

    @Override // X.InterfaceC21678519m0
    public final int getConsumeCount() {
        C20281114He c20281114He = this.LIZIZ;
        if (c20281114He != null) {
            return c20281114He.LIZ();
        }
        return 0;
    }

    @Override // X.InterfaceC21678519m0
    public final String getEffect() {
        C20281114He c20281114He = this.LIZIZ;
        if (c20281114He != null) {
            return c20281114He.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC21678519m0
    public final boolean getEnable() {
        C20281114He c20281114He = this.LIZIZ;
        if (c20281114He != null) {
            return c20281114He.LIZJ();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    @Override // X.InterfaceC21678519m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() {
        /*
            r4 = this;
            X.14He r0 = r4.LIZJ
            r3 = 1
            r1 = 0
            if (r0 == 0) goto L4a
            boolean r0 = r0.LJ()
            if (r0 != r3) goto L4a
            java.util.Set<java.lang.String> r0 = r4.LIZLLL
            r0.clear()
            com.ss.android.ugc.aweme.base.ConfigMode r1 = r4.LIZ
            com.ss.android.ugc.aweme.base.ConfigMode r0 = com.ss.android.ugc.aweme.base.ConfigMode.NORMAL
            r2 = 0
            if (r1 != r0) goto L33
            java.lang.String r1 = r4.getEffect()
            X.14He r0 = r4.LIZJ
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.LIZIZ()
        L24:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L48
        L2a:
            X.14He r0 = r4.LIZJ
            r4.LIZIZ = r0
            r4.LIZJ = r2
            return r3
        L31:
            r0 = r2
            goto L24
        L33:
            java.lang.String r1 = r4.LIZIZ()
            X.14He r0 = r4.LIZJ
            if (r0 == 0) goto L46
            java.lang.String r0 = r0.LJFF()
        L3f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L48
            goto L2a
        L46:
            r0 = r2
            goto L3f
        L48:
            r3 = 0
            goto L2a
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray.GrayConfigManager.LIZJ():boolean");
    }

    public GrayConfigManager(ConfigMode configMode) {
        C20281114He c20281114HeLIZ;
        Intrinsics.checkNotNullParameter(configMode, "configMode");
        this.LIZ = configMode;
        C561660Lth c561660Lth = C561660Lth.LIZIZ;
        C20281014Hd c20281014Hd = (C20281014Hd) c561660Lth.LIZLLL("gray_mode_config");
        if (c20281014Hd != null) {
            c20281114HeLIZ = c20281014Hd.LIZ(configMode);
        } else {
            c20281114HeLIZ = null;
        }
        this.LIZIZ = c20281114HeLIZ;
        this.LIZLLL = new LinkedHashSet();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 163));
        this.LJ = lazy;
        c561660Lth.LIZIZ((InterfaceC561550LtW) lazy.getValue());
    }

    @Override // X.InterfaceC21678519m0
    public final boolean LIZLLL(String tabId) {
        C20281114He c20281114He;
        Map<String, JsonObject> mapLJII;
        Set<String> setKeySet;
        List list;
        Map<String, JsonObject> mapLJII2;
        Set<String> setKeySet2;
        List list2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (tabId.length() != 0 && this.LIZ == ConfigMode.NORMAL && Intrinsics.areEqual(getEffect(), "tabs") && (c20281114He = this.LIZIZ) != null && (mapLJII = c20281114He.LJII()) != null && (setKeySet = mapLJII.keySet()) != null && (list = CollectionsKt___CollectionsKt.toList(setKeySet)) != null && !list.isEmpty()) {
            if (this.LIZLLL.contains(tabId)) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            C1BTA c1bta = C1BTA.LIZIZ;
            while (tabId.length() > 0) {
                arrayList.add(tabId);
                C20281114He c20281114He2 = this.LIZIZ;
                if (c20281114He2 != null && (mapLJII2 = c20281114He2.LJII()) != null && (setKeySet2 = mapLJII2.keySet()) != null && (list2 = CollectionsKt___CollectionsKt.toList(setKeySet2)) != null && list2.contains(tabId)) {
                    this.LIZLLL.addAll(arrayList);
                    return true;
                }
                tabId = c1bta.LJIJJLI(tabId);
            }
        }
        return false;
    }
}
