package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C0R0Z;
import X.C0R1H;
import X.C0RBE;
import X.C0RLX;
import X.C0RLY;
import X.C1301720jrz;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C684050Qlc;
import X.C697550RHq;
import X.C698470RLe;
import X.C698520RLj;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC693330R1k;
import X.InterfaceC698430RLa;
import Y.AConsumerS103S0100000_16;
import android.app.Activity;
import android.os.Vibrator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS44S0100100_16;
import kotlin.jvm.internal.ALambdaS6S0200200_16;
import kotlin.jvm.internal.ALambdaS76S0200100_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanEffectMsgHandler implements InterfaceC693330R1k, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final Activity b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final Lazy h;
    public Disposable i;
    public boolean j;

    @Override // X.InterfaceC693330R1k
    public final void LIZIZ() {
        LIZJ();
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC698430RLa LIZLLL() {
        return (InterfaceC698430RLa) this.f.getValue(this, k[3]);
    }

    public final C0RLX LJ() {
        return (C0RLX) this.c.getValue(this, k[0]);
    }

    public final ShortVideoContext LJFF() {
        return (ShortVideoContext) this.d.getValue(this, k[1]);
    }

    public final void LIZJ() {
        Disposable disposable;
        Disposable disposable2 = this.i;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.i) != null) {
            disposable.dispose();
        }
        this.i = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanEffectMsgHandler.class, "scanRepo", "getScanRepo()Lcom/ss/android/ugc/aweme/shortvideo/scan/result/IScanResultRepo;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanEffectMsgHandler.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanEffectMsgHandler.class, "scanHistoryRepo", "getScanHistoryRepo()Lcom/ss/android/ugc/aweme/shortvideo/scan/history/IScanHistoryRepo;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanEffectMsgHandler.class, "scanContext", "getScanContext()Lcom/ss/android/ugc/aweme/shortvideo/scan/IScanBaseContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanEffectMsgHandler.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void LJI(int i, final boolean z) {
        final CommonScanItem commonScanItemLJI = LJ().LJI(i);
        final Long lLJIILLIIL = LJ().LJIILLIIL(i);
        final boolean zLJIIJ = LJ().LJIIJ(i);
        final boolean zLJIILL = LJ().LJIILL();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (commonScanItemLJI != null) {
            C1301720jrz.LIZLLL(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.ScanEffectMsgHandler$mobDotShown$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (zLJIILL) {
                        ScanMobHelper.LJIIZILJ(commonScanItemLJI, jCurrentTimeMillis, !zLJIIJ, z, lLJIILLIIL);
                    }
                    ScanMobHelper.LJIJ(commonScanItemLJI, jCurrentTimeMillis, !zLJIIJ, z, lLJIILLIIL);
                    return Unit.INSTANCE;
                }
            });
            LJ().LJIIJJI(i);
        }
    }

    public ScanEffectMsgHandler(Activity activity, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = activity;
        this.c = C680170QfM.LIZ(diContainer, C0RLX.class);
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = C680170QfM.LIZ(diContainer, C0RLY.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC698430RLa.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 615));
        this.j = true;
    }

    @Override // X.InterfaceC693330R1k
    public final void LIZ(long j, String str) throws NumberFormatException {
        boolean z;
        boolean z2;
        boolean z3;
        if (j == 50102) {
            this.j = true;
            return;
        }
        if (j == 50101) {
            if (!this.j || str == null) {
                return;
            }
            this.j = false;
            int i = Integer.parseInt(str);
            VEFrame vEFrameLIZIZ = LJ().LIZIZ(i);
            CommonScanItem commonScanItemLJI = LJ().LJI(i);
            long jCurrentTimeMillis = System.currentTimeMillis();
            LIZLLL().log();
            C697550RHq c697550RHq = C697550RHq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("routeToSearch srcImage=");
            if (vEFrameLIZIZ != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(",item=");
            if (commonScanItemLJI != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            c697550RHq.d(StringBuilderCache.release(sb));
            if (vEFrameLIZIZ != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            String str2 = "";
            if (z3) {
                if (commonScanItemLJI != null) {
                    String species = commonScanItemLJI.getSpecies();
                    if (species == null) {
                        species = "";
                    }
                    String label = commonScanItemLJI.getLabel();
                    if (label != null) {
                        str2 = label;
                    }
                    ScanMobHelper.LJIIIZ(species, str2, commonScanItemLJI.getId(), null, null);
                    LIZJ();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    this.i = ((C0RLY) this.e.getValue(this, k[2])).LIZJ(vEFrameLIZIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS6S0200200_16(this, jCurrentTimeMillis2, commonScanItemLJI, jCurrentTimeMillis, 0), 35), new AConsumerS103S0100000_16((Function1) new ALambdaS44S0100100_16(this, jCurrentTimeMillis2, 5), 35));
                    return;
                }
            } else if (commonScanItemLJI != null) {
                String species2 = commonScanItemLJI.getSpecies();
                if (species2 == null) {
                    species2 = "";
                }
                String label2 = commonScanItemLJI.getLabel();
                if (label2 != null) {
                    str2 = label2;
                }
                ScanMobHelper.LJIIIZ(species2, str2, commonScanItemLJI.getId(), null, null);
                LIZJ();
                C0R0Z c0r0zLJLLJ = C2268221DjV.LIZ().LJLLJ();
                Activity activity = this.b;
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ShortVideoContext shortVideoContextLJFF = LJFF();
                Object objLJII = this.a.LJII(null, LifecycleOwner.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                String str3 = LJFF().F;
                Intrinsics.checkNotNullExpressionValue(str3, "getCreationId(...)");
                c0r0zLJLLJ.LIZ((FragmentActivity) activity, shortVideoContextLJFF, (LifecycleOwner) objLJII, str3, ((C0R1H) this.g.getValue(this, k[4])).l0().getMediaController(), new ALambdaS76S0200100_16(this, commonScanItemLJI, jCurrentTimeMillis, 0));
                return;
            }
            this.j = true;
            return;
        }
        if (j == 50104) {
            if (str == null) {
                return;
            }
            LJI(Integer.parseInt(str), false);
            return;
        }
        if (j == 50105) {
            if (str == null) {
                return;
            }
            LJI(Integer.parseInt(str), true);
            return;
        }
        if (j != 50106) {
            return;
        }
        try {
            Vibrator vibrator = (Vibrator) this.h.getValue();
            if (vibrator != null) {
                vibrator.vibrate(30L);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sca.rec.sca39", "vib", "java/lang/Throwable", ProfileManager.VERSION);
            LIZLLL().log();
            C697550RHq.LIZ.e("vibrate e=" + th.getMessage());
        }
        if (str == null) {
            return;
        }
        int i2 = Integer.parseInt(str);
        CommonScanItem commonScanItemLJI2 = LJ().LJI(i2);
        Long lLJIILLIIL = LJ().LJIILLIIL(i2);
        Long lLIZLLL = LJ().LIZLLL(i2);
        boolean zLJII = LJ().LJII(i2);
        if (commonScanItemLJI2 == null) {
            return;
        }
        if (LJ().LJFF()) {
            ScanMobHelper.LJIL(commonScanItemLJI2, lLJIILLIIL, lLIZLLL);
        }
        ScanMobHelper scanMobHelper = ScanMobHelper.LIZ;
        ScanMobHelper.LJJ(commonScanItemLJI2, lLJIILLIIL, lLIZLLL, !zLJII, null, null);
        LJ().LJIILJJIL(i2);
        LIZLLL().LIZIZ();
        scanMobHelper.LJJIIJ();
    }

    public static final void LJII(ScanEffectMsgHandler scanEffectMsgHandler, long j, String str, CommonScanItem commonScanItem) {
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(commonScanItem);
        List<CommonScanItem> listLIZ = scanEffectMsgHandler.LJ().LIZ();
        if (listLIZ != null) {
            CollectionsKt___CollectionsKt.plus((Collection) arrayListArrayListOf, (Iterable) listLIZ);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListArrayListOf, 10));
        Iterator it = arrayListArrayListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(C698470RLe.LIZ((CommonScanItem) it.next()));
        }
        Activity activity = scanEffectMsgHandler.b;
        IScanExtService.Builder builder = new IScanExtService.Builder();
        builder.pageType("result");
        builder.supportPublish(C0RBE.LIZIZ(scanEffectMsgHandler.LJFF()) ? 1 : 0);
        builder.pageRatio(0.6f);
        builder.showBg(1);
        String enterFrom = scanEffectMsgHandler.LJFF().getEditReportModel().getEnterFrom();
        if (enterFrom.length() <= 0) {
            enterFrom = scanEffectMsgHandler.LJFF().LJJ().c;
        }
        builder.enterFrom(enterFrom);
        builder.enterFromSecond(scanEffectMsgHandler.LJFF().LJJ().b);
        builder.qrcodeEnterMethod("scan_cam");
        builder.groupId(scanEffectMsgHandler.LJFF().m6);
        builder.searchFrom("scan_mode");
        builder.showSelector(1);
        String str2 = scanEffectMsgHandler.LJFF().LJJ().k;
        if (str2 == null) {
            str2 = "scan";
        }
        builder.scanTabName(str2);
        builder.clickSearchAt(j);
        ScanHistory scanHistory = new ScanHistory("", 0L, str, arrayList, null);
        IScanExtService.MobBuilder mobBuilder = new IScanExtService.MobBuilder();
        mobBuilder.setEnterFrom(ScanMobHelper.LIZIZ());
        mobBuilder.setScanType("auto_scan");
        mobBuilder.setScanId(commonScanItem.getId());
        mobBuilder.setSpecies(commonScanItem.getSpecies());
        mobBuilder.setLabel(commonScanItem.getLabel());
        ShortVideoContext shortVideoContextLJFF = scanEffectMsgHandler.LJFF();
        ScanParam scanParamLJJ = shortVideoContextLJFF.LJJ();
        scanParamLJJ.getClass();
        scanParamLJJ.d = "auto_scan";
        ScanParam scanParamLJJ2 = shortVideoContextLJFF.LJJ();
        C684050Qlc.LIZ.getClass();
        scanParamLJJ2.LIZIZ(C684050Qlc.LIZIZ);
        C698520RLj.LIZJ(activity, builder, scanHistory, mobBuilder, true);
    }
}
