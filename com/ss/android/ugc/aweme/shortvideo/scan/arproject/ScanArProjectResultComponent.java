package com.ss.android.ugc.aweme.shortvideo.scan.arproject;

import O.O;
import X.AbstractC684070Qle;
import X.C0R17;
import X.C0R35;
import X.C620802Nn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C684050Qlc;
import X.C697550RHq;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684370Qm8;
import X.InterfaceC688720Qt9;
import X.InterfaceC698430RLa;
import X.InterfaceC698440RLb;
import android.os.Vibrator;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResultModel;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS192S1100000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class ScanArProjectResultComponent extends LogicComponent<InterfaceC684370Qm8> implements InterfaceC684370Qm8, InterfaceC680210QfQ, InterfaceC698440RLb {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy d;
    public final Lazy e;
    public final C680160QfL f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.c.getValue(this, g[1]);
    }

    public final InterfaceC698430RLa s0() {
        return (InterfaceC698430RLa) this.d.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((C0R17) this.b.getValue(this, g[0])).T21(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanArProjectResultComponent.class, "scanCoreApiComponent", "getScanCoreApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanArProjectResultComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanArProjectResultComponent.class, "switchRootApiComponent", "getSwitchRootApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void t0() {
        try {
            Vibrator vibrator = (Vibrator) this.e.getValue();
            if (vibrator != null) {
                vibrator.vibrate(30L);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sca.arp.sca38", "vib", "java/lang/Throwable", ProfileManager.VERSION);
            s0().log();
            C697550RHq.LIZ.e(O.C("vibrate e=", th.getMessage()));
        }
    }

    public ScanArProjectResultComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0R17.class);
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(570));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 579));
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC688720Qt9.class);
    }

    @Override // X.InterfaceC698440RLb
    public final boolean LLLLLLZZ(ScanResultModel resultModel) {
        String labelId;
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        Iterator<CommonScanItem> it = resultModel.getCommonScanItems().iterator();
        while (it.hasNext()) {
            CommonScanItem next = it.next();
            s0().log();
            C697550RHq c697550RHq = C697550RHq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first level");
            sb.append(next.getSpecies());
            sb.append(", second level");
            sb.append(next.getLabelId());
            c697550RHq.d("ar_project", StringBuilderCache.release(sb));
            String species = next.getSpecies();
            if (species != null && species.length() != 0) {
                AbstractC684070Qle abstractC684070QleQ1 = null;
                if (StringsKt__StringsJVMKt.equals$default(next.getSpecies(), "ar_project", false, 2, null) && (labelId = next.getLabelId()) != null) {
                    if (SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
                        if (!labelId.isEmpty()) {
                            WeakHashMap<String, Long> weakHashMap = C0R35.LIZ;
                            Long l = weakHashMap.get(labelId);
                            long jNanoTime = System.nanoTime() / 1000000;
                            if (l == null) {
                                weakHashMap.put(labelId, Long.valueOf(jNanoTime));
                            } else if (jNanoTime - l.longValue() > 500) {
                                weakHashMap.put(labelId, Long.valueOf(jNanoTime));
                            }
                        }
                        s0().LIZIZ();
                        ScanMobHelper.LIZ.LJIILL();
                        t0();
                        s0().log();
                        c697550RHq.d("ar_project", "goto main");
                        C620802Nn.LIZ(new ALambdaS192S1100000_16(this, labelId, 4));
                    } else {
                        s0().LIZIZ();
                        ScanMobHelper.LIZ.LJIILL();
                        InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) this.f.getValue(this, g[2]);
                        if (interfaceC688720Qt9 != null) {
                            abstractC684070QleQ1 = interfaceC688720Qt9.Q1();
                        }
                        if (Intrinsics.areEqual(abstractC684070QleQ1, C684050Qlc.LIZ)) {
                            t0();
                            s0().log();
                            c697550RHq.d("ar_project", "goto main");
                            C620802Nn.LIZ(new ALambdaS192S1100000_16(this, labelId, 5));
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
