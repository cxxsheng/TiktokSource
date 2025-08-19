package com.ss.android.ugc.aweme.tools.infini.xbiz;

import X.C0GLT;
import X.C0GNE;
import X.C0GOD;
import X.C0S9K;
import X.C0SH7;
import X.C0SR7;
import X.C0SR8;
import X.C0T8N;
import X.C0T8O;
import X.C0TQG;
import X.C0U8H;
import X.C0UC9;
import X.C192178100f;
import X.C2268221DjV;
import X.C429210GlY;
import X.C500380Jd3;
import X.C513190Jxi;
import X.C567970M9g;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C705340Rer;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC418310GLq;
import X.InterfaceC680210QfQ;
import X.InterfaceC731710SgI;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import Y.AObjectS288S0100000_18;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.RefreshTrackPlayTimeOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.template.TemplateBindOperation;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.utils.FunExtKt;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS147S1200000_18;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes11.dex */
public final class CreationXBizEditComponent extends LogicComponent<C0T8O> implements C0T8O, InterfaceC680210QfQ, CoroutineScope, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final CompletableJob b;
    public final String c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C705340Rer<CutSameEditData> k;
    public final C705340Rer<ArrayList<String>> l;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap<String, Integer> f13606m;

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
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.b);
    }

    public final CreationData getCreationData() {
        return s0().getCreationData();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        super.onDestroy();
    }

    public final InterfaceC756950Tfu s0() {
        return (InterfaceC756950Tfu) this.d.getValue(this, n[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
        final CreationData creationData = s0().getCreationData();
        creationXBizServiceImpl.LIZIZ(new XBizEvent.CoreEvent(creationData) { // from class: X.1AOP
            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(creationData, "creation");
                String creationId = creationData.getEditContextModel().getCreationId();
                super(creationId == null ? "none" : creationId, creationData, XBizEvent.CoreEvent.FromPage.EDIT_PAGE);
            }
        });
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS849S0100000_18(this, 877));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS849S0100000_18(this, 878));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CreationXBizEditComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CreationXBizEditComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CreationXBizEditComponent.class, "cutSameEditApi", "getCutSameEditApi()Lcom/ss/android/ugc/aweme/tools/infini/cutsame/InfiniCutSameEditApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CreationXBizEditComponent.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CreationXBizEditComponent.class, "exitStateDialogApi", "getExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CreationXBizEditComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CreationXBizEditComponent.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(CreationXBizEditComponent.class, "infiniHDPhotoApi", "getInfiniHDPhotoApi()Lcom/ss/android/ugc/aweme/tools/infini/photo/InfiniHDPhotoApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(CreationXBizEditComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0SR8, com.ss.android.ugc.aweme.tools.infini.xbiz.CreationXBizEditComponent$watchNewEvents$packOperationListener$1] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String templateId;
        ArrayList arrayListLIZ;
        C694510R5y c694510R5yDj;
        MutableLiveData mutableLiveDataFw0;
        C694510R5y c694510R5yMQ;
        MutableLiveData mutableLiveDataDg0;
        LiveData<InterfaceC741680SwN> liveDataKg;
        InterfaceC741680SwN interfaceC741680SwN;
        PackEditorRuntime editor;
        C0SR7 c0sr7LJIILL;
        super.onCreate();
        ?? r4 = new C0SR8() { // from class: com.ss.android.ugc.aweme.tools.infini.xbiz.CreationXBizEditComponent$watchNewEvents$packOperationListener$1
            @Override // X.C0SR8
            public final void LIZIZ(PackEditor editor2, INLEEditor subEditor, BaseOperation operation) {
                Intrinsics.checkNotNullParameter(editor2, "editor");
                Intrinsics.checkNotNullParameter(subEditor, "subEditor");
                Intrinsics.checkNotNullParameter(operation, "operation");
            }

            @Override // X.C0SR8
            public final void LIZ(PackEditor editor2, INLEEditor subEditor, BaseOperation operation) {
                String uuid;
                InfiniPackData data;
                Intrinsics.checkNotNullParameter(editor2, "editor");
                Intrinsics.checkNotNullParameter(subEditor, "subEditor");
                Intrinsics.checkNotNullParameter(operation, "operation");
                C0TQG.LJIIZILJ(this.LIZ.c, new ALambdaS848S0100000_17(operation, 856));
                CreationXBizEditComponent creationXBizEditComponent = this.LIZ;
                creationXBizEditComponent.getClass();
                if (operation instanceof TemplateBindOperation) {
                    String str = ((TemplateBindOperation) operation).LJ.LIZ;
                    if (!Intrinsics.areEqual(str, PixTemplateApi.TemplateScene.VIDEO_SLIDE_BAR.getUniqueName()) && !Intrinsics.areEqual(str, PixTemplateApi.TemplateScene.VIDEO_ALBUM_AUTO_FILM.getUniqueName()) && !Intrinsics.areEqual(str, PixTemplateApi.TemplateScene.VIDEO_MULTI_PHOTO.getUniqueName()) && !Intrinsics.areEqual(str, PixTemplateApi.TemplateScene.VIDEO_MULTI_VIDEO.getUniqueName())) {
                        if (Intrinsics.areEqual(str, PixTemplateApi.TemplateScene.PHOTO_NOTE_EDIT.getUniqueName())) {
                            C2268221DjV.LIZ().LJIJ();
                            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS292S0300000_18(creationXBizEditComponent, operation, editor2, 68));
                            return;
                        } else {
                            if (!Intrinsics.areEqual(str, PixTemplateApi.TemplateScene.DEPRECATED.getUniqueName())) {
                                return;
                            }
                            C2268221DjV.LIZ().LJIJ();
                            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS292S0300000_18(creationXBizEditComponent, operation, editor2, 69));
                            return;
                        }
                    }
                    C2268221DjV.LIZ().LJIJ();
                    CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS543S0200000_18(creationXBizEditComponent, operation, 92));
                    return;
                }
                if (!(operation instanceof RefreshTrackPlayTimeOperation)) {
                    return;
                }
                InterfaceC741680SwN interfaceC741680SwNT0 = creationXBizEditComponent.t0(editor2);
                if (interfaceC741680SwNT0 == null || (data = interfaceC741680SwNT0.getData()) == null || (uuid = data.getUuid()) == null) {
                    uuid = "error";
                }
                RefreshTrackPlayTimeOperation refreshTrackPlayTimeOperation = (RefreshTrackPlayTimeOperation) operation;
                int i = refreshTrackPlayTimeOperation.LIZLLL;
                Integer num = creationXBizEditComponent.f13606m.get(uuid);
                if (num != null && i == num.intValue()) {
                    return;
                }
                creationXBizEditComponent.f13606m.put(uuid, Integer.valueOf(refreshTrackPlayTimeOperation.LIZLLL));
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS147S1200000_18(creationXBizEditComponent, uuid, operation, 8));
            }
        };
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = n;
        C429210GlY value = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[1])).Ec().getValue();
        if (value != null && (interfaceC741680SwN = value.LIZ) != null && (editor = interfaceC741680SwN.getEditor()) != null && (c0sr7LJIILL = editor.LJIILL()) != 0) {
            c0sr7LJIILL.LIZ(r4);
        }
        ((InfiniWindowsPreviewApi) this.e.getValue(this, kPropertyArr[1])).Ec().observe(this, new C513190Jxi(new ALambdaS491S0200000_18(this, (CreationXBizEditComponent$watchNewEvents$packOperationListener$1) r4, 267)));
        C0GNE c0gne = (C0GNE) this.h.getValue(this, kPropertyArr[6]);
        if (c0gne != null && (liveDataKg = c0gne.Kg()) != null) {
            liveDataKg.observe(this, new C513190Jxi(new ALambdaS902S0100000_18(this, 906)));
        }
        C0SH7 c0sh7 = (C0SH7) this.j.getValue(this, kPropertyArr[8]);
        if (c0sh7 != null && (mutableLiveDataDg0 = c0sh7.dg0()) != null) {
            mutableLiveDataDg0.observe(this, new C513190Jxi(new ALambdaS902S0100000_18(this, 907)));
        }
        C0GOD c0god = (C0GOD) this.f.getValue(this, kPropertyArr[4]);
        if (c0god != null && (c694510R5yMQ = c0god.MQ()) != null) {
            c694510R5yMQ.observe(this, new AObjectS288S0100000_18(this, 211));
        }
        InfiniNextApi infiniNextApi = (InfiniNextApi) this.g.getValue(this, kPropertyArr[5]);
        if (infiniNextApi != null && (mutableLiveDataFw0 = infiniNextApi.fw0()) != null) {
            mutableLiveDataFw0.observe(this, new C513190Jxi(new ALambdaS902S0100000_18(this, 908)));
        }
        C0T8N c0t8n = (C0T8N) this.i.getValue(this, kPropertyArr[7]);
        if (c0t8n != null && (c694510R5yDj = c0t8n.Dj()) != null) {
            c694510R5yDj.observe(this, new AObjectS288S0100000_18(this, 212));
        }
        if (this.a.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.a, EditSlideSlipBottomStickerApi.class, new ALambdaS902S0100000_18(this, 909));
        }
        if (this.a.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.a, C0U8H.class, new ALambdaS902S0100000_18(this, 910));
        }
        if (this.a.LIZLLL(C0GLT.class)) {
            whenReadyOrThrowInternal(this.a, C0GLT.class, new ALambdaS902S0100000_18(this, 911));
        }
        if (this.a.LIZLLL(InterfaceC418310GLq.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC418310GLq.class, new ALambdaS902S0100000_18(this, 912));
        }
        if (this.a.LIZLLL(C0UC9.class)) {
            whenReadyOrThrowInternal(this.a, C0UC9.class, new ALambdaS902S0100000_18(this, 913));
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (!s0().getCreationData().fromDraft()) {
                String propId = s0().getCreationData().getRecordPropModel().getPropId();
                if ((!StringsKt__StringsKt.isBlank(propId)) && propId != null) {
                    arrayList.add(propId);
                }
            }
            List<String> listLJJJJL = CreationReviewerExtKt.LJJJJL(s0().getCreationData());
            if ((!((ArrayList) listLJJJJL).isEmpty()) && listLJJJJL != null) {
                ArrayList arrayList2 = new ArrayList();
                for (String str : listLJJJJL) {
                    if (!StringsKt__StringsKt.isBlank(str)) {
                        arrayList2.add(str);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            if ((!arrayList.isEmpty()) && (arrayListLIZ = C567970M9g.LIZ(arrayList)) != null) {
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
                String creationId = s0().getCreationData().getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                creationXBizServiceImpl.LIZIZ(new XBizEvent.EditEffectEvent(creationId, arrayListLIZ, true));
            } else {
                arrayListLIZ = null;
            }
            Result.m1866constructorimpl(arrayListLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.xbi.cre36", "watchOldEvents", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CutSameEditData cutSameEditData = s0().getCreationData().getCutSameEditData();
        if ((cutSameEditData != null && (templateId = cutSameEditData.getCutSameMvId()) != null && (!StringsKt__StringsKt.isBlank(templateId))) || ((infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) s0().getCreationData().getEditorData().getPackData())) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (templateId = slideGenericTemplateModel.getTemplateId()) != null && (!StringsKt__StringsKt.isBlank(templateId)))) {
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl creationXBizServiceImpl2 = CreationXBizServiceImpl.LIZ;
            String creationId2 = s0().getCreationData().getEditContextModel().getCreationId();
            if (creationId2 == null) {
                creationId2 = C500380Jd3.LIZ();
            }
            creationXBizServiceImpl2.LIZIZ(new C192178100f(creationId2, true, CollectionsKt__CollectionsKt.arrayListOf(templateId)));
        }
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CreationXBizEditComponent$watchOldEvents$10(this, null), 2, null);
        C705340Rer<CutSameEditData> c705340Rer = this.k;
        if (c705340Rer != null) {
            c705340Rer.observe(this, new AObjectS288S0100000_18(this, 214));
        }
        C705340Rer<ArrayList<String>> c705340Rer2 = this.l;
        if (c705340Rer2 != null) {
            c705340Rer2.observe(this, new AObjectS288S0100000_18(this, 215));
        }
        C0TQG.LJIIZILJ(this.c, new ALambdaS849S0100000_18(this, 876));
    }

    public final InterfaceC741680SwN t0(PackEditor packEditor) {
        Object next;
        Iterator<T> it = s0().LJJIJLIJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((InterfaceC741680SwN) next).getEditor(), packEditor)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC741680SwN) next;
    }

    public final void u0(Effect effect) {
        String strLIZ;
        ArrayList arrayList;
        if (effect != null) {
            strLIZ = FunExtKt.LIZ(effect);
        } else {
            strLIZ = null;
        }
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
        String creationId = s0().getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            arrayList = CollectionsKt__CollectionsKt.arrayListOf(strLIZ);
        } else {
            arrayList = new ArrayList();
        }
        creationXBizServiceImpl.LIZIZ(new XBizEvent.EditEffectEvent(creationId, arrayList, false, XBizEvent.EditEffectEvent.FromType.AI));
    }

    public CreationXBizEditComponent(ObjectContainer diContainer) {
        C694510R5y c694510R5yBd0;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.c = "CreationXBizEditComponent";
        this.d = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680160QfL c680160QfLLIZIZ = C680170QfM.LIZIZ(diContainer, C0S9K.class);
        C680160QfL c680160QfLLIZIZ2 = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.g = C680170QfM.LIZIZ(diContainer, InfiniNextApi.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0T8N.class);
        this.j = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        KProperty<?>[] kPropertyArr = n;
        C0S9K c0s9k = (C0S9K) c680160QfLLIZIZ.getValue(this, kPropertyArr[2]);
        if (c0s9k != null) {
            c694510R5yBd0 = c0s9k.Bd0();
        } else {
            c694510R5yBd0 = null;
        }
        this.k = c694510R5yBd0;
        InterfaceC731710SgI interfaceC731710SgI = (InterfaceC731710SgI) c680160QfLLIZIZ2.getValue(this, kPropertyArr[3]);
        this.l = interfaceC731710SgI != null ? interfaceC731710SgI.ER0() : null;
        this.f13606m = new ConcurrentHashMap<>();
    }
}
