package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C0R0D;
import X.C0R12;
import X.C0R17;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C684080Qlf;
import X.C693740R2z;
import X.InterfaceC2274241DtD;
import X.InterfaceC680210QfQ;
import X.InterfaceC688720Qt9;
import X.InterfaceC694490R5w;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanExitViewModel extends JediViewModel<ScanExitState> implements InterfaceC680210QfQ, C0R0D, LifecycleOwner {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final boolean b;
    public final Lifecycle c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    @Override // X.C0R0D
    public final boolean lQ() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ScanExitState(new C693740R2z());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanExitViewModel.class, "recordRootSwitchApiComponent", "getRecordRootSwitchApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanExitViewModel.class, "scanCoreApiComponent", "getScanCoreApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanExitViewModel.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanExitViewModel.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanExitViewModel.class, "delegateLogicActivity", "getDelegateLogicActivity()Lcom/ss/android/ugc/aweme/shortvideo/record/IDelegateLogicActivity;", 0);
        Reflection.property1(propertyReference1Impl5);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C0R0D
    public final void qA0(String enterMethod) {
        InterfaceC2274241DtD interfaceC2274241DtDMo975getActivityDelegate;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = i;
        ((C0R17) c680150QfK.getValue(this, kPropertyArr[1])).Nh("exit");
        if (this.b) {
            ((ShortVideoContext) this.g.getValue(this, kPropertyArr[3])).P5 = 3;
            InterfaceC688720Qt9 interfaceC688720Qt9 = (InterfaceC688720Qt9) this.d.getValue(this, kPropertyArr[0]);
            if (interfaceC688720Qt9 != null) {
                interfaceC688720Qt9.Ly0(C684080Qlf.LIZ);
            }
        } else if (this.h.getValue(this, kPropertyArr[4]) != null) {
            InterfaceC694490R5w interfaceC694490R5w = (InterfaceC694490R5w) this.h.getValue(this, kPropertyArr[4]);
            if (interfaceC694490R5w != null && (interfaceC2274241DtDMo975getActivityDelegate = interfaceC694490R5w.mo975getActivityDelegate()) != null) {
                InterfaceC694490R5w interfaceC694490R5w2 = (InterfaceC694490R5w) this.h.getValue(this, kPropertyArr[4]);
                Intrinsics.checkNotNull(interfaceC694490R5w2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.switchable.api.delegate.IActivityFinishDelegate");
                interfaceC2274241DtDMo975getActivityDelegate.finish((C0R12) interfaceC694490R5w2);
            }
        } else {
            ((Activity) this.f.getValue(this, kPropertyArr[2])).finish();
        }
        ScanMobHelper.LJIIL(enterMethod, false);
    }

    public ScanExitViewModel(ObjectContainer diContainer, boolean z, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = z;
        this.c = lifecycle;
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC688720Qt9.class);
        this.e = C680170QfM.LIZ(diContainer, C0R17.class);
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC694490R5w.class);
    }
}
