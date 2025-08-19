package com.ss.android.ugc.aweme.familiar.innerview.leftcorner.manager;

import X.C11E0;
import X.C11FC;
import X.C11FU;
import X.C156800c7;
import X.C19511711Fg;
import X.C19512011Fj;
import X.C20611215eF;
import X.C20611815eL;
import X.C5792027n;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.EntranceExtensionsItemConfigExtensionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarLeftCornerManager {
    public static final Keva LIZ = Keva.getRepo("keva_familiar_extensions_config");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(134));

    public static boolean LIZ() {
        if (C20611815eL.LIZJ()) {
            return false;
        }
        if (C156800c7.LIZ == 1) {
            Keva keva = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("extensions_entry_has_clicked_");
            sb.append(AccountProxyService.userService().getCurUserId());
            if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
                return false;
            }
        } else {
            List listLIZIZ = LIZIZ();
            if ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty()) {
                return false;
            }
            Iterator it = listLIZIZ.iterator();
            while (it.hasNext()) {
                if (((C20611215eF) it.next()).LJFF.invoke().booleanValue()) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    public static List LIZIZ() {
        boolean z;
        Set setEmptySet;
        ?? arrayList;
        boolean z2;
        boolean z3;
        List<C11FC> list;
        boolean z4;
        List listEmptyList;
        boolean z5;
        if (C20611815eL.LIZJ()) {
            if (C20611815eL.LIZJ()) {
                listEmptyList = C20611815eL.LIZ();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listEmptyList) {
                Set<String> setLJII = ((C11FU) obj).LJII();
                if (setLJII != null && setLJII.contains("homepage_familiar")) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C19512011Fj c19512011Fj = (C19512011Fj) it.next();
                if (c19512011Fj.LJ()) {
                    String strLIZIZ = c19512011Fj.LIZIZ();
                    String strLIZ = c19512011Fj.LIZ();
                    if (strLIZIZ != null) {
                        try {
                            Uri uriLIZ = Uri.parse(strLIZIZ);
                            if (Intrinsics.areEqual(strLIZ, "scan")) {
                                Intrinsics.checkNotNull(uriLIZ);
                                uriLIZ = C5792027n.LIZ(uriLIZ, "enter_scan_from", "friend_homepage");
                            }
                            Intrinsics.checkNotNull(uriLIZ);
                            strLIZIZ = C5792027n.LIZ(uriLIZ, "enter_from", "homepage_familiar").toString();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.lef1.man.fam17", "chaq", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    c19512011Fj.LIZ = strLIZIZ;
                }
                arrayList3.add(EntranceExtensionsItemConfigExtensionsKt.LIZ(c19512011Fj));
            }
            return arrayList3;
        }
        int i = C156800c7.LIZ;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i == 1) {
            setEmptySet = SetsKt__SetsKt.setOf((Object[]) new String[]{"diary_shoot", "text_diary"});
        } else {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        C19511711Fg c19511711FgLIZ = C11E0.LIZ();
        if (c19511711FgLIZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (setEmptySet.isEmpty()) {
            Map<String, List<C11FC>> mapLIZIZ = c19511711FgLIZ.LIZIZ();
            if (mapLIZIZ != null && (list = mapLIZIZ.get(String.valueOf(i))) != null) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (Intrinsics.areEqual("familiar_ktv", ((C19512011Fj) obj2).LIZ()) && !((Boolean) LIZIZ.getValue()).booleanValue()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            }
        } else {
            List<C11FC> listLIZ = c19511711FgLIZ.LIZ();
            arrayList = new ArrayList();
            for (Object obj3 : listLIZ) {
                C19512011Fj c19512011Fj2 = (C19512011Fj) obj3;
                String strLIZJ = c19512011Fj2.LIZJ();
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2 && setEmptySet.contains(c19512011Fj2.LIZ())) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    arrayList.add(obj3);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(EntranceExtensionsItemConfigExtensionsKt.LIZ((C19512011Fj) it2.next()));
        }
        return arrayList4;
    }

    public static void LIZJ(boolean z) {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can_open_live_");
        sb.append(AccountProxyService.userService().getCurUserId());
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }
}
