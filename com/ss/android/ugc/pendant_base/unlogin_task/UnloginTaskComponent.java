package com.ss.android.ugc.pendant_base.unlogin_task;

import X.AbstractC1127360fKl;
import X.C1114080ezL;
import X.C1126400fJD;
import X.C1130120fPD;
import X.C1132340fSn;
import X.C1133630fUs;
import X.C1133640fUt;
import X.C1133650fUu;
import X.C1133770fV6;
import X.C1134010fVU;
import X.C1140120ffL;
import X.C1150120fvT;
import X.InterfaceC1131890fS4;
import X.InterfaceC1132030fSI;
import X.InterfaceC1132180fSX;
import X.InterfaceC1132510fT4;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.big_red_packet.BigRedPacketStatusCache;
import com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.ILuckyBagService;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.unlogin_task.UnloginTaskAppLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UnloginTaskComponent extends AbstractC1127360fKl implements InterfaceC1131890fS4 {

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy<Keva> f14070m = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(627));
    public C1133770fV6 c;
    public boolean d;
    public boolean e;
    public Long f;
    public boolean g;
    public boolean h;
    public Integer i;
    public Long j;
    public boolean k;
    public C1132340fSn l;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "unlogin_task";
    }

    public final boolean LLLLLL() {
        return AccountProxyService.userService().isLogin();
    }

    @Override // X.InterfaceC1131890fS4
    public final boolean LLIIL() {
        C1133770fV6 c1133770fV6;
        Integer numLJ;
        if (LLLLLL() || (c1133770fV6 = this.c) == null || (numLJ = c1133770fV6.LJ()) == null || numLJ.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1131890fS4
    public final boolean LLJJIJIIJIL() {
        C1132340fSn c1132340fSn;
        String strLJI;
        if (!this.h || (c1132340fSn = this.l) == null || (strLJI = c1132340fSn.LJI()) == null || strLJI.length() == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1131890fS4
    public final void LJJIJIIJI() {
        Integer num;
        if (!LLLLLL() && (num = this.i) != null) {
            if (num.intValue() == 0) {
                UnloginTaskAppLog.LIZ(UnloginTaskAppLog.BarType.LUCKY_BAG, true);
            } else {
                if (num.intValue() != 1) {
                    return;
                }
                UnloginTaskAppLog.LIZ(UnloginTaskAppLog.BarType.LUCKY_BAG, false);
            }
        }
    }

    @Override // X.InterfaceC1131890fS4
    public final boolean LJJJJZ() {
        boolean zLIZ;
        LLZZJLIL();
        if (!LLLLLL()) {
            if (this.h) {
                if (this.e) {
                    C1140120ffL.LIZ.getClass();
                    zLIZ = C1150120fvT.LIZLLL();
                } else {
                    zLIZ = BigRedPacketStatusCache.LIZ();
                }
                if (!zLIZ) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1131890fS4
    public final boolean LJLLILLLL() {
        boolean zLIZ;
        LLZZJLIL();
        if (!LLLLLL() && this.h) {
            if (this.e) {
                C1140120ffL.LIZ.getClass();
                zLIZ = C1150120fvT.LIZLLL();
            } else {
                zLIZ = BigRedPacketStatusCache.LIZ();
            }
            if (zLIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LLZ() {
        Integer num;
        if (!LLLLLL() && (num = this.i) != null) {
            if (num.intValue() == 0) {
                UnloginTaskAppLog.LIZIZ(UnloginTaskAppLog.BarType.PROGRESS_BAR, true);
                UnloginTaskAppLog.LIZIZ(UnloginTaskAppLog.BarType.LUCKY_BAG, true);
            } else {
                if (num.intValue() != 1) {
                    return;
                }
                UnloginTaskAppLog.LIZIZ(UnloginTaskAppLog.BarType.PROGRESS_BAR, false);
                UnloginTaskAppLog.LIZIZ(UnloginTaskAppLog.BarType.LUCKY_BAG, false);
            }
        }
    }

    public final void LLZZJLIL() {
        if (!LLLLLL() && !this.h) {
            long jLIZ = C1114080ezL.LIZ();
            Long l = this.j;
            if (this.k && l != null && jLIZ - l.longValue() > 86400000) {
                this.h = true;
            }
        }
    }

    @Override // X.InterfaceC1131890fS4
    public final void LLLF() {
        IPendantFactory iPendantFactoryLJII;
        IVideoPendant iVideoPendantLIZIZ;
        ALog.i("UnloginTaskComponent", "triggerByCloseBigRedPacket");
        InterfaceC1132510fT4 interfaceC1132510fT4 = (InterfaceC1132510fT4) this.a.query(InterfaceC1132510fT4.class);
        if (interfaceC1132510fT4 != null) {
            interfaceC1132510fT4.LLJLLL(true);
        }
        InterfaceC1132180fSX interfaceC1132180fSX = (InterfaceC1132180fSX) this.a.query(InterfaceC1132180fSX.class);
        if (interfaceC1132180fSX != null && interfaceC1132180fSX.LLLIL() && (iPendantFactoryLJII = PendantFactoryImpl.LJII()) != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.startPendantCount();
        }
        InterfaceC1132030fSI interfaceC1132030fSI = (InterfaceC1132030fSI) this.a.query(InterfaceC1132030fSI.class);
        if (interfaceC1132030fSI != null) {
            interfaceC1132030fSI.LJJJJIZL();
        }
    }

    public final void LLZZ() {
        String strLIZLLL;
        ILuckyBagService iLuckyBagServiceLIZLLL;
        boolean z;
        C1133770fV6 c1133770fV6 = this.c;
        Long lValueOf = null;
        if (c1133770fV6 != null) {
            strLIZLLL = c1133770fV6.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (!LLLLLL() && strLIZLLL != null && strLIZLLL.length() != 0) {
            if (!this.g) {
                long jLongValue = 0;
                if (this.f == null) {
                    Keva value = f14070m.getValue();
                    if (value != null) {
                        lValueOf = Long.valueOf(value.getLong("tips_last_show_time", 0L));
                    }
                    this.f = lValueOf;
                }
                Long l = this.f;
                if (l != null) {
                    jLongValue = l.longValue();
                }
                if (jLongValue > C1114080ezL.LIZIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                this.g = z;
            }
            if (!this.g) {
                this.g = true;
                Long lValueOf2 = Long.valueOf(C1114080ezL.LIZ());
                if (lValueOf2 != null) {
                    this.f = lValueOf2;
                    Keva value2 = f14070m.getValue();
                    if (value2 != null) {
                        value2.storeLong("tips_last_show_time", lValueOf2.longValue());
                    }
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILuckyBagService.class, false);
                if (serviceFromMap != null) {
                    iLuckyBagServiceLIZLLL = (ILuckyBagService) serviceFromMap;
                } else {
                    iLuckyBagServiceLIZLLL = LuckyBagServiceImpl.LIZLLL();
                }
                if (iLuckyBagServiceLIZLLL != null) {
                    iLuckyBagServiceLIZLLL.LIZJ(strLIZLLL);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnloginTaskComponent(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // X.InterfaceC1131890fS4
    public final void LJIL(String clickEnterFrom) {
        Integer num;
        Intrinsics.checkNotNullParameter(clickEnterFrom, "clickEnterFrom");
        if (!LLLLLL() && (num = this.i) != null) {
            if (num.intValue() == 0) {
                UnloginTaskAppLog.LIZ(UnloginTaskAppLog.BarType.PROGRESS_BAR, true);
            } else {
                if (num.intValue() != 1) {
                    return;
                }
                UnloginTaskAppLog.LIZ(UnloginTaskAppLog.BarType.PROGRESS_BAR, false);
            }
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        C1133770fV6 c1133770fV6LJ;
        boolean z;
        Integer numLIZ;
        C1130120fPD c1130120fPDLJIILLIIL;
        Integer numLIZIZ;
        C1133770fV6 c1133770fV6;
        C1133630fUs c1133630fUsLJIIJ;
        Long lLIZ = null;
        if (c1133640fUt != null && (c1133630fUsLJIIJ = c1133640fUt.LJIIJ()) != null) {
            c1133770fV6LJ = c1133630fUsLJIIJ.LJ();
        } else {
            c1133770fV6LJ = null;
        }
        this.c = c1133770fV6LJ;
        boolean z2 = false;
        if (C1134010fVU.LIZ(c1133770fV6LJ) || (((c1133770fV6 = this.c) == null || c1133770fV6.LIZ() == null) && this.h)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (z) {
            numLIZ = 1;
        } else {
            C1133770fV6 c1133770fV62 = this.c;
            if (c1133770fV62 != null) {
                numLIZ = c1133770fV62.LIZ();
            } else {
                numLIZ = null;
            }
        }
        this.i = numLIZ;
        this.j = Long.valueOf(C1114080ezL.LIZIZ());
        C1133770fV6 c1133770fV63 = this.c;
        if (c1133770fV63 != null && (numLIZIZ = c1133770fV63.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            z2 = true;
        }
        this.k = z2;
        if (c1133640fUt != null && (c1130120fPDLJIILLIIL = c1133640fUt.LJIILLIIL()) != null) {
            lLIZ = c1130120fPDLJIILLIIL.LIZ();
        }
        LLZLLLL(lLIZ);
        LLZZ();
        LLZ();
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        C1133770fV6 c1133770fV6LJ;
        Integer numLIZ;
        C1132340fSn c1132340fSnLIZIZ;
        C1130120fPD c1130120fPDLJJIII;
        C1133630fUs c1133630fUsLJIIL;
        C1133630fUs c1133630fUsLJIIL2;
        Long lLIZ = null;
        if (c1133650fUu != null && (c1133630fUsLJIIL2 = c1133650fUu.LJIIL()) != null) {
            c1133770fV6LJ = c1133630fUsLJIIL2.LJ();
        } else {
            c1133770fV6LJ = null;
        }
        this.c = c1133770fV6LJ;
        this.h = C1134010fVU.LIZ(c1133770fV6LJ);
        C1133770fV6 c1133770fV6 = this.c;
        if (c1133770fV6 != null) {
            numLIZ = c1133770fV6.LIZ();
        } else {
            numLIZ = null;
        }
        this.i = numLIZ;
        this.j = Long.valueOf(C1114080ezL.LIZIZ());
        if (c1133650fUu != null && (c1133630fUsLJIIL = c1133650fUu.LJIIL()) != null) {
            c1132340fSnLIZIZ = c1133630fUsLJIIL.LIZIZ();
        } else {
            c1132340fSnLIZIZ = null;
        }
        this.l = c1132340fSnLIZIZ;
        if (c1133650fUu != null && (c1130120fPDLJJIII = c1133650fUu.LJJIII()) != null) {
            lLIZ = c1130120fPDLJJIII.LIZ();
        }
        LLZLLLL(lLIZ);
        LLZZ();
        LLZ();
    }

    public final void LLZLLLL(Long l) {
        ILuckyBagService iLuckyBagServiceLIZLLL;
        C1133770fV6 c1133770fV6;
        Integer numLIZJ;
        String strRelease;
        ILuckyBagService iLuckyBagServiceLIZLLL2;
        if (!LLLLLL() && (c1133770fV6 = this.c) != null && (numLIZJ = c1133770fV6.LIZJ()) != null && numLIZJ.intValue() == 1 && l != null && l.longValue() > 0) {
            this.d = true;
            if (l.longValue() >= 1000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((l.longValue() / 10) / 10.0f);
                sb.append((char) 20803);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(l.longValue() / 100.0f);
                sb2.append((char) 20803);
                strRelease = StringBuilderCache.release(sb2);
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILuckyBagService.class, false);
            if (serviceFromMap != null) {
                iLuckyBagServiceLIZLLL2 = (ILuckyBagService) serviceFromMap;
            } else {
                iLuckyBagServiceLIZLLL2 = LuckyBagServiceImpl.LIZLLL();
            }
            if (iLuckyBagServiceLIZLLL2 != null) {
                iLuckyBagServiceLIZLLL2.LIZIZ(strRelease);
                return;
            }
            return;
        }
        if (!this.d) {
            return;
        }
        this.d = false;
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(ILuckyBagService.class, false);
        if (serviceFromMap2 != null) {
            iLuckyBagServiceLIZLLL = (ILuckyBagService) serviceFromMap2;
        } else {
            iLuckyBagServiceLIZLLL = LuckyBagServiceImpl.LIZLLL();
        }
        if (iLuckyBagServiceLIZLLL == null) {
            return;
        }
        iLuckyBagServiceLIZLLL.LIZ();
    }

    @Override // X.InterfaceC1131890fS4
    public final void LLZL(C1133770fV6 c1133770fV6, C1130120fPD c1130120fPD) {
        boolean z;
        Integer numLIZ;
        Integer numLIZIZ;
        C1133770fV6 c1133770fV62;
        this.c = c1133770fV6;
        boolean z2 = false;
        Long lLIZ = null;
        if (C1134010fVU.LIZ(c1133770fV6) || (((c1133770fV62 = this.c) == null || c1133770fV62.LIZ() == null) && this.h)) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (z) {
            numLIZ = 1;
        } else {
            C1133770fV6 c1133770fV63 = this.c;
            if (c1133770fV63 != null) {
                numLIZ = c1133770fV63.LIZ();
            } else {
                numLIZ = null;
            }
        }
        this.i = numLIZ;
        this.j = Long.valueOf(C1114080ezL.LIZIZ());
        C1133770fV6 c1133770fV64 = this.c;
        if (c1133770fV64 != null && (numLIZIZ = c1133770fV64.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            z2 = true;
        }
        this.k = z2;
        if (c1130120fPD != null) {
            lLIZ = c1130120fPD.LIZ();
        }
        LLZLLLL(lLIZ);
        LLZZ();
        LLZ();
        this.e = true;
    }
}
