package com.ss.android.ugc.aweme.tools.infini.maintrack;

import X.C0RQX;
import X.C0SH7;
import X.C1029220cmT;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C723090SHw;
import X.C729940SdR;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725620SRp;
import X.InterfaceC730580SeT;
import X.InterfaceC730590SeU;
import X.InterfaceC730610SeW;
import X.InterfaceC730710Seg;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.core.mode.EditMode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.maintrack.ModeChangeConfigComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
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
public final class ModeChangeConfigComponent extends LogicComponent<InterfaceC730590SeU> implements InterfaceC730590SeU, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final ModeChangeConfigComponent b;
    public final String c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;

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
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, k[4]);
    }

    public final InterfaceC730580SeT s0() {
        return (InterfaceC730580SeT) this.i.getValue(this, k[5]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.j.getValue(this, k[6]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ModeChangeConfigComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ModeChangeConfigComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ModeChangeConfigComponent.class, "infiniAudioPlayApi", "getInfiniAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ModeChangeConfigComponent.class, "audioPlayApi", "getAudioPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/core/audio/AudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ModeChangeConfigComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ModeChangeConfigComponent.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/core/mode/ModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ModeChangeConfigComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl7);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0SeV] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(C0SH7.class)) {
            whenReadyOrThrowInternal(this.a, C0SH7.class, new ALambdaS901S0100000_17(this, 490));
        }
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS901S0100000_17(this, 491));
        }
        s0().Sh0(new InterfaceC730610SeW() { // from class: X.0SeV
            @Override // X.InterfaceC730610SeW
            public final List<EditMode> LIZIZ(CreationData creationData, String reason) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(reason, "reason");
                ModeChangeConfigComponent modeChangeConfigComponent = this.LIZ;
                modeChangeConfigComponent.getClass();
                ArrayList arrayList = new ArrayList();
                if (CreationReviewerExtKt.LLZZZIL(modeChangeConfigComponent.getCreationData())) {
                    arrayList.add(new EditMode.SingleImage(modeChangeConfigComponent.getCreationData()));
                }
                if (CreationReviewerExtKt.g(modeChangeConfigComponent.getCreationData())) {
                    arrayList.add(new EditMode.SingleVideo(modeChangeConfigComponent.getCreationData()));
                }
                if (modeChangeConfigComponent.getCreationData().getEditorData().isImageMode()) {
                    arrayList.add(new EditMode.Images(modeChangeConfigComponent.getCreationData()));
                }
                if (CreationReviewerExtKt.j(modeChangeConfigComponent.getCreationData())) {
                    arrayList.add(new EditMode.Slides(modeChangeConfigComponent.getCreationData()));
                }
                if (CreationReviewerExtKt.LLLLIL(modeChangeConfigComponent.getCreationData())) {
                    arrayList.add(new EditMode.LivePhoto(modeChangeConfigComponent.getCreationData()));
                }
                return arrayList;
            }

            @Override // X.InterfaceC730610SeW
            public final InfiniPackMode LIZ(InterfaceC741680SwN pack, CreationData creationData, String reason) {
                Intrinsics.checkNotNullParameter(pack, "pack");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(reason, "reason");
                ModeChangeConfigComponent modeChangeConfigComponent = this.LIZ;
                modeChangeConfigComponent.getClass();
                if (creationData.getEditDuetModel().isImageDuet()) {
                    List<InfiniClipOriginalData> originDataList = pack.getData().getOriginDataList();
                    if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                        Iterator<T> it = originDataList.iterator();
                        while (it.hasNext()) {
                            if (((InfiniClipOriginalData) it.next()).getType() == InfiniResourceMode.IMAGE) {
                            }
                        }
                    }
                    if (modeChangeConfigComponent.u0(pack)) {
                        return InfiniPackMode.SINGLE_IMAGE;
                    }
                    return InfiniPackMode.MULTI;
                }
                if (C760580Tll.LJI(pack)) {
                    if (modeChangeConfigComponent.u0(pack) && C760580Tll.LJIIIIZZ(pack)) {
                        return InfiniPackMode.SINGLE_IMAGE;
                    }
                    return InfiniPackMode.SINGLE_VIDEO;
                }
                List<InfiniClipOriginalData> originDataList2 = pack.getData().getOriginDataList();
                if (!(originDataList2 instanceof Collection) || !originDataList2.isEmpty()) {
                    Iterator<T> it2 = originDataList2.iterator();
                    while (it2.hasNext()) {
                        if (!((InfiniClipOriginalData) it2.next()).getLivePhoto()) {
                            if (C760580Tll.LJII(pack) || (pack.getData().getOriginDataList().size() == 1 && !CreationReviewerExtKt.LLLFF(creationData))) {
                                if (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) pack.getData().getOriginDataList())).getType() == InfiniResourceMode.IMAGE) {
                                    if (!modeChangeConfigComponent.u0(pack)) {
                                        return InfiniPackMode.SINGLE_VIDEO;
                                    }
                                    return InfiniPackMode.SINGLE_IMAGE;
                                }
                                return InfiniPackMode.SINGLE_VIDEO;
                            }
                            return InfiniPackMode.MULTI;
                        }
                    }
                }
                if (!modeChangeConfigComponent.u0(pack)) {
                    return InfiniPackMode.SINGLE_VIDEO;
                }
                return InfiniPackMode.SINGLE_IMAGE;
            }
        });
        s0().Kg().observe(this, new C1029220cmT(new ALambdaS901S0100000_17(this, 493)));
    }

    public ModeChangeConfigComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "ModeChangeConfigComponent";
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC725620SRp.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC730580SeT.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
    }

    public final void t0(InterfaceC741680SwN interfaceC741680SwN) {
        Effect effect;
        SlideGenericTemplateModel slideGenericTemplateModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniEditEffectData editPageEffectData = interfaceC741680SwN.getData().getEditPageEffectData();
        if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            effect = editPageSlideEffectMobModel.getEffect();
        } else {
            effect = null;
        }
        if (!C0RQX.LJIIIZ(effect) && !CreationReviewerExtKt.LLLFF(getCreationData()) && !InfiniPackDataReviewerExtKt.LJJIIJ(interfaceC741680SwN.getData()) && !InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwN.getData())) {
            InfiniEditEffectData editPageEffectData2 = interfaceC741680SwN.getData().getEditPageEffectData();
            if (editPageEffectData2 != null && (slideGenericTemplateModel = editPageEffectData2.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getPreUseGenericTemplate()) {
                return;
            }
            InfiniPackMode mode = interfaceC741680SwN.getMode();
            if (!InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwN.getData()) && ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getType() == InfiniResourceMode.IMAGE) {
                long playDuration = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ().getPlayDuration();
                long jLJJIL = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ().LJJIL();
                if (mode == InfiniPackMode.SINGLE_VIDEO) {
                    if (playDuration == jLJJIL) {
                        interfaceC741680SwN.getEditor().LJIIJ().LLIIJLIL(5000L, C729940SdR.LIZIZ);
                    }
                } else {
                    if (mode != InfiniPackMode.SINGLE_IMAGE || playDuration == jLJJIL || playDuration != 5000) {
                        return;
                    }
                    interfaceC741680SwN.getEditor().LJIIJ().LLIIJLIL(jLJJIL, C729940SdR.LIZIZ);
                }
            }
        }
    }

    public final boolean u0(InterfaceC741680SwN interfaceC741680SwN) {
        boolean z;
        boolean z2;
        CreationData creationData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String effectUUidInNle;
        AVMusic aVMusic;
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.d.getValue(this, k[0]);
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
}
