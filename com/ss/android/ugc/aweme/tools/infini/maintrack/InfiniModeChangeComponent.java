package com.ss.android.ugc.aweme.tools.infini.maintrack;

import X.C0GNE;
import X.C0RQX;
import X.C0SH7;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C723090SHw;
import X.C729940SdR;
import X.C760580Tll;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC730710Seg;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.FixDuetImageToVideo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniModeChangeComponent extends LogicComponent<C0GNE> implements C0GNE, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final InfiniModeChangeComponent b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final MutableLiveData<InterfaceC741680SwN> i;
    public final String j;

    @Override // X.C0GNE
    public final LiveData Kg() {
        return this.i;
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
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, k[4]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.h.getValue(this, k[5]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(C0SH7.class)) {
            whenReadyOrThrowInternal(this.a, C0SH7.class, new ALambdaS901S0100000_17(this, 486));
        }
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS901S0100000_17(this, 487));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniModeChangeComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniModeChangeComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniModeChangeComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniModeChangeComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniModeChangeComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniModeChangeComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl6);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public InfiniModeChangeComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.i = new MutableLiveData<>();
        this.j = "InfiniModeChangeComponent";
    }

    public final boolean t0(InterfaceC741680SwN interfaceC741680SwN) {
        boolean z;
        boolean z2;
        CreationData creationData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String effectUUidInNle;
        AVMusic aVMusic;
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.c.getValue(this, k[0]);
        Boolean boolValueOf = null;
        if (interfaceC730710Seg != null) {
            boolValueOf = Boolean.valueOf(interfaceC730710Seg.f10(interfaceC741680SwN.getData().getUuid()));
        }
        C723090SHw musicInfo = vd0().getMusicInfo();
        if (musicInfo != null && (aVMusic = musicInfo.LIZ) != null && aVMusic.isLocalMusic()) {
            z = true;
        } else {
            z = false;
        }
        InfiniEditEffectData editPageEffectData = interfaceC741680SwN.getData().getEditPageEffectData();
        if ((editPageEffectData == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (effectUUidInNle = editPageSlideEffectMobModel.getEffectUUidInNle()) == null || effectUUidInNle.length() == 0) && !InfiniPackDataReviewerExtKt.LJIJI(interfaceC741680SwN.getData()) && !InfiniPackDataReviewerExtKt.LJIILLIIL(interfaceC741680SwN.getData())) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z || !Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return false;
        }
        if (z2 && ((creationData = interfaceC741680SwN.getCreationData()) == null || !CreationReviewerExtKt.H(creationData))) {
            return false;
        }
        return true;
    }

    public final void s0(InterfaceC741680SwN interfaceC741680SwN, InfiniPackMode infiniPackMode) {
        Effect effect;
        SlideGenericTemplateModel slideGenericTemplateModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        this.i.setValue(interfaceC741680SwN);
        InfiniEditEffectData editPageEffectData = interfaceC741680SwN.getData().getEditPageEffectData();
        if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            effect = editPageSlideEffectMobModel.getEffect();
        } else {
            effect = null;
        }
        if (!C0RQX.LJIIIZ(effect) && !CreationReviewerExtKt.LLLFF(getCreationData()) && !InfiniPackDataReviewerExtKt.LJJIIJ(interfaceC741680SwN.getData()) && !InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwN.getData())) {
            InfiniEditEffectData editPageEffectData2 = interfaceC741680SwN.getData().getEditPageEffectData();
            if ((editPageEffectData2 == null || (slideGenericTemplateModel = editPageEffectData2.getSlideGenericTemplateModel()) == null || !slideGenericTemplateModel.getPreUseGenericTemplate()) && !InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwN.getData()) && ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getType() == InfiniResourceMode.IMAGE) {
                long playDuration = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ().getPlayDuration();
                long jLJJIL = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ().LJJIL();
                if (infiniPackMode == InfiniPackMode.SINGLE_VIDEO) {
                    if (playDuration == jLJJIL) {
                        interfaceC741680SwN.getEditor().LJIIJ().LLIIJLIL(5000L, C729940SdR.LIZIZ);
                    }
                } else {
                    if (infiniPackMode != InfiniPackMode.SINGLE_IMAGE || playDuration == jLJJIL || playDuration != 5000) {
                        return;
                    }
                    interfaceC741680SwN.getEditor().LJIIJ().LLIIJLIL(jLJJIL, C729940SdR.LIZIZ);
                }
            }
        }
    }

    @Override // X.C0GNE
    public final void UR(InterfaceC741680SwN pack, String reason) {
        InfiniPackMode infiniPackMode;
        InfiniPackMode infiniPackMode2;
        InfiniPackMode infiniPackMode3;
        InfiniPackMode infiniPackMode4;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (getCreationData().getEditDuetModel().isImageDuet()) {
            List<InfiniClipOriginalData> originDataList = pack.getData().getOriginDataList();
            if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                Iterator<T> it = originDataList.iterator();
                while (it.hasNext()) {
                    if (((InfiniClipOriginalData) it.next()).getType() == InfiniResourceMode.IMAGE) {
                    }
                }
            }
            if (t0(pack)) {
                infiniPackMode4 = InfiniPackMode.SINGLE_IMAGE;
            } else {
                infiniPackMode4 = InfiniPackMode.MULTI;
            }
            if (pack.getMode() != infiniPackMode4) {
                ToolsLogUtil.d(ToolsLogBusiness.InfiniFramework.LIZIZ, "[InfiniPackMode Changed] [OLD]:" + pack.getMode() + " [NEW]:" + infiniPackMode4 + " [REASON]:" + reason + ' ');
                pack.LJIJJLI(infiniPackMode4);
                s0(pack, infiniPackMode4);
                if (((Boolean) FixDuetImageToVideo.LIZ.getValue()).booleanValue()) {
                    InterfaceC725620SRp interfaceC725620SRp = (InterfaceC725620SRp) this.f.getValue(this, k[3]);
                    if (interfaceC725620SRp != null) {
                        interfaceC725620SRp.X3();
                    }
                    long j = 5000;
                    long j2 = 30000;
                    MusicParams music = pack.getEditor().LJIIJJI().getMusic();
                    if (music != null) {
                        lValueOf = Long.valueOf(music.LJI);
                    } else {
                        lValueOf = null;
                    }
                    if (infiniPackMode4 == InfiniPackMode.MULTI) {
                        if (lValueOf != null) {
                            long jMin = Math.min(Math.max(lValueOf.longValue(), j), j2);
                            for (InterfaceC732090Sgu interfaceC732090Sgu : pack.getEditor().LJIIJ().LLJ()) {
                                if (interfaceC732090Sgu.getResourceInfo().getSecond().intValue() == 1) {
                                    interfaceC732090Sgu.LJJIJIIJIL(jMin, "Music");
                                }
                            }
                            INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntime = (INLEMainTrackEditorRuntime) pack.getEditor().LJII().LIZ();
                            if (iNLEMainTrackEditorRuntime != null) {
                                iNLEMainTrackEditorRuntime.LJJLIIIIJ().LJJIJIIJIL(jMin, "Music");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (infiniPackMode4 == InfiniPackMode.SINGLE_IMAGE) {
                        for (InterfaceC732090Sgu interfaceC732090Sgu2 : pack.getEditor().LJIIJ().LLJ()) {
                            if (interfaceC732090Sgu2.getResourceInfo().getSecond().intValue() == 1) {
                                interfaceC732090Sgu2.LJJIJIIJIL(5000L, "Music");
                            }
                        }
                        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntime2 = (INLEMainTrackEditorRuntime) pack.getEditor().LJII().LIZ();
                        if (iNLEMainTrackEditorRuntime2 != null) {
                            iNLEMainTrackEditorRuntime2.LJJLIIIIJ().LJJIJIIJIL(5000L, "Music");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (C760580Tll.LJI(pack)) {
            if (t0(pack) && C760580Tll.LJIIIIZZ(pack)) {
                infiniPackMode3 = InfiniPackMode.SINGLE_IMAGE;
            } else {
                infiniPackMode3 = InfiniPackMode.SINGLE_VIDEO;
            }
            if (pack.getMode() != infiniPackMode3) {
                ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfiniPackMode Changed] [OLD]:");
                sb.append(pack.getMode());
                sb.append(" [NEW]:");
                sb.append(infiniPackMode3);
                sb.append(" [REASON]:");
                sb.append(reason);
                sb.append(' ');
                ToolsLogUtil.d(infiniFramework, StringBuilderCache.release(sb));
                pack.LJIJJLI(infiniPackMode3);
                s0(pack, infiniPackMode3);
                return;
            }
            return;
        }
        List<InfiniClipOriginalData> originDataList2 = pack.getData().getOriginDataList();
        if (!(originDataList2 instanceof Collection) || !originDataList2.isEmpty()) {
            Iterator<T> it2 = originDataList2.iterator();
            while (it2.hasNext()) {
                if (!((InfiniClipOriginalData) it2.next()).getLivePhoto()) {
                    if (C760580Tll.LJII(pack) || (pack.getData().getOriginDataList().size() == 1 && !CreationReviewerExtKt.LLLFF(getCreationData()))) {
                        if (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) pack.getData().getOriginDataList())).getType() == InfiniResourceMode.IMAGE) {
                            if (!t0(pack)) {
                                infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
                            } else {
                                infiniPackMode = InfiniPackMode.SINGLE_IMAGE;
                            }
                            if (pack.getMode() != infiniPackMode) {
                                ToolsLogUtil.d(ToolsLogBusiness.InfiniFramework.LIZIZ, "[InfiniPackMode Changed] [OLD]:" + pack.getMode() + " [NEW]:" + infiniPackMode + " [REASON]:" + reason + ' ');
                                pack.LJIJJLI(infiniPackMode);
                                s0(pack, infiniPackMode);
                                return;
                            }
                            return;
                        }
                        InfiniPackMode mode = pack.getMode();
                        InfiniPackMode infiniPackMode5 = InfiniPackMode.SINGLE_VIDEO;
                        if (mode != infiniPackMode5) {
                            pack.LJIJJLI(infiniPackMode5);
                            s0(pack, infiniPackMode5);
                            return;
                        }
                        return;
                    }
                    InfiniPackMode mode2 = pack.getMode();
                    InfiniPackMode infiniPackMode6 = InfiniPackMode.MULTI;
                    if (mode2 != infiniPackMode6) {
                        pack.LJIJJLI(infiniPackMode6);
                        s0(pack, infiniPackMode6);
                        return;
                    }
                    return;
                }
            }
        }
        if (!t0(pack)) {
            infiniPackMode2 = InfiniPackMode.SINGLE_VIDEO;
        } else {
            infiniPackMode2 = InfiniPackMode.SINGLE_IMAGE;
        }
        if (pack.getMode() != infiniPackMode2) {
            ToolsLogUtil.d(ToolsLogBusiness.InfiniFramework.LIZIZ, "[InfiniPackMode Changed] [OLD]:" + pack.getMode() + " [NEW]:" + infiniPackMode2 + " [REASON]:" + reason + ' ');
            pack.LJIJJLI(infiniPackMode2);
            s0(pack, infiniPackMode2);
        }
    }
}
