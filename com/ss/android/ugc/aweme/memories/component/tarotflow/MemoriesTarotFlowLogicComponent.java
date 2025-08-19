package com.ss.android.ugc.aweme.memories.component.tarotflow;

import X.AbstractC771330U7k;
import X.C0GNE;
import X.C0R66;
import X.C0REL;
import X.C0U6K;
import X.C0U6O;
import X.C1374230lkw;
import X.C1876270yog;
import X.C1876280yoh;
import X.C1878780ysj;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C722780SGr;
import X.C725650SRs;
import X.C733960Sjv;
import X.C734070Sk6;
import X.C736350Snm;
import X.C740270Su6;
import X.C740280Su7;
import X.C740290Su8;
import X.C740300Su9;
import X.C771040U6h;
import X.C771210U6y;
import X.C771220U6z;
import X.C771350U7m;
import X.C771420U7t;
import X.C771460U7x;
import X.InterfaceC1374890lm0;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC740260Su5;
import X.InterfaceC740310SuA;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.memories.component.tarotflow.MemoriesTarotFlowLogicComponent;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalAigc;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPacType;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DiffType;
import com.ss.android.ugc.aweme.tools.infini.core.audio.PlayMusicTypeNormal;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoTemplateId;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarot.TarotHelperKt;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup.MusicBeatTask;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup.MusicPrepareTask;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup.ResourceHandleTask;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup.ResourcePrepareTask;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarottaskgroup.TemplateApplyTask;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.pixelplastic.ApplyTemplateVeDiffInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class MemoriesTarotFlowLogicComponent extends LogicComponent<InterfaceC1374890lm0> implements InterfaceC1374890lm0, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final Lazy b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final List<C734070Sk6> i;
    public String j;
    public final List<AbstractC771330U7k> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS287S0100000_17 f11224m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "MemoriesTarotFlowLogicComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InterfaceC740260Su5 A0() {
        return (InterfaceC740260Su5) this.h.getValue(this, n[5]);
    }

    public final InterfaceC740310SuA x0() {
        return (InterfaceC740310SuA) this.f.getValue(this, n[3]);
    }

    public final InfiniWindowsPreviewApi z0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, n[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        z0().Ec().observe(this, this.f11224m);
        ((LinkedHashMap) C740300Su9.LIZ).clear();
    }

    @Override // X.InterfaceC1374890lm0
    public final String Z00() {
        Object next;
        CKGenericTemplateModel cKGenericTemplateModel;
        Iterator it = ((ArrayList) this.i).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C734070Sk6) next).LIZ, z0().r5().getData().getPackComposerId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = (C734070Sk6) next;
        if (c734070Sk6 == null || (cKGenericTemplateModel = c734070Sk6.LIZJ) == null) {
            return null;
        }
        return cKGenericTemplateModel.getTemplate_id();
    }

    public final void u0() {
        C694510R5y<TaskStatus> c694510R5yEO;
        TaskStatus taskStatus = new TaskStatus(0L, "", false, Status.PREPROCESS_SUCCESS, false, false, Float.valueOf(0.02f), ToolsTemplateLoadingIntervalAigc.LIZ(), true, null, false, false, false, true, 0);
        InterfaceC740260Su5 interfaceC740260Su5A0 = A0();
        if (interfaceC740260Su5A0 != null && (c694510R5yEO = interfaceC740260Su5A0.eO()) != null) {
            c694510R5yEO.LJI(taskStatus);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesTarotFlowLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesTarotFlowLogicComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesTarotFlowLogicComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MemoriesTarotFlowLogicComponent.class, "memoriesProcessApi", "getMemoriesProcessApi()Lcom/ss/android/ugc/aweme/memories/component/playcontrol/ui/MemoriesProcessApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MemoriesTarotFlowLogicComponent.class, "infiniMusicPreloadApi", "getInfiniMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MemoriesTarotFlowLogicComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC1374890lm0
    public final void af1() {
        Object next;
        C694510R5y<TaskStatus> c694510R5yEO;
        C694510R5y<TaskStatus> c694510R5yEO2;
        boolean zLIZJ = ToolThemeVideoSupportTemplate.LIZJ();
        Float fValueOf = Float.valueOf(0.02f);
        Object obj = null;
        if (zLIZJ) {
            Iterator it = ((ArrayList) this.i).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (Intrinsics.areEqual(((C734070Sk6) next2).LIZ, z0().r5().getData().getPackComposerId())) {
                    obj = next2;
                    break;
                }
            }
            C734070Sk6 c734070Sk6 = (C734070Sk6) obj;
            if (c734070Sk6 != null) {
                if (!c734070Sk6.LJ && c734070Sk6.LIZJ != null) {
                    InterfaceC740310SuA interfaceC740310SuAX0 = x0();
                    if (interfaceC740310SuAX0 != null) {
                        interfaceC740310SuAX0.qD0();
                    }
                    CKGenericTemplateModel cKGenericTemplateModel = c734070Sk6.LIZJ;
                    Intrinsics.checkNotNull(cKGenericTemplateModel);
                    List<? extends Asset> list = c734070Sk6.LJFF;
                    Intrinsics.checkNotNull(list);
                    t0(new C740270Su6(cKGenericTemplateModel, list));
                    return;
                }
                if (c734070Sk6.LIZJ == null) {
                    InterfaceC740310SuA interfaceC740310SuAX02 = x0();
                    if (interfaceC740310SuAX02 != null) {
                        interfaceC740310SuAX02.qD0();
                    }
                    z0().mj(C1374230lkw.LIZIZ);
                    TaskStatus taskStatus = new TaskStatus(0L, null, false, Status.PREPROCESS_START, false, false, fValueOf, ToolsTemplateLoadingIntervalAigc.LIZ(), true, null, false, false, false, true, c734070Sk6.LJI);
                    InterfaceC740260Su5 interfaceC740260Su5A0 = A0();
                    if (interfaceC740260Su5A0 == null || (c694510R5yEO2 = interfaceC740260Su5A0.eO()) == null) {
                        return;
                    }
                    c694510R5yEO2.LJI(taskStatus);
                    return;
                }
                z0().rW(C1374230lkw.LIZIZ);
                return;
            }
            return;
        }
        if (!ToolThemeVideoSupportTemplate.LIZIZ()) {
            return;
        }
        Iterator it2 = ((ArrayList) this.i).iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (Intrinsics.areEqual(((C734070Sk6) next).LIZ, z0().r5().getData().getPackComposerId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk62 = (C734070Sk6) next;
        int i = 0;
        if (c734070Sk62 != null) {
            if (!c734070Sk62.LJ && c734070Sk62.LIZLLL != null) {
                InterfaceC740310SuA interfaceC740310SuAX03 = x0();
                if (interfaceC740310SuAX03 != null) {
                    interfaceC740310SuAX03.qD0();
                }
                AVMusic aVMusic = c734070Sk62.LIZLLL;
                if (aVMusic == null) {
                    return;
                }
                B0(aVMusic);
                return;
            }
            if (c734070Sk62.LIZLLL != null) {
                return;
            }
        }
        InterfaceC740310SuA interfaceC740310SuAX04 = x0();
        if (interfaceC740310SuAX04 != null) {
            interfaceC740310SuAX04.qD0();
        }
        z0().mj(C1374230lkw.LIZIZ);
        Status status = Status.PREPROCESS_START;
        long jLIZ = ToolsTemplateLoadingIntervalAigc.LIZ();
        if (c734070Sk62 != null) {
            i = c734070Sk62.LJI;
        }
        TaskStatus taskStatus2 = new TaskStatus(0L, null, false, status, false, false, fValueOf, jLIZ, true, null, false, false, false, true, i);
        InterfaceC740260Su5 interfaceC740260Su5A02 = A0();
        if (interfaceC740260Su5A02 == null || (c694510R5yEO = interfaceC740260Su5A02.eO()) == null) {
            return;
        }
        c694510R5yEO.LJI(taskStatus2);
    }

    @Override // X.InterfaceC1374890lm0
    public final Boolean K00(String composerId) {
        Object next;
        Intrinsics.checkNotNullParameter(composerId, "composerId");
        Iterator it = ((ArrayList) this.i).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C734070Sk6) next).LIZ, composerId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (((C734070Sk6) next) == null) {
            return null;
        }
        return Boolean.valueOf(!r1.LJ);
    }

    @Override // X.InterfaceC1374890lm0
    public final List<CKGenericTemplateModel> L31(String uuid) {
        C734070Sk6 next;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Iterator<C734070Sk6> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = next;
        if (c734070Sk6 == null) {
            return null;
        }
        return c734070Sk6.LJII;
    }

    @Override // X.InterfaceC1374890lm0
    public final AVMusic TQ0(String uuid) {
        C734070Sk6 next;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Iterator<C734070Sk6> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = next;
        if (c734070Sk6 == null) {
            return null;
        }
        return c734070Sk6.LIZLLL;
    }

    @Override // X.InterfaceC1374890lm0
    public final CKGenericTemplateModel fx0(String uuid) {
        C734070Sk6 next;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Iterator<C734070Sk6> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = next;
        if (c734070Sk6 == null) {
            return null;
        }
        return c734070Sk6.LIZJ;
    }

    @Override // X.InterfaceC1374890lm0
    public final String sc0(String uuid) {
        C734070Sk6 next;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Iterator<C734070Sk6> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = next;
        if (c734070Sk6 == null) {
            return null;
        }
        return c734070Sk6.LJIIJJI;
    }

    @Override // X.InterfaceC1374890lm0
    public final List<ApplyTemplateVeDiffInfo> v21(String uuid) {
        C734070Sk6 next;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Iterator<C734070Sk6> it = this.i.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = next;
        if (c734070Sk6 == null) {
            return null;
        }
        return c734070Sk6.LJIIJ;
    }

    public MemoriesTarotFlowLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 133));
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC740310SuA.class);
        this.g = C680170QfM.LIZ(diContainer, InfiniMusicPreloadApi.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.i = new ArrayList();
        this.k = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 132));
        this.f11224m = new AObjectS287S0100000_17(this, 16);
    }

    @Override // X.InterfaceC1374890lm0
    public final List<String> A01(String uuid) {
        ArrayList arrayList;
        C734070Sk6 next;
        List<? extends Asset> list;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Iterator<C734070Sk6> it = this.i.iterator();
        while (true) {
            arrayList = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = next;
        if (c734070Sk6 != null && (list = c734070Sk6.LJFF) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((Asset) it2.next()).getLocalId());
            }
        }
        return arrayList;
    }

    public final void B0(AVMusic aVMusic) {
        Object next;
        InfiniAudioModel infiniAudioModel = new InfiniAudioModel();
        infiniAudioModel.setMusic(aVMusic, C722780SGr.LIZ, null);
        InfiniPackData data = z0().r5().getData();
        String uuid = data.getUuid();
        data.setPackType(InfiniPacType.MEMORIES_MUSIC_BEAT);
        InterfaceC725620SRp interfaceC725620SRp = (InterfaceC725620SRp) this.d.getValue(this, n[1]);
        if (interfaceC725620SRp != null) {
            interfaceC725620SRp.X3();
        }
        String packComposerId = data.getPackComposerId();
        Iterator it = ((ArrayList) this.i).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C734070Sk6) next).LIZ, packComposerId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = (C734070Sk6) next;
        if (c734070Sk6 != null) {
            c734070Sk6.LJ = true;
        }
        InterfaceC725620SRp interfaceC725620SRp2 = (InterfaceC725620SRp) this.d.getValue(this, n[1]);
        if (interfaceC725620SRp2 != null) {
            interfaceC725620SRp2.QB(new C725650SRs(PlayMusicTypeNormal.LIZ, infiniAudioModel.getMusicInfo(), true));
        }
        s0(uuid);
    }

    @Override // X.InterfaceC1374890lm0
    public final boolean US0(String uuid) {
        Object next;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Iterator it = ((ArrayList) this.i).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C734070Sk6) next).LIZIZ, uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = (C734070Sk6) next;
        if (!ToolThemeVideoSupportTemplate.LIZ() || !InfiniPackDataReviewerExtKt.LJJJJZI(z0().r5().getData()) || (c734070Sk6 != null && c734070Sk6.LJ && c734070Sk6.LJIIL)) {
            return true;
        }
        return false;
    }

    public final void s0(final String str) {
        Object next;
        Iterator it = ((ArrayList) this.i).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!Intrinsics.areEqual(((C734070Sk6) next).LIZIZ, str));
        final C734070Sk6 c734070Sk6 = (C734070Sk6) next;
        if (c734070Sk6 != null) {
            String str2 = c734070Sk6.LJIIIIZZ;
            String str3 = c734070Sk6.LJIIIZ;
            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                final TextTemplateStickerModel textTemplateStickerModel = new TextTemplateStickerModel(-1, UUID.randomUUID().toString(), 0.0f, 0.0f, 0.0f, 0.0f, "", "", "", new ArrayList(), new ArrayList(), 0, new ArrayList(), false, -1, "", null, 0, null, null, new ArrayList(), null, new String[0], null, false, null, null, null, null, null, null, false, false, 0, 0, new ArrayList(), "", 1.0f, 0L, 0, false, false, null, null, false, null, null, null, false, null, false, true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new TextContent(0, str2, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null));
                arrayList.add(new TextContent(1, str3, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null));
                textTemplateStickerModel.setTextList(arrayList);
                textTemplateStickerModel.setEffectID((String) ToolThemeVideoTemplateId.LIZIZ.getValue());
                float fLJIILJJIL = PastMemoryThemeVideoConfig.LIZ().LJIILJJIL();
                C736350Snm.LIZ.getClass();
                int iLJII = C736350Snm.LJII(null);
                if (iLJII <= 1) {
                    iLJII = AVScreenAdaptPresenter.LIZ.LIZ();
                }
                textTemplateStickerModel.setCenterY(((fLJIILJJIL * iLJII) + Math.abs(r3 - iLJII)) / AVScreenAdaptPresenter.LIZ.LIZ());
                textTemplateStickerModel.setOffsetY(C733960Sjv.LJFF(textTemplateStickerModel.getCenterY()));
                textTemplateStickerModel.setEndTime(PastMemoryThemeVideoConfig.LIZ().LJIIIZ());
                textTemplateStickerModel.setUiEndTime(PastMemoryThemeVideoConfig.LIZ().LJIIIZ());
                ((TextTemplateEffectHelper) this.b.getValue()).LJ(textTemplateStickerModel.getEffectID(), new ALambdaS490S0200000_17(this, c734070Sk6, 63), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.memories.component.tarotflow.MemoriesTarotFlowLogicComponent$addTextTemplate$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x00cc  */
                    @Override // kotlin.jvm.functions.Function4
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.effectmanager.effect.model.Effect r28, java.lang.String r29, java.util.List<java.lang.String> r30, java.util.List<java.lang.String> r31) {
                        /*
                            r27 = this;
                            r9 = r31
                            r8 = r30
                            r1 = r29
                            r3 = r28
                            com.ss.android.ugc.effectmanager.effect.model.Effect r3 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r3
                            java.lang.String r1 = (java.lang.String) r1
                            java.util.List r8 = (java.util.List) r8
                            java.util.List r9 = (java.util.List) r9
                            java.lang.String r0 = "effect"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            java.lang.String r0 = "dependString"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            java.lang.String r0 = "resId"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            java.lang.String r0 = "resPath"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                            r0 = r27
                            com.ss.android.ugc.aweme.memories.component.tarotflow.MemoriesTarotFlowLogicComponent r1 = r0.this$0
                            android.app.Activity r1 = X.C2274291DtI.LJ(r1)
                            boolean r1 = r1.isFinishing()
                            if (r1 != 0) goto Lfe
                            com.ss.android.ugc.aweme.memories.component.tarotflow.MemoriesTarotFlowLogicComponent r1 = r0.this$0
                            android.app.Activity r1 = X.C2274291DtI.LJ(r1)
                            boolean r1 = r1.isDestroyed()
                            if (r1 != 0) goto Lfe
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r2 = r3
                            com.ss.android.ugc.aweme.memories.component.tarotflow.MemoriesTarotFlowLogicComponent r1 = r0.this$0
                            kotlin.Lazy r1 = r1.l
                            java.lang.Object r1 = r1.getValue()
                            com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniStickerEditPageEventsDelegate r1 = (com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniStickerEditPageEventsDelegate) r1
                            if (r1 == 0) goto Lcc
                            X.0SiD r6 = r1.getEditor()
                            if (r6 == 0) goto Lcc
                            java.lang.String r7 = r3.getUnzipPath()
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            float r1 = r1.getOffsetX()
                            float r10 = X.C733960Sjv.LJIIIIZZ(r1)
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            float r1 = r1.getOffsetY()
                            float r11 = X.C733960Sjv.LJIIIZ(r1)
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            java.util.Map r12 = r1.getTextMap()
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            int r13 = r1.getLayer()
                            r14 = 0
                            java.lang.String r5 = r4
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            java.util.List r20 = r1.getStyle()
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            float r1 = r1.getScale()
                            java.lang.Float r21 = java.lang.Float.valueOf(r1)
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            float r1 = r1.getRotation()
                            java.lang.Float r22 = java.lang.Float.valueOf(r1)
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            java.lang.String r23 = r1.getEffectID()
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            java.lang.String r24 = r1.getTabId()
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            int r1 = r1.getStartTime()
                            long r3 = (long) r1
                            java.lang.Long r25 = java.lang.Long.valueOf(r3)
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            int r1 = r1.getEndTime()
                            if (r1 <= 0) goto L101
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            int r1 = r1.getEndTime()
                            long r3 = (long) r1
                            java.lang.Long r26 = java.lang.Long.valueOf(r3)
                        Lbd:
                            r15 = r14
                            r16 = r14
                            r17 = r14
                            r18 = r14
                            r19 = r5
                            java.lang.String r1 = r6.LJIJJ(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
                            if (r1 != 0) goto Lce
                        Lcc:
                            java.lang.String r1 = ""
                        Lce:
                            r2.setUuid(r1)
                            X.0Sk6 r2 = r5
                            com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r1 = r3
                            java.lang.String r1 = r1.getUuid()
                            r2.LJIIJJI = r1
                            X.0Sk6 r2 = r5
                            r1 = 1
                            r2.LJIIL = r1
                            com.ss.android.ugc.aweme.memories.component.tarotflow.MemoriesTarotFlowLogicComponent r1 = r0.this$0
                            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r1.z0()
                            X.0SwN r2 = r1.r5()
                            r1 = 0
                            r2.LIZ(r1)
                            com.ss.android.ugc.aweme.memories.component.tarotflow.MemoriesTarotFlowLogicComponent r1 = r0.this$0
                            r1.u0()
                            com.ss.android.ugc.aweme.memories.component.tarotflow.MemoriesTarotFlowLogicComponent r0 = r0.this$0
                            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r1 = r0.z0()
                            X.0lkw r0 = X.C1374230lkw.LIZIZ
                            r1.rW(r0)
                        Lfe:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L101:
                            r26 = 0
                            goto Lbd
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.component.tarotflow.MemoriesTarotFlowLogicComponent$addTextTemplate$2.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Sgr] */
    public final void t0(final C740270Su6 c740270Su6) {
        Object next;
        NLETrack next2;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        NLENode nLENode;
        Iterator it = ((ArrayList) this.i).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C734070Sk6) next).LIZ, z0().r5().getData().getPackComposerId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C734070Sk6 c734070Sk6 = (C734070Sk6) next;
        if (c734070Sk6 != null) {
            c734070Sk6.LJ = true;
        }
        final String uuid = z0().r5().getData().getUuid();
        int i = 0;
        for (Object obj : c740270Su6.LIZIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String localId = ((Asset) obj).getLocalId();
            ArrayList<NLETrack> arrayListLJJLIIIJL = z0().r5().getEditor().LIZ.LJIIIZ().LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2.LJJLIIIJ()) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            NLETrack nLETrack = next2;
            if (nLETrack != null && (arrayListLJJLIIJ = nLETrack.LJJLIIJ()) != null && (nLENode = (NLENode) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIJ, i)) != null) {
                if (localId == null) {
                    localId = "";
                }
                nLENode.setExtra("recommend_material_id", localId);
            }
            i = i2;
        }
        final ?? r0 = new C771460U7x() { // from class: X.0Sgr
            @Override // X.C771460U7x, X.InterfaceC771310U7i
            public final void LJ(C771410U7s config) {
                Intrinsics.checkNotNullParameter(config, "config");
                if (!C2274291DtI.LJ(this.LIZ).isFinishing() && !C2274291DtI.LJ(this.LIZ).isDestroyed()) {
                    this.LIZ.s0(uuid);
                }
            }

            @Override // X.C771460U7x, X.InterfaceC771310U7i
            public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
                Object next3;
                Intrinsics.checkNotNullParameter(config, "config");
                if (!C2274291DtI.LJ(this.LIZ).isFinishing() && !C2274291DtI.LJ(this.LIZ).isDestroyed()) {
                    List<String> listLIZJ = C731530Sg0.LIZJ(arrayList);
                    List<String> listLIZIZ = C731530Sg0.LIZIZ(arrayList);
                    Pair<List<String>, List<String>> pairLJ = C731530Sg0.LJ(arrayList);
                    List<String> first = pairLJ.getFirst();
                    List<String> second = pairLJ.getSecond();
                    List<VeDiffInfo> listLIZLLL = C731530Sg0.LIZLLL(arrayList);
                    Iterator it3 = ((ArrayList) listLIZJ).iterator();
                    while (it3.hasNext()) {
                        ((ArrayList) listLIZLLL).add(new VeDiffInfo("", (String) it3.next(), DataBindingBizType.TYPE_PIP, DiffType.ADD, null, null));
                    }
                    Iterator<T> it4 = listLIZIZ.iterator();
                    while (it4.hasNext()) {
                        ((ArrayList) listLIZLLL).add(new VeDiffInfo("", (String) it4.next(), DataBindingBizType.TYPE_CUTOUT_TEMPLATE, DiffType.ADD, null, null));
                    }
                    int i3 = 0;
                    for (Object obj2 : first) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        String str = (String) obj2;
                        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(second, i3);
                        if (str2 == null) {
                            str2 = "";
                        }
                        ((ArrayList) listLIZLLL).add(new VeDiffInfo(str2, str, DataBindingBizType.TYPE_READ_TEXT, DiffType.ADD, null, null));
                        i3 = i4;
                    }
                    Iterator it5 = ((ArrayList) this.LIZ.i).iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next3 = it5.next();
                            if (Intrinsics.areEqual(((C734070Sk6) next3).LIZ, config.LIZLLL.LIZIZ.getData().getPackComposerId())) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    C734070Sk6 c734070Sk62 = (C734070Sk6) next3;
                    if (c734070Sk62 != null) {
                        c734070Sk62.LIZJ = c740270Su6.LIZ;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                        Iterator it6 = ((ArrayList) listLIZLLL).iterator();
                        while (it6.hasNext()) {
                            VeDiffInfo veDiffInfo = (VeDiffInfo) it6.next();
                            arrayList2.add(new ApplyTemplateVeDiffInfo(veDiffInfo.getSlotId(), veDiffInfo.getBindingBizType().name()));
                        }
                        c734070Sk62.LJIIJ = arrayList2;
                    }
                    this.LIZ.s0(uuid);
                }
            }
        };
        AbstractC771330U7k abstractC771330U7k = new AbstractC771330U7k(r0) { // from class: X.0U7n
            @Override // X.AbstractC771330U7k
            public final void LIZ(WaveNet net2) {
                Intrinsics.checkNotNullParameter(net2, "net");
            }

            @Override // X.AbstractC771330U7k
            public final void LIZJ(C1I4T build) {
                Intrinsics.checkNotNullParameter(build, "build");
            }

            @Override // X.AbstractC771330U7k
            public final WaveNode LIZIZ() {
                WaveNode waveNodeLIZ = TarotHelperKt.LIZ();
                new TemplateApplyTask(waveNodeLIZ).LIZIZ();
                return waveNodeLIZ;
            }
        };
        ArrayList arrayList = new ArrayList();
        arrayList.add(z0());
        CreationData creationData = new CreationData();
        C0GNE c0gne = (C0GNE) this.e.getValue(this, n[2]);
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = z0();
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "infiniWindowsPreviewApi");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C771220U6z());
        arrayList2.add(new C771210U6y());
        arrayList2.add(new C0U6O(c0gne, infiniWindowsPreviewApi, creationData));
        arrayList2.add(new C0U6K(creationData, infiniWindowsPreviewApi, null));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList.add(it3.next());
        }
        arrayList.add(new C771350U7m(c740270Su6.LIZ));
        arrayList.add(C771040U6h.LIZIZ);
        arrayList.add(creationData);
        arrayList.add(new NPApplyTarget(z0().r5().getEditor().LIZ.LJIIIZ()));
        arrayList.add(new C771420U7t(this, new ALambdaS900S0100000_16(this, 308), creationData));
        ((ArrayList) abstractC771330U7k.LIZLLL).addAll(arrayList);
        ((ArrayList) this.k).add(abstractC771330U7k);
        abstractC771330U7k.LIZLLL(true);
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.0Sgs] */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.0Sgt] */
    @Override // X.InterfaceC1374890lm0
    public final void u41(String aid, final InfiniComposer composer, LocalThemeVideoMemoryAweme aweme) {
        String str;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (ToolThemeVideoSupportTemplate.LIZJ()) {
            List<ClipComposer> clips = ((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).getClips();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(clips, 10));
            for (ClipComposer clipComposer : clips) {
                MediaModel mediaModel = new MediaModel(-1L);
                mediaModel.setFileLocalUriPath(clipComposer.getFileUri());
                if (clipComposer.getType() == InfiniResourceMode.VIDEO) {
                    i2 = 4;
                } else {
                    i2 = 1;
                }
                mediaModel.setType(i2);
                arrayList.add(mediaModel);
            }
            C0REL c0rel = new C0REL(arrayList, aid);
            if (((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).getUuid() == null) {
                ((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).setUuid(UUID.randomUUID().toString());
            }
            final String uuid = ((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).getUuid();
            List<C734070Sk6> list = this.i;
            C734070Sk6 c734070Sk6 = new C734070Sk6();
            c734070Sk6.LIZ = uuid;
            c734070Sk6.LJIIIIZZ = aweme.getServerInfo().getTitle();
            c734070Sk6.LJIIIZ = aweme.getServerInfo().getSubTitle();
            ((ArrayList) list).add(c734070Sk6);
            final C1876270yog c1876270yog = new C1876270yog(c0rel, C2274291DtI.LJFF(this));
            final C1876280yoh c1876280yoh = new C1876280yoh(c0rel);
            final ?? r0 = new C771460U7x() { // from class: X.0Sgt
                @Override // X.C771460U7x, X.InterfaceC771310U7i
                public final void LIZLLL(Object result) {
                    List list2;
                    Object next;
                    Object next2;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (!C2274291DtI.LJ(this.LIZ).isFinishing() && !C2274291DtI.LJ(this.LIZ).isDestroyed()) {
                        C0S5E c0s5e = C0S5E.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MemoryTemplateFlow onNodeEnd result:");
                        sb.append(result);
                        c0s5e.LIZIZ("MemoriesDataComponent", StringBuilderCache.release(sb));
                        Object obj = null;
                        if (result instanceof C740270Su6) {
                            if (((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).getUuid() != null && (list2 = (List) this.LIZ.z0().uX().getValue()) != null) {
                                String str2 = uuid;
                                Iterator it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(((InterfaceC741680SwN) next).getData().getPackComposerId(), str2)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
                                if (interfaceC741680SwN != null) {
                                    MemoriesTarotFlowLogicComponent memoriesTarotFlowLogicComponent = this.LIZ;
                                    String str3 = uuid;
                                    Iterator it2 = ((ArrayList) memoriesTarotFlowLogicComponent.i).iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                            if (Intrinsics.areEqual(((C734070Sk6) next2).LIZ, str3)) {
                                                break;
                                            }
                                        } else {
                                            next2 = null;
                                            break;
                                        }
                                    }
                                    C734070Sk6 c734070Sk62 = (C734070Sk6) next2;
                                    if (c734070Sk62 != null) {
                                        c734070Sk62.LIZIZ = interfaceC741680SwN.getData().getUuid();
                                    }
                                }
                            }
                            List<C734070Sk6> list3 = this.LIZ.i;
                            String str4 = uuid;
                            Iterator it3 = ((ArrayList) list3).iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                Object next3 = it3.next();
                                if (Intrinsics.areEqual(((C734070Sk6) next3).LIZ, str4)) {
                                    obj = next3;
                                    break;
                                }
                            }
                            C734070Sk6 c734070Sk63 = (C734070Sk6) obj;
                            if (c734070Sk63 != null) {
                                C740270Su6 c740270Su6 = (C740270Su6) result;
                                c734070Sk63.LIZJ = c740270Su6.LIZ;
                                c734070Sk63.LJFF = c740270Su6.LIZIZ;
                            }
                            if (Intrinsics.areEqual(this.LIZ.z0().r5().getData().getPackComposerId(), uuid)) {
                                this.LIZ.t0((C740270Su6) result);
                                return;
                            }
                            return;
                        }
                        if (!(result instanceof C1875800ynv)) {
                            return;
                        }
                        C1875800ynv c1875800ynv = (C1875800ynv) result;
                        if (!(!c1875800ynv.LIZ.isEmpty())) {
                            return;
                        }
                        Iterator<T> it4 = c1875800ynv.LIZ.iterator();
                        while (it4.hasNext()) {
                            it4.next();
                        }
                        List<C734070Sk6> list4 = this.LIZ.i;
                        String str5 = uuid;
                        Iterator it5 = ((ArrayList) list4).iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                break;
                            }
                            Object next4 = it5.next();
                            if (Intrinsics.areEqual(((C734070Sk6) next4).LIZ, str5)) {
                                obj = next4;
                                break;
                            }
                        }
                        C734070Sk6 c734070Sk64 = (C734070Sk6) obj;
                        if (c734070Sk64 == null) {
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(c1875800ynv.LIZ);
                        c734070Sk64.LJII = arrayList2;
                    }
                }
            };
            AbstractC771330U7k abstractC771330U7k = new AbstractC771330U7k(c1876270yog, c1876280yoh, r0) { // from class: X.0yoj
                public final C1876270yog LJ;
                public final C1876280yoh LJFF;

                @Override // X.AbstractC771330U7k
                public final void LIZ(WaveNet net2) {
                    Intrinsics.checkNotNullParameter(net2, "net");
                }

                @Override // X.AbstractC771330U7k
                public final WaveNode LIZIZ() {
                    WaveNode waveNodeLIZ = TarotHelperKt.LIZ();
                    new ResourceHandleTask(new ResourcePrepareTask(waveNodeLIZ, this.LJ).LIZIZ(), this.LJFF).LIZIZ();
                    return waveNodeLIZ;
                }

                @Override // X.AbstractC771330U7k
                public final void LIZJ(C1I4T build) {
                    Intrinsics.checkNotNullParameter(build, "build");
                    ((ArrayList) build.LIZ).add(new C405850Foy(true));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("MemoryTemplateFlow", r0);
                    Intrinsics.checkNotNullParameter(c1876270yog, "resourcePrepareConfig");
                    Intrinsics.checkNotNullParameter(c1876280yoh, "resourceHandlerConfig");
                    this.LJ = c1876270yog;
                    this.LJFF = c1876280yoh;
                }
            };
            if (((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).getUuid() == null) {
                ((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).setUuid(UUID.randomUUID().toString());
            }
            ((ArrayList) this.k).add(abstractC771330U7k);
            abstractC771330U7k.LIZLLL(false);
            return;
        }
        if (ToolThemeVideoSupportTemplate.LIZIZ()) {
            List<ClipComposer> clips2 = ((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).getClips();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(clips2, 10));
            for (ClipComposer clipComposer2 : clips2) {
                MediaModel mediaModel2 = new MediaModel(-1L);
                mediaModel2.setFileLocalUriPath(clipComposer2.getFileUri());
                if (clipComposer2.getType() == InfiniResourceMode.VIDEO) {
                    i = 4;
                } else {
                    i = 1;
                }
                mediaModel2.setType(i);
                arrayList2.add(mediaModel2);
            }
            C0REL c0rel2 = new C0REL(arrayList2, aid);
            if (((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).getUuid() == null) {
                ((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).setUuid(UUID.randomUUID().toString());
            }
            final String uuid2 = ((PackComposer) CollectionsKt___CollectionsKt.first((List) composer.getPacks())).getUuid();
            List<C734070Sk6> list2 = this.i;
            C734070Sk6 c734070Sk62 = new C734070Sk6();
            c734070Sk62.LIZ = uuid2;
            c734070Sk62.LJIIIIZZ = aweme.getServerInfo().getTitle();
            c734070Sk62.LJIIIZ = aweme.getServerInfo().getSubTitle();
            ((ArrayList) list2).add(c734070Sk62);
            final C1876270yog c1876270yog2 = new C1876270yog(c0rel2, C2274291DtI.LJFF(this));
            C680150QfK c680150QfK = this.g;
            KProperty<?>[] kPropertyArr = n;
            final C740280Su7 c740280Su7 = new C740280Su7((InfiniMusicPreloadApi) c680150QfK.getValue(this, kPropertyArr[4]));
            InfiniWindowsPreviewApi infiniWindowsPreviewApiZ0 = z0();
            if (uuid2 == null) {
                str = "";
            } else {
                str = uuid2;
            }
            C740290Su8 c740290Su8 = new C740290Su8(str);
            ObjectContainer objectContainer = this.a;
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ComponentActivity componentActivity = (ComponentActivity) activityLJ;
            Intrinsics.checkNotNullParameter(componentActivity, "default");
            LifecycleOwner lifecycleOwnerLJ = C0R66.LJ(objectContainer, componentActivity, true);
            InterfaceC725620SRp interfaceC725620SRp = (InterfaceC725620SRp) this.d.getValue(this, kPropertyArr[1]);
            Activity activityLJ2 = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            final C1878780ysj c1878780ysj = new C1878780ysj(infiniWindowsPreviewApiZ0, c740290Su8, lifecycleOwnerLJ, interfaceC725620SRp, (FragmentActivity) activityLJ2);
            final ?? r02 = new C771460U7x() { // from class: X.0Sgs
                @Override // X.C771460U7x, X.InterfaceC771310U7i
                public final void LJII(Object result) {
                    InterfaceC741680SwN interfaceC741680SwN;
                    Object next;
                    Object next2;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (!C2274291DtI.LJ(this.LIZ).isFinishing() && !C2274291DtI.LJ(this.LIZ).isDestroyed()) {
                        Object obj = null;
                        if (result instanceof AVMusic) {
                            MemoriesTarotFlowLogicComponent memoriesTarotFlowLogicComponent = this.LIZ;
                            InfiniComposer infiniComposer = composer;
                            String str2 = uuid2;
                            List list3 = (List) memoriesTarotFlowLogicComponent.z0().uX().getValue();
                            if (list3 != null) {
                                Iterator it = list3.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        if (Intrinsics.areEqual(((InterfaceC741680SwN) next2).getData().getPackComposerId(), str2)) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                interfaceC741680SwN = (InterfaceC741680SwN) next2;
                            } else {
                                interfaceC741680SwN = null;
                            }
                            if ((!infiniComposer.getPacks().isEmpty()) && ((PackComposer) CollectionsKt___CollectionsKt.first((List) infiniComposer.getPacks())).getUuid() != null && interfaceC741680SwN != null) {
                                Iterator it2 = ((ArrayList) memoriesTarotFlowLogicComponent.i).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        if (Intrinsics.areEqual(((C734070Sk6) next).LIZ, str2)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C734070Sk6 c734070Sk63 = (C734070Sk6) next;
                                if (c734070Sk63 != null) {
                                    c734070Sk63.LIZIZ = interfaceC741680SwN.getData().getUuid();
                                }
                            }
                            Iterator it3 = ((ArrayList) memoriesTarotFlowLogicComponent.i).iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                Object next3 = it3.next();
                                if (Intrinsics.areEqual(((C734070Sk6) next3).LIZ, str2)) {
                                    obj = next3;
                                    break;
                                }
                            }
                            C734070Sk6 c734070Sk64 = (C734070Sk6) obj;
                            if (c734070Sk64 != null) {
                                c734070Sk64.LIZLLL = (AVMusic) result;
                            }
                            if (Intrinsics.areEqual(memoriesTarotFlowLogicComponent.z0().r5().getData().getPackComposerId(), str2)) {
                                memoriesTarotFlowLogicComponent.B0((AVMusic) result);
                            }
                        }
                    }
                }
            };
            AbstractC771330U7k abstractC771330U7k2 = new AbstractC771330U7k(c1876270yog2, c740280Su7, c1878780ysj, r02) { // from class: X.0yoi
                public final C1876270yog LJ;
                public final C740280Su7 LJFF;
                public final C1878780ysj LJI;

                @Override // X.AbstractC771330U7k
                public final void LIZ(WaveNet net2) {
                    Intrinsics.checkNotNullParameter(net2, "net");
                }

                @Override // X.AbstractC771330U7k
                public final void LIZJ(C1I4T build) {
                    Intrinsics.checkNotNullParameter(build, "build");
                }

                @Override // X.AbstractC771330U7k
                public final WaveNode LIZIZ() {
                    WaveNode waveNodeLIZ = TarotHelperKt.LIZ();
                    new MusicBeatTask(new MusicPrepareTask(new ResourcePrepareTask(waveNodeLIZ, this.LJ).LIZIZ(), this.LJFF).LIZIZ(), this.LJI).LIZIZ();
                    return waveNodeLIZ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("memoryMusicBeatFlow", r02);
                    Intrinsics.checkNotNullParameter(c1876270yog2, "resourcePrepareConfig");
                    Intrinsics.checkNotNullParameter(c740280Su7, "musicPrepareConfig");
                    Intrinsics.checkNotNullParameter(c1878780ysj, "musicBeatConfig");
                    this.LJ = c1876270yog2;
                    this.LJFF = c740280Su7;
                    this.LJI = c1878780ysj;
                }
            };
            ((ArrayList) this.k).add(abstractC771330U7k2);
            abstractC771330U7k2.LIZLLL(false);
        }
    }
}
