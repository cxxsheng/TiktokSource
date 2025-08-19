package com.ss.android.ugc.aweme.toolbar.optimize;

import X.AbstractC2274651Dts;
import X.AbstractC673860QOn;
import X.C01BJ;
import X.C01BK;
import X.C0R1H;
import X.C0RDS;
import X.C0RDV;
import X.C0RDW;
import X.C0RDX;
import X.C0RE3;
import X.C0SE5;
import X.C1180380giH;
import X.C1353740lDt;
import X.C2268221DjV;
import X.C2274461DtZ;
import X.C3176014x;
import X.C673850QOm;
import X.C685580Qo5;
import X.C685960Qoh;
import X.C687690QrU;
import X.C687700QrV;
import X.C696380RDd;
import X.C696440RDj;
import X.C705110ReU;
import X.InterfaceC1394870mIE;
import X.InterfaceC1394960mIN;
import X.InterfaceC687550QrG;
import X.InterfaceC696430RDi;
import X.InterfaceC698510RLi;
import X.InterfaceC765020Tsv;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EnableLivePhoto;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarRedDotManager;
import com.ss.android.ugc.aweme.toolbar.ToolbarManager;
import com.ss.android.ugc.aweme.toolbar.ToolbarMoreConfig;
import com.ss.android.ugc.aweme.toolbar.ToolbarOptimizeRecordMaxItemCount;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import com.ss.android.ugc.aweme.toolbar.optimize.OptimizedRecordSettingsList;
import com.ss.android.ugc.aweme.toolbar.optimize.config.AntiShakeConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.BeautyConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.CameraSwitchingConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.CountDownConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.DuetLayoutConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.EarBackConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.FlashConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.FlashMobConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.LivePhotoConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.MicrophoneConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.NewScanConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.RecordSettingConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.SpeedConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.SplitShootDurationConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.WideAngleConfig;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public class OptimizedRecordToolbarCreator implements C0SE5<OptimizedRecordToolbarComponent> {
    public boolean LJIIIZ() {
        return false;
    }

    public int LJI() {
        return ((Number) ToolbarOptimizeRecordMaxItemCount.LIZ.getValue()).intValue();
    }

    public InterfaceC696430RDi LJII() {
        final boolean zLIZ = C0RDX.LIZ();
        return new InterfaceC696430RDi(zLIZ) { // from class: X.0RDQ
            public final boolean LIZ;

            @Override // X.InterfaceC696430RDi
            public final C0RDW B4(int i) {
                return null;
            }

            {
                this.LIZ = zLIZ;
            }

            @Override // X.InterfaceC696430RDi
            public final int C4(C0RDW id) {
                List<String> listLIZJ;
                Intrinsics.checkNotNullParameter(id, "id");
                if (!this.LIZ) {
                    return LIZ(id);
                }
                C696380RDd c696380RDd = (C696380RDd) OptimizedRecordSettingsList.LIZ.getValue();
                if (c696380RDd != null && (listLIZJ = c696380RDd.LIZJ()) != null && !listLIZJ.isEmpty()) {
                    String confName = id.getConfName();
                    if (StringsKt__StringsKt.isBlank(confName)) {
                        return LIZ(id);
                    }
                    int iIndexOf = listLIZJ.indexOf(confName);
                    if (iIndexOf == -1) {
                        return LIZ(id);
                    }
                    return iIndexOf;
                }
                return LIZ(id);
            }

            public final int LIZ(C0RDW c0rdw) {
                if ((c0rdw instanceof OptimizedRecordToolbarLocalPosition) && c0rdw != null) {
                    switch (C691170Qx6.LIZ[((OptimizedRecordToolbarLocalPosition) c0rdw).ordinal()]) {
                        case 1:
                            return 1;
                        case 2:
                            return 2;
                        case 3:
                            return 4;
                        case 4:
                            return 5;
                        case 5:
                            return 10;
                        case 6:
                            return 11;
                        case 7:
                            return 13;
                        case 8:
                            return 14;
                        case 9:
                            return 15;
                        case 10:
                            return 16;
                        case 11:
                            return 17;
                        case 12:
                            return 18;
                        case 13:
                            return 19;
                        case 14:
                            return 20;
                        case 15:
                            return 21;
                        case 16:
                            return 22;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            return 23;
                        case 18:
                            return 24;
                        case 19:
                            return 26;
                        case 20:
                            return 27;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                return c0rdw.getOrdinal();
            }
        };
    }

    public InterfaceC1394870mIE LJIIIIZZ() {
        final boolean zLIZ = C01BJ.LIZ();
        return new InterfaceC1394870mIE(zLIZ) { // from class: X.0RDU
            public final boolean LIZ;

            {
                this.LIZ = zLIZ;
            }

            @Override // X.InterfaceC1394870mIE
            public final ToolbarSection LIZ(C0RDW id) {
                Map<String, String> mapLIZLLL;
                Intrinsics.checkNotNullParameter(id, "id");
                if (!this.LIZ) {
                    return id.getSection();
                }
                C696380RDd c696380RDd = (C696380RDd) OptimizedRecordSettingsList.LIZ.getValue();
                if (c696380RDd != null && (mapLIZLLL = c696380RDd.LIZLLL()) != null && !mapLIZLLL.isEmpty()) {
                    String confName = id.getConfName();
                    if (StringsKt__StringsKt.isBlank(confName)) {
                        return id.getSection();
                    }
                    String str = mapLIZLLL.get(confName);
                    if (str == null) {
                        return id.getSection();
                    }
                    return ToolbarSection.valueOf(str);
                }
                return id.getSection();
            }
        };
    }

    public InterfaceC1394960mIN LJ(C0RE3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new ToolbarManager(config);
    }

    public boolean LJFF(C0RDW id) {
        List<String> listLIZJ;
        Intrinsics.checkNotNullParameter(id, "id");
        if (C3176014x.LIZ()) {
            return id.getExperiment().LIZ();
        }
        C696380RDd c696380RDd = (C696380RDd) OptimizedRecordSettingsList.LIZ.getValue();
        if (c696380RDd != null && (listLIZJ = c696380RDd.LIZJ()) != null) {
            return listLIZJ.contains(id.getConfName());
        }
        return true;
    }

    public OptimizedRecordToolbarComponent LIZJ(ObjectContainer objectContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        return LIZLLL(parentScene, objectContainer, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C0RE3 LIZIZ(ObjectContainer objectContainer, AbstractC2274651Dts parentScene) {
        AbstractC673860QOn abstractC673860QOn;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        MutableLiveData mutableLiveData = new MutableLiveData();
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        mutableLiveData2.setValue(bool);
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        mutableLiveData3.setValue(bool);
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        AbsToolbarRedDotManager absToolbarRedDotManager = new AbsToolbarRedDotManager() { // from class: X.0RDb
            public final String LJ = "toolbar_reddot_click_list";

            @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarRedDotManager
            public final String LIZIZ() {
                return this.LJ;
            }
        };
        ToolbarMoreConfig toolbarMoreConfig = new ToolbarMoreConfig(parentScene, objectContainer);
        C1353740lDt c1353740lDt = new C1353740lDt(parentScene, objectContainer);
        InterfaceC696430RDi interfaceC696430RDiLJII = LJII();
        InterfaceC1394870mIE interfaceC1394870mIELJIIIIZZ = LJIIIIZZ();
        C0RDV c0rdv = new C0RDV();
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(parentScene, 961);
        int iLJI = LJI();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object objLJII = objectContainer.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        FragmentActivity fragmentActivity = (FragmentActivity) objLJII;
        C2274461DtZ.LIZ(fragmentActivity, new ALambdaS541S0200000_16(objectRef, (Ref.ObjectRef<C1180380giH>) fragmentActivity, (FragmentActivity) 102));
        C687700QrV c687700QrVLIZ = C687690QrU.LIZ();
        if (c687700QrVLIZ == null && (abstractC673860QOn = (AbstractC673860QOn) objectRef.element) != null) {
            C673850QOm c673850QOmLJ = abstractC673860QOn.LJ();
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d02b8, iLJI + 2);
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d034d, 1);
            c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
        }
        long jLIZ = C01BK.LIZ();
        OptimizedRecordToolbarCreator$buildComponentConf$componentConf$1 optimizedRecordToolbarCreator$buildComponentConf$componentConf$1 = new OptimizedRecordToolbarCreator$buildComponentConf$componentConf$1(this);
        OptimizedRecordToolbarCreator$buildComponentConf$componentConf$2 optimizedRecordToolbarCreator$buildComponentConf$componentConf$2 = new OptimizedRecordToolbarCreator$buildComponentConf$componentConf$2(this);
        OptimizedRecordToolbarCreator$buildComponentConf$componentConf$3 optimizedRecordToolbarCreator$buildComponentConf$componentConf$3 = new OptimizedRecordToolbarCreator$buildComponentConf$componentConf$3(this);
        T t2 = objectRef.element;
        Intrinsics.checkNotNull(t2);
        C0RE3 c0re3 = new C0RE3(mutableLiveData, mutableLiveData2, mutableLiveData3, mutableLiveData4, mutableLiveData5, c0rdv, toolbarMoreConfig, c1353740lDt, interfaceC696430RDiLJII, interfaceC1394870mIELJIIIIZZ, jLIZ, optimizedRecordToolbarCreator$buildComponentConf$componentConf$1, optimizedRecordToolbarCreator$buildComponentConf$componentConf$2, optimizedRecordToolbarCreator$buildComponentConf$componentConf$3, mutableLiveData6, aLambdaS847S0100000_16, (AbstractC673860QOn) t2, false, c687700QrVLIZ, 1572864);
        InterfaceC1394960mIN interfaceC1394960mINLJ = LJ(c0re3);
        C696440RDj c696440RDj = new C696440RDj(objectContainer);
        c0rdv.LIZ = interfaceC1394960mINLJ;
        c0rdv.LIZIZ = c696440RDj;
        c0rdv.LIZJ = absToolbarRedDotManager;
        return c0re3;
    }

    @Override // X.C0SE5
    public /* bridge */ /* synthetic */ Object LIZ(ObjectContainer objectContainer, AbstractC2274651Dts abstractC2274651Dts, boolean z) {
        return LIZJ(objectContainer, abstractC2274651Dts);
    }

    public final OptimizedRecordToolbarComponent LIZLLL(AbstractC2274651Dts parentScene, ObjectContainer objectContainer, List<String> list, List<String> list2) {
        InterfaceC698510RLi interfaceC698510RLiLJLJJLL;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "RecordToolbarCreator#createToolbarStart");
        }
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(412));
        ICameraController cameraController = null;
        Object objLJII = objectContainer.LJII(null, ShortVideoContext.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        ShortVideoContext shortVideoContext = (ShortVideoContext) objLJII;
        C0R1H c0r1h = (C0R1H) objectContainer.LJIILIIL(null, InterfaceC687550QrG.class);
        if (c0r1h != null) {
            ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = c0r1h.l0();
            if (iCaptureSessionProtoServiceL0 != null) {
                cameraController = iCaptureSessionProtoServiceL0.getCameraController();
            }
            c0r1h.isCameraFacingFront();
        }
        C0RE3 c0re3LIZIZ = LIZIZ(objectContainer, parentScene);
        InterfaceC1394960mIN interfaceC1394960mIN = c0re3LIZIZ.LJFF.LIZ;
        Intrinsics.checkNotNull(interfaceC1394960mIN);
        C0RDS c0rds = new C0RDS();
        c0rds.LIZJ(new RecordSettingConfig(parentScene, objectContainer));
        c0rds.LIZJ(new CameraSwitchingConfig(parentScene, objectContainer, false));
        if (cameraController == null || C705110ReU.LIZIZ(cameraController) || !RecordComponentsPerfExperiment.LIZ()) {
            c0rds.LIZJ(new WideAngleConfig(parentScene, objectContainer));
        }
        if (!RecordComponentsPerfExperiment.LIZ()) {
            c0rds.LIZJ(new AntiShakeConfig(parentScene, objectContainer));
        }
        c0rds.LIZJ(new FlashConfig(parentScene, objectContainer));
        if (!RecordComponentsPerfExperiment.LIZ()) {
            c0rds.LIZJ(new FlashMobConfig(parentScene, objectContainer));
        }
        c0rds.LIZJ(new C685580Qo5(parentScene, objectContainer));
        c0rds.LIZJ(new SpeedConfig(parentScene, objectContainer));
        c0rds.LIZJ(new BeautyConfig(parentScene, objectContainer, c0re3LIZIZ.LJFF.LIZIZ));
        c0rds.LIZJ(new CountDownConfig(parentScene, objectContainer));
        if (shortVideoContext.LJLLLL() || C685960Qoh.LIZ(shortVideoContext) || !RecordComponentsPerfExperiment.LIZ()) {
            c0rds.LIZJ(new DuetLayoutConfig(parentScene, objectContainer, c0re3LIZIZ));
        }
        c0rds.LIZJ(new MicrophoneConfig(parentScene, objectContainer));
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (interfaceC698510RLiLJLJJLL = interfaceC765020TsvLIZ.LJLJJLL()) != null && !interfaceC698510RLiLJLJJLL.LJ()) {
            c0rds.LIZJ(new NewScanConfig(parentScene, objectContainer, c0re3LIZIZ));
        }
        if (shortVideoContext.LJJIIJ() || !RecordComponentsPerfExperiment.LIZ()) {
            c0rds.LIZJ(new EarBackConfig(parentScene, objectContainer));
        }
        if (EnableLivePhoto.LIZIZ() || !RecordComponentsPerfExperiment.LIZ()) {
            c0rds.LIZJ(new LivePhotoConfig(parentScene, objectContainer, c0re3LIZIZ.LJFF.LIZIZ));
        }
        c0rds.LIZJ(new SplitShootDurationConfig(parentScene, objectContainer));
        c0rds.LIZ(list);
        c0rds.LIZIZ(list2);
        interfaceC1394960mIN.LJI(c0rds.LIZ, true);
        OptimizedRecordToolbarComponent optimizedRecordToolbarComponent = new OptimizedRecordToolbarComponent(parentScene, objectContainer, c0re3LIZIZ);
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "RecordToolbarCreator#createToolbarEnd");
        }
        return optimizedRecordToolbarComponent;
    }
}
