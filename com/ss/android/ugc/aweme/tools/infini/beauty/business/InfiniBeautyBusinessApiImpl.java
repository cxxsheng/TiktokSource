package com.ss.android.ugc.aweme.tools.infini.beauty.business;

import X.C1391540mCr;
import X.C1391630mD0;
import X.C1391640mD1;
import X.C1391680mD5;
import X.C1391850mDM;
import X.C1391890mDQ;
import X.C1391970mDY;
import X.C1392110mDm;
import X.C1392210mDw;
import X.C698360RKt;
import X.C698400RKx;
import X.InterfaceC1391590mCw;
import X.InterfaceC1392250mE0;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.data.CKBeautyUIChangeType;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.beauty.data.InfiniBeautySourceManager;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMonitor;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniBeautyBusinessApiImpl implements InterfaceC1391590mCw {
    public final C1391850mDM LIZ;
    public final C1391890mDQ LIZIZ;
    public final InfiniBeautyContext LIZJ;
    public final InfiniWindowsPreviewApi LIZLLL;
    public final Context LJ;
    public final CreationData LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public int LJIIIIZZ;

    public final C698360RKt LIZJ() {
        return this.LIZJ.LIZ();
    }

    @Override // X.InterfaceC1391590mCw
    public final void applyBeauty() {
        LIZLLL().LIZIZ();
    }

    public final C1391970mDY LIZLLL() {
        return (C1391970mDY) this.LJII.getValue();
    }

    public final InfiniBeautySourceManager LJ() {
        return (InfiniBeautySourceManager) this.LJI.getValue();
    }

    public final void LJI(C1391640mD1 c1391640mD1) {
        boolean z;
        C1391640mD1 c1391640mD1LJ = c1391640mD1.LJ(LIZJ());
        C1391540mCr c1391540mCr = c1391640mD1.LJ;
        if (c1391540mCr.LJII.LIZIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        if (c1391640mD1LJ != null) {
            if (!z) {
                c1391640mD1LJ.LJ.LJ = true;
                c1391540mCr.LJ = false;
                return;
            } else {
                C1391540mCr c1391540mCr2 = c1391640mD1LJ.LJ;
                if (c1391540mCr2 != null) {
                    c1391540mCr2.LJ = false;
                }
            }
        } else if (!z) {
            c1391540mCr.LJ = true;
            return;
        }
        c1391540mCr.LJ = false;
    }

    public final void LIZ(C1391640mD1 c1391640mD1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        InfiniBeautyMonitor.LJ(this.LJFF, "start", 3, "select_item", 0L);
        C1391970mDY c1391970mDYLIZLLL = LIZLLL();
        c1391970mDYLIZLLL.LIZJ.r5().getEditor().LJ().LJJLIIIJL();
        c1391970mDYLIZLLL.LJ();
        InfiniBeautyMonitor.LJ(this.LJFF, "end", 3, "select_item", System.currentTimeMillis() - jCurrentTimeMillis);
        C1391630mD0.LJIIIIZZ(LIZJ());
        c1391640mD1.LJ.LIZ = true;
        this.LIZJ.LIZJ(CKBeautyUIChangeType.NONE);
        this.LIZJ.LIZJ(CKBeautyUIChangeType.LIST_CHANGE);
        this.LIZJ.LIZJ(CKBeautyUIChangeType.SELECT_ITEM_CHANGE);
    }

    @Override // X.InterfaceC1391590mCw
    public final void ti(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        InfiniBeautyMonitor.LJ(this.LJFF, "start", 0, "compare", 0L);
        if (z) {
            LIZLLL().LIZIZ();
        } else {
            C1391970mDY c1391970mDYLIZLLL = LIZLLL();
            c1391970mDYLIZLLL.LIZJ.r5().getEditor().LJ().LJJZ();
            c1391970mDYLIZLLL.LJ();
        }
        InfiniBeautyMonitor.LJ(this.LJFF, "end", 0, "compare", System.currentTimeMillis() - jCurrentTimeMillis);
    }

    public final void LIZIZ(C1391640mD1 c1391640mD1) {
        List<C1391640mD1> list;
        List<C1391640mD1> list2;
        C1391640mD1 c1391640mD1LIZIZ;
        C1392110mDm c1392110mDm;
        int iLIZ;
        C1391640mD1 c1391640mD1LJ = c1391640mD1.LJ(LIZJ());
        if (c1391640mD1LJ != null && (list2 = c1391640mD1LJ.LIZJ) != null) {
            for (C1391640mD1 c1391640mD12 : list2) {
                if (c1391640mD12.LJ.LIZ) {
                    ArrayList arrayList = new ArrayList();
                    List<C1392110mDm> listLIZ = c1391640mD12.LIZLLL.LIZ();
                    if (listLIZ != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : listLIZ) {
                            if (((C1392110mDm) obj).LJI() != 0) {
                                arrayList2.add(obj);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            C1392110mDm c1392110mDm2 = (C1392110mDm) it.next();
                            C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) LIZJ().LIZ);
                            if (c1391680mD5 != null && (c1391640mD1LIZIZ = C1391630mD0.LIZIZ(c1391680mD5, c1392110mDm2.LIZLLL())) != null) {
                                if (c1391640mD1LIZIZ.LJIIIZ()) {
                                    C1391640mD1 c1391640mD1LJ2 = c1391640mD1LIZIZ.LJ(LIZJ());
                                    if (c1391640mD1LJ2 != null) {
                                        for (C1391640mD1 c1391640mD13 : c1391640mD1LJ2.LIZJ) {
                                            List<C1392110mDm> listLIZ2 = c1391640mD13.LIZLLL.LIZ();
                                            if (listLIZ2 != null) {
                                                c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2);
                                            } else {
                                                c1392110mDm = null;
                                            }
                                            C698400RKx c698400RKx = c1391640mD13.LJ.LJII;
                                            if (c1392110mDm != null) {
                                                iLIZ = (int) C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI());
                                            } else {
                                                iLIZ = 0;
                                            }
                                            c698400RKx.LIZIZ = iLIZ;
                                            c1391640mD13.LJ.LIZ = Intrinsics.areEqual(c1391640mD13, CollectionsKt___CollectionsKt.first((List) c1391640mD1LJ2.LIZJ));
                                        }
                                        c1391640mD1LJ2.LJ.LJ = false;
                                    }
                                } else {
                                    C1391540mCr c1391540mCr = c1391640mD1LIZIZ.LJ;
                                    c1391540mCr.LJII.LIZIZ = 0;
                                    c1391540mCr.LIZ = false;
                                    LJI(c1391640mD1LIZIZ);
                                }
                                arrayList.add(c1391640mD1LIZIZ);
                            }
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InfiniBeautyMonitor.LJ(this.LJFF, "start", 4, "select_item", 0L);
                    LIZLLL().LIZIZ();
                    InfiniBeautyMonitor.LJ(this.LJFF, "end", 4, "select_item", System.currentTimeMillis() - jCurrentTimeMillis);
                }
                c1391640mD12.LJ.LIZ = c1391640mD12.LJIILLIIL();
            }
        }
        C1391680mD5 c1391680mD52 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) LIZJ().LIZ);
        if (c1391680mD52 != null && (list = c1391680mD52.LIZJ) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((C1391640mD1) obj2).LJIIZILJ()) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ((C1391640mD1) it2.next()).LJ.LJ = false;
            }
        }
        this.LIZJ.LIZJ(CKBeautyUIChangeType.NONE);
        this.LIZJ.LIZJ(CKBeautyUIChangeType.LIST_CHANGE);
        this.LIZJ.LIZJ(CKBeautyUIChangeType.SELECT_ITEM_CHANGE);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0319  */
    @Override // X.InterfaceC1391590mCw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i6(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 1012
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl.i6(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(X.C1391640mD1 r19, com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl r20, X.C1391640mD1 r21) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl.LJFF(X.0mD1, com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl, X.0mD1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x044b  */
    @Override // X.InterfaceC1391590mCw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void si(java.lang.String r23, int r24, com.ss.android.ugc.aweme.api.IntensityChangeState r25) {
        /*
            Method dump skipped, instructions count: 1161
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl.si(java.lang.String, int, com.ss.android.ugc.aweme.api.IntensityChangeState):void");
    }

    public InfiniBeautyBusinessApiImpl(C1391850mDM abConfig, C1391890mDQ providerConfig, InfiniBeautyContext beautyContext, InfiniWindowsPreviewApi windowsPreviewApi, Context context, CreationData creationData) {
        Intrinsics.checkNotNullParameter(abConfig, "abConfig");
        Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(windowsPreviewApi, "windowsPreviewApi");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = abConfig;
        this.LIZIZ = providerConfig;
        this.LIZJ = beautyContext;
        this.LIZLLL = windowsPreviewApi;
        this.LJ = context;
        this.LJFF = creationData;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 826));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 825));
        InfiniBeautySourceManager infiniBeautySourceManagerLJ = LJ();
        InterfaceC1392250mE0 interfaceC1392250mE0 = new InterfaceC1392250mE0() { // from class: X.0mDc
            @Override // X.InterfaceC1392250mE0
            public final void LIZ(C1391640mD1 beauty) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InfiniBeautyPanelComponent download start: ");
                sb.append(beauty.LIZ.getName());
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                this.LIZ.LIZJ.LIZJ(CKBeautyUIChangeType.NONE);
                this.LIZ.LIZJ.LIZJ(CKBeautyUIChangeType.LIST_CHANGE);
            }

            @Override // X.InterfaceC1392250mE0
            public final void LIZJ(C1391640mD1 beauty) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InfiniBeautyPanelComponent download success: ");
                sb.append(beauty.LIZ.getName());
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                this.LIZ.LIZLLL().LIZIZ();
                this.LIZ.LIZJ.LIZJ(CKBeautyUIChangeType.NONE);
                this.LIZ.LIZJ.LIZJ(CKBeautyUIChangeType.LIST_CHANGE);
            }

            @Override // X.InterfaceC1392250mE0
            public final void LIZIZ(C1391640mD1 beauty) {
                Intrinsics.checkNotNullParameter(beauty, "beauty");
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InfiniBeautyPanelComponent download failed: ");
                sb.append(beauty.LIZ.getName());
                sb.append(" code:");
                sb.append((Object) null);
                sb.append(" msg:");
                sb.append((String) null);
                sb.append(" exception:");
                sb.append((String) null);
                CKBeautyLog.LIZIZ(StringBuilderCache.release(sb));
                this.LIZ.LIZJ.LIZJ(CKBeautyUIChangeType.NONE);
                this.LIZ.LIZJ.LIZJ(CKBeautyUIChangeType.LIST_CHANGE);
            }
        };
        infiniBeautySourceManagerLJ.getClass();
        infiniBeautySourceManagerLJ.LJFF = interfaceC1392250mE0;
        ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 663);
        beautyContext.getClass();
        beautyContext.LIZIZ.LJ.observe(beautyContext.LIZ, Lifecycle.State.STARTED, new ALambdaS913S0100000_29(aLambdaS913S0100000_29, (Function1<? super EffectPlatformBuilder, Unit>) 664));
    }
}
