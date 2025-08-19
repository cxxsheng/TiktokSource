package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C1473905j4;
import X.C1496380ovx;
import X.C680150QfK;
import X.C680170QfM;
import X.C685110QnK;
import X.C703910RcY;
import X.InterfaceC687550QrG;
import X.InterfaceC690560Qw7;
import Y.AObjectS286S0100000_16;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class WideAngleConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13063m;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final AObjectS286S0100000_16 r;
    public final AObjectS286S0100000_16 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS286S0100000_16 f13064t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f11b8b9;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.WIDE_CAMERA;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    public final InterfaceC687550QrG LJJJJ() {
        return (InterfaceC687550QrG) this.o.getValue(this, u[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 2) {
            return R.string.__res_0x7f11b8bf;
        }
        return R.string.__res_0x7f11b8c1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 2) {
            return R.drawable.__res_0x7f083275;
        }
        return R.drawable.__res_0x7f083272;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        InterfaceC687550QrG interfaceC687550QrGLJJJJ = LJJJJ();
        if (interfaceC687550QrGLJJJJ.O5() && interfaceC687550QrGLJJJJ.Ob(interfaceC687550QrGLJJJJ.isCameraFacingFront()) && !this.f) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(WideAngleConfig.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(WideAngleConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(WideAngleConfig.class, "dmtCameraApiComponent", "getDmtCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        LJJJJ().Nl0().observe(this.f13063m, this.r);
        LJJJJ().F71().observe(this.f13063m, this.s);
        ((InterfaceC690560Qw7) this.q.getValue(this, u[2])).Qi1().observe(this.f13063m, this.f13064t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        boolean z;
        Integer num = (Integer) LJJJJ().Nl0().LIZLLL();
        if (num != null && num.intValue() == 0) {
            return 0;
        }
        InterfaceC687550QrG interfaceC687550QrGLJJJJ = LJJJJ();
        if (interfaceC687550QrGLJJJJ.O5() && interfaceC687550QrGLJJJJ.Ob(interfaceC687550QrGLJJJJ.isCameraFacingFront())) {
            z = true;
        } else {
            z = false;
        }
        if (LJJJJ().zs()) {
            return 2;
        }
        if (z) {
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJI() {
        Integer num = (Integer) LJJJJ().Nl0().LIZLLL();
        int iLJJIII = 0;
        if ((num != null && num.intValue() == 0) || (LJJJJ().yM() && C703910RcY.LIZ(LJI()))) {
            LIZJ(0, true);
            return;
        }
        boolean zOb = LJJJJ().Ob(LJJJJ().isCameraFacingFront());
        Integer num2 = (Integer) this.b.getValue();
        if (num2 != null && num2.intValue() == 0) {
            num2 = LJJJJ().zs() ? 2 : 1;
        }
        if (zOb) {
            if (num2 != null) {
                iLJJIII = num2.intValue();
            } else {
                iLJJIII = LJJIII();
            }
        }
        LIZJ(iLJJIII, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        AccessibilityManager accessibilityManager;
        int i;
        super.onClick(view);
        if (C685110QnK.LIZ) {
            return;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            if (LJJJJ().yM() && C703910RcY.LIZ(LJI())) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110622, LJI());
                return;
            }
            return;
        }
        boolean zZs = LJJJJ().zs();
        LJJJJ().Ot0(C1496380ovx.LIZ("bpea-camera_tools_record_wide_mode"), false);
        if (zZs) {
            LIZJ(1, true);
        } else {
            LIZJ(2, true);
        }
        CreativeMonitorExperiment.LJII("wide_angle", new ALambdaS86S0110000_16(this, zZs, 39));
        Object systemService = LJI().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isEnabled() && view != null) {
            FragmentActivity fragmentActivityLJI = LJI();
            if (zZs) {
                i = R.string.__res_0x7f11b8be;
            } else {
                i = R.string.__res_0x7f11b8c0;
            }
            C1473905j4.LIZ(view, fragmentActivityLJI.getString(i));
        }
    }

    public WideAngleConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13063m = lifecycleOwner;
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.p = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.r = new AObjectS286S0100000_16(this, 559);
        this.s = new AObjectS286S0100000_16(this, 561);
        this.f13064t = new AObjectS286S0100000_16(this, 560);
    }
}
