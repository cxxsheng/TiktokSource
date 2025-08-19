package com.ss.android.ugc.aweme.tools.infini.beauty.data;

import X.C1391630mD0;
import X.C1391640mD1;
import X.C1391850mDM;
import X.C1391890mDQ;
import X.C1392050mDg;
import X.C1392100mDl;
import X.C1392120mDn;
import X.C1FSY;
import X.InterfaceC1392250mE0;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.data.ItemBeautyDownloadState;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyContext;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMonitor;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniBeautySourceManager {
    public final InfiniBeautyContext LIZ;
    public final C1391850mDM LIZIZ;
    public final C1391890mDQ LIZJ;
    public final CreationData LIZLLL;
    public final Lazy LJ;
    public InterfaceC1392250mE0 LJFF;
    public long LJI;
    public final C1392100mDl LJII;

    public final C1392050mDg LIZJ() {
        return (C1392050mDg) this.LJ.getValue();
    }

    public final boolean LIZLLL() {
        ArrayList arrayList = new ArrayList();
        System.currentTimeMillis();
        Iterator it = ((ArrayList) C1391630mD0.LIZJ(this.LIZ.LIZ())).iterator();
        boolean z = false;
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            if (c1391640mD1.LJIIJJI()) {
                if (!this.LIZIZ.LJIL) {
                    for (C1391640mD1 c1391640mD12 : c1391640mD1.LIZJ) {
                        int iLIZJ = LIZJ().LIZJ(c1391640mD12);
                        if (this.LIZIZ.LJIJJLI) {
                            LJ(arrayList, c1391640mD12, iLIZJ);
                        }
                        boolean zLJIJ = c1391640mD12.LJIJ(iLIZJ);
                        if (!z && zLJIJ) {
                            z = true;
                        }
                    }
                }
            } else {
                int iLIZJ2 = LIZJ().LIZJ(c1391640mD1);
                if (this.LIZIZ.LJIJJLI) {
                    LJ(arrayList, c1391640mD1, iLIZJ2);
                }
                boolean zLJIJ2 = c1391640mD1.LJIJ(iLIZJ2);
                if (!z && zLJIJ2) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final boolean LIZIZ(C1391640mD1 beautyItem) {
        Intrinsics.checkNotNullParameter(beautyItem, "beautyItem");
        if (LIZJ().LJ(beautyItem) && beautyItem.LJIIJ()) {
            return true;
        }
        return false;
    }

    public final void LIZ(C1391640mD1 beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (!LIZJ().LJ(beauty)) {
            this.LJI = System.currentTimeMillis();
            InfiniBeautyMonitor.LIZ(this.LIZLLL, "start", beauty.LJI(), beauty.LIZ.getName(), 0L, 0, null, ReportExperiment.MASK_REPORT);
            LIZJ().LJI(new C1392120mDn(beauty), this.LJII);
            C1392050mDg.LIZIZ(LIZJ(), new C1392120mDn(beauty));
        }
    }

    public static final void LJ(List<String> list, C1391640mD1 c1391640mD1, int i) {
        boolean z;
        if (c1391640mD1.LJ.LJIIIIZZ == ItemBeautyDownloadState.DOWNLOADED && !c1391640mD1.LJIILL() && !c1391640mD1.LJIILJJIL()) {
            boolean zExists = new File(c1391640mD1.LIZ.getUnzipPath()).exists();
            if (i == 4) {
                z = true;
            } else {
                z = false;
            }
            if (zExists != z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{id:");
                sb.append(c1391640mD1.LIZ.getEffectId());
                sb.append(",name=");
                sb.append(c1391640mD1.LIZ.getName());
                sb.append(",beforeState:");
                sb.append(c1391640mD1.LJ.LJIIIIZZ);
                sb.append(",state:");
                sb.append(i);
                sb.append(",fileExists=");
                sb.append(zExists);
                sb.append('}');
                ((ArrayList) list).add(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0mDl] */
    public InfiniBeautySourceManager(InfiniBeautyContext beautyContext, C1391850mDM abConfig, C1391890mDQ providerConfig, CreationData creationData) {
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(abConfig, "abConfig");
        Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = beautyContext;
        this.LIZIZ = abConfig;
        this.LIZJ = providerConfig;
        this.LIZLLL = creationData;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 829));
        this.LJII = new C1FSY<C1392120mDn, Void>() { // from class: X.0mDl
            @Override // X.C1FSY
            public final void LIZIZ(C1392120mDn c1392120mDn) {
                InterfaceC1392250mE0 interfaceC1392250mE0;
                C1392120mDn param = c1392120mDn;
                Intrinsics.checkNotNullParameter(param, "param");
                if (this.LIZ.LIZLLL() && (interfaceC1392250mE0 = this.LIZ.LJFF) != null) {
                    interfaceC1392250mE0.LIZ(param.LIZ);
                }
            }

            @Override // X.C1FSY
            public final void LIZ(Object obj) {
                C1392120mDn param = (C1392120mDn) obj;
                Intrinsics.checkNotNullParameter(param, "param");
                InfiniBeautyMonitor.LIZ(this.LIZ.LIZLLL, "fail", param.LIZ.LJI(), param.LIZ.LIZ.getName(), System.currentTimeMillis() - this.LIZ.LJI, -1, "", 16);
                this.LIZ.LIZLLL();
                InterfaceC1392250mE0 interfaceC1392250mE0 = this.LIZ.LJFF;
                if (interfaceC1392250mE0 != null) {
                    interfaceC1392250mE0.LIZIZ(param.LIZ);
                }
            }

            @Override // X.C1FSY
            public final void onSuccess(Object obj) {
                C1392120mDn param = (C1392120mDn) obj;
                Intrinsics.checkNotNullParameter(param, "param");
                InfiniBeautyMonitor.LIZ(this.LIZ.LIZLLL, "success", param.LIZ.LJI(), param.LIZ.LIZ.getName(), System.currentTimeMillis() - this.LIZ.LJI, 0, null, 208);
                this.LIZ.LIZLLL();
                InterfaceC1392250mE0 interfaceC1392250mE0 = this.LIZ.LJFF;
                if (interfaceC1392250mE0 != null) {
                    interfaceC1392250mE0.LIZJ(param.LIZ);
                }
            }
        };
    }
}
