package com.ss.android.ugc.aweme.tools.infini.core.nle;

import X.C725320SQl;
import X.C764410Trw;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC764440Trz;
import X.InterfaceC767420Twn;
import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.mediapublic.nlesession.ExecutorType;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMultiEditorMediaSessionPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLESingleEditorMediaSessionPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.NLEDropFrameParams;
import com.ss.android.ugc.aweme.property.EnableNLEEffectSegment;
import com.ss.android.ugc.aweme.property.EnableVeEffectFusionOverNoteMode;
import com.ss.android.ugc.aweme.property.InfiniVeSingleInstanceAsyncRender;
import com.ss.android.ugc.aweme.property.NleEffectSegmentSwitch;
import com.ss.android.ugc.aweme.property.OptSingleInstanceQuickSwitchNleTaskManagement;
import com.ss.android.ugc.aweme.setting.edit.EditDropFrameParamsExp;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.project.EditKitProjectOptimized;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS4S0110100_9;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniMultiNLEHelper {
    public static boolean LJIILIIL;
    public final InfiniScenario LIZ;
    public final InterfaceC756950Tfu LIZIZ;
    public final String LIZJ;
    public final InterfaceC767420Twn LIZLLL;
    public final Function1<Integer, Unit> LJ;
    public final Function1<Integer, SurfaceView> LJFF;
    public final INLEMultiEditorMediaSession LJI;
    public final INLEMediaSessionDataSourceAdapter LJII;
    public final HashMap<InterfaceC741680SwN, C725320SQl> LJIIIIZZ;
    public final Map<InterfaceC741680SwN, InterfaceC764440Trz> LJIIIZ;
    public final Map<InterfaceC741680SwN, C764410Trw> LJIIJ;
    public long LJIIJJI;
    public String LJIIL;

    public final INLEPlayer LIZLLL() {
        return LJII(this.LJI.LJFF());
    }

    public final INLEMediaRuntime LJ() {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LJI.LJIIIZ(0);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJI();
        }
        return null;
    }

    public final boolean LIZJ() {
        if (EnableVeEffectFusionOverNoteMode.LIZ() && CreationReviewerExtKt.LLLZ(this.LIZIZ.getCreationData())) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        INLEMediaSettings iNLEMediaSettingsLJFF;
        INLEMediaSettings iNLEMediaSettingsLJFF2;
        this.LJI.LJIIJ(this.LJII);
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LJI.LJIIIZ(0);
        if (iNLEMediaSessionLJIIIZ != null && (iNLEMediaSettingsLJFF2 = iNLEMediaSessionLJIIIZ.LJFF()) != null) {
            iNLEMediaSettingsLJFF2.LJLJLLL(LIZIZ());
        }
        INLEMediaSession iNLEMediaSessionLJIIIZ2 = this.LJI.LJIIIZ(0);
        if (iNLEMediaSessionLJIIIZ2 != null && (iNLEMediaSettingsLJFF = iNLEMediaSessionLJIIIZ2.LJFF()) != null) {
            iNLEMediaSettingsLJFF.LJL(LIZJ());
        }
    }

    public final boolean LIZIZ() {
        if ((!EnableNLEEffectSegment.LIZ() && !this.LIZIZ.LJJIJIIJIL()) || !CreationReviewerExtKt.LLLZ(this.LIZIZ.getCreationData())) {
            if (!EnableNLEEffectSegment.LIZ() || this.LIZ != InfiniScenario.COVER_EDIT) {
                if (((Boolean) NleEffectSegmentSwitch.LIZ.getValue()).booleanValue() && !this.LIZIZ.LJJIJIIJIL() && !CreationReviewerExtKt.LLLZ(this.LIZIZ.getCreationData())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LJIIJ(InfiniMultiNLEHelper infiniMultiNLEHelper) {
        infiniMultiNLEHelper.LJI.LJII(true);
    }

    public final INLEPlayer LJII(int i) {
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LJI.LJIIIZ(i);
        if (iNLEMediaSessionLJIIIZ != null) {
            return iNLEMediaSessionLJIIIZ.LJIIIIZZ();
        }
        return null;
    }

    public final C764410Trw LJIIIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        return (C764410Trw) ((ConcurrentHashMap) this.LJIIJ).get(pack);
    }

    public final PackEditorRuntime LJFF(InterfaceC741680SwN pack) {
        NLEEditor nLEEditorLJJIIJ;
        Intrinsics.checkNotNullParameter(pack, "pack");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (EditKitProjectOptimized.LIZ()) {
            nLEEditorLJJIIJ = new NLEEditor();
            InfiniPack infiniPackLJIIL = pack.LJIIL();
            NLEModel nLEModel = null;
            if (infiniPackLJIIL != null) {
                NLEModel nLEModel2 = infiniPackLJIIL.LJ;
                if (nLEModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleModel");
                } else {
                    nLEModel = nLEModel2;
                }
            }
            nLEEditorLJJIIJ.LJIILLIIL(nLEModel);
        } else {
            nLEEditorLJJIIJ = pack.LJJIIJ();
        }
        boolean zLIZJ = nLEEditorLJJIIJ.LIZJ();
        PackEditorRuntime packEditorRuntime = new PackEditorRuntime(nLEEditorLJJIIJ, this.LJ, new ALambdaS543S0200000_18(this, pack, 44));
        packEditorRuntime.LJIJI();
        CreativeMonitorExperiment.LJII("editor_infini_nle_init_event", new ALambdaS4S0110100_9(nLEEditorLJJIIJ, zLIZJ, jCurrentTimeMillis, 0));
        return packEditorRuntime;
    }

    public final InterfaceC764440Trz LJI(InterfaceC741680SwN pack, Function0<? extends InterfaceC764440Trz> create) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(create, "create");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LJIIIZ;
        Object obj = concurrentHashMap.get(pack);
        if (obj == null) {
            obj = (InterfaceC764440Trz) create.invoke();
            concurrentHashMap.put(pack, obj);
        }
        return (InterfaceC764440Trz) obj;
    }

    public final C764410Trw LJIIIIZZ(InterfaceC741680SwN pack, Function0<? extends C764410Trw> create) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(create, "create");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LJIIJ;
        Object obj = concurrentHashMap.get(pack);
        if (obj == null) {
            obj = (C764410Trw) create.invoke();
            concurrentHashMap.put(pack, obj);
        }
        return (C764410Trw) obj;
    }

    public final void LJIIJJI(int i, int i2) {
        INLEMediaSettings iNLEMediaSettingsLJFF;
        INLEMediaSession iNLEMediaSessionLJIIIZ = this.LJI.LJIIIZ(i);
        if (iNLEMediaSessionLJIIIZ != null && (iNLEMediaSettingsLJFF = iNLEMediaSessionLJIIIZ.LJFF()) != null) {
            iNLEMediaSettingsLJFF.LJIJJLI(i2);
        }
    }

    public /* synthetic */ InfiniMultiNLEHelper(InterfaceC756950Tfu interfaceC756950Tfu, String str, InterfaceC767420Twn interfaceC767420Twn, Function1 function1, Function1 function12) {
        this(InfiniScenario.EDIT_COMMON, interfaceC756950Tfu, str, interfaceC767420Twn, function1, function12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Twm] */
    public InfiniMultiNLEHelper(InfiniScenario scenario, final InterfaceC756950Tfu infProject, final String rootDir, InterfaceC767420Twn multiEditorInfoListener, Function1<? super Integer, Unit> editorConsumer, Function1<? super Integer, ? extends SurfaceView> getSurface) {
        INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter;
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession;
        ExecutorType executorType;
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(infProject, "infProject");
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(multiEditorInfoListener, "multiEditorInfoListener");
        Intrinsics.checkNotNullParameter(editorConsumer, "editorConsumer");
        Intrinsics.checkNotNullParameter(getSurface, "getSurface");
        this.LIZ = scenario;
        this.LIZIZ = infProject;
        this.LIZJ = rootDir;
        this.LIZLLL = multiEditorInfoListener;
        this.LJ = editorConsumer;
        this.LJFF = getSurface;
        if (!LJIILIIL) {
            LJIILIIL = true;
            NLE.LIZ.LIZIZ(false);
            NLE.LJ((NLELoggerListener) InfiniNLELoggerKt.LIZ.getValue());
            NLE.LIZLLL(InfiniNLELoggerKt.LIZ());
        }
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = new ConcurrentHashMap();
        this.LJIIJ = new ConcurrentHashMap();
        if (infProject.LJIIIIZZ()) {
            iNLEMediaSessionDataSourceAdapter = new INLEMediaSessionDataSourceAdapter(infProject, rootDir) { // from class: X.0TwS
                public final InterfaceC756950Tfu LIZIZ;
                public final String LIZJ;

                @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter
                public final NLEMediaConfig LIZ() {
                    return C1114510f02.LIZ(this.LIZJ, false);
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter
                public final int LIZLLL() {
                    return this.LIZIZ.LJJIJLIJ().size();
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter
                public final NLEEditor LIZIZ(int i) {
                    InterfaceC741680SwN interfaceC741680SwN = this.LIZIZ.LJJIJLIJ().get(i);
                    C767430Two c767430Two = C767430Two.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getNLEEditor ");
                    sb.append(i);
                    sb.append(" : ");
                    sb.append(interfaceC741680SwN);
                    ToolsLogUtil.d(c767430Two, StringBuilderCache.release(sb));
                    return interfaceC741680SwN.getEditor().LIZ;
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter
                public final NLEModel LIZJ(int i) {
                    PackEditorRuntime editor;
                    NLEEditor nLEEditor;
                    InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ.LJJIJLIJ(), i);
                    C767430Two c767430Two = C767430Two.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getNLEModel ");
                    sb.append(i);
                    sb.append(" : ");
                    sb.append(interfaceC741680SwN);
                    ToolsLogUtil.d(c767430Two, StringBuilderCache.release(sb));
                    if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null && (nLEEditor = editor.LIZ) != null) {
                        return nLEEditor.LJIIIZ();
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(infProject, "mediaList");
                    Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                    this.LIZIZ = infProject;
                    this.LIZJ = rootDir;
                }
            };
        } else {
            iNLEMediaSessionDataSourceAdapter = new INLEMediaSessionDataSourceAdapter(infProject, rootDir) { // from class: X.0TwR
                public final InterfaceC756950Tfu LIZIZ;
                public final String LIZJ;

                @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter
                public final int LIZLLL() {
                    return this.LIZIZ.LJJIJLIJ().size();
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
                @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.bytedance.ies.nle.editor_jni.NLEMediaConfig LIZ() {
                    /*
                        r3 = this;
                        java.lang.String r2 = r3.LIZJ
                        X.0Tfu r0 = r3.LIZIZ
                        java.util.List r0 = r0.LJJIJLIJ()
                        java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                        X.0SwN r0 = (X.InterfaceC741680SwN) r0
                        if (r0 == 0) goto L22
                        com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
                        if (r0 == 0) goto L22
                        boolean r1 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJIL(r0)
                        r0 = 1
                        if (r1 != r0) goto L22
                    L1d:
                        com.bytedance.ies.nle.editor_jni.NLEMediaConfig r0 = X.C1114510f02.LIZ(r2, r0)
                        return r0
                    L22:
                        r0 = 0
                        goto L1d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C767200TwR.LIZ():com.bytedance.ies.nle.editor_jni.NLEMediaConfig");
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter
                public final NLEEditor LIZIZ(int i) {
                    InterfaceC741680SwN interfaceC741680SwN = this.LIZIZ.LJJIJLIJ().get(i);
                    C767430Two c767430Two = C767430Two.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getNLEEditor ");
                    sb.append(i);
                    sb.append(" : ");
                    sb.append(interfaceC741680SwN);
                    ToolsLogUtil.d(c767430Two, StringBuilderCache.release(sb));
                    return interfaceC741680SwN.getEditor().LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(infProject, "mediaList");
                    Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                    this.LIZIZ = infProject;
                    this.LIZJ = rootDir;
                }
            };
        }
        this.LJII = iNLEMediaSessionDataSourceAdapter;
        if (infProject.LJIIIIZZ()) {
            if (((Boolean) OptSingleInstanceQuickSwitchNleTaskManagement.LIZ.getValue()).booleanValue()) {
                executorType = ExecutorType.SINGLE_TASK_FIFO;
            } else {
                executorType = ExecutorType.DEFAULT;
            }
            NLESingleEditorMediaSessionPublic nLESingleEditorMediaSessionPublic = new NLESingleEditorMediaSessionPublic(executorType);
            nLESingleEditorMediaSessionPublic.LJIIJJI().LJII = ((Boolean) InfiniVeSingleInstanceAsyncRender.LIZ.getValue()).booleanValue();
            nLESingleEditorMediaSessionPublic.LJIIJJI().LJIIIIZZ = true;
            iNLEMultiEditorMediaSession = nLESingleEditorMediaSessionPublic;
        } else {
            NLEMultiEditorMediaSessionPublic nLEMultiEditorMediaSessionPublic = new NLEMultiEditorMediaSessionPublic();
            nLEMultiEditorMediaSessionPublic.LJIIL().LJIIIZ = true;
            iNLEMultiEditorMediaSession = nLEMultiEditorMediaSessionPublic;
        }
        this.LJI = iNLEMultiEditorMediaSession;
        iNLEMultiEditorMediaSession.LIZJ(new INLEMultiEditorInfoListener() { // from class: X.0Twm
            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
            public final void LIZ(int i, INLEPurePlayer player) {
                Intrinsics.checkNotNullParameter(player, "player");
                this.LIZ.LIZLLL.LIZ(i, player);
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
            public final void LIZJ(int i, INLEPurePlayer player) {
                Intrinsics.checkNotNullParameter(player, "player");
                this.LIZ.LIZLLL.LIZJ(i, player);
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
            public final void LIZLLL(int i, INLEPurePlayer player) {
                Intrinsics.checkNotNullParameter(player, "player");
                this.LIZ.LIZLLL.LIZLLL(i, player);
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
            public final void LJFF(int i, INLEPurePlayer player) {
                Intrinsics.checkNotNullParameter(player, "player");
                this.LIZ.LIZLLL.LJFF(i, player);
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
            public final void LJ(int i, INLEPurePlayer player) {
                INLEMediaSession iNLEMediaSessionLJIIIZ;
                INLEMediaSettings iNLEMediaSettingsLJFF;
                INLEMediaSettings iNLEMediaSettingsLJFF2;
                INLEMediaSettings iNLEMediaSettingsLJFF3;
                INLEMediaSettings iNLEMediaSettingsLJFF4;
                Intrinsics.checkNotNullParameter(player, "player");
                INLEMediaSession iNLEMediaSessionLJIIIZ2 = this.LIZ.LJI.LJIIIZ(i);
                if (iNLEMediaSessionLJIIIZ2 != null && (iNLEMediaSettingsLJFF4 = iNLEMediaSessionLJIIIZ2.LJFF()) != null) {
                    iNLEMediaSettingsLJFF4.LJJIIJZLJL();
                }
                INLEMediaSession iNLEMediaSessionLJIIIZ3 = this.LIZ.LJI.LJIIIZ(i);
                if (iNLEMediaSessionLJIIIZ3 != null && (iNLEMediaSettingsLJFF3 = iNLEMediaSessionLJIIIZ3.LJFF()) != null) {
                    iNLEMediaSettingsLJFF3.LJLJLLL(this.LIZ.LIZIZ());
                }
                INLEMediaSession iNLEMediaSessionLJIIIZ4 = this.LIZ.LJI.LJIIIZ(i);
                if (iNLEMediaSessionLJIIIZ4 != null && (iNLEMediaSettingsLJFF2 = iNLEMediaSessionLJIIIZ4.LJFF()) != null) {
                    iNLEMediaSettingsLJFF2.LJL(this.LIZ.LIZJ());
                }
                NLEDropFrameParams nLEDropFrameParams = (NLEDropFrameParams) EditDropFrameParamsExp.LIZIZ.getValue();
                if (nLEDropFrameParams.isSetParams() && (iNLEMediaSessionLJIIIZ = this.LIZ.LJI.LJIIIZ(i)) != null && (iNLEMediaSettingsLJFF = iNLEMediaSessionLJIIIZ.LJFF()) != null) {
                    iNLEMediaSettingsLJFF.LJLLL(nLEDropFrameParams.getMaxDropCount(), nLEDropFrameParams.getDelayTime());
                }
                this.LIZ.LIZLLL.LJ(i, player);
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEMultiEditorInfoListener
            public final void LIZIZ(int i, INLEPurePlayer player, boolean z) {
                Intrinsics.checkNotNullParameter(player, "player");
                this.LIZ.LIZLLL.LIZIZ(i, player, z);
            }
        });
        this.LJIIL = "";
    }
}
