package com.ss.android.ugc.aweme.album.ilasdk;

import X.C676450QYm;
import X.InterfaceC676470QYo;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.ss.android.ugc.aweme.album.settings.AlbumOptiScan;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class ILAScanLogicComponent$createScanProgressCallback$1 extends C676450QYm {
    public final WeakReference<ILAScanLogicComponent> LIZIZ;
    public volatile int LIZJ;
    public volatile long LIZLLL;
    public final ConcurrentHashSet<Long> LJ;

    @Override // X.C676450QYm, X.InterfaceC676470QYo
    public final void LIZJ() {
        this.LIZLLL = System.currentTimeMillis();
        super.LIZJ();
    }

    @Override // X.C676450QYm, X.InterfaceC676470QYo
    public final void LIZ() {
        this.LJ.add(Long.valueOf(System.currentTimeMillis() - this.LIZLLL));
        super.LIZ();
    }

    @Override // X.C676450QYm, X.InterfaceC676470QYo
    public final void LIZLLL() {
        this.LIZLLL = System.currentTimeMillis();
        super.LIZLLL();
        CreativeMonitorExperiment.LJII("ila_scan_status", new ILASDKMobHelper$mobILAScanStatus$1(0L, 0, 0));
    }

    @Override // X.C676450QYm, X.InterfaceC676470QYo
    public final void LJFF() {
        this.LJ.add(Long.valueOf(System.currentTimeMillis() - this.LIZLLL));
        Iterator<Long> it = this.LJ.iterator();
        long jLongValue = 0;
        long jLongValue2 = 0;
        while (it.hasNext()) {
            Long next = it.next();
            Intrinsics.checkNotNull(next);
            jLongValue2 += next.longValue();
        }
        CreativeMonitorExperiment.LJII("ila_scan_assets", new ILASDKMobHelper$mobILAScanAssets$1(jLongValue2, this.LIZJ, 2));
        Iterator<Long> it2 = this.LJ.iterator();
        while (it2.hasNext()) {
            Long next2 = it2.next();
            Intrinsics.checkNotNull(next2);
            jLongValue += next2.longValue();
        }
        CreativeMonitorExperiment.LJII("ila_scan_status", new ILASDKMobHelper$mobILAScanStatus$1(jLongValue, this.LIZJ, 2));
        super.LJFF();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILAScanLogicComponent$createScanProgressCallback$1$updateScanCoverage$1(null), 2, null);
    }

    public ILAScanLogicComponent$createScanProgressCallback$1(ILAScanLogicComponent iLAScanLogicComponent, InterfaceC676470QYo interfaceC676470QYo) {
        super(interfaceC676470QYo);
        this.LIZIZ = new WeakReference<>(iLAScanLogicComponent);
        this.LIZLLL = -1L;
        this.LJ = new ConcurrentHashSet<>();
    }

    @Override // X.C676450QYm, X.InterfaceC676470QYo
    public final void LIZIZ(int i, StringVector result, StringIntMap failed) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(failed, "failed");
        this.LJ.add(Long.valueOf(System.currentTimeMillis() - this.LIZLLL));
        Iterator<Long> it = this.LJ.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            Long next = it.next();
            Intrinsics.checkNotNull(next);
            jLongValue += next.longValue();
        }
        CreativeMonitorExperiment.LJII("ila_scan_assets", new ILASDKMobHelper$mobILAScanAssets$1(jLongValue, this.LIZJ, 3));
        Iterator<Long> it2 = this.LJ.iterator();
        long jLongValue2 = 0;
        while (it2.hasNext()) {
            Long next2 = it2.next();
            Intrinsics.checkNotNull(next2);
            jLongValue2 += next2.longValue();
        }
        CreativeMonitorExperiment.LJII("ila_scan_status", new ILASDKMobHelper$mobILAScanStatus$1(jLongValue2, this.LIZJ, 3));
        super.LIZIZ(i, result, failed);
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(this, 184));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILAScanLogicComponent$createScanProgressCallback$1$updateScanCoverage$1(null), 2, null);
        ILAScanLogicComponent iLAScanLogicComponent = this.LIZIZ.get();
        if (iLAScanLogicComponent == null || !AlbumOptiScan.LIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(iLAScanLogicComponent), null, null, new ILAScanLogicComponent$createScanProgressCallback$1$startNextScan$1(iLAScanLogicComponent, null), 3, null);
    }

    @Override // X.C676450QYm, X.InterfaceC676470QYo
    public final void LJ(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
        if (z) {
            this.LIZJ++;
        }
        super.LJ(i, i2, i3, asset, scanResult, z, z2);
    }
}
