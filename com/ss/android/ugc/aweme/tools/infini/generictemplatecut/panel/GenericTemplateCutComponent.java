package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel;

import O.O;
import X.AbstractC2274651Dts;
import X.AbstractC694000R3z;
import X.C0LYG;
import X.C0MCY;
import X.C0R40;
import X.C0SH7;
import X.C1098180eZh;
import X.C1098190eZi;
import X.C1778750wHO;
import X.C1HDF;
import X.C2274291DtI;
import X.C2352701GwT;
import X.C501510Jes;
import X.C677150QaU;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C724850SOq;
import X.InterfaceC1882870yzK;
import X.InterfaceC429620GmD;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import android.graphics.Point;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditMob;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.model.VideoMetaDataInfo;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes48.dex */
public final class GenericTemplateCutComponent extends UISlotComponent<GenericTemplateCutApi, GenericTemplateCutScene, C2352701GwT, C677150QaU> implements GenericTemplateCutApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final ObjectContainer a;
    public final CutPageMode b;
    public final Bundle c;
    public final C694510R5y<Pair<GenericTemplateCutApi.CutFrom, Boolean>> d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final CoroutineScope i;
    public final MutableLiveData<Pair<GenericTemplateCutApi.CutFrom, MediaItem>> j;
    public GenericTemplateCutApi.CutFrom k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public NLEMediaSessionPublic f13375m;
    public NLETrack n;
    public NLETrackSlot o;
    public final C1098180eZh p;
    public final GenericTemplateCutComponent$keyListener$1 q;
    public MediaItem r;
    public VideoMetaDataInfo s;

    /* renamed from: t, reason: collision with root package name */
    public int f13376t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "GenericTemplateCutComponent";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi
    public final C694510R5y LIZLLL() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi
    public final MutableLiveData eP() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C677150QaU> getSceneActions() {
        return new ALambdaS882S0100000_51(this, 353);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2352701GwT> getDefaultStates() {
        return AFLambdaS349S0000000_51.get$arr$(227);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0().addConsumer(this.p);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        this.z = this.u;
        pausePlay();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (this.z) {
            B0();
        }
    }

    public final NLEEditor s0() {
        return (NLEEditor) this.l.getValue();
    }

    public final void B0() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.f13375m;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).play();
        }
        this.u = true;
        setState(AFLambdaS371S0000000_16.get$arr$(455));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        super.onDestroy();
        NLEMediaSessionPublic nLEMediaSessionPublic = this.f13375m;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).destroy();
        }
    }

    public final void pausePlay() {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        NLEMediaSessionPublic nLEMediaSessionPublic = this.f13375m;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).pause();
        }
        this.u = false;
        setState(AFLambdaS371S0000000_16.get$arr$(452));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GenericTemplateCutComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GenericTemplateCutComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GenericTemplateCutComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GenericTemplateCutComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi
    public final void tq0(String slotId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        setState(new ALambdaS141S1100000_16(this, slotId, 61));
    }

    public final void we(boolean z) {
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        this.d.LJI(TuplesKt.to(this.k, Boolean.valueOf(z)));
        this.k = null;
        hide();
        u0(false);
        C501510Jes.LIZIZ(50L, new ALambdaS856S0100000_25(this, 375));
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.e.getValue(this, A[0]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZJ(this.q);
        }
    }

    public final void u0(boolean z) {
        InfiniWindowsPreviewApi infiniWindowsPreviewApi;
        C0SH7 c0sh7;
        InfiniWindowsPreviewApi infiniWindowsPreviewApi2;
        C0SH7 c0sh72;
        if (z) {
            if (this.x && (c0sh72 = (C0SH7) this.g.getValue(this, A[2])) != null) {
                c0sh72.pauseMusic();
            }
            if (this.y && (infiniWindowsPreviewApi2 = (InfiniWindowsPreviewApi) this.f.getValue(this, A[1])) != null) {
                infiniWindowsPreviewApi2.mj(C1HDF.LIZIZ);
                return;
            }
            return;
        }
        if (this.x && (c0sh7 = (C0SH7) this.g.getValue(this, A[2])) != null) {
            c0sh7.resumeMusic();
        }
        if (!this.y || (infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.f.getValue(this, A[1])) == null) {
            return;
        }
        infiniWindowsPreviewApi.rW(C1HDF.LIZIZ);
    }

    public final void t0(MediaItem mediaItem) {
        long duration;
        String str;
        C0LYG c0lygLIZLLL = C0MCY.LIZ.LIZLLL(C2274291DtI.LJFF(this), mediaItem.getMaterialPath());
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video meta data:");
        sb.append(c0lygLIZLLL);
        ToolsLogUtil.d(c1098190eZi, "GenericTemplateCutComponent", StringBuilderCache.release(sb));
        int i = c0lygLIZLLL.LIZIZ;
        int i2 = c0lygLIZLLL.LIZJ;
        if (C1778750wHO.LIZ(mediaItem) && mediaItem.getLivePhotoInfo() != null) {
            duration = mediaItem.getDuration();
        } else {
            duration = c0lygLIZLLL.LJ;
        }
        VideoMetaDataInfo videoMetaDataInfo = new VideoMetaDataInfo(i, i2, c0lygLIZLLL.LIZLLL, mediaItem.getMaterialPath(), duration, c0lygLIZLLL.LJIIJJI);
        this.s = videoMetaDataInfo;
        int i3 = videoMetaDataInfo.a;
        int i4 = videoMetaDataInfo.b;
        long j = videoMetaDataInfo.c;
        if (Intrinsics.areEqual(videoMetaDataInfo.f, "image")) {
            str = UGCMonitor.TYPE_PHOTO;
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        this.r = mediaItem.copy(mediaItem.materialId, mediaItem.alignMode, i3, i4, mediaItem.slotWidth, mediaItem.slotHeight, j, mediaItem.slotDuration, mediaItem.sourceStartTime, mediaItem.cropScale, mediaItem.crop, str, mediaItem.materialPath, mediaItem.livePhotoInfo);
        this.f13376t = (int) mediaItem.getSourceStartTime();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init mediaItem:");
        sb2.append(mediaItem);
        sb2.append(",curMediaItem:");
        sb2.append(this.r);
        ToolsLogUtil.d(c1098190eZi, "GenericTemplateCutComponent", StringBuilderCache.release(sb2));
    }

    public /* synthetic */ GenericTemplateCutComponent(AbstractC2274651Dts abstractC2274651Dts, ObjectContainer objectContainer) {
        this(abstractC2274651Dts, objectContainer, CutPageMode.EDIT, null);
    }

    public final void z0(int i, final boolean z) {
        INLEPlayer iNLEPlayerLJIIIIZZ;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ToolsLogUtil.d(C1098190eZi.LIZIZ, "GenericTemplateCutComponent", "seekStart");
        NLEMediaSessionPublic nLEMediaSessionPublic = this.f13375m;
        if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).R0(C724850SOq.LIZIZ(i), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, new INLEListenerSeek() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$seekAndPlay$1
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                public final void LIZ(int i2) {
                    INLEPlayer iNLEPlayerLJIIIIZZ2;
                    INLEPlayer iNLEPlayerLJIIIIZZ3;
                    if (i2 == 0 && z) {
                        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("seekDone,costTime: ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        ToolsLogUtil.d(c1098190eZi, "GenericTemplateCutComponent", StringBuilderCache.release(sb));
                        NLEMediaSessionPublic nLEMediaSessionPublic2 = this.f13375m;
                        if (nLEMediaSessionPublic2 != null && (iNLEPlayerLJIIIIZZ3 = nLEMediaSessionPublic2.LJIIIIZZ()) != null) {
                            ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ3).play();
                        }
                        this.setState(AFLambdaS371S0000000_16.get$arr$(453));
                        return;
                    }
                    NLEMediaSessionPublic nLEMediaSessionPublic3 = this.f13375m;
                    if (nLEMediaSessionPublic3 != null && (iNLEPlayerLJIIIIZZ2 = nLEMediaSessionPublic3.LJIIIIZZ()) != null) {
                        ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ2).pause();
                    }
                    this.setState(AFLambdaS371S0000000_16.get$arr$(454));
                }
            });
        }
    }

    public final void x0(int i, MediaItem mediaItem, VideoMetaDataInfo videoMetaDataInfo) {
        long jSlotDuration = i + mediaItem.slotDuration();
        long j = videoMetaDataInfo.c;
        if (jSlotDuration > j) {
            i = (int) (j - mediaItem.slotDuration());
        }
        this.f13376t = i;
        setState(new ALambdaS900S0100000_16(this, 1055));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi
    public final void TR0(MediaItem mediaItem, String enterFrom, GenericTemplateCutApi.CutFrom cutFrom) {
        boolean zIsPlaying;
        boolean zIsPlaying2;
        String type;
        InterfaceC429620GmD<InterfaceC429700GmL> interfaceC429620GmDZo0;
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(cutFrom, "cutFrom");
        this.k = cutFrom;
        if (mediaItem.getMaterialPath().length() == 0) {
            ToolsLogUtil.e(C1098190eZi.LIZIZ, "GenericTemplateCutComponent", "init data, materialPath is empty");
            return;
        }
        C680160QfL c680160QfL = this.g;
        KProperty<?>[] kPropertyArr = A;
        C0SH7 c0sh7 = (C0SH7) c680160QfL.getValue(this, kPropertyArr[2]);
        if (c0sh7 != null) {
            zIsPlaying = c0sh7.isPlaying();
        } else {
            zIsPlaying = false;
        }
        this.x = zIsPlaying;
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.f.getValue(this, kPropertyArr[1]);
        if (infiniWindowsPreviewApi != null) {
            zIsPlaying2 = infiniWindowsPreviewApi.isPlaying();
        } else {
            zIsPlaying2 = false;
        }
        this.y = zIsPlaying2;
        u0(true);
        t0(mediaItem);
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.e.getValue(this, kPropertyArr[0]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDZo0 = interfaceC429780GmT.zo0()) != null) {
            interfaceC429620GmDZo0.LIZIZ(this.q);
        }
        show();
        setState(new ALambdaS489S0200000_16(this, mediaItem, 371));
        CreationData creationData = (CreationData) this.h.getValue(this, kPropertyArr[3]);
        Bundle bundle = this.c;
        MediaItem mediaItem2 = this.r;
        if (mediaItem2 == null || (type = mediaItem2.getType()) == null) {
            type = "";
        }
        GenericTemplateEditMob.LIZJ(creationData, bundle, enterFrom, type);
    }

    public final void A0(MediaItem mediaItem, Point point, boolean z) {
        NLEResType nLEResType;
        long jLIZJ;
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        nLETrackSlot.LJJIJLIJ(0L);
        nLETrackSlot.LJJIJIL(0.0f);
        nLETrackSlot.LJJIJL(0.0f);
        nLETrackSlot.LJJIIZI(false);
        nLETrackSlot.LJJIJ(false);
        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        if (Intrinsics.areEqual(mediaItem.getType(), UGCMonitor.TYPE_VIDEO)) {
            nLEResType = NLEResType.VIDEO;
        } else {
            nLEResType = NLEResType.IMAGE;
        }
        nLEResourceAV.LJIJ(nLEResType);
        nLEResourceAV.LJIILJJIL(mediaItem.getMaterialPath());
        VideoMetaDataInfo videoMetaDataInfo = this.s;
        if (videoMetaDataInfo != null) {
            jLIZJ = C724850SOq.LIZJ(videoMetaDataInfo.c);
        } else {
            jLIZJ = C724850SOq.LIZJ(mediaItem.getDuration());
        }
        nLEResourceAV.LJIIJJI(jLIZJ);
        nLESegmentVideo.setAVFile(nLEResourceAV);
        nLESegmentVideo.setSpeed(1.0f);
        nLESegmentVideo.setTimeClipEnd(nLESegmentVideo.getAVFile().getDuration());
        NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
        nLEStyCanvas.LJIJJ(NLECanvasType.COLOR);
        nLEStyCanvas.LJIILLIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C2274291DtI.LJ(this), R.color.__res_0x7f061582));
        nLESegmentVideo.setCanvasStyle(nLEStyCanvas);
        nLETrackSlot.LJLIIL(nLESegmentVideo);
        this.o = nLETrackSlot;
        if (z) {
            NLETrack nLETrack = this.n;
            if (nLETrack != null) {
                nLETrack.LJJIIJ(0);
                nLETrack.LJLIL(true);
                nLETrack.LJJJJL();
                nLETrack.LJJJJ(this.o);
                s0().LJIIIZ().LJJLIIJ(point.x / point.y);
                s0().LIZJ();
                return;
            }
            return;
        }
        NLETrack nLETrack2 = new NLETrack();
        nLETrack2.LJJIIJ(0);
        nLETrack2.LJLIL(true);
        nLETrack2.LJJJJ(this.o);
        this.n = nLETrack2;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDataSource: media = ");
        sb.append(mediaItem);
        sb.append(" ,track = ");
        sb.append(nLETrack2);
        ToolsLogUtil.d(c1098190eZi, "GenericTemplateCutComponent", StringBuilderCache.release(sb));
        s0().LJIIIZ().LJJJI(nLETrack2);
        s0().LJIIIZ().LJJLIIJ(point.x / point.y);
        s0().LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0eZh] */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$keyListener$1] */
    public GenericTemplateCutComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, CutPageMode cutPageMode, Bundle bundle) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(cutPageMode, "cutPageMode");
        this.a = diContainer;
        this.b = cutPageMode;
        this.c = bundle;
        this.d = new C694510R5y<>();
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.f = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.h = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.i = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
        this.j = new MutableLiveData<>();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(689));
        this.p = new NLEEditorListener() { // from class: X.0eZh
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                GenericTemplateCutComponent genericTemplateCutComponent;
                NLEMediaSessionPublic nLEMediaSessionPublic;
                try {
                    if (this.LIZ.s0().LJIIIZ() != null && (nLEMediaSessionPublic = (genericTemplateCutComponent = this.LIZ).f13375m) != null) {
                        nLEMediaSessionPublic.LJIIIZ(genericTemplateCutComponent.s0().LJIIIZ());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.generictemplatecut.pa.GenericTemplateCutComponent$nleEditorListener$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    ToolsLogUtil.i(C1098190eZi.LIZIZ, "GenericTemplateCutComponent", O.C(" nleEditorListener onChanged error:", th.getMessage()));
                }
            }
        };
        this.q = new InterfaceC429700GmL() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent$keyListener$1
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.setState(AFLambdaS371S0000000_16.get$arr$(451));
                    return true;
                }
                return false;
            }
        };
        new Point(0, 0);
        this.u = true;
    }
}
