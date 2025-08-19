package com.ss.android.ugc.aweme.tools.infini.photo;

import X.C0T8N;
import X.C1776250wDM;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C698670RLy;
import X.C706770RhA;
import X.C761230Tmo;
import X.C765500Tth;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC756000TeN;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.setting.performance.ToolsPhotoHdReplaceTrackTimeout;
import com.ss.android.ugc.aweme.setting.performance.ToolsTakePhotoHdCompileCanvasSize;
import com.ss.android.ugc.aweme.setting.performance.ToolsTakePhotoHdCompileCanvasSizeConfig;
import com.ss.android.ugc.aweme.setting.performance.ToolsTakePhotoHdCompileRenderSetting;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorRuntimeImpl;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS7S0200200_18;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes11.dex */
public final class InfiniHDPhotoComponent extends LogicComponent<C0T8N> implements C0T8N, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public long e;
    public final C694510R5y<Boolean> f;
    public final C694510R5y<C698670RLy> g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniHDPhotoComponent";
    }

    @Override // X.C0T8N
    public final C694510R5y Dj() {
        return this.g;
    }

    @Override // X.C0T8N
    public final C694510R5y Ih1() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, h[2]);
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, h[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS902S0100000_18(this, 736));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().removeStickyEvent(C698670RLy.class);
        EventBus.getDefault().unregister(this);
        ToolsLogUtil.i(C1776250wDM.LIZIZ, "HDPhoto", "InfiniHDPhotoComponent unregister");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniHDPhotoComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniHDPhotoComponent.class, "trackReplaceApi", "getTrackReplaceApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniTrackReplaceApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniHDPhotoComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final boolean t0() {
        Object next;
        if (!CreationReviewerExtKt.LLIZLLLIL(getCreationData()) && !CreationReviewerExtKt.LJLLILLLL(getCreationData()) && !CreationReviewerExtKt.LJLLI(getCreationData())) {
            CreationData creationData = getCreationData();
            Intrinsics.checkNotNullParameter(creationData, "<this>");
            Iterator<T> it = creationData.getEditorData().getPackData().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (InfiniPackDataReviewerExtKt.LJJJ((InfiniPackData) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next == null) {
                return true;
            }
        }
        return false;
    }

    public InfiniHDPhotoComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC756000TeN.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = new C694510R5y<>();
        this.g = new C694510R5y<>();
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onHDPhotoTaked(C698670RLy result) {
        int iIntValue;
        INLEMediaRuntime iNLEMediaRuntimeLJI;
        Intrinsics.checkNotNullParameter(result, "result");
        EventBus.getDefault().removeStickyEvent(result);
        this.g.LJI(result);
        if (this.e > 0 && System.currentTimeMillis() - this.e > ((Number) ToolsPhotoHdReplaceTrackTimeout.LIZ.getValue()).intValue()) {
            CreativeMonitorExperiment.LJII("hd_image_received", new ALambdaS86S0110000_16(result, false, 43));
            ToolsLogUtil.i(C1776250wDM.LIZIZ, "HDPhoto", "InfiniHDPhotoComponent timeout");
            return;
        }
        CreativeMonitorExperiment.LJII("hd_image_received", new ALambdaS86S0110000_16(result, t0(), 43));
        if (t0()) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            ToolsLogUtil.i(c1776250wDM, "HDPhoto", "InfiniHDPhotoComponent onHDPhotoTaked");
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) s0().r5().getData().getOriginDataList());
            if (infiniClipOriginalData != null && !infiniClipOriginalData.getUseTakePhotoHD()) {
                ToolsLogUtil.i(c1776250wDM, "HDPhoto", "InfiniHDPhotoComponent can not replace with change index");
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file exist:");
                sb.append(new File(result.LIZLLL).exists());
                ToolsLogUtil.i(c1776250wDM, "HDPhoto", StringBuilderCache.release(sb));
                InterfaceC756000TeN interfaceC756000TeN = (InterfaceC756000TeN) this.c.getValue(this, h[1]);
                if (interfaceC756000TeN != null) {
                    interfaceC756000TeN.x50(result.LIZLLL, result.LIZ, result.LIZIZ, InfiniWindowsPreviewApi.PackFrom.TAKE_PHOTO_HD, C761230Tmo.LIZ(RenderBuz.TAKE_PHOTO_HD, RenderOp.REPLACE_TRACK), ((Boolean) ToolsTakePhotoHdCompileCanvasSize.LIZ.getValue()).booleanValue());
                }
                if (((Boolean) ToolsTakePhotoHdCompileRenderSetting.LIZ.getValue()).booleanValue()) {
                    PreviewRenderInfo previewInfo = s0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo();
                    Pair<Integer, Integer> pairLJFF = C2268221DjV.LIZ().LJIIJJI().LJFF(s0().r5().getData());
                    previewInfo.setResizeWidth(Math.max(pairLJFF.getFirst().intValue(), pairLJFF.getSecond().intValue()));
                    previewInfo.setResizeHeight(Math.max(pairLJFF.getFirst().intValue(), pairLJFF.getSecond().intValue()));
                    s0().r5().getEditor().LJIIJ().LJJIII().LIZIZ(previewInfo, false, false);
                }
                if (((Boolean) ToolsTakePhotoHdCompileCanvasSize.LIZ.getValue()).booleanValue()) {
                    Lazy lazy = ToolsTakePhotoHdCompileCanvasSizeConfig.LIZ;
                    int iLJIIIZ = C706770RhA.LJIIIZ(C765500Tth.LIZIZ());
                    Lazy lazy2 = ToolsTakePhotoHdCompileCanvasSizeConfig.LIZ;
                    if (((Number) lazy2.getValue()).intValue() == -1) {
                        iIntValue = Math.max(iLJIIIZ, 1080);
                    } else {
                        iIntValue = ((Number) lazy2.getValue()).intValue();
                    }
                    INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ = s0().r5().getEditor().LJIIJ();
                    Intrinsics.checkNotNull(iNLEMainTrackEditorRuntimeLJIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorRuntimeImpl");
                    INLEMediaSession iNLEMediaSessionLJIIIZ = ((NLETrackEditorRuntimeImpl) iNLEMainTrackEditorRuntimeLJIIJ).LJII.invoke().LIZIZ.LJIIIZ(0);
                    if (iNLEMediaSessionLJIIIZ != null && (iNLEMediaRuntimeLJI = iNLEMediaSessionLJIIIZ.LJI()) != null) {
                        iNLEMediaRuntimeLJI.LJJJ(iIntValue, (result.LIZIZ * iIntValue) / result.LIZ);
                    }
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                getCreationData().getShootModel().setTakeHDPhotoSuccess(1);
                getCreationData().getShootModel().setHDPhotoISO(result.LIZJ);
                CreativeMonitorExperiment.LJII("hd_image_replace_success", new ALambdaS7S0200200_18(this, jCurrentTimeMillis2, result, jCurrentTimeMillis, 1));
            }
        } else {
            ToolsLogUtil.i(C1776250wDM.LIZIZ, "HDPhoto", "InfiniHDPhotoComponent can not replace with edit conflict");
        }
        this.f.LJFF(Boolean.TRUE);
    }
}
