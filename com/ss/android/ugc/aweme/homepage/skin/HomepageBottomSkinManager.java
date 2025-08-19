package com.ss.android.ugc.aweme.homepage.skin;

import X.C1312880k9z;
import X.C14FI;
import X.C14HN;
import X.C20281914Hm;
import X.C2207811BMi;
import X.InterfaceC20281814Hl;
import X.InterfaceC20282114Ho;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bar.skin.SkinManagerType;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.homepage.experiment.HomeSkinConfigMigrateExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinConfig;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageBottomSkinSettings;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabBarConfigSettings;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HomepageBottomSkinManager implements InterfaceC20281814Hl {
    public static final HomepageBottomSkinManager LIZ = new HomepageBottomSkinManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(581));
    public static List<InterfaceC20281814Hl> LIZJ;
    public static InterfaceC20281814Hl LIZLLL;
    public static InterfaceC20282114Ho LJ;
    public static ConfigMode LJFF;
    public static boolean LJI;
    public static final Lazy LJII;

    @Override // X.InterfaceC20281814Hl
    public final boolean LIZIZ() {
        return LJIIIIZZ(false);
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LIZ() {
        InterfaceC20281814Hl interfaceC20281814Hl = LIZLLL;
        if (interfaceC20281814Hl != null) {
            return interfaceC20281814Hl.LIZ();
        }
        return false;
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LJI() {
        InterfaceC20281814Hl interfaceC20281814Hl = LIZLLL;
        if (interfaceC20281814Hl != null) {
            return interfaceC20281814Hl.LJI();
        }
        return true;
    }

    @Override // X.InterfaceC20281814Hl
    public final SkinManagerType getType() {
        SkinManagerType type;
        InterfaceC20281814Hl interfaceC20281814Hl = LIZLLL;
        if (interfaceC20281814Hl == null || (type = interfaceC20281814Hl.getType()) == null) {
            return SkinManagerType.NONE;
        }
        return type;
    }

    @Override // X.InterfaceC20281814Hl
    public final void LJII() {
        List<InterfaceC20281814Hl> list = LIZJ;
        if (list != null) {
            Iterator<InterfaceC20281814Hl> it = list.iterator();
            while (it.hasNext()) {
                it.next().LJII();
            }
        }
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(528));
        LJII = lazy;
        ActivityStack.addAppBackGroundListener((C20281914Hm) lazy.getValue());
    }

    @Override // X.InterfaceC20281814Hl
    public final void LIZLLL(boolean z) {
        InterfaceC20281814Hl interfaceC20281814Hl = LIZLLL;
        if (interfaceC20281814Hl != null) {
            interfaceC20281814Hl.LIZLLL(z);
        }
    }

    @Override // X.InterfaceC20281814Hl
    public final void LJ(C14FI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC20281814Hl interfaceC20281814Hl = LIZLLL;
        if (interfaceC20281814Hl != null) {
            interfaceC20281814Hl.LJ(listener);
        }
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LJIIIIZZ(boolean z) {
        InterfaceC20281814Hl interfaceC20281814Hl = LIZLLL;
        if (interfaceC20281814Hl != null) {
            return interfaceC20281814Hl.LJIIIIZZ(false);
        }
        return false;
    }

    public static boolean LJIIJJI(ConfigMode configMode) {
        Intrinsics.checkNotNullParameter(configMode, "configMode");
        boolean zIsTeenModeON = TeenModeServiceImpl.LIZ().isTeenModeON();
        boolean zIsGuestMode = ComplianceBusinessServiceImpl.LIZ().isGuestMode();
        if (configMode == ConfigMode.NORMAL && !zIsTeenModeON && !zIsGuestMode) {
            return true;
        }
        if (configMode == ConfigMode.TEEN && zIsTeenModeON) {
            return true;
        }
        if (configMode == ConfigMode.BASIC_FUNCTION && zIsGuestMode) {
            return true;
        }
        return false;
    }

    public static void LJIIJ(ConfigMode configMode) {
        InterfaceC20281814Hl interfaceC20281814HlLIZIZ;
        if (HomeSkinConfigMigrateExp.LIZ()) {
            interfaceC20281814HlLIZIZ = C1312880k9z.LIZIZ.LIZIZ(configMode);
        } else {
            interfaceC20281814HlLIZIZ = null;
        }
        ArrayList arrayList = new ArrayList();
        LIZJ = arrayList;
        if (interfaceC20281814HlLIZIZ != null) {
            arrayList.add(interfaceC20281814HlLIZIZ);
        }
        if (HomepageTabBarConfigSettings.LIZJ()) {
            List<InterfaceC20281814Hl> list = LIZJ;
            if (list != null) {
                ((ArrayList) list).add(new C14HN());
            }
        } else {
            HomepageBottomSkinSettings.LIZ.getClass();
            if (((HomepageBottomSkinConfig) HomepageBottomSkinSettings.LJII.getValue()).getEnable()) {
                List<InterfaceC20281814Hl> list2 = LIZJ;
                if (list2 != null) {
                    ((ArrayList) list2).add(new InterfaceC20281814Hl() { // from class: X.14FJ
                        @Override // X.InterfaceC20281814Hl
                        public final boolean LIZ() {
                            return false;
                        }

                        @Override // X.InterfaceC20281814Hl
                        public final boolean LIZJ(boolean z, boolean z2) {
                            return false;
                        }

                        @Override // X.InterfaceC20281814Hl
                        public final void LIZLLL(boolean z) {
                        }

                        @Override // X.InterfaceC20281814Hl
                        public final Drawable LJFF(int i, HashMap<String, Bitmap> map) {
                            return null;
                        }

                        @Override // X.InterfaceC20281814Hl
                        public final boolean LJI() {
                            return false;
                        }

                        @Override // X.InterfaceC20281814Hl
                        public final void LJII() {
                        }

                        @Override // X.InterfaceC20281814Hl
                        public final SkinManagerType getType() {
                            return SkinManagerType.OLD;
                        }

                        @Override // X.InterfaceC20281814Hl
                        public final boolean LIZIZ() {
                            return LJIIIIZZ(false);
                        }

                        @Override // X.InterfaceC20281814Hl
                        public final void LJ(final C14FI listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            HomepageBottomSkinSettings homepageBottomSkinSettings = HomepageBottomSkinSettings.LIZ;
                            C14FI c14fi = new C14FI() { // from class: X.14FK
                                @Override // X.C14FI
                                public final void onFailed() {
                                }

                                @Override // X.C14FI
                                public final void LIZ(Drawable drawable, Drawable drawable2, HashMap<String, Bitmap> map, HashMap<String, Bitmap> map2) {
                                    if (System.currentTimeMillis() - jCurrentTimeMillis < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                        listener.LIZ(drawable, drawable2, map, map2);
                                    } else {
                                        getClass();
                                        ALog.e("HomepageBottomSkinManager", "timeout");
                                    }
                                }
                            };
                            homepageBottomSkinSettings.getClass();
                            HomepageBottomSkinSettings.LIZJ(c14fi);
                        }

                        @Override // X.InterfaceC20281814Hl
                        public final boolean LJIIIIZZ(boolean z) {
                            HomepageBottomSkinSettings homepageBottomSkinSettings = HomepageBottomSkinSettings.LIZ;
                            homepageBottomSkinSettings.getClass();
                            Lazy lazy = HomepageBottomSkinSettings.LJII;
                            if (((HomepageBottomSkinConfig) lazy.getValue()).getEnable()) {
                                homepageBottomSkinSettings.getClass();
                                if (((HomepageBottomSkinConfig) lazy.getValue()).isValid()) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                    });
                }
            } else {
                ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
                if (iLegouBizServiceLJJIJLIJ != null) {
                    iLegouBizServiceLJJIJLIJ.LJIJJLI();
                }
            }
        }
        C2207811BMi.LIZIZ.LIZLLL("BottomSkin", "[HomepageBottomSkinManager]initSkinManagerList: skinManagerList:" + LIZJ);
    }

    public static void LJIIL(boolean z) {
        InterfaceC20282114Ho interfaceC20282114Ho;
        List<InterfaceC20281814Hl> list = LIZJ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                InterfaceC20281814Hl interfaceC20281814Hl = (InterfaceC20281814Hl) it.next();
                if (interfaceC20281814Hl.LJIIIIZZ(z)) {
                    C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[HomepageBottomSkinManager]selectCurrentManager: before=");
                    sb.append(LIZLLL);
                    sb.append(", after=");
                    sb.append(interfaceC20281814Hl);
                    c2207811BMi.LIZLLL("BottomSkin", StringBuilderCache.release(sb));
                    boolean z2 = !Intrinsics.areEqual(LIZLLL, interfaceC20281814Hl);
                    InterfaceC20281814Hl interfaceC20281814Hl2 = LIZLLL;
                    if (interfaceC20281814Hl2 != null) {
                        interfaceC20281814Hl2.LJII();
                    }
                    LIZLLL = interfaceC20281814Hl;
                    LJI = true;
                    if (z) {
                        if ((z2 || interfaceC20281814Hl.LIZIZ()) && (interfaceC20282114Ho = LJ) != null) {
                            interfaceC20282114Ho.LIZ(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        if (LJI && z) {
            LJI = false;
            InterfaceC20281814Hl interfaceC20281814Hl3 = LIZLLL;
            if (interfaceC20281814Hl3 != null) {
                interfaceC20281814Hl3.LJII();
            }
            LIZLLL = null;
            InterfaceC20282114Ho interfaceC20282114Ho2 = LJ;
            if (interfaceC20282114Ho2 != null) {
                interfaceC20282114Ho2.LIZ(false);
            }
        }
    }

    public final synchronized void LJIIIZ(ConfigMode configMode) {
        List<InterfaceC20281814Hl> list;
        InterfaceC20281814Hl interfaceC20281814Hl;
        InterfaceC20281814Hl interfaceC20281814Hl2;
        Intrinsics.checkNotNullParameter(configMode, "configMode");
        if (LIZJ == null) {
            LJFF = configMode;
            LJIIJ(configMode);
            LJIIL(false);
        } else if (LJFF != configMode) {
            LJFF = configMode;
            if (HomeSkinConfigMigrateExp.LIZ() && (list = LIZJ) != null && (interfaceC20281814Hl = (InterfaceC20281814Hl) ((ArrayList) list).get(0)) != null && interfaceC20281814Hl.getType() == SkinManagerType.HOME_OPERATION) {
                List<InterfaceC20281814Hl> list2 = LIZJ;
                if (list2 != null) {
                    interfaceC20281814Hl2 = (InterfaceC20281814Hl) ((ArrayList) list2).remove(0);
                } else {
                    interfaceC20281814Hl2 = null;
                }
                InterfaceC20281814Hl interfaceC20281814HlLIZIZ = C1312880k9z.LIZIZ.LIZIZ(configMode);
                if (interfaceC20281814Hl2 != null && Intrinsics.areEqual(interfaceC20281814Hl2, LIZLLL)) {
                    LIZLLL = interfaceC20281814HlLIZIZ;
                }
                List<InterfaceC20281814Hl> list3 = LIZJ;
                if (list3 != null) {
                    ((ArrayList) list3).add(0, interfaceC20281814HlLIZIZ);
                }
            }
        }
    }

    @Override // X.InterfaceC20281814Hl
    public final boolean LIZJ(boolean z, boolean z2) {
        InterfaceC20281814Hl interfaceC20281814Hl = LIZLLL;
        if (interfaceC20281814Hl != null) {
            return interfaceC20281814Hl.LIZJ(z, z2);
        }
        return false;
    }

    @Override // X.InterfaceC20281814Hl
    public final Drawable LJFF(int i, HashMap<String, Bitmap> map) {
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HomepageBottomSkinManager]getDrawable, width = ");
        sb.append(i);
        c2207811BMi.LIZLLL("BottomSkin", StringBuilderCache.release(sb));
        InterfaceC20281814Hl interfaceC20281814Hl = LIZLLL;
        if (interfaceC20281814Hl != null) {
            return interfaceC20281814Hl.LJFF(i, map);
        }
        return null;
    }
}
