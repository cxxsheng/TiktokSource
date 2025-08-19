package com.ss.android.ugc.aweme.compliance.protection.antiaddiction;

import X.C1316930kGW;
import X.C1317600kHb;
import X.C1317660kHh;
import X.C1318070kIM;
import X.C1318080kIN;
import X.C214500lQ;
import X.C709802j7;
import X.InterfaceC963620b4f;
import android.os.Bundle;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AddictionHighRiskExemptSettings;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS22S1001000_28;
import kotlin.jvm.internal.ALambdaS72S0001000_28;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes22.dex */
public final class AddictionHighRiskManager {
    public static String LJFF;
    public static int LJI = -1;
    public final C1317600kHb LIZ;
    public final AtomicBoolean LIZIZ;
    public List<C1318070kIM> LIZJ;
    public final AtomicBoolean LIZLLL;
    public List<C1318080kIN> LJ;

    static {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(120), AFLambdaS326S0000000_28.get$arr$(BuildConfig.VERSION_CODE));
    }

    public AddictionHighRiskManager(C1317600kHb persistence) {
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        this.LIZ = persistence;
        this.LIZIZ = new AtomicBoolean(false);
        this.LIZLLL = new AtomicBoolean(false);
    }

    public static final class Companion {
        public static void LIZ(Integer num) {
            int iIntValue;
            if (!C709802j7.LIZIZ()) {
                return;
            }
            AddictionHighRiskManager.LJFF = AccountProxyService.userService().getCurUserId();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            AddictionHighRiskManager.LJI = iIntValue;
            C1316930kGW.LJFF(AFLambdaS326S0000000_28.get$arr$(122));
        }

        public static boolean LIZIZ(InterfaceC963620b4f rule) {
            IntRange intRange;
            Intrinsics.checkNotNullParameter(rule, "rule");
            if (AddictionHighRiskExemptSettings.LIZ().LIZLLL()) {
                intRange = new IntRange(-1, 30);
            } else {
                intRange = new IntRange(0, 30);
            }
            int first = intRange.getFirst();
            int last = intRange.getLast();
            long jLIZ = rule.LIZ();
            if (first <= jLIZ && jLIZ <= last) {
                return false;
            }
            new ALambdaS854S0100000_23(rule, 300);
            return true;
        }

        public static void LIZJ(Integer num) {
            int iIntValue;
            if (!C709802j7.LIZIZ() || ComplianceServiceProvider.businessService().isGuestMode() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                return;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (Intrinsics.areEqual(AddictionHighRiskManager.LJFF, curUserId)) {
                if (AddictionHighRiskManager.LJI != iIntValue) {
                    new ALambdaS72S0001000_28(iIntValue, 2);
                    long j = AddictionHighRiskManager.LJI;
                    long j2 = iIntValue;
                    if (AddictionHighRiskExemptSettings.LIZ().LJFF()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("local_value", String.valueOf(j));
                        bundle.putString("pull_value", String.valueOf(j2));
                        bundle.putString(Scene.SCENE_SERVICE, "time_lock");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_high_risk_param_change", bundle, "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager$Companion", "reportTimeLockParamsChanged", "(JJ)V", "0");
                    }
                } else {
                    C1316930kGW.LJFF(AFLambdaS326S0000000_28.get$arr$(123));
                }
            } else {
                new ALambdaS22S1001000_28(curUserId, iIntValue, 2);
            }
            AddictionHighRiskManager.LJFF = curUserId;
            AddictionHighRiskManager.LJI = iIntValue;
        }
    }

    public static String LIZ(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((InterfaceC963620b4f) it.next()).LIZ()));
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null);
        }
        return "empty";
    }

    public final boolean LIZJ(boolean z) {
        List<C1318080kIN> listLJIIJJI;
        if (C214500lQ.LIZ) {
            C1317600kHb c1317600kHb = this.LIZ;
            c1317600kHb.LIZ();
            List<C1318070kIM> list = c1317600kHb.LJJIJIIJI;
            if (!this.LIZIZ.get()) {
                C1317600kHb c1317600kHb2 = this.LIZ;
                c1317600kHb2.LIZ();
                this.LIZJ = c1317600kHb2.LJJJJI;
                new ALambdaS859S0100000_28(this, 114);
                this.LIZIZ.set(true);
            }
            boolean zLIZIZ = LIZIZ(this.LIZJ, list);
            this.LIZJ = list;
            if (!zLIZIZ || !z || !AddictionHighRiskExemptSettings.LIZ().LIZJ()) {
                return false;
            }
            return true;
        }
        C1317600kHb c1317600kHb3 = this.LIZ;
        c1317600kHb3.LIZ();
        C1317660kHh c1317660kHh = c1317600kHb3.LJJIIZI;
        if (c1317660kHh != null) {
            listLJIIJJI = c1317660kHh.LJIIJJI();
        } else {
            listLJIIJJI = null;
        }
        if (!this.LIZLLL.get()) {
            C1317600kHb c1317600kHb4 = this.LIZ;
            c1317600kHb4.LIZ();
            this.LJ = c1317600kHb4.LJJJJ;
            new ALambdaS859S0100000_28(this, 113);
            this.LIZLLL.set(true);
        }
        boolean zLIZIZ2 = LIZIZ(this.LJ, listLJIIJJI);
        this.LJ = listLJIIJJI;
        if (!zLIZIZ2 || !z || !AddictionHighRiskExemptSettings.LIZ().LIZJ()) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(String str, String str2) {
        if (!AddictionHighRiskExemptSettings.LIZ().LIZIZ()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("local_value", str);
        bundle.putString("pull_value", str2);
        bundle.putString(Scene.SCENE_SERVICE, "system_block_mask");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_high_risk_param_change", bundle, "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager", "reportSystemBlockMaskParamChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(final java.util.List r5, final java.util.List r6) {
        /*
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager$needRevert$1 r0 = new com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager$needRevert$1
            r0.<init>()
            r4 = 1
            r3 = 0
            if (r5 == 0) goto Lf
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L19
        Lf:
            if (r6 == 0) goto Lcc
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto Lcc
            if (r5 == 0) goto L1f
        L19:
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L40
        L1f:
            if (r6 == 0) goto L3e
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L3e
            r0 = 124(0x7c, float:1.74E-43)
            kotlin.jvm.internal.AFLambdaS326S0000000_28 r0 = kotlin.jvm.internal.AFLambdaS326S0000000_28.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS326S0000000_28 r0 = (kotlin.jvm.internal.AFLambdaS326S0000000_28) r0
            X.C1316930kGW.LJFF(r0)
            java.lang.String r1 = LIZ(r5)
            java.lang.String r0 = LIZ(r6)
            LIZLLL(r1, r0)
            return r3
        L3e:
            if (r5 == 0) goto Lcb
        L40:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L50
            if (r6 == 0) goto Lb4
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto Lb4
            if (r5 == 0) goto Lcb
        L50:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Lcb
            if (r6 == 0) goto Lcb
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto Lcb
            int r1 = r5.size()
            int r0 = r6.size()
            if (r1 != r0) goto L9d
            java.util.Iterator r1 = r5.iterator()
        L6c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r2 = r1.next()
            X.0b4f r2 = (X.InterfaceC963620b4f) r2
            boolean r0 = r6.contains(r2)
            if (r0 != 0) goto L6c
            kotlin.jvm.internal.ALambdaS854S0100000_23 r1 = new kotlin.jvm.internal.ALambdaS854S0100000_23
            r0 = 301(0x12d, float:4.22E-43)
            r1.<init>(r2, r0)
            java.lang.String r1 = LIZ(r5)
            java.lang.String r0 = LIZ(r6)
            LIZLLL(r1, r0)
            return r4
        L91:
            r0 = 127(0x7f, float:1.78E-43)
            kotlin.jvm.internal.AFLambdaS326S0000000_28 r0 = kotlin.jvm.internal.AFLambdaS326S0000000_28.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS326S0000000_28 r0 = (kotlin.jvm.internal.AFLambdaS326S0000000_28) r0
            X.C1316930kGW.LJFF(r0)
            return r3
        L9d:
            r0 = 126(0x7e, float:1.77E-43)
            kotlin.jvm.internal.AFLambdaS326S0000000_28 r0 = kotlin.jvm.internal.AFLambdaS326S0000000_28.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS326S0000000_28 r0 = (kotlin.jvm.internal.AFLambdaS326S0000000_28) r0
            X.C1316930kGW.LJFF(r0)
            java.lang.String r1 = LIZ(r5)
            java.lang.String r0 = LIZ(r6)
            LIZLLL(r1, r0)
            return r4
        Lb4:
            r0 = 125(0x7d, float:1.75E-43)
            kotlin.jvm.internal.AFLambdaS326S0000000_28 r0 = kotlin.jvm.internal.AFLambdaS326S0000000_28.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS326S0000000_28 r0 = (kotlin.jvm.internal.AFLambdaS326S0000000_28) r0
            X.C1316930kGW.LJFF(r0)
            java.lang.String r1 = LIZ(r5)
            java.lang.String r0 = LIZ(r6)
            LIZLLL(r1, r0)
            return r4
        Lcb:
            return r3
        Lcc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager.LIZIZ(java.util.List, java.util.List):boolean");
    }
}
