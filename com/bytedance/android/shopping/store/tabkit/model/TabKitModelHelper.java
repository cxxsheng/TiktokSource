package com.bytedance.android.shopping.store.tabkit.model;

import X.C601540Nbp;
import X.C603250Nea;
import X.C603310Neg;
import X.C603390Neo;
import X.C603400Nep;
import X.C603490Ney;
import X.C603580Nf7;
import X.C603590Nf8;
import X.C603600Nf9;
import X.C603730NfM;
import X.C603740NfN;
import X.C603810NfU;
import X.C603820NfV;
import X.C603830NfW;
import X.C603900Nfd;
import X.C603970Nfk;
import X.C604010Nfo;
import X.C604040Nfr;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class TabKitModelHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJIIIIZZ(String str, TabKitAbilityConfig tabKitAbilityConfig) {
        String strLIZ;
        if (tabKitAbilityConfig != null && tabKitAbilityConfig.LIZIZ("tabkit_anniex_force")) {
            return true;
        }
        if (str != null && (strLIZ = C603600Nf9.LIZ(str)) != null && (!StringsKt__StringsKt.isBlank(strLIZ)) && C603400Nep.LIZJ(C603400Nep.LIZLLL().LIZ(), C603400Nep.LJFF().LIZ(), strLIZ) > 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(C603390Neo c603390Neo, C604010Nfo c604010Nfo) {
        Integer numLIZ;
        C604010Nfo c604010NfoLJIIJ;
        C604010Nfo c604010Nfo2;
        Integer numLIZ2 = null;
        if (c603390Neo.LJIIJ() == null) {
            if (c604010Nfo != null) {
                c604010Nfo2 = (C604010Nfo) GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c604010Nfo), C604010Nfo.class);
            } else {
                c604010Nfo2 = null;
            }
            c603390Neo.LJIJJLI(c604010Nfo2);
        }
        C604010Nfo c604010NfoLJIIJ2 = c603390Neo.LJIIJ();
        if (c604010NfoLJIIJ2 != null && (numLIZ = c604010NfoLJIIJ2.LIZ()) != null && numLIZ.intValue() == 0 && (c604010NfoLJIIJ = c603390Neo.LJIIJ()) != null) {
            if (c604010Nfo != null) {
                numLIZ2 = c604010Nfo.LIZ();
            }
            c604010NfoLJIIJ.LIZIZ(numLIZ2);
        }
    }

    public static void LIZJ(C601540Nbp c601540Nbp, C601540Nbp c601540Nbp2) {
        Integer numLIZLLL = null;
        if (c601540Nbp != null) {
            String strLJ = c601540Nbp.LJ();
            if (strLJ == null) {
                if (c601540Nbp2 != null) {
                    strLJ = c601540Nbp2.LJ();
                } else {
                    strLJ = null;
                }
            }
            c601540Nbp.LJIIIZ(strLJ);
            Integer numLIZ = c601540Nbp.LIZ();
            if (numLIZ == null) {
                if (c601540Nbp2 != null) {
                    numLIZ = c601540Nbp2.LIZ();
                } else {
                    numLIZ = null;
                }
            }
            c601540Nbp.LJFF(numLIZ);
            Integer numLIZIZ = c601540Nbp.LIZIZ();
            if (numLIZIZ == null) {
                if (c601540Nbp2 != null) {
                    numLIZIZ = c601540Nbp2.LIZIZ();
                } else {
                    numLIZIZ = null;
                }
            }
            c601540Nbp.LJI(numLIZIZ);
            Integer numLIZJ = c601540Nbp.LIZJ();
            if (numLIZJ == null) {
                if (c601540Nbp2 != null) {
                    numLIZJ = c601540Nbp2.LIZJ();
                } else {
                    numLIZJ = null;
                }
            }
            c601540Nbp.LJII(numLIZJ);
            Integer numLIZLLL2 = c601540Nbp.LIZLLL();
            if (numLIZLLL2 == null) {
                if (c601540Nbp2 != null) {
                    numLIZLLL = c601540Nbp2.LIZLLL();
                }
            } else {
                numLIZLLL = numLIZLLL2;
            }
            c601540Nbp.LJIIIIZZ(numLIZLLL);
        }
    }

    public static void LJII(C603390Neo c603390Neo, C603250Nea c603250Nea) {
        List<C603810NfU> listLIZJ;
        String strLIZIZ;
        C603310Neg c603310NegLJFF;
        if (c603250Nea != null) {
            C603310Neg c603310NegLJFF2 = c603390Neo.LJFF();
            if (c603310NegLJFF2 != null) {
                strLIZIZ = c603310NegLJFF2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            String strZk1 = c603250Nea.Zk1(strLIZIZ);
            C603310Neg c603310NegLJFF3 = c603390Neo.LJFF();
            if (c603310NegLJFF3 != null) {
                c603310NegLJFF3.LJFF(strZk1);
            }
            boolean zLJIIIIZZ = LJIIIIZZ(strZk1, c603250Nea.cl1());
            C603900Nfd c603900NfdLl1 = c603250Nea.ll1(c603390Neo.LJIILIIL());
            if (c603900NfdLl1 != null) {
                c603900NfdLl1.LJFF = zLJIIIIZZ;
            }
            if (zLJIIIIZZ && (c603310NegLJFF = c603390Neo.LJFF()) != null) {
                c603310NegLJFF.LJII(1);
            }
        }
        c603390Neo.LJIJI = ECHybridGsonUtilKt.toJSONString(c603390Neo);
        C603740NfN c603740NfNLJIIIIZZ = c603390Neo.LJIIIIZZ();
        if (c603740NfNLJIIIIZZ != null && (listLIZJ = c603740NfNLJIIIIZZ.LIZJ()) != null) {
            for (C603810NfU c603810NfU : listLIZJ) {
                c603810NfU.LJFF = ECHybridGsonUtilKt.toJSONString(c603810NfU);
            }
        }
    }

    public static void LIZ(MutablePropertyReference0Impl mutablePropertyReference0Impl, C603740NfN c603740NfN) {
        Boolean boolLIZ;
        List<C603810NfU> listLIZJ;
        C603830NfW c603830NfWLIZIZ;
        Object c603740NfN2;
        if (mutablePropertyReference0Impl.get() == null) {
            if (c603740NfN == null || (c603740NfN2 = GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c603740NfN), (Class<Object>) C603740NfN.class)) == null) {
                c603740NfN2 = new C603740NfN();
            }
            mutablePropertyReference0Impl.set(c603740NfN2);
        }
        C603740NfN c603740NfN3 = (C603740NfN) mutablePropertyReference0Impl.get();
        Boolean boolLIZ2 = null;
        if (c603740NfN3 != null) {
            C603740NfN c603740NfN4 = (C603740NfN) mutablePropertyReference0Impl.get();
            if (c603740NfN4 == null || (c603830NfWLIZIZ = c603740NfN4.LIZIZ()) == null) {
                if (c603740NfN != null) {
                    c603830NfWLIZIZ = c603740NfN.LIZIZ();
                } else {
                    c603830NfWLIZIZ = null;
                }
            }
            c603740NfN3.LJ(c603830NfWLIZIZ);
        }
        C603740NfN c603740NfN5 = (C603740NfN) mutablePropertyReference0Impl.get();
        if (c603740NfN5 != null) {
            C603740NfN c603740NfN6 = (C603740NfN) mutablePropertyReference0Impl.get();
            if (c603740NfN6 == null || (listLIZJ = c603740NfN6.LIZJ()) == null) {
                if (c603740NfN != null) {
                    listLIZJ = c603740NfN.LIZJ();
                } else {
                    listLIZJ = null;
                }
            }
            c603740NfN5.LJFF(listLIZJ);
        }
        C603740NfN c603740NfN7 = (C603740NfN) mutablePropertyReference0Impl.get();
        if (c603740NfN7 != null) {
            C603740NfN c603740NfN8 = (C603740NfN) mutablePropertyReference0Impl.get();
            if (c603740NfN8 != null && (boolLIZ = c603740NfN8.LIZ()) != null) {
                boolLIZ2 = boolLIZ;
            } else if (c603740NfN != null) {
                boolLIZ2 = c603740NfN.LIZ();
            }
            c603740NfN7.LIZLLL(boolLIZ2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C603580Nf7 r2, X.C603590Nf8 r3) {
        /*
            r1 = 0
            if (r2 == 0) goto L84
            java.lang.Integer r0 = r2.LIZ()
            if (r0 == 0) goto L96
            java.lang.Integer r0 = r2.LIZ()
            if (r0 == 0) goto L1e
            int r0 = r0.intValue()
            if (r0 != 0) goto L1e
        L15:
            if (r3 == 0) goto L94
            java.lang.Integer r0 = r3.LIZ()
        L1b:
            r2.LJIIIZ(r0)
        L1e:
            java.lang.Integer r0 = r2.LIZJ()
            if (r0 == 0) goto L91
            java.lang.Integer r0 = r2.LIZJ()
            if (r0 == 0) goto L39
            int r0 = r0.intValue()
            if (r0 != 0) goto L39
        L30:
            if (r3 == 0) goto L8f
            java.lang.Integer r0 = r3.LIZJ()
        L36:
            r2.LJIIJJI(r0)
        L39:
            X.0NfM r0 = r2.LJ()
            if (r0 != 0) goto L45
            if (r3 == 0) goto L8d
            X.0NfM r0 = r3.LJFF()
        L45:
            r2.LJIILIIL(r0)
            java.lang.String r0 = r2.LIZIZ()
            if (r0 != 0) goto L54
            if (r3 == 0) goto L8b
            java.lang.String r0 = r3.LIZIZ()
        L54:
            r2.LJIIJ(r0)
            java.lang.Integer r0 = r2.LIZLLL()
            if (r0 != 0) goto L63
            if (r3 == 0) goto L89
            java.lang.Integer r0 = r3.LJ()
        L63:
            r2.LJIIL(r0)
            java.lang.Integer r0 = r2.LJFF()
            if (r0 != 0) goto L72
            if (r3 == 0) goto L87
            java.lang.Integer r0 = r3.LJI()
        L72:
            r2.LJIILJJIL(r0)
            java.lang.Integer r0 = r2.LJII()
            if (r0 != 0) goto L85
            if (r3 == 0) goto L81
            java.lang.Integer r1 = r3.LJII()
        L81:
            r2.LJIILLIIL(r1)
        L84:
            return
        L85:
            r1 = r0
            goto L81
        L87:
            r0 = r1
            goto L72
        L89:
            r0 = r1
            goto L63
        L8b:
            r0 = r1
            goto L54
        L8d:
            r0 = r1
            goto L45
        L8f:
            r0 = r1
            goto L36
        L91:
            if (r2 == 0) goto L84
            goto L30
        L94:
            r0 = r1
            goto L1b
        L96:
            if (r2 == 0) goto L84
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper.LJ(X.0Nf7, X.0Nf8):void");
    }

    public static void LJFF(MutablePropertyReference0Impl mutablePropertyReference0Impl, C603590Nf8 c603590Nf8) {
        Integer numLIZJ;
        Integer numLIZ;
        C603580Nf7 c603580Nf7LIZLLL;
        Integer numLIZ2;
        C603730NfM c603730NfMLJFF;
        Integer numLIZJ2;
        Object objFromJson;
        C603580Nf7 c603580Nf7LJIIIIZZ = null;
        if (mutablePropertyReference0Impl.get() == null) {
            if (c603590Nf8 != null) {
                objFromJson = GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c603590Nf8), (Class<Object>) C603590Nf8.class);
            } else {
                objFromJson = null;
            }
            mutablePropertyReference0Impl.set(objFromJson);
        }
        final C603590Nf8 c603590Nf82 = (C603590Nf8) mutablePropertyReference0Impl.get();
        if (c603590Nf82 != null) {
            if (c603590Nf82.LIZJ() == null || ((numLIZJ2 = c603590Nf82.LIZJ()) != null && numLIZJ2.intValue() == 0)) {
                if (c603590Nf8 != null) {
                    numLIZJ = c603590Nf8.LIZJ();
                } else {
                    numLIZJ = null;
                }
                c603590Nf82.LJIIJJI(numLIZJ);
            }
            C603730NfM c603730NfMLJFF2 = c603590Nf82.LJFF();
            if (c603730NfMLJFF2 == null) {
                if (c603590Nf8 != null && (c603730NfMLJFF = c603590Nf8.LJFF()) != null) {
                    c603730NfMLJFF2 = (C603730NfM) GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c603730NfMLJFF), C603730NfM.class);
                } else {
                    c603730NfMLJFF2 = null;
                }
            }
            c603590Nf82.LJIILJJIL(c603730NfMLJFF2);
            String strLIZIZ = c603590Nf82.LIZIZ();
            if (strLIZIZ == null) {
                if (c603590Nf8 != null) {
                    strLIZIZ = c603590Nf8.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
            }
            c603590Nf82.LJIIJ(strLIZIZ);
            Integer numLJ = c603590Nf82.LJ();
            if (numLJ == null) {
                if (c603590Nf8 != null) {
                    numLJ = c603590Nf8.LJ();
                } else {
                    numLJ = null;
                }
            }
            c603590Nf82.LJIILIIL(numLJ);
            Integer numLJI = c603590Nf82.LJI();
            if (numLJI == null) {
                if (c603590Nf8 != null) {
                    numLJI = c603590Nf8.LJI();
                } else {
                    numLJI = null;
                }
            }
            c603590Nf82.LJIILL(numLJI);
            Integer numLJII = c603590Nf82.LJII();
            if (numLJII == null) {
                if (c603590Nf8 != null) {
                    numLJII = c603590Nf8.LJII();
                } else {
                    numLJII = null;
                }
            }
            c603590Nf82.LJIILLIIL(numLJII);
            if (c603590Nf82.LIZ() == null || ((numLIZ2 = c603590Nf82.LIZ()) != null && numLIZ2.intValue() == 0)) {
                if (c603590Nf8 != null) {
                    numLIZ = c603590Nf8.LIZ();
                } else {
                    numLIZ = null;
                }
                c603590Nf82.LJIIIZ(numLIZ);
            }
            MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(c603590Nf82) { // from class: com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper$completeTabBarStyleMultiStateConfig$1$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C603590Nf8) this.receiver).LIZLLL();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((C603590Nf8) this.receiver).LJIIL((C603580Nf7) obj);
                }
            };
            if (c603590Nf8 != null) {
                c603580Nf7LIZLLL = c603590Nf8.LIZLLL();
            } else {
                c603580Nf7LIZLLL = null;
            }
            LIZLLL(mutablePropertyReference0Impl2, c603580Nf7LIZLLL);
            MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(c603590Nf82) { // from class: com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper$completeTabBarStyleMultiStateConfig$1$2
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((C603590Nf8) this.receiver).LJIIIIZZ();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((C603590Nf8) this.receiver).LJIIZILJ((C603580Nf7) obj);
                }
            };
            if (c603590Nf8 != null) {
                c603580Nf7LJIIIIZZ = c603590Nf8.LJIIIIZZ();
            }
            LIZLLL(mutablePropertyReference0Impl3, c603580Nf7LJIIIIZZ);
            LJ(c603590Nf82.LIZLLL(), c603590Nf82);
            LJ(c603590Nf82.LJIIIIZZ(), c603590Nf82);
        }
    }

    public static void LIZLLL(MutablePropertyReference0Impl mutablePropertyReference0Impl, C603580Nf7 c603580Nf7) {
        C601540Nbp c601540NbpLJIIIIZZ;
        C601540Nbp c601540NbpLJI;
        Integer numLIZ;
        Integer numLIZJ;
        Integer numLIZ2;
        C603730NfM c603730NfMLJ;
        C601540Nbp c601540NbpLJI2;
        C601540Nbp c601540NbpLJIIIIZZ2;
        Object c603580Nf72;
        if (mutablePropertyReference0Impl.get() == null) {
            if (c603580Nf7 == null || (c603580Nf72 = GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c603580Nf7), (Class<Object>) C603580Nf7.class)) == null) {
                c603580Nf72 = new C603580Nf7();
            }
            mutablePropertyReference0Impl.set(c603580Nf72);
        }
        C603580Nf7 c603580Nf73 = (C603580Nf7) mutablePropertyReference0Impl.get();
        if (c603580Nf73 != null) {
            C601540Nbp c601540NbpLJIIIIZZ3 = c603580Nf73.LJIIIIZZ();
            Integer numLIZJ2 = null;
            if (c601540NbpLJIIIIZZ3 == null) {
                if (c603580Nf7 != null && (c601540NbpLJIIIIZZ2 = c603580Nf7.LJIIIIZZ()) != null) {
                    c601540NbpLJIIIIZZ3 = (C601540Nbp) GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c601540NbpLJIIIIZZ2), C601540Nbp.class);
                } else {
                    c601540NbpLJIIIIZZ3 = null;
                }
            }
            c603580Nf73.LJIIZILJ(c601540NbpLJIIIIZZ3);
            C601540Nbp c601540NbpLJI3 = c603580Nf73.LJI();
            if (c601540NbpLJI3 == null) {
                if (c603580Nf7 != null && (c601540NbpLJI2 = c603580Nf7.LJI()) != null) {
                    c601540NbpLJI3 = (C601540Nbp) GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c601540NbpLJI2), C601540Nbp.class);
                } else {
                    c601540NbpLJI3 = null;
                }
            }
            c603580Nf73.LJIILL(c601540NbpLJI3);
            C601540Nbp c601540NbpLJIIIIZZ4 = c603580Nf73.LJIIIIZZ();
            if (c603580Nf7 != null) {
                c601540NbpLJIIIIZZ = c603580Nf7.LJIIIIZZ();
            } else {
                c601540NbpLJIIIIZZ = null;
            }
            LIZJ(c601540NbpLJIIIIZZ4, c601540NbpLJIIIIZZ);
            C601540Nbp c601540NbpLJI4 = c603580Nf73.LJI();
            if (c603580Nf7 != null) {
                c601540NbpLJI = c603580Nf7.LJI();
            } else {
                c601540NbpLJI = null;
            }
            LIZJ(c601540NbpLJI4, c601540NbpLJI);
            C603730NfM c603730NfMLJ2 = c603580Nf73.LJ();
            if (c603730NfMLJ2 == null) {
                if (c603580Nf7 != null && (c603730NfMLJ = c603580Nf7.LJ()) != null) {
                    c603730NfMLJ2 = (C603730NfM) GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c603730NfMLJ), C603730NfM.class);
                } else {
                    c603730NfMLJ2 = null;
                }
            }
            c603580Nf73.LJIILIIL(c603730NfMLJ2);
            if (c603580Nf73.LIZ() == null || ((numLIZ2 = c603580Nf73.LIZ()) != null && numLIZ2.intValue() == 0)) {
                if (c603580Nf7 != null) {
                    numLIZ = c603580Nf7.LIZ();
                } else {
                    numLIZ = null;
                }
                c603580Nf73.LJIIIZ(numLIZ);
            }
            Integer numLIZLLL = c603580Nf73.LIZLLL();
            if (numLIZLLL == null) {
                if (c603580Nf7 != null) {
                    numLIZLLL = c603580Nf7.LIZLLL();
                } else {
                    numLIZLLL = null;
                }
            }
            c603580Nf73.LJIIL(numLIZLLL);
            Integer numLJFF = c603580Nf73.LJFF();
            if (numLJFF == null) {
                if (c603580Nf7 != null) {
                    numLJFF = c603580Nf7.LJFF();
                } else {
                    numLJFF = null;
                }
            }
            c603580Nf73.LJIILJJIL(numLJFF);
            Integer numLJII = c603580Nf73.LJII();
            if (numLJII == null) {
                if (c603580Nf7 != null) {
                    numLJII = c603580Nf7.LJII();
                } else {
                    numLJII = null;
                }
            }
            c603580Nf73.LJIILLIIL(numLJII);
            String strLIZIZ = c603580Nf73.LIZIZ();
            if (strLIZIZ == null) {
                if (c603580Nf7 != null) {
                    strLIZIZ = c603580Nf7.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
            }
            c603580Nf73.LJIIJ(strLIZIZ);
            if (c603580Nf73.LIZJ() == null || ((numLIZJ = c603580Nf73.LIZJ()) != null && numLIZJ.intValue() == 0)) {
                if (c603580Nf7 != null) {
                    numLIZJ2 = c603580Nf7.LIZJ();
                }
                c603580Nf73.LJIIJJI(numLIZJ2);
            }
        }
    }

    public static void LJI(C603490Ney resp, C603250Nea c603250Nea) {
        C603580Nf7 c603580Nf7LIZLLL;
        C603580Nf7 c603580Nf7LJIIIIZZ;
        C603580Nf7 c603580Nf7LIZLLL2;
        C603580Nf7 c603580Nf7LJIIIIZZ2;
        List<C603820NfV> listLIZ;
        String strLIZ;
        String strLIZ2;
        C603580Nf7 c603580Nf7;
        C603580Nf7 c603580Nf72;
        Intrinsics.checkNotNullParameter(resp, "resp");
        C603590Nf8 c603590Nf8LJIIJJI = resp.LJIIJJI();
        Object obj = null;
        if (c603590Nf8LJIIJJI != null && c603590Nf8LJIIJJI.LJIIIIZZ() == null && c603590Nf8LJIIJJI != null) {
            C603580Nf7 c603580Nf7LIZLLL3 = c603590Nf8LJIIJJI.LIZLLL();
            if (c603580Nf7LIZLLL3 != null) {
                c603580Nf72 = (C603580Nf7) GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c603580Nf7LIZLLL3), C603580Nf7.class);
            } else {
                c603580Nf72 = null;
            }
            c603590Nf8LJIIJJI.LJIIZILJ(c603580Nf72);
        }
        C603590Nf8 c603590Nf8LIZLLL = resp.LIZLLL();
        if (c603590Nf8LIZLLL != null && c603590Nf8LIZLLL.LJIIIIZZ() == null && c603590Nf8LIZLLL != null) {
            C603580Nf7 c603580Nf7LIZLLL4 = c603590Nf8LIZLLL.LIZLLL();
            if (c603580Nf7LIZLLL4 != null) {
                c603580Nf7 = (C603580Nf7) GsonProtectorUtils.fromJson(new Gson(), ECHybridGsonUtilKt.toJSONString(c603580Nf7LIZLLL4), C603580Nf7.class);
            } else {
                c603580Nf7 = null;
            }
            c603590Nf8LIZLLL.LJIIZILJ(c603580Nf7);
        }
        if (c603590Nf8LJIIJJI != null) {
            c603580Nf7LIZLLL = c603590Nf8LJIIJJI.LIZLLL();
        } else {
            c603580Nf7LIZLLL = null;
        }
        LJ(c603580Nf7LIZLLL, c603590Nf8LJIIJJI);
        if (c603590Nf8LJIIJJI != null) {
            c603580Nf7LJIIIIZZ = c603590Nf8LJIIJJI.LJIIIIZZ();
        } else {
            c603580Nf7LJIIIIZZ = null;
        }
        LJ(c603580Nf7LJIIIIZZ, c603590Nf8LJIIJJI);
        if (c603590Nf8LIZLLL != null) {
            c603580Nf7LIZLLL2 = c603590Nf8LIZLLL.LIZLLL();
        } else {
            c603580Nf7LIZLLL2 = null;
        }
        LJ(c603580Nf7LIZLLL2, c603590Nf8LIZLLL);
        if (c603590Nf8LIZLLL != null) {
            c603580Nf7LJIIIIZZ2 = c603590Nf8LIZLLL.LJIIIIZZ();
        } else {
            c603580Nf7LJIIIIZZ2 = null;
        }
        LJ(c603580Nf7LJIIIIZZ2, c603590Nf8LIZLLL);
        List<C603390Neo> listLJIIIZ = resp.LJIIIZ();
        if (listLJIIIZ != null) {
            int i = 0;
            for (Object obj2 : listLJIIIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final C603390Neo c603390Neo = (C603390Neo) obj2;
                LIZ(new MutablePropertyReference0Impl(c603390Neo) { // from class: com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper$doPostProcess$1$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((C603390Neo) this.receiver).LJIIIIZZ();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj3) {
                        ((C603390Neo) this.receiver).LJIJJ((C603740NfN) obj3);
                    }
                }, resp.LJFF());
                Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(i), obj);
                c603390Neo.getClass();
                c603390Neo.LJIIZILJ = pair;
                LJFF(new MutablePropertyReference0Impl(c603390Neo) { // from class: com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper$doPostProcess$1$2
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((C603390Neo) this.receiver).LJIILL();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj3) {
                        ((C603390Neo) this.receiver).LJJ((C603590Nf8) obj3);
                    }
                }, c603590Nf8LJIIJJI);
                LJFF(new MutablePropertyReference0Impl(c603390Neo) { // from class: com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper$doPostProcess$1$3
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((C603390Neo) this.receiver).LIZJ();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj3) {
                        ((C603390Neo) this.receiver).LJIJ((C603590Nf8) obj3);
                    }
                }, c603590Nf8LIZLLL);
                LIZIZ(c603390Neo, resp.LJII());
                List<C603390Neo> listLJIIL = c603390Neo.LJIIL();
                if (listLJIIL != null) {
                    int i3 = 0;
                    for (Object obj3 : listLJIIL) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        final C603390Neo c603390Neo2 = (C603390Neo) obj3;
                        c603390Neo2.LJIILLIIL = c603390Neo;
                        c603390Neo2.LJIIZILJ = new Pair<>(Integer.valueOf(i), Integer.valueOf(i3));
                        LIZ(new MutablePropertyReference0Impl(c603390Neo2) { // from class: com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper$doPostProcess$1$4$1
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            public Object get() {
                                return ((C603390Neo) this.receiver).LJIIIIZZ();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(Object obj4) {
                                ((C603390Neo) this.receiver).LJIJJ((C603740NfN) obj4);
                            }
                        }, c603390Neo.LJIIIIZZ());
                        LJFF(new MutablePropertyReference0Impl(c603390Neo2) { // from class: com.bytedance.android.shopping.store.tabkit.model.TabKitModelHelper$doPostProcess$1$4$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            public Object get() {
                                return ((C603390Neo) this.receiver).LJIILL();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(Object obj4) {
                                ((C603390Neo) this.receiver).LJJ((C603590Nf8) obj4);
                            }
                        }, c603390Neo.LJIILL());
                        LIZIZ(c603390Neo2, c603390Neo.LJIIJ());
                        LJII(c603390Neo2, c603250Nea);
                        i3 = i4;
                    }
                }
                LJII(c603390Neo, c603250Nea);
                i = i2;
                obj = null;
            }
        }
        if (c603250Nea != null) {
            C603970Nfk c603970NfkLJIIJ = resp.LJIIJ();
            if (c603970NfkLJIIJ != null) {
                C603970Nfk c603970NfkLJIIJ2 = resp.LJIIJ();
                if (c603970NfkLJIIJ2 != null) {
                    strLIZ2 = c603970NfkLJIIJ2.LIZ();
                } else {
                    strLIZ2 = null;
                }
                c603970NfkLJIIJ.LIZJ(c603250Nea.Zk1(strLIZ2));
            }
            C603970Nfk c603970NfkLIZJ = resp.LIZJ();
            if (c603970NfkLIZJ != null) {
                C603970Nfk c603970NfkLIZJ2 = resp.LIZJ();
                if (c603970NfkLIZJ2 != null) {
                    strLIZ = c603970NfkLIZJ2.LIZ();
                } else {
                    strLIZ = null;
                }
                c603970NfkLIZJ.LIZJ(c603250Nea.Zk1(strLIZ));
            }
            C604040Nfr c604040NfrLJI = resp.LJI();
            if (c604040NfrLJI != null && (listLIZ = c604040NfrLJI.LIZ()) != null) {
                for (C603820NfV c603820NfV : listLIZ) {
                    c603820NfV.LIZLLL(c603250Nea.Zk1(c603820NfV.LIZ()));
                }
            }
        }
        resp.LJIIL = true;
    }
}
