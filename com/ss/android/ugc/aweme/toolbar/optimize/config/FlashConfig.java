package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0RDW;
import X.C1339120kqJ;
import X.C1G59;
import X.C680150QfK;
import X.C680170QfM;
import X.C685110QnK;
import X.C704230Rd4;
import X.InterfaceC687550QrG;
import X.InterfaceC690560Qw7;
import Y.AObjectS286S0100000_16;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbar;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraToolbarUIConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class FlashConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] v;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13045m;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS286S0100000_16 f13046t;
    public final AObjectS286S0100000_16 u;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.FLASH_POSITION;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return !this.f;
    }

    public final InterfaceC687550QrG LJJJJ() {
        return (InterfaceC687550QrG) this.p.getValue(this, v[1]);
    }

    public final ShortVideoContext LJJJJI() {
        return (ShortVideoContext) this.q.getValue(this, v[2]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        LJJJJ().Nl0().observe(this.f13045m, this.f13046t);
        C680150QfK c680150QfK = this.r;
        KProperty<?>[] kPropertyArr = v;
        ((InterfaceC690560Qw7) c680150QfK.getValue(this, kPropertyArr[3])).Qi1().observe(this.f13045m, this.u);
        ((InterfaceC690560Qw7) this.r.getValue(this, kPropertyArr[3])).oJ0().observe(this.f13045m, this.u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        Integer num = (Integer) this.b.getValue();
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 0) {
                if (num.intValue() == 3) {
                    return R.string.__res_0x7f11236a;
                }
                return R.string.__res_0x7f11236d;
            }
            return R.string.__res_0x7f112365;
        }
        return R.string.__res_0x7f11236d;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FlashConfig.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FlashConfig.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FlashConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FlashConfig.class, "dmtCameraApiComponent", "getDmtCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        boolean z;
        Integer num = (Integer) LJJJJ().Go().LIZLLL();
        if (num != null && num.intValue() == 5) {
            return 0;
        }
        boolean z2 = !this.f;
        if (LJJJJ().wb() && C704230Rd4.LJIIJ(LJI())) {
            z = true;
        } else {
            z = false;
        }
        if (!z2 || z) {
            return 0;
        }
        if (((Boolean) this.s.getValue()).booleanValue()) {
            LJJJJ().z91(0);
            LJJJJ().O31(0);
            return 1;
        }
        int iJQ = LJJJJ().JQ();
        int i = 2;
        if (iJQ != 1 && iJQ != 2) {
            i = 3;
            if (iJQ != 3) {
                return 1;
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (((Boolean) this.s.getValue()).booleanValue()) {
            Integer num = (Integer) this.b.getValue();
            if (num != null && num.intValue() == 2) {
                return R.drawable.__res_0x7f08323e;
            }
            return R.drawable.__res_0x7f08323d;
        }
        Integer num2 = (Integer) this.b.getValue();
        if (num2 != null) {
            if (num2.intValue() == 3) {
                return R.drawable.__res_0x7f08328f;
            }
            if (num2.intValue() == 2) {
                return R.drawable.__res_0x7f083294;
            }
            return R.drawable.__res_0x7f083292;
        }
        return R.drawable.__res_0x7f083292;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraToolbar toolbar;
        List<FeatureCameraToolbarUIConfig> configUI;
        Object next;
        Integer itemNameRes;
        ShortVideoContext shortVideoContextLJJJJI = LJJJJI();
        if (shortVideoContextLJJJJI != null && (creation = shortVideoContextLJJJJI.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (toolbar = feature.getToolbar()) != null && (configUI = toolbar.getConfigUI()) != null) {
            Iterator<T> it = configUI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((FeatureCameraToolbarUIConfig) next).getConfigName(), OptimizedRecordToolbarLocalPosition.FLASH_POSITION.getConfName())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FeatureCameraToolbarUIConfig featureCameraToolbarUIConfig = (FeatureCameraToolbarUIConfig) next;
            if (featureCameraToolbarUIConfig != null && (itemNameRes = featureCameraToolbarUIConfig.getItemNameRes()) != null && itemNameRes.intValue() > 0) {
                Intrinsics.checkNotNull(itemNameRes);
                return itemNameRes.intValue();
            }
            return R.string.__res_0x7f1130bb;
        }
        return R.string.__res_0x7f1130bb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJIZL(boolean z) {
        Integer num = (Integer) LJJJJ().Go().LIZLLL();
        if (num != null && num.intValue() == 5) {
            LIZJ(0, true);
            return;
        }
        if (!(!this.f)) {
            LJJJJ().O31(0);
            return;
        }
        if (z) {
            LJJJJ().O31(0);
            LIZJ(1, true);
            return;
        }
        if (LJJJJ().wb() && C704230Rd4.LJIIJ(LJI())) {
            LJJJJ().O31(0);
            LIZJ(0, true);
            return;
        }
        int iJQ = LJJJJ().JQ();
        if (iJQ != 1) {
            if (iJQ != 2) {
                if (iJQ != 3) {
                    LJJJJ().O31(0);
                    LIZJ(1, true);
                    return;
                } else {
                    LJJJJ().O31(3);
                    LIZJ(3, true);
                    return;
                }
            }
            LJJJJ().O31(1);
            LIZJ(2, true);
            return;
        }
        LJJJJ().O31(1);
        LIZJ(2, true);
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
            if (LJJJJ().wb() && C704230Rd4.LJIIJ(LJI())) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b8bc, LJI());
                return;
            }
            return;
        }
        ((ShortVideoContext) this.o.getValue(this, v[0])).getEditReportModel().setHasUsedFlash(Boolean.TRUE);
        String str = "on";
        String str2 = "off";
        if (((Boolean) this.s.getValue()).booleanValue()) {
            LJJJJ().O31(LJJJJ().A31());
            int iGi = LJJJJ().gi();
            if (LJJJJ().getCameraFacing() == 1 && iGi == 2) {
                return;
            }
            LJJJJ().z91(iGi);
            LJJJJ().O31(iGi);
            LJJJJ().NM0(iGi);
            if (iGi == 2) {
                LIZJ(2, true);
            } else {
                LIZJ(1, true);
                if (iGi == 0) {
                    str = "off";
                }
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clickflash toStatus=");
            sb.append(str);
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
            CreativeMonitorExperiment.LJII("light", new ALambdaS141S1100000_16(this, str, 55));
            VideoEditPageMobHelper.LJZ(LJJJJI(), "light", str, 8);
            return;
        }
        LJJJJ().O31(LJJJJ().JQ());
        int iK5 = LJJJJ().K5();
        LJJJJ().SP0(iK5);
        LJJJJ().O31(iK5);
        if (iK5 != 0) {
            if (iK5 != 1 && iK5 != 2) {
                if (iK5 != 3) {
                    LIZJ(1, true);
                    if (iK5 == 3) {
                    }
                } else {
                    LIZJ(3, true);
                }
                str = "auto";
            } else {
                LIZJ(2, true);
            }
            str2 = str;
        } else {
            LIZJ(1, true);
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("clickflash toStatus=");
        sb2.append(str2);
        C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb2));
        CreativeMonitorExperiment.LJII("light", new ALambdaS141S1100000_16(this, str2, 56));
        VideoEditPageMobHelper.LJZ(LJJJJI(), "light", str2, 8);
    }

    public FlashConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13045m = lifecycleOwner;
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.q = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.r = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 967));
        this.f13046t = new AObjectS286S0100000_16(this, 527);
        this.u = new AObjectS286S0100000_16(this, 526);
    }
}
