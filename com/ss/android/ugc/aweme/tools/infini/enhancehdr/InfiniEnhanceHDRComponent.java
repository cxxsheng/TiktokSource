package com.ss.android.ugc.aweme.tools.infini.enhancehdr;

import X.C0SD0;
import X.C0UCM;
import X.C0UD2;
import X.C1029040cmB;
import X.C1390140mAb;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C712980RrB;
import X.C713020RrF;
import X.C718840S1n;
import X.C720750S8w;
import X.C720770S8y;
import X.C720780S8z;
import X.C759160TjT;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC730560SeR;
import X.InterfaceC741680SwN;
import Y.AObjectS351S0200000_17;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.composer.editor.HDRComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAutoEnhanceInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniHDRLensNightInfo;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniEnhanceHDRComponent extends LogicComponent<InterfaceC730560SeR> implements InterfaceC730560SeR, InterfaceC680210QfQ, C0UD2, InterfaceC1882870yzK {
    public static final C720750S8w j;
    public static final /* synthetic */ KProperty<Object>[] k;
    public static volatile boolean l;
    public final ObjectContainer a;
    public final InfiniEnhanceHDRComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;
    public VEAlgorithm g;
    public final C680150QfK h;
    public final String i;

    @Override // X.C0UD2
    public final void j0() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, k[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        VEAlgorithm vEAlgorithm = this.g;
        if (vEAlgorithm != null) {
            vEAlgorithm.destroy();
        }
    }

    @Override // X.InterfaceC730560SeR
    public final boolean Zl() {
        if (((InterfaceC729650Scy) this.h.getValue(this, k[3])).LJ0()) {
            String str = C1390140mAb.LIZ;
            if (C0SD0.LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ik().Yh().observe(this, new C1029040cmB(new ALambdaS901S0100000_17(this, 467)));
    }

    @Override // X.InterfaceC730560SeR
    public final boolean xs() {
        return ik().Ae().getData().getAutoEnhanceInfo().isOn();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0S8w] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEnhanceHDRComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEnhanceHDRComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniEnhanceHDRComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniEnhanceHDRComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        j = new Object() { // from class: X.0S8w
        };
    }

    public InfiniEnhanceHDRComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, C0UCM.class);
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.h = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.i = "InfiniEnhanceHDRComponent";
    }

    @Override // X.C0UD2
    public final void LLLIZZ(InfiniComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        if (Intrinsics.areEqual(this.e.getValue(), Boolean.TRUE)) {
            z0(composer, this);
        } else {
            this.e.observe(this, new AObjectS351S0200000_17(composer, this, 9));
        }
    }

    public final void t0(InfiniAutoEnhanceInfo infiniAutoEnhanceInfo) {
        C713020RrF c713020RrF = new C713020RrF();
        c713020RrF.LIZ = infiniAutoEnhanceInfo.isOn();
        c713020RrF.LIZIZ = infiniAutoEnhanceInfo.getLensModelPath();
        Iterator<T> it = ik().Ae().LJJIJLIJ().iterator();
        while (it.hasNext()) {
            ((InterfaceC741680SwN) it.next()).getEditor().LJIIIZ().LJZL(c713020RrF);
        }
        ik().ZL0();
    }

    @Override // X.InterfaceC730560SeR
    public final void Rd(boolean z) {
        int iLJJIJ;
        String strLIZIZ;
        if (!Zl() || !Intrinsics.areEqual(this.e.getValue(), Boolean.TRUE)) {
            return;
        }
        if (C720770S8y.LIZ() && C718840S1n.LIZ()) {
            iLJJIJ = ik().r5().getEditor().LJIIIZ().LIZ().LJJIJ();
        } else {
            iLJJIJ = 0;
        }
        if (C720770S8y.LIZ()) {
            if (iLJJIJ == 20004) {
                strLIZIZ = C720770S8y.LIZJ();
            } else {
                strLIZIZ = C720780S8z.LIZIZ();
            }
            String strLJII = C2268221DjV.LIZ().LIZ().getFileProvider().LJII(DraftResourceType.AUTO_ENHANCE.getNameSpace());
            if (!FileHelper.LIZ(strLJII)) {
                FileHelper.LIZJ(strLJII, false);
            }
            int i = iLJJIJ;
            s0(new InfiniAutoEnhanceInfo(z, i, true, C720780S8z.LIZIZ(), new InfiniHDRLensNightInfo(strLIZIZ, C720770S8y.LIZ(), strLJII, SettingsManager.getInstance().getBooleanValue("hdrv2_use_denoise", false), C718840S1n.LIZ(), 0, 0)));
            return;
        }
        s0(new InfiniAutoEnhanceInfo(z, iLJJIJ, true, C720780S8z.LIZIZ(), new InfiniHDRLensNightInfo("", false, "", false, false, 0, 0)));
    }

    public final void s0(InfiniAutoEnhanceInfo infiniAutoEnhanceInfo) {
        Boolean boolValueOf;
        String modelPath;
        String kernelPath;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Integer numValueOf;
        if (infiniAutoEnhanceInfo == null) {
            return;
        }
        ik().Ae().getData().getAutoEnhanceInfo().update(infiniAutoEnhanceInfo);
        int type = infiniAutoEnhanceInfo.getType();
        boolean z = true;
        if (type != 1) {
            if (type != 2) {
                switch (type) {
                    case 20001:
                    case 20002:
                    case 20003:
                    case 20004:
                        InfiniHDRLensNightInfo hdrLensNightInfo = infiniAutoEnhanceInfo.getHdrLensNightInfo();
                        Integer numValueOf2 = null;
                        if (hdrLensNightInfo != null) {
                            boolValueOf = Boolean.valueOf(hdrLensNightInfo.getUseHDRLensNight());
                        } else {
                            boolValueOf = null;
                        }
                        if (!C759160TjT.LIZJ(boolValueOf) && infiniAutoEnhanceInfo.getType() >= 0) {
                            C712980RrB c712980RrB = new C712980RrB();
                            c712980RrB.LIZ = infiniAutoEnhanceInfo.isOn();
                            InfiniHDRLensNightInfo hdrLensNightInfo2 = infiniAutoEnhanceInfo.getHdrLensNightInfo();
                            if (hdrLensNightInfo2 != null) {
                                modelPath = hdrLensNightInfo2.getModelPath();
                            } else {
                                modelPath = null;
                            }
                            c712980RrB.LIZIZ = modelPath;
                            InfiniHDRLensNightInfo hdrLensNightInfo3 = infiniAutoEnhanceInfo.getHdrLensNightInfo();
                            if (hdrLensNightInfo3 != null) {
                                kernelPath = hdrLensNightInfo3.getKernelPath();
                            } else {
                                kernelPath = null;
                            }
                            c712980RrB.LIZLLL = kernelPath;
                            InfiniHDRLensNightInfo hdrLensNightInfo4 = infiniAutoEnhanceInfo.getHdrLensNightInfo();
                            if (hdrLensNightInfo4 != null) {
                                boolValueOf2 = Boolean.valueOf(hdrLensNightInfo4.getUseDenoise());
                            } else {
                                boolValueOf2 = null;
                            }
                            if (!C759160TjT.LIZJ(boolValueOf2) && infiniAutoEnhanceInfo.getType() == 20004) {
                                z = false;
                            }
                            c712980RrB.LJ = z;
                            c712980RrB.LIZJ = infiniAutoEnhanceInfo.getType();
                            InfiniHDRLensNightInfo hdrLensNightInfo5 = infiniAutoEnhanceInfo.getHdrLensNightInfo();
                            if (hdrLensNightInfo5 != null) {
                                boolValueOf3 = Boolean.valueOf(hdrLensNightInfo5.getUseHDRV2DetectOpti());
                            } else {
                                boolValueOf3 = null;
                            }
                            if (C759160TjT.LIZLLL(boolValueOf3)) {
                                InfiniHDRLensNightInfo hdrLensNightInfo6 = infiniAutoEnhanceInfo.getHdrLensNightInfo();
                                if (hdrLensNightInfo6 != null) {
                                    numValueOf = Integer.valueOf(hdrLensNightInfo6.getAsfMode());
                                } else {
                                    numValueOf = null;
                                }
                                c712980RrB.LJFF = numValueOf;
                                InfiniHDRLensNightInfo hdrLensNightInfo7 = infiniAutoEnhanceInfo.getHdrLensNightInfo();
                                if (hdrLensNightInfo7 != null) {
                                    numValueOf2 = Integer.valueOf(hdrLensNightInfo7.getHdrMode());
                                }
                                c712980RrB.LJI = numValueOf2;
                            }
                            Iterator<T> it = ik().Ae().LJJIJLIJ().iterator();
                            while (it.hasNext()) {
                                ((InterfaceC741680SwN) it.next()).getEditor().LJIIIZ().LJZL(c712980RrB);
                            }
                            break;
                        } else {
                            t0(infiniAutoEnhanceInfo);
                            break;
                        }
                        break;
                    default:
                        t0(infiniAutoEnhanceInfo);
                        break;
                }
                return;
            }
            t0(infiniAutoEnhanceInfo);
            return;
        }
        boolean zIsOn = infiniAutoEnhanceInfo.isOn();
        boolean zIsPreview = infiniAutoEnhanceInfo.isPreview();
        Iterator<T> it2 = ik().Ae().LJJIJLIJ().iterator();
        while (it2.hasNext()) {
            ((InterfaceC741680SwN) it2.next()).getEditor().LJIIIZ().LIZ().LIZIZ(zIsOn, zIsPreview);
        }
    }

    public static final void z0(InfiniComposer infiniComposer, InfiniEnhanceHDRComponent infiniEnhanceHDRComponent) {
        Boolean enable;
        HDRComposer hdr = infiniComposer.getHdr();
        if (hdr != null && (enable = hdr.getEnable()) != null) {
            boolean zBooleanValue = enable.booleanValue();
            int i = 2;
            C0UCM c0ucm = (C0UCM) infiniEnhanceHDRComponent.d.getValue(infiniEnhanceHDRComponent, k[2]);
            OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.AUTO_ENHANCE;
            if (!zBooleanValue) {
                i = 1;
            }
            c0ucm.WA(optimizeEditToolbarLocalPosition, i);
        }
    }

    public final boolean u0(IPluginService iPluginService, String str) {
        try {
            boolean zLoadLibrary = iPluginService.loadLibrary(str, "bytevc1enc10b");
            boolean zLoadLibrary2 = iPluginService.loadLibrary(str, "vebytevc1enc10bwrapper");
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, "bytevc1enc10b plugin load success pluginName:" + str + ", loadLibraryResult:" + zLoadLibrary + ", loadLibraryWrapperResult:" + zLoadLibrary2);
            if (!zLoadLibrary || !zLoadLibrary2) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.enh.inf61", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, th);
            return false;
        }
    }

    public final boolean x0(IPluginService iPluginService, String str) {
        try {
            boolean zCheckPluginLoaded = iPluginService.checkPluginLoaded(str);
            ToolsLogBusiness.HDRSupport hDRSupport = ToolsLogBusiness.HDRSupport.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bytevc1enc10b plugin isLoadPlugin:");
            sb.append(zCheckPluginLoaded);
            ToolsLogUtil.e(hDRSupport, StringBuilderCache.release(sb));
            if (!zCheckPluginLoaded) {
                ThreadExtensionKt.LIZIZ(new ALambdaS146S1200000_17(iPluginService, str, this, 12));
                return true;
            }
            l = u0(iPluginService, str);
            return l;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.enh.inf61", "lopluandlib", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(ToolsLogBusiness.HDRSupport.INSTANCE, th);
            return false;
        }
    }
}
