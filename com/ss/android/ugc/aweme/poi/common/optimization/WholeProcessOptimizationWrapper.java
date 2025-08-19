package com.ss.android.ugc.aweme.poi.common.optimization;

import X.C14VF;
import X.C16PB;
import X.C16PD;
import X.C16PE;
import X.C16PF;
import X.C16PG;
import X.C16PH;
import X.C1917100zsX;
import X.C787970Uoq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.poi.common.optimization.libra.WPOptimization1Experiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class WholeProcessOptimizationWrapper {
    public static final WholeProcessOptimizationWrapper LIZ = new WholeProcessOptimizationWrapper();
    public static final C16PE LIZIZ;
    public static final C16PG LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Code {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Code[] $VALUES;
        public static final Code FAILURE;
        public static final Code SUCCESS;
        public final int value;

        public static EnumEntries<Code> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Code[] values() {
            return (Code[]) $VALUES.clone();
        }

        static {
            Code code = new Code("FAILURE", 0, 0);
            FAILURE = code;
            Code code2 = new Code("SUCCESS", 1, 1);
            SUCCESS = code2;
            Code[] codeArr = {code, code2};
            $VALUES = codeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(codeArr);
        }

        public static Code valueOf(String str) {
            return (Code) Enum.valueOf(Code.class, str);
        }

        public Code(String str, int i, int i2) {
            this.value = i2;
        }
    }

    static {
        C16PE c16peLIZJ;
        C16PG c16pgLIZ;
        C14VF.LIZ.getClass();
        Lazy lazy = WPOptimization1Experiment.LIZIZ;
        C16PF c16pf = (C16PF) lazy.getValue();
        C16PG c16pgLIZ2 = null;
        if (c16pf != null) {
            c16peLIZJ = c16pf.LIZJ();
        } else {
            c16peLIZJ = null;
        }
        if (c16peLIZJ == null) {
            C16PF c16pf2 = (C16PF) SettingsManager.getInstance().getValueSafely("local_service_opt_settings", C16PF.class, null);
            if (c16pf2 != null) {
                c16peLIZJ = c16pf2.LIZJ();
            } else {
                c16peLIZJ = null;
            }
        }
        LIZIZ = c16peLIZJ;
        C16PF c16pf3 = (C16PF) lazy.getValue();
        if (c16pf3 != null && (c16pgLIZ = c16pf3.LIZ()) != null) {
            c16pgLIZ2 = c16pgLIZ;
        } else {
            C16PF c16pf4 = (C16PF) SettingsManager.getInstance().getValueSafely("local_service_opt_settings", C16PF.class, null);
            if (c16pf4 != null) {
                c16pgLIZ2 = c16pf4.LIZ();
            }
        }
        LIZJ = c16pgLIZ2;
    }

    public final void LJFF(String str) {
        boolean zBooleanValue;
        Boolean boolLIZJ;
        PoiBizCode poiBizCodeLIZ = LIZ(str);
        PageEnum pageEnum = PageEnum.POI;
        C16PG c16pg = LIZJ;
        if (c16pg != null && (boolLIZJ = c16pg.LIZJ()) != null) {
            zBooleanValue = boolLIZJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        LJI(this, poiBizCodeLIZ, pageEnum, false, false, Boolean.valueOf(zBooleanValue), 44);
    }

    public static PoiBizCode LIZ(String str) {
        Object obj;
        int i;
        if (str == null) {
            str = "default";
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.com.opt3.wh", "gbizcod", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        for (PoiBizCode poiBizCode : PoiBizCode.values()) {
            if (Intrinsics.areEqual(poiBizCode.bizCode, str)) {
                Result.m1866constructorimpl(poiBizCode);
                obj = poiBizCode;
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj2 = obj;
                if (zM1872isFailureimpl) {
                    obj2 = null;
                }
                PoiBizCode poiBizCode2 = (PoiBizCode) obj2;
                if (poiBizCode2 == null) {
                    return PoiBizCode.DEFAULT;
                }
                return poiBizCode2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.net.Uri r17) {
        /*
            r16 = this;
            r10 = 0
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r6 = "ointgoodetrou"
            java.lang.String r5 = "c.s.a.u.aw.p.com.opt3.wh"
            r1 = r17
            if (r1 == 0) goto L2a
            java.lang.String r0 = "biz_code"
            java.lang.String r9 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L17
            kotlin.Result.m1866constructorimpl(r9)     // Catch: java.lang.Throwable -> L17
            goto L22
        L17:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r9)
        L22:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r9)
            if (r0 != 0) goto L2a
            if (r9 != 0) goto L2c
        L2a:
            java.lang.String r9 = "default"
        L2c:
            com.ss.android.ugc.aweme.poi.bean.PoiBizCode[] r4 = com.ss.android.ugc.aweme.poi.bean.PoiBizCode.values()
            r13 = 0
            int r3 = r4.length     // Catch: java.lang.Throwable -> L4e
            r2 = 0
        L33:
            if (r2 >= r3) goto L46
            r1 = r4[r2]     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = r1.bizCode     // Catch: java.lang.Throwable -> L4e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L43
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4e
            goto L59
        L43:
            int r2 = r2 + 1
            goto L33
        L46:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "Array contains no element matching the predicate."
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L4e
            throw r1     // Catch: java.lang.Throwable -> L4e
        L4e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L59:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L60
            r10 = r1
        L60:
            com.ss.android.ugc.aweme.poi.bean.PoiBizCode r10 = (com.ss.android.ugc.aweme.poi.bean.PoiBizCode) r10
            if (r10 != 0) goto L66
            com.ss.android.ugc.aweme.poi.bean.PoiBizCode r10 = com.ss.android.ugc.aweme.poi.bean.PoiBizCode.DEFAULT
        L66:
            com.ss.android.ugc.aweme.poi.common.optimization.PageEnum r11 = com.ss.android.ugc.aweme.poi.common.optimization.PageEnum.GOODS_DETAIL
            X.16PG r2 = com.ss.android.ugc.aweme.poi.common.optimization.WholeProcessOptimizationWrapper.LIZJ
            r1 = 1
            if (r2 == 0) goto L97
            java.lang.Boolean r0 = r2.LIZ()
            if (r0 == 0) goto L97
            boolean r12 = r0.booleanValue()
        L77:
            java.lang.Boolean r0 = r2.LIZIZ()
            if (r0 == 0) goto L81
            boolean r13 = r0.booleanValue()
        L81:
            java.lang.Boolean r0 = r2.LIZJ()
            if (r0 == 0) goto L8b
            boolean r1 = r0.booleanValue()
        L8b:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r1)
            r15 = 32
            r9 = r16
            LJI(r9, r10, r11, r12, r13, r14, r15)
            return
        L97:
            r12 = 1
            if (r2 == 0) goto L8b
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.common.optimization.WholeProcessOptimizationWrapper.LJ(android.net.Uri):void");
    }

    public static PageEnum LIZLLL(String str, C16PH c16ph) {
        boolean z;
        Object obj;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj2 = null;
        if (z) {
            c16ph.LIZ(Code.FAILURE, "page字段找不到，请检查配置。");
            return null;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.com.opt3.wh", "gpagenu1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        for (PageEnum pageEnum : PageEnum.values()) {
            if (Intrinsics.areEqual(pageEnum.page, str)) {
                Result.m1866constructorimpl(pageEnum);
                obj = pageEnum;
                if (!Result.m1872isFailureimpl(obj)) {
                    obj2 = obj;
                }
                PageEnum pageEnum2 = (PageEnum) obj2;
                if (pageEnum2 == null) {
                    c16ph.LIZ(Code.FAILURE, "page字段找不到，请检查配置。");
                }
                return pageEnum2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static void LJII(String timing, String str, PageEnum pageEnum) {
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(pageEnum, "pageEnum");
        C1917100zsX.LIZIZ(timing, LIZIZ(str, pageEnum, "fmp", null));
    }

    public static List LIZIZ(String str, PageEnum pageEnum, String str2, C16PH c16ph) {
        String[] strArrLIZIZ;
        List list;
        Intrinsics.checkNotNullParameter(pageEnum, "pageEnum");
        PoiBizCode poiBizCodeLIZ = LIZ(str);
        if (str2 == null) {
            str2 = "default";
        }
        C787970Uoq c787970UoqLIZJ = LIZJ(poiBizCodeLIZ, pageEnum, str2, c16ph);
        if (c787970UoqLIZJ != null && (strArrLIZIZ = c787970UoqLIZJ.LIZIZ()) != null && (list = ArraysKt___ArraysKt.toList(strArrLIZIZ)) != null) {
            return list;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static C787970Uoq LIZJ(PoiBizCode poiBizCode, PageEnum pageEnum, String str, C16PH c16ph) {
        C16PD c16pdLJ;
        C787970Uoq[] c787970UoqArrLIZJ;
        String[] strArrLIZ;
        boolean z;
        C16PE c16pe = LIZIZ;
        if (c16pe == null) {
            if (c16ph != null) {
                c16ph.LIZ(Code.FAILURE, "获取不到Settings/Libra配置，请配置。");
            }
            return null;
        }
        int i = C16PB.LIZ[poiBizCode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        c16pdLJ = c16pe.LIZ();
                    } else {
                        c16pdLJ = c16pe.LIZJ();
                    }
                } else {
                    c16pdLJ = c16pe.LIZIZ();
                }
            } else {
                c16pdLJ = c16pe.LIZLLL();
            }
        } else {
            c16pdLJ = c16pe.LJ();
        }
        if (c16pdLJ == null) {
            if (c16ph != null) {
                c16ph.LIZ(Code.FAILURE, "行业字段找不到，default字段也找不到，请检查下配置。");
            }
            return null;
        }
        int i2 = C16PB.LIZIZ[pageEnum.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            c787970UoqArrLIZJ = c16pdLJ.LJ();
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        c787970UoqArrLIZJ = c16pdLJ.LIZ();
                    }
                } else {
                    c787970UoqArrLIZJ = c16pdLJ.LIZIZ();
                }
            } else {
                c787970UoqArrLIZJ = c16pdLJ.LIZLLL();
            }
        } else {
            c787970UoqArrLIZJ = c16pdLJ.LIZJ();
        }
        if (c787970UoqArrLIZJ != null) {
            C787970Uoq c787970Uoq = null;
            for (C787970Uoq c787970Uoq2 : c787970UoqArrLIZJ) {
                if (c787970Uoq2 != null && (strArrLIZ = c787970Uoq2.LIZ()) != null) {
                    for (String str2 : strArrLIZ) {
                        String[] strArrLIZIZ = c787970Uoq2.LIZIZ();
                        if (strArrLIZIZ != null && strArrLIZIZ.length != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Intrinsics.areEqual(str, str2) && z) {
                            return c787970Uoq2;
                        }
                        if (Intrinsics.areEqual("default", str2) && z) {
                            c787970Uoq = c787970Uoq2;
                        }
                    }
                }
            }
            if (c787970Uoq != null) {
                if (c16ph != null) {
                    c16ph.LIZ(Code.SUCCESS, "name找不到，默认使用default配置。");
                }
                return c787970Uoq;
            }
            if (c16ph != null) {
                c16ph.LIZ(Code.FAILURE, "name找不到，default也找不到，请检查下配置。");
            }
        }
        return null;
    }

    public static void LJI(WholeProcessOptimizationWrapper wholeProcessOptimizationWrapper, PoiBizCode poiBizCode, PageEnum pageEnum, boolean z, boolean z2, Boolean bool, int i) {
        List listEmptyList;
        boolean zBooleanValue = false;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            bool = null;
        }
        wholeProcessOptimizationWrapper.getClass();
        C787970Uoq c787970UoqLIZJ = LIZJ(poiBizCode, pageEnum, "default", null);
        if (c787970UoqLIZJ != null) {
            TransmitHandler transmitHandler = C1917100zsX.LIZ;
            String[] strArrLIZIZ = c787970UoqLIZJ.LIZIZ();
            if (strArrLIZIZ == null || (listEmptyList = ArraysKt___ArraysKt.toList(strArrLIZIZ)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1917100zsX.LIZJ("router", listEmptyList);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            C1917100zsX.LIZ(200L, z, z2, zBooleanValue);
        }
    }
}
