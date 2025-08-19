package com.ss.android.ugc.aweme.tools.infini.brush.ui;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.AbstractC767230TwU;
import X.C0S0J;
import X.C0TWZ;
import X.C0U93;
import X.C0UCH;
import X.C1096380eWn;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1396090mKC;
import X.C1396110mKE;
import X.C1396120mKF;
import X.C1396190mKM;
import X.C1396220mKP;
import X.C1396240mKR;
import X.C1396290mKW;
import X.C1DRD;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2274461DtZ;
import X.C676260QXt;
import X.C677850Qbc;
import X.C677860Qbd;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C725320SQl;
import X.C736770SoS;
import X.C739390Ssg;
import X.C760580Tll;
import X.C768060Txp;
import X.C768780Tyz;
import X.InterfaceC1396280mKV;
import X.InterfaceC1882870yzK;
import X.InterfaceC1900670zS2;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC717540RyX;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import Y.ACListenerS544S0100000_17;
import Y.ACListenerS551S0100000_25;
import Y.AObjectS289S0100000_29;
import android.app.Activity;
import android.content.res.Resources;
import android.view.SurfaceView;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.NLECommit;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ui_component.InfiniSurfaceView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.brush.BrushEffectDownloadV2;
import com.ss.android.ugc.aweme.brush.BrushMobHelpKt;
import com.ss.android.ugc.aweme.brush.data.BrushSize;
import com.ss.android.ugc.aweme.property.EnableBrushPopwindowOpt;
import com.ss.android.ugc.aweme.property.ToolScFixViewMarginTop;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS19S1110000_29;
import kotlin.jvm.internal.ALambdaS4S1002000_29;
import kotlin.jvm.internal.ALambdaS80S1000000_29;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class InfiniBrushUIComponentV2 extends UIStateComponent<C0S0J, C1396220mKP, C1396090mKC> implements C0S0J, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] G;
    public final ExecutorService A;
    public final Lazy B;
    public final Function0<C1396220mKP> C;
    public final Function0<C1396090mKC> D;
    public final String E;
    public final Lazy F;
    public final int a;
    public final AbstractC2274651Dts b;
    public final ObjectContainer c;
    public final String d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13203m;
    public final Lazy n;
    public NLESegmentBrushSticker o;
    public List<? extends Effect> p;
    public List<C1396110mKE> q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13204t;
    public final BrushEffectDownloadV2 u;
    public final Lazy v;
    public boolean w;
    public Function0<Unit> x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1396220mKP> getDefaultStates() {
        return this.C;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.E;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1396090mKC> getSceneActions() {
        return this.D;
    }

    public final InterfaceC744940T3x B0() {
        return (InterfaceC744940T3x) this.f13203m.getValue();
    }

    public final InfiniWindowsPreviewApi F0() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, G[1]);
    }

    public final InfiniBrushSceneV2 I0() {
        return (InfiniBrushSceneV2) this.F.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, G[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.A.shutdownNow();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        ThreadExtensionKt.postOnUIThread(300L, new ALambdaS860S0100000_29(this, 875));
    }

    public final InterfaceC1396280mKV A0() {
        return (InterfaceC1396280mKV) ((Map) this.r.getValue()).get(F0().r5());
    }

    public final INLEMediaSession E0() {
        C725320SQl c725320SQlInvoke = F0().r5().getEditor().LJIJJ.invoke();
        return c725320SQlInvoke.LIZIZ.LJIIIZ(c725320SQlInvoke.LIZ);
    }

    public final boolean D0() {
        Map map = (Map) this.l.getValue();
        InterfaceC741680SwN interfaceC741680SwNR5 = F0().r5();
        Object obj = map.get(interfaceC741680SwNR5);
        if (obj == null) {
            obj = Boolean.FALSE;
            map.put(interfaceC741680SwNR5, obj);
        }
        return ((Boolean) obj).booleanValue();
    }

    public final void W0() {
        Activity activityLJ = C2274291DtI.LJ(this);
        C677850Qbc c677850Qbc = new C677850Qbc();
        C677860Qbd c677860Qbd = c677850Qbc.LIZ;
        c677860Qbd.LIZ = "资源加载失败";
        c677860Qbd.LJI = true;
        c677850Qbc.LIZ(new C676260QXt(0, 0.0d, 7));
        CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniBrushUIComponentV2.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniBrushUIComponentV2.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniBrushUIComponentV2.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniBrushUIComponentV2.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniBrushUIComponentV2.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniBrushUIComponentV2.class, "infiniBrushApi", "getInfiniBrushApi()Lcom/ss/android/ugc/aweme/brush/BrushApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniBrushUIComponentV2.class, "infiniThumpApi", "getInfiniThumpApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public final void P0() {
        MutableLiveData mutableLiveDataLJI;
        MutableLiveData mutableLiveDataLJFF;
        INLEMediaSession iNLEMediaSessionE0 = E0();
        NLEEditor nLEEditor = F0().r5().getEditor().LIZ;
        nLEEditor.LIZJ();
        nLEEditor.LJFF();
        if (iNLEMediaSessionE0 != null) {
            ((Map) this.r.getValue()).put(F0().r5(), new C1096380eWn(nLEEditor, iNLEMediaSessionE0, new ALambdaS902S0100000_18(this, 464)));
        }
        InterfaceC1396280mKV interfaceC1396280mKVA0 = A0();
        if (interfaceC1396280mKVA0 != null && (mutableLiveDataLJFF = interfaceC1396280mKVA0.LJFF()) != null) {
            mutableLiveDataLJFF.observe(this, new AObjectS289S0100000_29(this, 34));
        }
        InterfaceC1396280mKV interfaceC1396280mKVA02 = A0();
        if (interfaceC1396280mKVA02 != null && (mutableLiveDataLJI = interfaceC1396280mKVA02.LJI()) != null) {
            mutableLiveDataLJI.observe(this, new AObjectS289S0100000_29(this, 35));
        }
    }

    public final String x0() {
        Map map = (Map) this.f13204t.getValue();
        InterfaceC741680SwN interfaceC741680SwNR5 = F0().r5();
        Object objLJ = map.get(interfaceC741680SwNR5);
        if (objLJ == null) {
            InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("infiniBrushCacheFile-");
            sb.append(F0().r5().getData().getUuid());
            objLJ = fileProvider.LJ(StringBuilderCache.release(sb));
            map.put(interfaceC741680SwNR5, objLJ);
        }
        return (String) objLJ;
    }

    public final String z0() {
        Map map = (Map) this.s.getValue();
        InterfaceC741680SwN interfaceC741680SwNR5 = F0().r5();
        Object objLJ = map.get(interfaceC741680SwNR5);
        if (objLJ == null) {
            InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("infiniBrushDraftFile-");
            sb.append(F0().r5().getData().getUuid());
            objLJ = fileProvider.LJ(StringBuilderCache.release(sb));
            map.put(interfaceC741680SwNR5, objLJ);
        }
        return (String) objLJ;
    }

    public final List<C1396110mKE> u0() {
        boolean onlyUseInPicture;
        LivePhotoDraftModel livePhotoModel;
        if (F0().r5().getMode() == InfiniPackMode.SINGLE_IMAGE && ((!C760580Tll.LJI(F0().r5()) || C760580Tll.LJIIIIZZ(F0().r5())) && (!C0TWZ.LIZJ(getCreationData().getLivePhotoModel()) || ((livePhotoModel = getCreationData().getLivePhotoModel()) != null && livePhotoModel.getMode() == LivePhotoMode.STATIC.getModeValue())))) {
            return this.q;
        }
        List<C1396110mKE> list = this.q;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (C1396110mKE c1396110mKE : list) {
                C1396110mKE c1396110mKE2 = c1396110mKE;
                BrushSize brushSize = c1396110mKE2.LIZLLL;
                if (brushSize != null && (onlyUseInPicture = brushSize.getOnlyUseInPicture())) {
                    c1396110mKE2.LIZJ = false;
                    if (!onlyUseInPicture) {
                    }
                }
                arrayList.add(c1396110mKE);
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0() {
        int height;
        int width;
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        INLEMediaSettings iNLEMediaSettingsLJFF;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i3;
        int i4;
        int i5;
        SurfaceView surfaceViewLIZIZ;
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        vx0(false);
        int canvasHeightOnSurface = F0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
        int canvasWidthOnSurface = F0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        InfiniWindow infiniWindow = (InfiniWindow) CollectionsKt___CollectionsKt.getOrNull(F0().Ky(), 0);
        if (infiniWindow != null && (surfaceView2 = infiniWindow.p) != null) {
            height = surfaceView2.getHeight();
        } else {
            height = 0;
        }
        InfiniWindow infiniWindow2 = (InfiniWindow) CollectionsKt___CollectionsKt.getOrNull(F0().Ky(), 0);
        if (infiniWindow2 != null && (surfaceView = infiniWindow2.p) != null) {
            width = surfaceView.getWidth();
        } else {
            width = 0;
        }
        if ((InfiniPackDataReviewerExtKt.LJJIJIL(F0().r5().getData()) || InfiniPackDataReviewerExtKt.LJJIJLIJ(F0().r5().getData())) && height > 0) {
            i = (height - canvasHeightOnSurface) / 2;
        } else {
            i = 0;
        }
        int i6 = (width - canvasWidthOnSurface) / 2;
        C736770SoS c736770SoS = (C736770SoS) F0().f9().getValue();
        if (c736770SoS != null) {
            i2 = c736770SoS.LIZLLL;
        } else {
            i2 = 0;
        }
        if (!CreationReviewerExtKt.LLLZ(getCreationData())) {
            height = canvasHeightOnSurface;
        }
        AbstractC767230TwU activeWindow = F0().FW0().getActiveWindow();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        SurfaceView surfaceViewLIZIZ2 = null;
        marginLayoutParams3 = null;
        marginLayoutParams3 = null;
        marginLayoutParams3 = null;
        if (activeWindow != null && (surfaceViewLIZIZ = activeWindow.LIZIZ()) != null) {
            layoutParams = surfaceViewLIZIZ.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            ViewGroup.LayoutParams layoutParams2 = F0().FW0().getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                PreviewRenderInfo previewInfo = F0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = new ViewGroup.MarginLayoutParams(previewInfo.getCanvasWidthOnSurface(), previewInfo.getCanvasHeightOnSurface());
                marginLayoutParams4.leftMargin = marginLayoutParams.leftMargin + marginLayoutParams2.leftMargin;
                if (((Boolean) ToolScFixViewMarginTop.LIZ.getValue()).booleanValue()) {
                    AbstractC767230TwU activeWindow2 = F0().FW0().getActiveWindow();
                    if (activeWindow2 != null) {
                        surfaceViewLIZIZ2 = activeWindow2.LIZIZ();
                    }
                    if ((surfaceViewLIZIZ2 instanceof InfiniSurfaceView) && surfaceViewLIZIZ2 != null && surfaceViewLIZIZ2.getTag(R.id._4sq_res_0x7f0ac79c) != null) {
                        i5 = marginLayoutParams2.topMargin;
                        marginLayoutParams4.topMargin = i5;
                        marginLayoutParams4.rightMargin = marginLayoutParams.rightMargin + marginLayoutParams2.rightMargin;
                        marginLayoutParams4.bottomMargin = marginLayoutParams.bottomMargin + marginLayoutParams2.bottomMargin;
                        marginLayoutParams3 = marginLayoutParams4;
                    } else {
                        i3 = marginLayoutParams.topMargin;
                        i4 = marginLayoutParams2.topMargin;
                    }
                } else {
                    i3 = marginLayoutParams.topMargin;
                    i4 = marginLayoutParams2.topMargin;
                }
                i5 = i3 + i4;
                marginLayoutParams4.topMargin = i5;
                marginLayoutParams4.rightMargin = marginLayoutParams.rightMargin + marginLayoutParams2.rightMargin;
                marginLayoutParams4.bottomMargin = marginLayoutParams.bottomMargin + marginLayoutParams2.bottomMargin;
                marginLayoutParams3 = marginLayoutParams4;
            }
        }
        setState(new ALambdaS913S0100000_29(new C1396240mKR(i2, canvasWidthOnSurface, height, i, i6, marginLayoutParams3), 701));
        INLEMediaSession iNLEMediaSessionE0 = E0();
        if (iNLEMediaSessionE0 != null && (iNLEMediaSettingsLJFF = iNLEMediaSessionE0.LJFF()) != null) {
            iNLEMediaSettingsLJFF.LJJLJ(60);
        }
    }

    @Override // X.C0S0J
    public final void F8() throws Resources.NotFoundException, NumberFormatException {
        NLENode nLENodeMo416clone;
        NLESegmentBrushSticker nLESegmentBrushStickerLJIILJJIL;
        NLENode nLENodeMo416clone2;
        int i;
        String extra;
        int i2;
        NLESegmentBrushSticker nLESegmentBrushStickerLJIILJJIL2;
        C0UCH c0uch = (C0UCH) this.k.getValue(this, G[6]);
        if (c0uch != null) {
            c0uch.Qg1(false);
        }
        F0().rV("brush", true);
        T0(true);
        U0(false);
        if (!this.b.isAdded(I0())) {
            this.b.add(this.a, I0(), this.d);
        } else if (!this.b.isShowing(I0())) {
            this.b.show(I0());
        }
        V0();
        C2274461DtZ.LIZ(C2274291DtI.LJ(this), new ALambdaS860S0100000_29(this, 881));
        BrushEffectDownloadV2 brushEffectDownloadV2 = this.u;
        brushEffectDownloadV2.LIZJ().LJIILL(brushEffectDownloadV2.LIZIZ, true, new IFetchEffectChannelListener() { // from class: X.0mKd
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final /* bridge */ /* synthetic */ void onSuccess(EffectChannelResponse effectChannelResponse) {
            }
        });
        final BrushEffectDownloadV2 brushEffectDownloadV22 = this.u;
        brushEffectDownloadV22.LIZJ().LJJLIIIJ(brushEffectDownloadV22.LIZIZ, new IFetchEffectChannelListener() { // from class: X.0mKL
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                BrushEffectDownloadV2 brushEffectDownloadV23 = brushEffectDownloadV22;
                brushEffectDownloadV23.LJII = true;
                brushEffectDownloadV23.LIZJ().LJIILL(brushEffectDownloadV23.LIZIZ, false, new C1396200mKN(brushEffectDownloadV23));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> allCategoryEffects;
                ArrayList arrayList;
                List<Effect> total_effects;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                    brushEffectDownloadV22.getClass();
                    Map<String, C1396120mKF> mapLIZ = BrushEffectDownloadV2.LIZ(allCategoryEffects);
                    EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) CollectionsKt___CollectionsKt.firstOrNull((List) effectChannelResponse2.getCategory_responses());
                    if (effectCategoryResponse != null && (total_effects = effectCategoryResponse.getTotal_effects()) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(total_effects, 10));
                        Iterator<T> it = total_effects.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new Effect((Effect) it.next()));
                        }
                    } else {
                        arrayList = null;
                    }
                    brushEffectDownloadV22.getClass();
                    brushEffectDownloadV22.LJ.setValue(BrushEffectDownloadV2.LIZIZ(arrayList));
                    brushEffectDownloadV22.LIZLLL.setValue(mapLIZ);
                    if (effectChannelResponse2.getCategory_responses().isEmpty()) {
                        brushEffectDownloadV22.LJII = true;
                    } else {
                        brushEffectDownloadV22.LJII = false;
                    }
                    BrushEffectDownloadV2 brushEffectDownloadV23 = brushEffectDownloadV22;
                    brushEffectDownloadV23.LIZJ().LJIILL(brushEffectDownloadV23.LIZIZ, false, new C1396200mKN(brushEffectDownloadV23));
                }
            }
        });
        this.u.LIZLLL.observe(this, (Observer) this.y.getValue());
        this.u.LJ.observe(this, (Observer) this.z.getValue());
        setState(AFLambdaS387S0000000_29.get$arr$(260));
        Map map = (Map) this.B.getValue();
        InterfaceC741680SwN interfaceC741680SwNR5 = F0().r5();
        Object obj = map.get(interfaceC741680SwNR5);
        if (obj == null) {
            obj = Boolean.TRUE;
            map.put(interfaceC741680SwNR5, obj);
        }
        String strLJIIZILJ = null;
        if (((Boolean) obj).booleanValue()) {
            ((Map) this.B.getValue()).put(F0().r5(), Boolean.FALSE);
            P0();
            NLECommit nLECommitLIZLLL = F0().r5().getEditor().LIZ.LJII().LIZLLL();
            if (nLECommitLIZLLL != null) {
                nLECommitLIZLLL.getUUID();
            }
            InterfaceC1396280mKV interfaceC1396280mKVA0 = A0();
            if (interfaceC1396280mKVA0 != null && (nLESegmentBrushStickerLJIILJJIL2 = interfaceC1396280mKVA0.LJIILJJIL()) != null) {
                nLENodeMo416clone2 = nLESegmentBrushStickerLJIILJJIL2.mo416clone();
            } else {
                nLENodeMo416clone2 = null;
            }
            this.o = NLESegmentBrushSticker.LJIIIZ(nLENodeMo416clone2);
            InterfaceC1396280mKV interfaceC1396280mKVA02 = A0();
            if (interfaceC1396280mKVA02 != null && interfaceC1396280mKVA02.LJJI()) {
                NLEModel nLEModelLJIIIZ = F0().r5().getEditor().LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                NLETrackSlot nLETrackSlotLIZ = C768060Txp.LIZ(nLEModelLJIIIZ);
                if (nLETrackSlotLIZ != null) {
                    if (nLETrackSlotLIZ.hasExtra("extra_brush_color")) {
                        String extra2 = nLETrackSlotLIZ.getExtra("extra_brush_color");
                        Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
                        i = Integer.parseInt(extra2);
                    } else {
                        i = -1;
                    }
                    if (nLETrackSlotLIZ.hasExtra("extra_paint_name")) {
                        extra = nLETrackSlotLIZ.getExtra("extra_paint_name");
                    } else {
                        extra = "PENCIL";
                    }
                    if (nLETrackSlotLIZ.hasExtra("extra_stroke_progress")) {
                        String extra3 = nLETrackSlotLIZ.getExtra("extra_stroke_progress");
                        Intrinsics.checkNotNullExpressionValue(extra3, "getExtra(...)");
                        i2 = Integer.parseInt(extra3);
                    } else {
                        i2 = 20;
                    }
                    setState(new ALambdaS4S1002000_29(extra, i2, i, 1));
                }
            }
        } else {
            if (A0() == null) {
                P0();
            } else if (EnableBrushPopwindowOpt.LIZ() || F0().r5().getEditor().LIZ.LJII().LIZLLL() == null) {
                F0().r5().getEditor().LIZ.LIZJ();
                F0().r5().getEditor().LIZ.LJFF();
            }
            NLECommit nLECommitLIZLLL2 = F0().r5().getEditor().LIZ.LJII().LIZLLL();
            if (nLECommitLIZLLL2 != null) {
                nLECommitLIZLLL2.getUUID();
            }
            InterfaceC1396280mKV interfaceC1396280mKVA03 = A0();
            if (interfaceC1396280mKVA03 != null && (nLESegmentBrushStickerLJIILJJIL = interfaceC1396280mKVA03.LJIILJJIL()) != null) {
                nLENodeMo416clone = nLESegmentBrushStickerLJIILJJIL.mo416clone();
            } else {
                nLENodeMo416clone = null;
            }
            this.o = NLESegmentBrushSticker.LJIIIZ(nLENodeMo416clone);
            if (this.w) {
                Map<String, C1396120mKF> value = this.u.LIZLLL.getValue();
                if (value == null) {
                    value = MapsKt__MapsKt.emptyMap();
                }
                X0(value);
            } else {
                BrushEffectDownloadV2 brushEffectDownloadV23 = this.u;
                brushEffectDownloadV23.LJI = true;
                brushEffectDownloadV23.LIZJ().LJIILL(brushEffectDownloadV23.LIZIZ, false, new C1396190mKM(brushEffectDownloadV23));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("进入时的undo count :");
        sb.append((Object) null);
        sb.append(", uuid: ");
        InterfaceC1396280mKV interfaceC1396280mKVA04 = A0();
        if (interfaceC1396280mKVA04 != null) {
            strLJIIZILJ = interfaceC1396280mKVA04.LJIIZILJ();
        }
        sb.append(strLJIIZILJ);
        StringBuilderCache.release(sb);
    }

    public final void U0(boolean z) {
        ((Map) this.l.getValue()).put(F0().r5(), Boolean.valueOf(z));
    }

    public final void T0(boolean z) {
        if (z) {
            ((InterfaceC429780GmT) this.g.getValue(this, G[2])).zo0().LIZIZ((InterfaceC429660GmH) this.n.getValue());
        } else {
            ((InterfaceC429780GmT) this.g.getValue(this, G[2])).zo0().LIZJ((InterfaceC429660GmH) this.n.getValue());
        }
    }

    public final void vx0(boolean z) {
        C0U93 c0u93LIZLLL;
        AbstractC1373430lje abstractC1373430lje;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.e.getValue(this, G[0]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            if (z) {
                abstractC1373430lje = C1373420ljd.LIZ;
            } else {
                abstractC1373430lje = C1373290ljQ.LIZ;
            }
            c0u93LIZLLL.LJFF(abstractC1373430lje, UIAreaManagerReason.Brush);
        }
    }

    public final void X0(Map<String, C1396120mKF> map) {
        String str;
        boolean zLIZIZ;
        C1396220mKP state = getSceneStatesContainer().getState();
        String str2 = state.LIZLLL;
        int i = state.LJFF;
        int i2 = state.LJI;
        C1396120mKF c1396120mKF = map.get(str2);
        if (c1396120mKF == null || (str = c1396120mKF.LIZIZ) == null) {
            str = "";
        }
        C1396120mKF c1396120mKF2 = map.get(str2);
        boolean zAreEqual = Intrinsics.areEqual(str2, "HIGHLIGHT");
        C1396240mKR c1396240mKR = state.LIZ;
        InterfaceC1396280mKV interfaceC1396280mKVA0 = A0();
        if (interfaceC1396280mKVA0 != null) {
            interfaceC1396280mKVA0.LJIILLIIL(z0());
        }
        InterfaceC1396280mKV interfaceC1396280mKVA02 = A0();
        if (interfaceC1396280mKVA02 != null) {
            interfaceC1396280mKVA02.LJIL(Integer.valueOf(c1396240mKR.LIZIZ), Integer.valueOf(c1396240mKR.LIZJ), N0(i, str2, c1396120mKF2), i2, zAreEqual, x0(), str);
        }
        InterfaceC1396280mKV interfaceC1396280mKVA03 = A0();
        if (interfaceC1396280mKVA03 != null) {
            zLIZIZ = interfaceC1396280mKVA03.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        setState(new ALambdaS19S1110000_29((Map) map, (Map<String, C1396120mKF>) str2, (String) zLIZIZ, true));
        if (!Intrinsics.areEqual(str2, "PENCIL")) {
            BrushMobHelpKt.LJIILIIL(str2, B0(), Boolean.TRUE);
        }
        InterfaceC1396280mKV interfaceC1396280mKVA04 = A0();
        if (interfaceC1396280mKVA04 != null) {
            interfaceC1396280mKVA04.LJJII();
        }
    }

    public final void s0(boolean z) {
        InterfaceC1396280mKV interfaceC1396280mKVA0;
        if (!z) {
            if (D0() && (interfaceC1396280mKVA0 = A0()) != null && !interfaceC1396280mKVA0.LJIIJJI()) {
                BrushMobHelpKt.LIZ(B0(), D0());
                Activity activityLJ = C2274291DtI.LJ(this);
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = C739390Ssg.LIZJ(R.string.__res_0x7f110f9c);
                c1drd.LIZ.LIZ = C739390Ssg.LIZJ(R.string.__res_0x7f110f9b);
                c1drd.LIZ.LJFF = 2;
                c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f110f9a), new ACListenerS551S0100000_25(this, 3));
                c1drd.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f110cca), new ACListenerS544S0100000_17(this, 22));
                c1drd.LIZ.LJIIZILJ = false;
                CreativeStyleDialogFactory.LIZ(activityLJ, 1310, c1drd).show();
                return;
            }
            BrushMobHelpKt.LIZ(B0(), D0());
        }
        O0(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O0(boolean r14) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushUIComponentV2.O0(boolean):void");
    }

    public InfiniBrushUIComponentV2(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = R.id.cbr;
        this.b = parentScene;
        this.c = diContainer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIStateComponent#");
        sb.append(InfiniBrushUIComponentV2.class.getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.d = StringBuilderCache.release(sb);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC717540RyX.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0UCH.class);
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(545));
        this.f13203m = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 436));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 873));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(544));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(543));
        this.f13204t = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(542));
        this.u = new BrushEffectDownloadV2(diContainer);
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(627));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 871));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 872));
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(546));
        this.C = new ALambdaS860S0100000_29(this, 869);
        this.D = new ALambdaS860S0100000_29(this, 880);
        this.E = "InfiniBrushUIComponentV2";
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 876));
    }

    public final int N0(int i, String str, C1396120mKF c1396120mKF) {
        BrushSize brushSize;
        Effect effect;
        String extra = null;
        if (c1396120mKF != null && (effect = c1396120mKF.LIZJ) != null) {
            extra = effect.getExtra();
        }
        for (C1396290mKW c1396290mKW : (C1396290mKW[]) this.v.getValue()) {
            if (Intrinsics.areEqual(c1396290mKW.LIZ(), str)) {
                float f = i / 100.0f;
                if (c1396120mKF != null && c1396120mKF.LIZLLL != null) {
                    Intrinsics.checkNotNull(c1396120mKF);
                    brushSize = c1396120mKF.LIZLLL;
                    Intrinsics.checkNotNull(brushSize);
                } else {
                    if (StringExtKt.isNotNullOrEmpty(extra)) {
                        try {
                            brushSize = (BrushSize) GsonUtil.fromJson(extra, BrushSize.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bru.ui.inf89", "gstr22wid1", "java/lang/Exception", ProfileManager.VERSION);
                            brushSize = new BrushSize(c1396290mKW.LIZIZ(), c1396290mKW.LIZJ(), false, false, false);
                        }
                    } else {
                        brushSize = new BrushSize(c1396290mKW.LIZIZ(), c1396290mKW.LIZJ(), false, false, false);
                    }
                    if (c1396120mKF != null) {
                    }
                    return (int) (brushSize.getMinBrushSize() + ((brushSize.getMaxBrushSize() - brushSize.getMinBrushSize()) * f));
                }
                c1396120mKF.LIZLLL = brushSize;
                return (int) (brushSize.getMinBrushSize() + ((brushSize.getMaxBrushSize() - brushSize.getMinBrushSize()) * f));
            }
        }
        return i;
    }

    public final void t0(String str, C1396120mKF c1396120mKF, Boolean bool, boolean z) {
        setState(new ALambdaS80S1000000_29(str, 8));
        if (c1396120mKF != null) {
            setState(new ALambdaS913S0100000_29(c1396120mKF, 687));
            InterfaceC1396280mKV interfaceC1396280mKVA0 = A0();
            if (interfaceC1396280mKVA0 != null) {
                interfaceC1396280mKVA0.LJIILIIL(c1396120mKF.LIZ, c1396120mKF.LIZIZ);
            }
            int iN0 = N0(getSceneStatesContainer().getState().LJFF, str, c1396120mKF);
            InterfaceC1396280mKV interfaceC1396280mKVA02 = A0();
            if (interfaceC1396280mKVA02 != null) {
                interfaceC1396280mKVA02.LIZ(iN0);
            }
            InterfaceC1396280mKV interfaceC1396280mKVA03 = A0();
            if (interfaceC1396280mKVA03 != null) {
                interfaceC1396280mKVA03.LJIIL(str);
            }
            if (!z) {
                BrushMobHelpKt.LJIILIIL(str, B0(), bool);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Q0(final com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushUIComponentV2 r10, final java.lang.String r11, final X.C1396120mKF r12, kotlin.jvm.functions.Function0 r13, java.lang.Boolean r14, boolean r15, int r16) {
        /*
            r8 = r15
            r7 = r14
            r9 = r13
            r0 = r16 & 4
            r1 = 0
            if (r0 == 0) goto L9
            r9 = r1
        L9:
            r0 = r16 & 8
            if (r0 == 0) goto Le
            r7 = r1
        Le:
            r0 = r16 & 16
            if (r0 == 0) goto L13
            r8 = 0
        L13:
            r4 = r10
            r4.getClass()
            r6 = r12
            r5 = r11
            if (r6 == 0) goto L50
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r6.LIZJ
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.brush.BrushEffectDownloadV2 r0 = r4.u
            if (r6 == 0) goto L25
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r6.LIZJ
        L25:
            boolean r0 = r0.LIZLLL(r1)
            if (r0 != 0) goto L4a
            com.ss.android.ugc.aweme.brush.BrushEffectDownloadV2 r2 = r4.u
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r6.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushUIComponentV2$onPaintClick$1 r3 = new com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushUIComponentV2$onPaintClick$1
            r3.<init>()
            r2.getClass()
            java.lang.String r0 = "effect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0GU1 r0 = r2.LIZJ()
            r0.LJJJLZIJ(r1, r3)
            return
        L4a:
            if (r6 == 0) goto L50
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r6.LIZJ
            if (r0 != 0) goto L58
        L50:
            r4.W0()
            if (r9 == 0) goto L58
            r9.invoke()
        L58:
            r4.t0(r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushUIComponentV2.Q0(com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushUIComponentV2, java.lang.String, X.0mKF, kotlin.jvm.functions.Function0, java.lang.Boolean, boolean, int):void");
    }
}
