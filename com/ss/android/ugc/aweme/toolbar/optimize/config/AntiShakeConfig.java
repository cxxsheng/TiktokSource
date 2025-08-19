package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C680150QfK;
import X.C680170QfM;
import X.C685110QnK;
import X.C703910RcY;
import X.C704230Rd4;
import X.InterfaceC687550QrG;
import X.InterfaceC690560Qw7;
import Y.AObjectS286S0100000_16;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AntiShakeConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13033m;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final AObjectS286S0100000_16 r;
    public final AObjectS286S0100000_16 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS286S0100000_16 f13034t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f117fed;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f117fed;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.SHAKE_FREE_POSITION;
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
    public final int LJJIJIIJI() {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 2) {
            return R.drawable.__res_0x7f0832ad;
        }
        return R.drawable.__res_0x7f0832ab;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AntiShakeConfig.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AntiShakeConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AntiShakeConfig.class, "dmtCameraApiComponent", "getDmtCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        LJJJJ().Ch0().observe(this.f13033m, this.r);
        LJJJJ().F71().observe(this.f13033m, this.s);
        ((InterfaceC690560Qw7) this.q.getValue(this, u[2])).Qi1().observe(this.f13033m, this.f13034t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        Integer num = (Integer) LJJJJ().Ch0().LIZLLL();
        if (num != null && num.intValue() == 0) {
            return 0;
        }
        if (LJJJJ().yM()) {
            C704230Rd4.LJIIJ(LJI());
        }
        if (!C703910RcY.LIZJ(LJI())) {
            return 0;
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJI() {
        Integer num = (Integer) LJJJJ().Ch0().LIZLLL();
        int i = 0;
        if (num != null && num.intValue() == 0) {
            LIZJ(0, true);
            return;
        }
        boolean zLIZJ = C703910RcY.LIZJ(LJI());
        if (LJJJJ().yM()) {
            C704230Rd4.LJIIJ(LJI());
        }
        if (zLIZJ) {
            i = 2;
        }
        LIZJ(i, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        if (C685110QnK.LIZ) {
            return;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            if (LJJJJ().yM() && C704230Rd4.LJIIJ(LJI())) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b8bd, LJI());
                return;
            }
            return;
        }
        boolean z = !C703910RcY.LIZJ(LJI());
        LJJJJ().Mh1(z);
        if (z) {
            LIZJ(2, true);
        } else {
            LIZJ(1, true);
        }
        CreativeMonitorExperiment.LJII("click_anti_shake", new ALambdaS86S0110000_16(this, z, 36));
    }

    public AntiShakeConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13033m = lifecycleOwner;
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.p = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.r = new AObjectS286S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        this.s = new AObjectS286S0100000_16(this, 509);
        this.f13034t = new AObjectS286S0100000_16(this, 508);
    }
}
