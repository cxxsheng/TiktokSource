package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.AbstractC2274651Dts;
import X.C0S4R;
import X.C0SLT;
import X.C0SP2;
import X.C0SP8;
import X.C0SPE;
import X.C0SPH;
import X.C0SPS;
import X.C0SPT;
import X.C0U93;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1G59;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C3058010j;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C706770RhA;
import X.C718060RzN;
import X.C724450SNc;
import X.C724810SOm;
import X.C724940SOz;
import X.C728930Sbo;
import X.C730240Sdv;
import X.C731850SgW;
import X.C736770SoS;
import X.C767190TwQ;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC724950SPa;
import X.InterfaceC729730Sd6;
import X.InterfaceC730710Seg;
import X.InterfaceC767530Twy;
import Y.AObjectS287S0100000_17;
import android.graphics.Rect;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.PreviewScene;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.textsticker.ADVEditorStickerApi;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS130S0110000_17;
import kotlin.jvm.internal.ALambdaS162S0101000_17;
import kotlin.jvm.internal.ALambdaS6S0002000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorPreviewComponent extends UISlotComponent<C0SP2, PreviewScene, C730240Sdv, C0SPS> implements InterfaceC1882870yzK, C0SP2, C0SP8, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13160m;
    public final C680160QfL n;
    public final C680160QfL o;
    public C2312821FYf p;
    public C2312821FYf q;
    public final C680160QfL r;
    public C728930Sbo s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13161t;
    public boolean u;
    public C731850SgW v;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorPreviewComponent";
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getHideAnimationRes() {
        return R.anim.__res_0x7f010125;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return R.anim.__res_0x7f010124;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        super.hide();
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        super.show();
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C730240Sdv> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 434);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SPS> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 437);
    }

    @Override // X.C0SP2
    public final void removeSticker() {
        C731850SgW c731850SgW = this.v;
        if (c731850SgW != null) {
            c731850SgW.c = null;
        }
    }

    public final InfiniGesturesApi A0() {
        return (InfiniGesturesApi) this.r.getValue(this, w[14]);
    }

    public final ADVEditorLegacyApi B0() {
        return (ADVEditorLegacyApi) this.k.getValue(this, w[9]);
    }

    public final ADVEditorStickerApi D0() {
        return (ADVEditorStickerApi) this.f13160m.getValue(this, w[11]);
    }

    public final InterfaceC767530Twy E0() {
        return (InterfaceC767530Twy) this.i.getValue(this, w[7]);
    }

    @Override // X.C0SP2
    public final void Fv() {
        InfiniGesturesApi infiniGesturesApiA0;
        C728930Sbo c728930Sbo = this.s;
        if (c728930Sbo != null && (infiniGesturesApiA0 = A0()) != null) {
            infiniGesturesApiA0.Bn0(c728930Sbo);
        }
    }

    @Override // X.C0SP2
    public final void PQ0() {
        InfiniGesturesApi infiniGesturesApiA0 = A0();
        if (infiniGesturesApiA0 != null) {
            infiniGesturesApiA0.Bn0(null);
        }
    }

    public final CreationData getCreationData() {
        return (CreationData) this.j.getValue(this, w[8]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, w[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStart();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onStop();
    }

    public final C0SPH x0() {
        return (C0SPH) this.d.getValue(this, w[2]);
    }

    public final EditStickerAdaptApi z0() {
        return (EditStickerAdaptApi) this.l.getValue(this, w[10]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (C3058010j.LIZ()) {
            x0().aY(this);
        }
        super.onDestroy();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onResume();
        whenReady(this, InterfaceC730710Seg.class, new ALambdaS901S0100000_17(this, 373));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int s0() {
        int iDc = x0().dc();
        T value = ik().f9().getValue();
        Intrinsics.checkNotNull(value);
        int i = iDc + ((C736770SoS) value).LIZLLL;
        T value2 = ik().f9().getValue();
        Intrinsics.checkNotNull(value2);
        return i - ((C736770SoS) value2).LIZIZ;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onCreate();
        x0().Y6().observe(this, new AObjectS287S0100000_17(this, 81));
        ((ADVEditorNavigationBarAPI) this.e.getValue(this, w[3])).as0().observe(this, new AObjectS287S0100000_17(this, 82));
        if (C3058010j.LIZ()) {
            x0().XN0(this);
        } else {
            t0();
        }
        C724810SOm.LIZ();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        EditStickerAdaptApi editStickerAdaptApiZ0;
        IEditPageEventsDelegate iEditPageEventsDelegateJy;
        C0SPT gestureService;
        IEditPageEventsDelegate iEditPageEventsDelegateJy2;
        C0SPT gestureService2;
        C718060RzN tag = C718060RzN.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.onPause();
        C2312821FYf c2312821FYf = this.p;
        if (c2312821FYf != null) {
            EditStickerAdaptApi editStickerAdaptApiZ02 = z0();
            if (editStickerAdaptApiZ02 != null && (iEditPageEventsDelegateJy2 = editStickerAdaptApiZ02.jy()) != null && (gestureService2 = iEditPageEventsDelegateJy2.getGestureService()) != null) {
                gestureService2.LIZ(c2312821FYf);
            }
            C2312821FYf c2312821FYf2 = this.q;
            if (c2312821FYf2 != null && (editStickerAdaptApiZ0 = z0()) != null && (iEditPageEventsDelegateJy = editStickerAdaptApiZ0.jy()) != null && (gestureService = iEditPageEventsDelegateJy.getGestureService()) != null) {
                gestureService.LIZJ(c2312821FYf2);
            }
        }
        this.p = null;
        whenReady(this, InterfaceC730710Seg.class, AFLambdaS373S0000000_17.get$arr$(124));
    }

    public final void t0() {
        C0SLT c0slt;
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = w;
        if (((C0SPE) c680150QfK.getValue(this, kPropertyArr[4])).OM0() == EditMode.SPLIT_EDIT) {
            C724940SOz c724940SOzQe0 = x0().Qe0();
            if (c724940SOzQe0 != null && (c0slt = c724940SOzQe0.LIZJ) != null) {
                c0slt.LIZIZ = Long.valueOf(SystemClock.elapsedRealtime());
            }
            B0().pX();
            B0().ja1();
            ((C0SPE) this.f.getValue(this, kPropertyArr[4])).K3(new C724450SNc(ik().fc1(), false, false), false, false);
            return;
        }
        B0().f40().getPlayer().LIZ(0L, new INLEListenerSeek() { // from class: X.0SPI
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
            public final void LIZ(int i) {
                C0SLT c0slt2;
                C724940SOz c724940SOzQe02 = this.LIZ.x0().Qe0();
                if (c724940SOzQe02 != null && (c0slt2 = c724940SOzQe02.LIZJ) != null) {
                    c0slt2.LIZIZ = Long.valueOf(SystemClock.elapsedRealtime());
                }
                this.LIZ.B0().pX();
            }
        });
        B0().ja1();
        ((C0SPE) this.f.getValue(this, kPropertyArr[4])).K3(new C724450SNc(0L, false, false), false, false);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/services/component/InfiniBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "advEditorComponent", "getAdvEditorComponent()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "advNavigationBar", "getAdvNavigationBar()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorNavigationBarAPI;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "trackPanelAPI", "getTrackPanelAPI()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "bottomBarApiV2", "getBottomBarApiV2()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorBottomBarAPIV2;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "advFilterComponent", "getAdvFilterComponent()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "legacyLogicComponent", "getLegacyLogicComponent()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "stickerAbilityApi", "getStickerAbilityApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/textsticker/ADVEditorStickerApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "shareToStoryApi", "getShareToStoryApi()Lcom/ss/android/ugc/aweme/tools/infini/forward/InfiniShareToStoryApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "subtitleApi", "getSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(ADVEditorPreviewComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
    }

    @Override // X.C0SP2
    public final void Cm(boolean z) {
        this.f13161t = z;
    }

    @Override // X.C0SP8
    public final void O(BehaviorSubject<Unit> listenerTask) {
        C0U93 c0u93LIZLLL;
        Intrinsics.checkNotNullParameter(listenerTask, "listenerTask");
        InterfaceC767530Twy interfaceC767530TwyE0 = E0();
        if (interfaceC767530TwyE0 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyE0)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.ADVANCE_EDITOR);
        }
        ik().r5().getEditor().LJIIJ().LJJIII().LIZ(!this.u);
        F0(new ALambdaS848S0100000_17(listenerTask, (BehaviorSubject<Unit>) 436), false);
    }

    @Override // X.C0SP8
    public final void LLJZIJLIL(BehaviorSubject<Unit> listenerTask) {
        C0U93 c0u93LIZLLL;
        Intrinsics.checkNotNullParameter(listenerTask, "listenerTask");
        InterfaceC767530Twy interfaceC767530TwyE0 = E0();
        if (interfaceC767530TwyE0 != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyE0)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.ADVANCE_EDITOR);
        }
        t0();
        this.u = ik().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getDisableSeekAfterPrepare();
        ik().r5().getEditor().LJIIJ().LJJIII().LIZ(false);
        F0(new ALambdaS848S0100000_17(listenerTask, (BehaviorSubject<Unit>) 435), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorPreviewComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniBusinessRootApi.class);
        this.d = C680170QfM.LIZ(diContainer, C0SPH.class);
        this.e = C680170QfM.LIZ(diContainer, ADVEditorNavigationBarAPI.class);
        this.f = C680170QfM.LIZ(diContainer, C0SPE.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC724950SPa.class);
        this.h = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.j = C680170QfM.LIZ(diContainer, CreationData.class);
        this.k = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.l = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.f13160m = C680170QfM.LIZIZ(diContainer, ADVEditorStickerApi.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC729730Sd6.class);
        this.o = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
        this.r = C680170QfM.LIZIZ(diContainer, InfiniGesturesApi.class);
        this.f13161t = true;
    }

    public final void F0(Function0 function0, boolean z) {
        int iOe;
        LiveData<Boolean> liveDataLIZLLL;
        LiveData<Boolean> liveDataLIZLLL2;
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = w;
        InfiniFilterApi infiniFilterApi = (InfiniFilterApi) c680160QfL.getValue(this, kPropertyArr[6]);
        int iS0 = 0;
        if (infiniFilterApi != null && (liveDataLIZLLL2 = infiniFilterApi.LIZLLL()) != null && Intrinsics.areEqual(liveDataLIZLLL2.getValue(), Boolean.TRUE)) {
            InfiniFilterApi infiniFilterApi2 = (InfiniFilterApi) this.h.getValue(this, kPropertyArr[6]);
            if (infiniFilterApi2 != null) {
                iOe = infiniFilterApi2.Rh();
            } else {
                iOe = 0;
            }
        } else {
            iOe = x0().Oe();
        }
        InfiniFilterApi infiniFilterApi3 = (InfiniFilterApi) this.h.getValue(this, kPropertyArr[6]);
        if (infiniFilterApi3 == null || (liveDataLIZLLL = infiniFilterApi3.LIZLLL()) == null || !Intrinsics.areEqual(liveDataLIZLLL.getValue(), Boolean.TRUE)) {
            iS0 = s0();
        }
        Pair<Integer, Integer> pairSX = SX(null, Integer.valueOf(iOe), Integer.valueOf(iS0));
        if (z) {
            C767190TwQ c767190TwQ = new C767190TwQ(false, pairSX.getFirst().intValue(), pairSX.getSecond().intValue(), 200L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, true, false, null, 245744);
            int iOe2 = iOe - x0().Oe();
            if (iOe2 > 0) {
                x0().lq0(iOe2);
            }
            if (C0S4R.LIZ()) {
                whenReady(this, InterfaceC730710Seg.class, new ALambdaS6S0002000_17(pairSX.getFirst().intValue(), pairSX.getSecond().intValue() - ik().vH0(), 1));
            }
            ik().rL(null, c767190TwQ, true, function0);
            return;
        }
        C767190TwQ c767190TwQ2 = new C767190TwQ(true, 0.0f, 0.0f, 200L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, true, !C3058010j.LIZ(), null, 212976);
        if (C0S4R.LIZ()) {
            whenReady(this, InterfaceC730710Seg.class, new ALambdaS6S0002000_17(-pairSX.getFirst().intValue(), (-pairSX.getSecond().intValue()) + ik().vH0(), 1));
        }
        ik().rL(null, c767190TwQ2, true, function0);
    }

    @Override // X.C0SP2
    public final Pair<Integer, Integer> SX(Integer num, Integer num2, Integer num3) {
        int iP80;
        int iOe;
        int iS0;
        float fWidth;
        float f;
        if (num != null) {
            iP80 = num.intValue();
        } else {
            iP80 = x0().P80();
        }
        if (num2 != null) {
            iOe = num2.intValue();
        } else {
            iOe = x0().Oe();
        }
        if (num3 != null) {
            iS0 = num3.intValue();
        } else {
            iS0 = s0();
        }
        Rect rectK20 = ik().k20();
        int iLJIIIZ = C706770RhA.LJIIIZ(C2274291DtI.LJ(this));
        if (iLJIIIZ - (iP80 * 2) > rectK20.width()) {
            fWidth = rectK20.width();
        } else {
            fWidth = iLJIIIZ - (iP80 * 2.0f);
        }
        float f2 = (fWidth / 9) * 16;
        float f3 = iOe;
        float f4 = iS0;
        float fIntValue = (((InfiniBusinessRootApi) this.c.getValue(this, w[1])).getRootSize().getSecond().intValue() - f3) - f4;
        if (fIntValue > f2) {
            f = 1.0f;
        } else {
            f = fIntValue / f2;
        }
        float f5 = (fIntValue - (f2 * f)) / 2.0f;
        return TuplesKt.to(Integer.valueOf((int) (f4 + f5)), Integer.valueOf((int) (f5 + f3)));
    }

    public static void u0(ADVEditorPreviewComponent aDVEditorPreviewComponent, boolean z, Integer num, Integer num2, boolean z2, int i) {
        long j;
        int iOe;
        int iS0;
        boolean z3 = z2;
        Integer num3 = null;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) == 0) {
            num3 = num2;
        }
        if ((i & 8) != 0) {
            j = 200;
        } else {
            j = 0;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        if (z) {
            Pair<Integer, Integer> pairSX = aDVEditorPreviewComponent.SX(null, Integer.valueOf(aDVEditorPreviewComponent.x0().Oe()), Integer.valueOf(aDVEditorPreviewComponent.s0()));
            aDVEditorPreviewComponent.x0().lq0(0);
            aDVEditorPreviewComponent.ik().rL(null, new C767190TwQ(false, pairSX.getFirst().intValue(), pairSX.getSecond().intValue(), j, null, false, 0.0f, 0, 0.0f, false, false, false, 0, true, false, null, 245744), true, new ALambdaS130S0110000_17(z3, aDVEditorPreviewComponent, 7));
            return;
        }
        if (num != null) {
            aDVEditorPreviewComponent.getClass();
            iOe = num.intValue();
        } else {
            iOe = aDVEditorPreviewComponent.x0().Oe();
        }
        if (num3 != null) {
            iS0 = num3.intValue();
        } else {
            iS0 = aDVEditorPreviewComponent.s0();
        }
        Pair<Integer, Integer> pairSX2 = aDVEditorPreviewComponent.SX(null, Integer.valueOf(iOe), Integer.valueOf(iS0));
        int iOe2 = iOe - aDVEditorPreviewComponent.x0().Oe();
        if (iOe2 > 0) {
            if (z3) {
                ThreadExtensionKt.postOnUIThread(300L, new ALambdaS162S0101000_17(aDVEditorPreviewComponent, iOe2, 1));
            } else {
                aDVEditorPreviewComponent.x0().lq0(iOe2);
            }
        }
        aDVEditorPreviewComponent.ik().rL(null, new C767190TwQ(false, pairSX2.getFirst().intValue(), pairSX2.getSecond().intValue(), j, null, false, 0.0f, 0, 0.0f, false, false, false, 0, true, false, null, 245744), true, null);
    }
}
