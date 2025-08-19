package com.ss.android.ugc.aweme.tools.infini.renderinfo;

import X.AbstractC760810Tm8;
import X.C0SR7;
import X.C0SR8;
import X.C2268221DjV;
import X.C2276561Dwx;
import X.C429210GlY;
import X.C513010JxQ;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C754690TcG;
import X.C760620Tlp;
import X.C760780Tm5;
import X.C761400Tn5;
import X.C762440Tol;
import X.C762450Tom;
import X.C766880Tvv;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC735540SmT;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC760820Tm9;
import Y.AObjectS287S0100000_17;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.VideoQualityScoreEnable;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IVideoQualityReportService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ReplaceClipOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ReplaceClipsOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.ResourceReplaceOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.TrackOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.factory.RefactorImageQualityEventAB;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniRenderInfoComponent extends LogicComponent<InterfaceC760820Tm9> implements InterfaceC760820Tm9, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final C760620Tlp j;
    public static final /* synthetic */ KProperty<Object>[] k;
    public static final List<Function2<String, String, Boolean>> l;

    /* renamed from: m, reason: collision with root package name */
    public static final List<String> f13455m;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final HashMap<String, InterfaceC735540SmT> g;
    public final List<AbstractC760810Tm8> h;
    public final String i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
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

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, k[4]);
    }

    public final InterfaceC730710Seg t0() {
        return (InterfaceC730710Seg) this.b.getValue(this, k[0]);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, k[2]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C754690TcG.LIZIZ(AFLambdaS316S0000000_18.get$arr$(657));
        C2268221DjV.LIZ().LJLIIL().LJFF();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Tlp] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniRenderInfoComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniRenderInfoComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniRenderInfoComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniRenderInfoComponent.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniRenderInfoComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        j = new Object() { // from class: X.0Tlp
        };
        ArrayList arrayList = new ArrayList();
        arrayList.add(AFLambdaS431S0000000_18.get$arr$(14));
        arrayList.add(AFLambdaS431S0000000_18.get$arr$(15));
        arrayList.add(AFLambdaS431S0000000_18.get$arr$(16));
        arrayList.add(AFLambdaS431S0000000_18.get$arr$(17));
        arrayList.add(AFLambdaS431S0000000_18.get$arr$(18));
        arrayList.add(AFLambdaS425S0000000_12.get$arr$(36));
        l = arrayList;
        f13455m = CollectionsKt__CollectionsKt.arrayListOf("PixelImageTemplateStrategy", "NoteStructUpdateStrategy");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0SR8, X.0Tvv] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC741680SwN interfaceC741680SwN;
        PackEditorRuntime editor;
        C0SR7 c0sr7LJIILL;
        super.onCreate();
        C761400Tn5.LIZ.observe(this, new AObjectS287S0100000_17(this, 124));
        if (!RefactorImageQualityEventAB.LIZ()) {
            C754690TcG.LIZIZ(new ALambdaS849S0100000_18(this, 749));
        }
        if (!RefactorImageQualityEventAB.LIZ()) {
            C754690TcG.LIZIZ(new ALambdaS849S0100000_18(this, 750));
        }
        if (VideoQualityScoreEnable.LIZ()) {
            u0().Yh().observe(this, new C513010JxQ(new ALambdaS902S0100000_18(this, 742)));
        }
        if (RefactorImageQualityEventAB.LIZ()) {
            ?? r3 = new C0SR8() { // from class: X.0Tvv
                @Override // X.C0SR8
                public final void LIZ(PackEditor editor2, INLEEditor subEditor, BaseOperation operation) {
                    Intrinsics.checkNotNullParameter(editor2, "editor");
                    Intrinsics.checkNotNullParameter(subEditor, "subEditor");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                }

                @Override // X.C0SR8
                public final void LIZIZ(PackEditor editor2, INLEEditor subEditor, BaseOperation operation) {
                    NLETrack next;
                    NLETrackSlot next2;
                    NLESegmentVideo nLESegmentVideoLIZ;
                    boolean z;
                    NLETrack next3;
                    NLESegmentVideo nLESegmentVideoLIZ2;
                    NLEResourceAV aVFile;
                    String strLJ;
                    boolean z2;
                    List<String> list;
                    NLETrack next4;
                    NLEResourceAV aVFile2;
                    String strLJ2;
                    boolean z3;
                    Intrinsics.checkNotNullParameter(editor2, "editor");
                    Intrinsics.checkNotNullParameter(subEditor, "subEditor");
                    Intrinsics.checkNotNullParameter(operation, "operation");
                    this.LIZ.getClass();
                    if (operation instanceof ReplaceClipOperation) {
                        ArrayList<NLETrack> arrayListLJJLIIIJL = editor2.LIZ.LJIIIZ().LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next4 = it.next();
                                NLETrack nLETrack = next4;
                                Intrinsics.checkNotNull(nLETrack);
                                if (C766980Tw5.LIZ(nLETrack, ((TrackOperation) operation).LIZLLL)) {
                                    break;
                                }
                            } else {
                                next4 = null;
                                break;
                            }
                        }
                        NLETrack nLETrack2 = next4;
                        if (nLETrack2 != null) {
                            ReplaceClipOperation replaceClipOperation = (ReplaceClipOperation) operation;
                            NLESegmentVideo nLESegmentVideoLIZ3 = C712020Rpd.LIZ(nLETrack2.LJJLIIJ().get(replaceClipOperation.LJFF));
                            if (nLESegmentVideoLIZ3 != null && (aVFile2 = nLESegmentVideoLIZ3.getAVFile()) != null && (strLJ2 = aVFile2.LJ()) != null) {
                                String originalPath = replaceClipOperation.LJ.getOriginalPath();
                                String resourcePath = replaceClipOperation.LJ.getResourcePath();
                                int resourceWidth = replaceClipOperation.LJ.getResourceWidth();
                                int resourceHeight = replaceClipOperation.LJ.getResourceHeight();
                                if (replaceClipOperation.LJ.getResourceType() == 1) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideVideoQualityReportService().reportNLEReplacePath(strLJ2, originalPath, new RenderChangeFrom(replaceClipOperation.LJI, RenderOp.REPLACE_TRACK), resourcePath, resourceWidth, resourceHeight, z3);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (operation instanceof ReplaceClipsOperation) {
                        ArrayList<NLETrack> arrayListLJJLIIIJL2 = editor2.LIZ.LJIIIZ().LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                        Iterator<NLETrack> it2 = arrayListLJJLIIIJL2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next3 = it2.next();
                                NLETrack nLETrack3 = next3;
                                Intrinsics.checkNotNull(nLETrack3);
                                if (C766980Tw5.LIZ(nLETrack3, ((TrackOperation) operation).LIZLLL)) {
                                    break;
                                }
                            } else {
                                next3 = null;
                                break;
                            }
                        }
                        NLETrack nLETrack4 = next3;
                        if (nLETrack4 == null) {
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack4.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                        Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                        while (it3.hasNext()) {
                            NLETrackSlot next5 = it3.next();
                            if (next5 != null && (list = ((ReplaceClipsOperation) operation).LJI) != null && list.contains(next5.getUUID())) {
                                arrayList.add(next5);
                            }
                        }
                        ReplaceClipsOperation replaceClipsOperation = (ReplaceClipsOperation) operation;
                        int i = 0;
                        for (Object obj : replaceClipsOperation.LJFF) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            CanvasClip canvasClip = (CanvasClip) obj;
                            NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
                            if (nLETrackSlot != null && (nLESegmentVideoLIZ2 = C712020Rpd.LIZ(nLETrackSlot)) != null && (aVFile = nLESegmentVideoLIZ2.getAVFile()) != null && (strLJ = aVFile.LJ()) != null) {
                                String originalPath2 = canvasClip.getOriginalPath();
                                String resourcePath2 = canvasClip.getResourcePath();
                                int resourceWidth2 = canvasClip.getResourceWidth();
                                int resourceHeight2 = canvasClip.getResourceHeight();
                                if (canvasClip.getResourceType() == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideVideoQualityReportService().reportNLEReplacePath(strLJ, originalPath2, new RenderChangeFrom(replaceClipsOperation.LJII, RenderOp.REPLACE_TRACK), resourcePath2, resourceWidth2, resourceHeight2, z2);
                            }
                            i = i2;
                        }
                        nLETrack4.LJLJJI();
                        return;
                    }
                    if (!(operation instanceof ResourceReplaceOperation)) {
                        return;
                    }
                    ArrayList<NLETrack> arrayListLJJLIIIJL3 = editor2.LIZ.LJIIIZ().LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
                    Iterator<NLETrack> it4 = arrayListLJJLIIIJL3.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            NLETrack nLETrack5 = next;
                            Intrinsics.checkNotNull(nLETrack5);
                            if (C766980Tw5.LIZ(nLETrack5, ((TrackOperation) operation).LIZLLL)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLETrack nLETrack6 = next;
                    if (nLETrack6 == null) {
                        return;
                    }
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLETrack6.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                    Iterator<NLETrackSlot> it5 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next2 = it5.next();
                            if (Intrinsics.areEqual(next2.getUUID(), ((ResourceReplaceOperation) operation).LJ.getUuid())) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    NLETrackSlot nLETrackSlot2 = next2;
                    if (nLETrackSlot2 == null || (nLESegmentVideoLIZ = C712020Rpd.LIZ(nLETrackSlot2)) == null) {
                        return;
                    }
                    String strLJ3 = nLESegmentVideoLIZ.getAVFile().LJ();
                    ResourceReplaceOperation resourceReplaceOperation = (ResourceReplaceOperation) operation;
                    String originalPath3 = resourceReplaceOperation.LJ.getOriginalPath();
                    String resourcePath3 = resourceReplaceOperation.LJ.getResourcePath();
                    int resourceWidth3 = resourceReplaceOperation.LJ.getResourceWidth();
                    int resourceHeight3 = resourceReplaceOperation.LJ.getResourceHeight();
                    if (resourceReplaceOperation.LJ.getResourceType() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    RenderChangeFrom renderChangeFrom = new RenderChangeFrom(resourceReplaceOperation.LJFF, RenderOp.REPLACE_MATERIAL);
                    IVideoQualityReportService iVideoQualityReportServiceProvideVideoQualityReportService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideVideoQualityReportService();
                    Intrinsics.checkNotNull(strLJ3);
                    iVideoQualityReportServiceProvideVideoQualityReportService.reportNLEReplacePath(strLJ3, originalPath3, renderChangeFrom, resourcePath3, resourceWidth3, resourceHeight3, z);
                }
            };
            C429210GlY value = u0().Ec().getValue();
            if (value != null && (interfaceC741680SwN = value.LIZ) != null && (editor = interfaceC741680SwN.getEditor()) != null && (c0sr7LJIILL = editor.LJIILL()) != 0) {
                c0sr7LJIILL.LIZ(r3);
            }
            u0().Ec().observe(this, new C513010JxQ(new ALambdaS490S0200000_17(this, (C766880Tvv) r3, 368)));
        }
    }

    public final InterfaceC741680SwN s0(String str) {
        String uuid;
        List<InterfaceC741680SwN> listLJJIJLIJ = u0().Ae().LJJIJLIJ();
        Object obj = null;
        if (listLJJIJLIJ.isEmpty()) {
            return null;
        }
        Iterator<T> it = listLJJIJLIJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            NLEModel nLEModelLJJIFFI = ((InterfaceC741680SwN) next).LJJIFFI();
            if (nLEModelLJJIFFI != null) {
                uuid = nLEModelLJJIFFI.getUUID();
            } else {
                uuid = null;
            }
            if (Intrinsics.areEqual(uuid, str)) {
                obj = next;
                break;
            }
        }
        return (InterfaceC741680SwN) obj;
    }

    public InfiniRenderInfoComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.c = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniScenario.class);
        this.f = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.g = new HashMap<>();
        this.h = new ArrayList();
        this.i = "InfiniRenderInfoComponent";
    }

    public final void x0(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        InterfaceC756950Tfu infProject = u0().Ae();
        for (InterfaceC741680SwN interfaceC741680SwN : u0().Ae().LJJIJLIJ()) {
            if (Intrinsics.areEqual(interfaceC741680SwN.getData().getUuid(), packUuid) && this.e.getValue(this, k[3]) == InfiniScenario.EDIT_COMMON) {
                ALambdaS491S0200000_18 aLambdaS491S0200000_18 = new ALambdaS491S0200000_18(this, interfaceC741680SwN, 247);
                Intrinsics.checkNotNullParameter(infProject, "infProject");
                if (CreationReviewerExtKt.LLLZ(infProject.getCreationData())) {
                    Pair pairLIZJ = C2276561Dwx.LIZJ(true);
                    if (!Intrinsics.areEqual(interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo().getStyle(), "NoteStructUpdateStrategy") && !Intrinsics.areEqual(interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo().getStyle(), "PixelImageTemplateStrategy") && !Intrinsics.areEqual(interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo().getStyle(), "IMAGE_PIXEL_TEMPLATE") && !InfiniPackDataReviewerExtKt.LJJIJL(interfaceC741680SwN.getData()) && !InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwN.getData())) {
                        aLambdaS491S0200000_18.invoke("NoteStructUpdateStrategy");
                        PreviewRenderInfo previewInfo = interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo();
                        C760780Tm5.LIZ(interfaceC741680SwN, TuplesKt.to(Integer.valueOf(previewInfo.getOriginWidthOnSurface()), Integer.valueOf(previewInfo.getOriginalHeightOnSurface())), pairLIZJ, new C762450Tom(), "InfiniNoteStructRenderInfoUpdater.adapterCommonEditPageRenderInfo");
                    }
                } else if (Intrinsics.areEqual(interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo().getStyle(), "NoteStructUpdateStrategy")) {
                    Pair pairLIZJ2 = C2276561Dwx.LIZJ(false);
                    aLambdaS491S0200000_18.invoke("WYSIWYGRenderInfoStrategy");
                    C760780Tm5.LIZ(interfaceC741680SwN, TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getRotatedHeight())), pairLIZJ2, new C762440Tol(), "InfiniNoteStructRenderInfoUpdater.adapterCommonEditPageRenderInfo");
                }
            }
        }
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            AbstractC760810Tm8 abstractC760810Tm8 = (AbstractC760810Tm8) it.next();
            if (System.currentTimeMillis() - abstractC760810Tm8.LIZ >= 1000) {
                abstractC760810Tm8.LIZ();
                it.remove();
            }
        }
    }
}
