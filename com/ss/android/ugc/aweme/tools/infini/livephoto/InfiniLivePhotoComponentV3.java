package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.C0GKG;
import X.C0GNE;
import X.C0SH7;
import X.C1029070cmE;
import X.C1395270mIs;
import X.C1G59;
import X.C407750Fs2;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C760190Tl8;
import X.C760560Tlj;
import X.C760580Tll;
import X.C760750Tm2;
import X.C761940Tnx;
import X.C769280Tzn;
import X.InterfaceC1374430llG;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC717540RyX;
import X.InterfaceC725620SRp;
import X.InterfaceC730580SeT;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC761440Tn9;
import X.InterfaceC761450TnA;
import X.InterfaceC761990To2;
import X.InterfaceC764920Tsl;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.LivePhotoRuntimeMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.core.mode.CustomModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.mode.EditKitModeChangeBizList;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeScene;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.livephoto.utils.LivePhotoMobUtilsKt;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.ALambdaS78S0100100_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniLivePhotoComponentV3 extends LogicComponent<InterfaceC764920Tsl> implements InterfaceC764920Tsl, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC717540RyX f13412m;
    public boolean n;
    public final MutableLiveData<C693630R2o<InterfaceC741680SwN>> o;
    public final MutableLiveData<C693630R2o<InterfaceC741680SwN>> p;
    public final InfiniLivePhotoComponentV3$playInfoListener$1 q;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniLivePhotoComponentV3";
    }

    @Override // X.InterfaceC764920Tsl
    public final MutableLiveData dj() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC764920Tsl
    public final MutableLiveData og() {
        return this.p;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, r[0]);
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, r[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C1G59.LJIILIIL(C761940Tnx.LIZIZ, "InfiniLivePhotoComponentV3 onCreate");
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS901S0100000_17(this, 483));
        }
        this.o.observe(this, new C1029070cmE(new ALambdaS901S0100000_17(this, 485)));
        if (this.a.LIZLLL(C0SH7.class)) {
            whenReadyOrThrowInternal(this.a, C0SH7.class, new ALambdaS902S0100000_18(this, 707));
        }
        if (this.a.LIZLLL(InterfaceC717540RyX.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC717540RyX.class, new ALambdaS902S0100000_18(this, 708));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/core/mode/ModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "aiEnhanceApplyApi", "getAiEnhanceApplyApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/AiEnhanceApplyApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "imageExpandApi", "getImageExpandApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/AIImageExpandApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "eraserApi", "getEraserApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniLivePhotoComponentV3.class, "progressBarApi", "getProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    public final void z0(InterfaceC741680SwN interfaceC741680SwN) {
        C0GKG c0gkg;
        InfiniPackLivePhotoData livePhotoData = interfaceC741680SwN.getData().getLivePhotoData();
        if (livePhotoData != null && (c0gkg = (C0GKG) findReadyComponent(this, C0GKG.class)) != null) {
            c0gkg.Bz0(livePhotoData.getMode());
        }
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$playInfoListener$1] */
    public InfiniLivePhotoComponentV3(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.e = new C680160QfL(diContainer.LJIILJJIL(InterfaceC730580SeT.class));
        this.f = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC1374430llG.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC761450TnA.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC761990To2.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.l = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$playInfoListener$1
            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZIZ() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LJI() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPlayEnd() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPrepared() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZ(int i, long j) {
                Intrinsics.checkNotNullParameter(this, "this");
                C1395270mIs.LIZLLL(0L, new ALambdaS78S0100100_18(this.LIZ, j, 0));
            }
        };
    }

    public final void s0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.n = false;
                    t0().dC(0L, "executePlayOrStopLive", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, new ALambdaS849S0100000_18(this, 725));
                    return;
                }
                return;
            }
            this.n = false;
            t0().dC(0L, "executePlayOrStopLive", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, new ALambdaS849S0100000_18(this, 726));
            return;
        }
        this.n = false;
        t0().dC(0L, "executePlayOrStopLive", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, new ALambdaS849S0100000_18(this, 727));
    }

    @Override // X.InterfaceC764920Tsl
    public final void M5(final InterfaceC741680SwN pack) {
        final int mode;
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi;
        AICreationEditModel aICreationEditModelLIZ;
        String value;
        AIGCUGCLORAData ugcLoraData;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (!InfiniPackDataReviewerExtKt.LJJJJLL(pack.getData())) {
            return;
        }
        InfiniPackLivePhotoData livePhotoData = pack.getData().getLivePhotoData();
        if (livePhotoData != null) {
            mode = livePhotoData.getMode();
        } else {
            mode = 3;
        }
        Integer num = 3;
        boolean z = true;
        String draftCover = null;
        if (!CreationReviewerExtKt.LLLIZZ(getCreationData()) && !CreationReviewerExtKt.LLLJL(getCreationData())) {
            if (mode != 1) {
                if (mode != 2) {
                    if (mode != 3) {
                        return;
                    }
                    num = 1;
                }
            } else {
                num = 2;
            }
        } else if (mode != 1) {
            if (mode != 3) {
                return;
            }
            num = 1;
        }
        if (num == null) {
            return;
        }
        final int iIntValue = num.intValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C407750Fs2 c407750Fs2 = EditKitModeChangeBizList.LIZ;
        ModeChangeScene.LIVEPHOTO livephoto = ModeChangeScene.LIVEPHOTO.LIZIZ;
        if (EditKitModeChangeBizList.LIZ(livephoto)) {
            final ModeChangeChain modeChangeChain = new ModeChangeChain(livephoto, this.a);
            final ModeChangeNode.NodeType nodeType = ModeChangeNode.NodeType.COMPONENT;
            ModeChangeChain.LIZ(modeChangeChain, new CustomModeChangeNode(modeChangeChain, nodeType) { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$switchNextType$1
                @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
                public final ModeChangeNode.ExecuteType LIZJ() {
                    this.p.setValue(new C693630R2o<>(pack));
                    return ModeChangeNode.ExecuteType.CONTINUE;
                }
            });
            final ModeChangeNode.NodeType nodeType2 = ModeChangeNode.NodeType.MODEL;
            ModeChangeChain.LIZ(modeChangeChain, new CustomModeChangeNode(modeChangeChain, nodeType2) { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$switchNextType$2
                @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
                public final ModeChangeNode.ExecuteType LIZJ() {
                    AICreationEditModel aICreationEditModelLIZ2;
                    String draftCover2;
                    String value2;
                    AIGCUGCLORAData ugcLoraData2;
                    if (C760580Tll.LJFF(pack) && (aICreationEditModelLIZ2 = C760580Tll.LIZ(pack)) != null) {
                        if (iIntValue == 3) {
                            value2 = AigcMediaEnum.Image.getValue();
                        } else {
                            PublishModel publishModel = this.getCreationData().getPublishModel();
                            AICreationEditModel aICreationEditModelLIZ3 = C760580Tll.LIZ(pack);
                            if (aICreationEditModelLIZ3 != null && (ugcLoraData2 = aICreationEditModelLIZ3.getUgcLoraData()) != null) {
                                draftCover2 = ugcLoraData2.getDraftCover();
                            } else {
                                draftCover2 = null;
                            }
                            publishModel.setCoverImagePath(draftCover2);
                            value2 = AigcMediaEnum.LivePhoto.getValue();
                        }
                        aICreationEditModelLIZ2.setAigcGenerateResourceType(value2);
                    }
                    InfiniPackLivePhotoData livePhotoData2 = pack.getData().getLivePhotoData();
                    if (livePhotoData2 != null) {
                        livePhotoData2.setMode(iIntValue);
                    }
                    return ModeChangeNode.ExecuteType.CONTINUE;
                }
            });
            ModeChangeChain.LIZ(modeChangeChain, new CustomModeChangeNode(modeChangeChain, nodeType) { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$switchNextType$3
                @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
                public final ModeChangeNode.ExecuteType LIZJ() {
                    boolean z2;
                    if (RecordLivePhotoOptimize.LIZ()) {
                        InfiniLivePhotoComponentV3 infiniLivePhotoComponentV3 = this;
                        InfiniMusicPanelComponentApi infiniMusicPanelComponentApi2 = (InfiniMusicPanelComponentApi) infiniLivePhotoComponentV3.findReadyComponent(infiniLivePhotoComponentV3, InfiniMusicPanelComponentApi.class);
                        if (infiniMusicPanelComponentApi2 != null) {
                            if (iIntValue == 3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            infiniMusicPanelComponentApi2.fV(z2);
                        }
                    }
                    InfiniLivePhotoComponentV3 infiniLivePhotoComponentV32 = this;
                    InfiniProgressBarApi infiniProgressBarApi = (InfiniProgressBarApi) infiniLivePhotoComponentV32.l.getValue(infiniLivePhotoComponentV32, InfiniLivePhotoComponentV3.r[10]);
                    if (infiniProgressBarApi != null) {
                        InterfaceC741680SwN interfaceC741680SwN = pack;
                        T value2 = infiniProgressBarApi.j91().getValue();
                        C769280Tzn c769280Tzn = C769280Tzn.LIZ;
                        if (!Intrinsics.areEqual(value2, c769280Tzn) && !C760580Tll.LJIIIIZZ(interfaceC741680SwN)) {
                            infiniProgressBarApi.SI(c769280Tzn);
                        }
                    }
                    this.u0(mode, pack);
                    return ModeChangeNode.ExecuteType.CONTINUE;
                }
            });
            final ModeChangeNode.NodeType nodeType3 = ModeChangeNode.NodeType.EDITOR;
            ModeChangeChain.LIZ(modeChangeChain, new CustomModeChangeNode(modeChangeChain, nodeType3) { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$switchNextType$4
                @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
                public final ModeChangeNode.ExecuteType LIZJ() {
                    this.x0(iIntValue, pack);
                    return ModeChangeNode.ExecuteType.CONTINUE;
                }
            });
            ModeChangeChain.LIZ(modeChangeChain, new CustomModeChangeNode(modeChangeChain, nodeType3) { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$switchNextType$5
                @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
                public final ModeChangeNode.ExecuteType LIZJ() {
                    this.s0(iIntValue);
                    return ModeChangeNode.ExecuteType.CONTINUE;
                }
            });
            ModeChangeChain.LIZ(modeChangeChain, new CustomModeChangeNode(modeChangeChain, nodeType3) { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$switchNextType$6
                @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
                public final ModeChangeNode.ExecuteType LIZJ() {
                    InfiniLivePhotoComponentV3 infiniLivePhotoComponentV3 = this;
                    C0GNE c0gne = (C0GNE) infiniLivePhotoComponentV3.d.getValue(infiniLivePhotoComponentV3, InfiniLivePhotoComponentV3.r[2]);
                    if (c0gne != null) {
                        c0gne.UR(pack, "InfiniLivePhotoComponentV3");
                    }
                    return ModeChangeNode.ExecuteType.CONTINUE;
                }
            });
            ModeChangeChain.LIZ(modeChangeChain, new CustomModeChangeNode(modeChangeChain, nodeType) { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$switchNextType$7
                @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
                public final ModeChangeNode.ExecuteType LIZJ() {
                    this.o.setValue(new C693630R2o<>(pack));
                    return ModeChangeNode.ExecuteType.CONTINUE;
                }
            });
            InterfaceC730580SeT interfaceC730580SeT = (InterfaceC730580SeT) this.e.getValue(this, r[3]);
            if (interfaceC730580SeT != null) {
                interfaceC730580SeT.rG(modeChangeChain);
            }
        } else {
            this.p.setValue(new C693630R2o<>(pack));
            if (C760580Tll.LJFF(pack) && (aICreationEditModelLIZ = C760580Tll.LIZ(pack)) != null) {
                if (iIntValue == 3) {
                    value = AigcMediaEnum.Image.getValue();
                } else {
                    PublishModel publishModel = getCreationData().getPublishModel();
                    AICreationEditModel aICreationEditModelLIZ2 = C760580Tll.LIZ(pack);
                    if (aICreationEditModelLIZ2 != null && (ugcLoraData = aICreationEditModelLIZ2.getUgcLoraData()) != null) {
                        draftCover = ugcLoraData.getDraftCover();
                    }
                    publishModel.setCoverImagePath(draftCover);
                    value = AigcMediaEnum.LivePhoto.getValue();
                }
                aICreationEditModelLIZ.setAigcGenerateResourceType(value);
            }
            InfiniPackLivePhotoData livePhotoData2 = pack.getData().getLivePhotoData();
            if (livePhotoData2 != null) {
                livePhotoData2.setMode(iIntValue);
            }
            if (RecordLivePhotoOptimize.LIZ() && (infiniMusicPanelComponentApi = (InfiniMusicPanelComponentApi) findReadyComponent(this, InfiniMusicPanelComponentApi.class)) != null) {
                if (iIntValue != 3) {
                    z = false;
                }
                infiniMusicPanelComponentApi.fV(z);
            }
            C680160QfL c680160QfL = this.l;
            KProperty<?>[] kPropertyArr = r;
            InfiniProgressBarApi infiniProgressBarApi = (InfiniProgressBarApi) c680160QfL.getValue(this, kPropertyArr[10]);
            if (infiniProgressBarApi != null) {
                T value2 = infiniProgressBarApi.j91().getValue();
                C769280Tzn c769280Tzn = C769280Tzn.LIZ;
                if (!Intrinsics.areEqual(value2, c769280Tzn) && !C760580Tll.LJIIIIZZ(pack)) {
                    infiniProgressBarApi.SI(c769280Tzn);
                }
            }
            u0(mode, pack);
            x0(iIntValue, pack);
            s0(iIntValue);
            C0GNE c0gne = (C0GNE) this.d.getValue(this, kPropertyArr[2]);
            if (c0gne != null) {
                c0gne.UR(pack, "InfiniLivePhotoComponentV3");
            }
            this.o.setValue(new C693630R2o<>(pack));
        }
        LivePhotoMobUtilsKt.LIZ(mode, iIntValue, getCreationData(), pack.getData(), System.currentTimeMillis() - jCurrentTimeMillis);
    }

    public final void u0(int i, InterfaceC741680SwN interfaceC741680SwN) {
        InterfaceC761440Tn9 interfaceC761440Tn9;
        if (i != 3) {
            return;
        }
        LinkedList<InfiniAIEditConflictData> conflictStack = interfaceC741680SwN.getData().getAiCommonData().getConflictStack();
        if (conflictStack.isEmpty()) {
            return;
        }
        for (int size = conflictStack.size() - 1; -1 < size && C760560Tlj.LIZIZ(interfaceC741680SwN.getData().getAiCommonData()); size--) {
            InfiniAIEditConflictData infiniAIEditConflictData = conflictStack.get(size);
            Intrinsics.checkNotNullExpressionValue(infiniAIEditConflictData, "get(...)");
            InfiniAIEditConflictData infiniAIEditConflictData2 = infiniAIEditConflictData;
            int i2 = C760750Tm2.LIZ[infiniAIEditConflictData2.getType().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4 && (interfaceC761440Tn9 = (InterfaceC761440Tn9) this.j.getValue(this, r[8])) != null) {
                            interfaceC761440Tn9.mF0(interfaceC741680SwN, infiniAIEditConflictData2.getType());
                        }
                    } else {
                        InterfaceC761990To2 interfaceC761990To2 = (InterfaceC761990To2) this.i.getValue(this, r[7]);
                        if (interfaceC761990To2 != null) {
                            interfaceC761990To2.zZ0();
                        }
                    }
                } else {
                    InterfaceC761450TnA interfaceC761450TnA = (InterfaceC761450TnA) this.h.getValue(this, r[6]);
                    if (interfaceC761450TnA != null) {
                        interfaceC761450TnA.zy();
                    }
                }
            } else {
                InterfaceC1374430llG interfaceC1374430llG = (InterfaceC1374430llG) this.g.getValue(this, r[5]);
                if (interfaceC1374430llG != null) {
                    interfaceC1374430llG.dz(false);
                }
            }
        }
    }

    public final void x0(int i, InterfaceC741680SwN interfaceC741680SwN) {
        Object next;
        Object next2;
        InterfaceC732090Sgu interfaceC732090SguPrevious;
        LiveData<Boolean> liveDataLIZLLL;
        Iterator<T> it = interfaceC741680SwN.getEditor().LJIIJ().LLJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC732090Sgu) next).getResourceInfo().getSecond().intValue() == 3) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) next;
        Iterator<T> it2 = interfaceC741680SwN.getEditor().LJIIJ().LLJ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (((InterfaceC732090Sgu) next2).getResourceInfo().getSecond().intValue() == 1) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) next2;
        List<InterfaceC732090Sgu> listLLJ = interfaceC741680SwN.getEditor().LJIIJ().LLJ();
        ListIterator<InterfaceC732090Sgu> listIterator = listLLJ.listIterator(listLLJ.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                interfaceC732090SguPrevious = listIterator.previous();
                if (interfaceC732090SguPrevious.getResourceInfo().getSecond().intValue() == 3) {
                    break;
                }
            } else {
                interfaceC732090SguPrevious = null;
                break;
            }
        }
        InterfaceC732090Sgu interfaceC732090Sgu3 = interfaceC732090SguPrevious;
        if (interfaceC732090Sgu2 != null && interfaceC732090Sgu != null && interfaceC732090Sgu3 != null) {
            InterfaceC717540RyX interfaceC717540RyX = this.f13412m;
            if (interfaceC717540RyX != null && (liveDataLIZLLL = interfaceC717540RyX.LIZLLL()) != null && Intrinsics.areEqual(liveDataLIZLLL.getValue(), Boolean.TRUE)) {
                PackEditor.LIZ(interfaceC741680SwN.getEditor());
                NLELivePhotoType nLELivePhotoType = NLELivePhotoType.LIVE_UNKOWN;
                interfaceC732090Sgu.LJJIII(nLELivePhotoType, null);
                interfaceC732090Sgu2.LJJIII(nLELivePhotoType, null);
                interfaceC732090Sgu3.LJJIII(nLELivePhotoType, null);
                interfaceC741680SwN.getEditor().LIZIZ();
                return;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        PackEditor.LIZ(interfaceC741680SwN.getEditor());
                        interfaceC732090Sgu.setEnable(false);
                        interfaceC732090Sgu2.setEnable(true);
                        interfaceC732090Sgu3.setEnable(false);
                        NLELivePhotoType nLELivePhotoType2 = NLELivePhotoType.LIVE_UNKOWN;
                        interfaceC732090Sgu.LJJIII(nLELivePhotoType2, null);
                        interfaceC732090Sgu2.LJJIII(nLELivePhotoType2, null);
                        interfaceC732090Sgu3.LJJIII(nLELivePhotoType2, null);
                        interfaceC741680SwN.getEditor().LIZIZ();
                    }
                } else {
                    PackEditor.LIZ(interfaceC741680SwN.getEditor());
                    if (CreationReviewerExtKt.j(getCreationData())) {
                        interfaceC732090Sgu.setEnable(true);
                        interfaceC732090Sgu2.setEnable(false);
                        interfaceC732090Sgu3.setEnable(true);
                    } else {
                        interfaceC732090Sgu.setEnable(true);
                        interfaceC732090Sgu2.setEnable(false);
                        interfaceC732090Sgu3.setEnable(false);
                    }
                    NLELivePhotoType nLELivePhotoType3 = NLELivePhotoType.LIVE_UNKOWN;
                    interfaceC732090Sgu.LJJIII(nLELivePhotoType3, null);
                    interfaceC732090Sgu2.LJJIII(nLELivePhotoType3, null);
                    interfaceC732090Sgu3.LJJIII(nLELivePhotoType3, null);
                    interfaceC741680SwN.getEditor().LIZIZ();
                }
            } else {
                PackEditor.LIZ(interfaceC741680SwN.getEditor());
                if (CreationReviewerExtKt.j(getCreationData())) {
                    interfaceC732090Sgu.setEnable(true);
                    interfaceC732090Sgu2.setEnable(false);
                    interfaceC732090Sgu3.setEnable(false);
                    NLELivePhotoType nLELivePhotoType4 = NLELivePhotoType.LIVE_UNKOWN;
                    interfaceC732090Sgu.LJJIII(nLELivePhotoType4, null);
                    interfaceC732090Sgu2.LJJIII(nLELivePhotoType4, null);
                    interfaceC732090Sgu3.LJJIII(nLELivePhotoType4, null);
                } else {
                    interfaceC732090Sgu.setEnable(true);
                    interfaceC732090Sgu2.setEnable(true);
                    interfaceC732090Sgu3.setEnable(false);
                    NLELivePhotoType nLELivePhotoType5 = NLELivePhotoType.LIVE_VIDEO;
                    interfaceC732090Sgu.LJJIII(nLELivePhotoType5, null);
                    interfaceC732090Sgu2.LJJIII(NLELivePhotoType.LIVE_IMAGE, null);
                    interfaceC732090Sgu3.LJJIII(nLELivePhotoType5, null);
                }
                interfaceC741680SwN.getEditor().LIZIZ();
            }
            INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = interfaceC741680SwN.getEditor().LJIIJ();
            C760190Tl8 c760190Tl8 = LivePhotoRuntimeMode.Companion;
            Integer numValueOf = Integer.valueOf(i);
            c760190Tl8.getClass();
            iNLEMainTrackEditorRuntimeLJIIJ.LLF(C760190Tl8.LIZ(numValueOf));
            interfaceC741680SwN.getEditor().LJIIJ().LLFZ(i, PreviewFrameConfig.TaskFrom.NEW_LIVE_PHOTO);
        }
    }
}
