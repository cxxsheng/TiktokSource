package com.ss.android.ugc.aweme.tools.infini.generictemplate.packsclipschange;

import X.C0U7K;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class PacksClipsChangeLogicComponent extends LogicComponent<C0U7K> implements C0U7K, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public boolean f;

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
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0U7K
    public final boolean zM() {
        return this.f;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, g[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.f = CreationReviewerExtKt.LLD(getCreationData());
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, g[1]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.e.getValue(this, g[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PacksClipsChangeLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PacksClipsChangeLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PacksClipsChangeLogicComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public PacksClipsChangeLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "PacksClipsChangeLogicComponent";
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
    }

    @Override // X.C0U7K
    public final void Ew0(boolean z) {
        if (getCreationData().getEditorData().isSlides() || getCreationData().getEditorData().isMultiImage()) {
            vd0().LIZ(false);
            getCreationData().getEditorData().saveProjectData();
            s0().K81(InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_PACK_ADD, true, s0().isPlaying(), new ALambdaS491S0200000_18(CreationDslKt.infini(new ALambdaS88S0110000_18(this, z, 23)), this, 229));
            s0().Mc0(s0().YT(), "generic template clips");
            this.f = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData] */
    public final InfiniClipOriginalData t0(InfiniPackData infiniPackData) {
        T next;
        Object obj = null;
        if (!InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData)) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Iterator<T> it = infiniPackData.getOriginDataList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InfiniClipOriginalData) next).getType() == InfiniResourceMode.VIDEO) {
                    break;
                }
            } else {
                next = 0;
                break;
            }
        }
        objectRef.element = next;
        if (next == 0) {
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList());
            InfiniPackLivePhotoData livePhotoData = infiniPackData.getLivePhotoData();
            if (livePhotoData != null) {
                InfiniResourceMode infiniResourceMode = InfiniResourceMode.VIDEO;
                InfiniResourceFrom infiniResourceFrom = InfiniResourceFrom.UPLOAD;
                int videoWidth = livePhotoData.getVideoWidth();
                int videoHeight = livePhotoData.getVideoHeight();
                String videoSource = livePhotoData.getVideoSource();
                String originPath = livePhotoData.getOriginPath();
                if (originPath == null) {
                    originPath = "";
                }
                ?? infiniClipOriginalData2 = new InfiniClipOriginalData(infiniResourceMode, infiniResourceFrom, 1.0f, 10000, videoWidth, videoHeight, 0L, null, null, 0, -1, -1, -1, livePhotoData.getVideoRotation(), videoSource, false, false, false, -1, originPath, "", false, null, -1, -1, null, null, -1L, null, null, true, infiniClipOriginalData.getAlbumId(), null, null, null, new ArrayList(), null, false);
                Iterator<T> it2 = vd0().LJJIJLIJ().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((InterfaceC741680SwN) next2).getData().getUuid(), infiniPackData.getUuid())) {
                        obj = next2;
                        break;
                    }
                }
                InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) obj;
                if (interfaceC741680SwN != null) {
                    infiniClipOriginalData2.store(((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getEditor().LJIIJ().LLJ())).LJIIL());
                }
                objectRef.element = infiniClipOriginalData2;
            }
        }
        return (InfiniClipOriginalData) objectRef.element;
    }

    @Override // X.C0U7K
    public final void wc1(InfiniAudioModel infiniAudioModel) {
        PackDataList packData;
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession;
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession2;
        if ((getCreationData().getEditorData().isSingleVideo() || getCreationData().getEditorData().isSingleImage()) && this.f) {
            InfiniProjectData editorData = getCreationData().getEditorData();
            if (infiniAudioModel == null) {
                InfiniProjectDataBackup projectDataBackup = getCreationData().getEditorData().getProjectDataBackup();
                if (projectDataBackup != null) {
                    infiniAudioModel = projectDataBackup.getAudioData();
                } else {
                    infiniAudioModel = null;
                }
            }
            editorData.syncAudioData(infiniAudioModel);
            InfiniMultiNLEHelper infiniMultiNLEHelperLJIL = s0().r5().LJIL();
            if (infiniMultiNLEHelperLJIL != null && (iNLEMultiEditorMediaSession = infiniMultiNLEHelperLJIL.LJI) != null) {
                int iLJFF = iNLEMultiEditorMediaSession.LJFF();
                InfiniMultiNLEHelper infiniMultiNLEHelperLJIL2 = s0().r5().LJIL();
                if (infiniMultiNLEHelperLJIL2 != null && (iNLEMultiEditorMediaSession2 = infiniMultiNLEHelperLJIL2.LJI) != null) {
                    iNLEMultiEditorMediaSession2.LIZ(iLJFF);
                }
            }
            InfiniProjectDataBackup projectDataBackup2 = getCreationData().getEditorData().getProjectDataBackup();
            if (projectDataBackup2 != null && (packData = projectDataBackup2.getPackData()) != null) {
                s0().K81(InfiniWindowsPreviewApi.PackFrom.GENERIC_TEMPLATE_CLIP_BACK_PACK, true, true, new ALambdaS491S0200000_18(packData, this, 225));
                s0().Mc0(s0().YT(), "generic template packs");
            }
            this.f = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c9  */
    @Override // X.C0U7K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC741680SwN pU(X.InterfaceC741680SwN r12, boolean r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.packsclipschange.PacksClipsChangeLogicComponent.pU(X.0SwN, boolean, java.util.List):X.0SwN");
    }
}
