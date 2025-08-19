package com.ss.android.ugc.aweme.shortvideo.scan.record.tag;

import X.C0R0Z;
import X.C0R1H;
import X.C0RLW;
import X.C0RLX;
import X.C0RLY;
import X.C2268221DjV;
import X.C680150QfK;
import X.C697550RHq;
import X.InterfaceC698430RLa;
import Y.AConsumerS103S0100000_16;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS44S0100100_16;
import kotlin.jvm.internal.ALambdaS6S0200200_16;
import kotlin.jvm.internal.ALambdaS76S0200100_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public /* synthetic */ class ScanTagComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ScanTagComponent$sceneActions$1$1(Object obj) {
        super(0, obj, C0RLW.class, "routeToSearchResultPageWhenClick", "routeToSearchResultPageWhenClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean z;
        boolean zBooleanValue;
        Disposable disposable;
        Boolean boolValueOf;
        boolean zBooleanValue2;
        Disposable disposable2;
        Boolean boolValueOf2;
        C0RLW c0rlw = (C0RLW) this.receiver;
        if (c0rlw.p) {
            c0rlw.p = false;
            Integer num = c0rlw.q;
            if (num != null) {
                int iIntValue = num.intValue();
                C680150QfK c680150QfK = c0rlw.i;
                KProperty<?>[] kPropertyArr = C0RLW.r;
                VEFrame vEFrameLIZIZ = ((C0RLX) c680150QfK.getValue(c0rlw, kPropertyArr[1])).LIZIZ(iIntValue);
                CommonScanItem commonScanItemLJI = ((C0RLX) c0rlw.i.getValue(c0rlw, kPropertyArr[1])).LJI(iIntValue);
                if (commonScanItemLJI == null) {
                    c0rlw.p = true;
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((InterfaceC698430RLa) c0rlw.l.getValue(c0rlw, kPropertyArr[4])).log();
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
                sb.append(true);
                c697550RHq.d(StringBuilderCache.release(sb));
                String str = "";
                if (vEFrameLIZIZ != null) {
                    String species = commonScanItemLJI.getSpecies();
                    if (species == null) {
                        species = "";
                    }
                    String label = commonScanItemLJI.getLabel();
                    if (label != null) {
                        str = label;
                    }
                    String id = commonScanItemLJI.getId();
                    ScanTagView scanTagView = c0rlw.s0().h;
                    if (scanTagView != null && (boolValueOf2 = Boolean.valueOf(scanTagView.getHasPic())) != null) {
                        zBooleanValue2 = boolValueOf2.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    ScanMobHelper.LJIIIZ(species, str, id, Boolean.valueOf(zBooleanValue2), c0rlw.getShortVideoContext().LJJ().k);
                    Disposable disposable3 = c0rlw.o;
                    if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = c0rlw.o) != null) {
                        disposable2.dispose();
                    }
                    c0rlw.o = null;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    c0rlw.o = ((C0RLY) c0rlw.k.getValue(c0rlw, kPropertyArr[3])).LIZJ(vEFrameLIZIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS6S0200200_16(c0rlw, jCurrentTimeMillis2, commonScanItemLJI, jCurrentTimeMillis, 1), 40), new AConsumerS103S0100000_16((Function1) new ALambdaS44S0100100_16(c0rlw, jCurrentTimeMillis2, 6), 40));
                    return;
                }
                String species2 = commonScanItemLJI.getSpecies();
                if (species2 == null) {
                    species2 = "";
                }
                String label2 = commonScanItemLJI.getLabel();
                if (label2 != null) {
                    str = label2;
                }
                String id2 = commonScanItemLJI.getId();
                ScanTagView scanTagView2 = c0rlw.s0().h;
                if (scanTagView2 != null && (boolValueOf = Boolean.valueOf(scanTagView2.getHasPic())) != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ScanMobHelper.LJIIIZ(species2, str, id2, Boolean.valueOf(zBooleanValue), c0rlw.getShortVideoContext().LJJ().k);
                Disposable disposable4 = c0rlw.o;
                if (disposable4 != null && !disposable4.isDisposed() && (disposable = c0rlw.o) != null) {
                    disposable.dispose();
                }
                c0rlw.o = null;
                C0R0Z c0r0zLJLLJ = C2268221DjV.LIZ().LJLLJ();
                FragmentActivity fragmentActivity = (FragmentActivity) c0rlw.f2071m.getValue(c0rlw, kPropertyArr[5]);
                ShortVideoContext shortVideoContext = c0rlw.getShortVideoContext();
                Object objLJII = c0rlw.b.LJII(null, LifecycleOwner.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                String str2 = c0rlw.getShortVideoContext().F;
                Intrinsics.checkNotNullExpressionValue(str2, "getCreationId(...)");
                c0r0zLJLLJ.LIZ(fragmentActivity, shortVideoContext, (LifecycleOwner) objLJII, str2, ((C0R1H) c0rlw.n.getValue(c0rlw, kPropertyArr[6])).l0().getMediaController(), new ALambdaS76S0200100_16(c0rlw, commonScanItemLJI, jCurrentTimeMillis, 2));
            }
        }
    }
}
