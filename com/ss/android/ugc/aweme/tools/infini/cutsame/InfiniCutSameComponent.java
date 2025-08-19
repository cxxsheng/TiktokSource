package com.ss.android.ugc.aweme.tools.infini.cutsame;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0GR3;
import X.C0GX3;
import X.C0K3U;
import X.C0RK7;
import X.C0S9C;
import X.C0S9K;
import X.C0SA0;
import X.C0SH0;
import X.C0SH3;
import X.C0SH6;
import X.C0SH7;
import X.C0U93;
import X.C0UCM;
import X.C0WQY;
import X.C1097530eYe;
import X.C1097540eYf;
import X.C1356410lIC;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1377880lqp;
import X.C1378090lrA;
import X.C1378310lrW;
import X.C1378490lro;
import X.C1378510lrq;
import X.C1378520lrr;
import X.C1378540lrt;
import X.C1378550lru;
import X.C2274291DtI;
import X.C427620Giz;
import X.C501510Jes;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C712100Rpl;
import X.C723090SHw;
import X.C767190TwQ;
import X.C768780Tyz;
import X.InterfaceC1097720eYx;
import X.InterfaceC1377840lql;
import X.InterfaceC1378110lrC;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC716890RxU;
import X.InterfaceC730710Seg;
import X.InterfaceC767530Twy;
import Y.AObjectS155S0100000_17;
import Y.AObjectS156S0100000_18;
import Y.AObjectS166S0100000_29;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.lifecycle.Lifecycle;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import cn.everphoto.template_panel.viewModel.CutSameTemplateViewModel;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cutsame.helper.InfiniCutSameMobHelper;
import com.ss.android.ugc.aweme.tools.infini.cutsame.helper.InfiniCutSameMonitorHelper;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class InfiniCutSameComponent extends UISlotComponent<C0S9K, C1378550lru, C1378540lrt, Unit> implements C0S9K, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] D;
    public final Function0<Unit> A;
    public final C694510R5y<CutSameEditData> B;
    public boolean C;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680150QfK j;
    public C1378490lro k;
    public C1378490lro l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13261m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public InfiniCutSameComponent$initData$1 q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f13262t;
    public final C0S9C u;
    public boolean v;
    public boolean w;
    public C0GX3 x;
    public final String y;
    public final Function0<C1378540lrt> z;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.C0S9K
    public final C694510R5y Bd0() {
        return this.B;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1378540lrt> getDefaultStates() {
        return this.z;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.y;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<Unit> getSceneActions() {
        return this.A;
    }

    public final CutSameTemplateViewModel A0() {
        return (CutSameTemplateViewModel) this.n.getValue();
    }

    public final InfiniWindowsPreviewApi B0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, D[0]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f13262t.getValue(this, D[8]);
    }

    public final InterfaceC429780GmT t0() {
        return (InterfaceC429780GmT) this.g.getValue(this, D[4]);
    }

    public final CutSameMaterialViewModel u0() {
        return (CutSameMaterialViewModel) this.o.getValue();
    }

    public final C0SH7 x0() {
        return (C0SH7) this.h.getValue(this, D[5]);
    }

    public final C1377880lqp z0() {
        return (C1377880lqp) this.f13261m.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        InterfaceC1377840lql interfaceC1377840lql;
        super.onStop();
        if (Intrinsics.areEqual(z0().f3287t.getValue(), Boolean.TRUE) && (interfaceC1377840lql = z0().d) != null) {
            interfaceC1377840lql.LJIJJ();
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (CreationReviewerExtKt.LLLF(getCreationData())) {
            this.C = getCreationData().fromDraft();
            x0().dg0().observe(this, new C0K3U(new ALambdaS902S0100000_18(this, 543)));
        }
        CutSameTemplateViewModel cutSameTemplateViewModelA0 = A0();
        ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 456);
        cutSameTemplateViewModelA0.getClass();
        cutSameTemplateViewModelA0.w = aLambdaS901S0100000_17;
        A0().y = 3;
        B0().r5().getEditor().LJIJJ.invoke().LJIIJ().P0(new INLEListenerCommon() { // from class: com.ss.android.ugc.aweme.tools.infini.cutsame.InfiniCutSameComponent.onCreate.3
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
            public final void LLIIIL(int i, long j, float f, String str) {
                EpTemplateWrapper epTemplateWrapper;
                if (i == 4256 && (epTemplateWrapper = InfiniCutSameComponent.this.A0().i) != null) {
                    CreativeMonitorExperiment.LJII("cut_same_template_loading_first_frame", new ALambdaS502S0200000_29(InfiniCutSameComponent.this, epTemplateWrapper, 152));
                }
            }
        });
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        InterfaceC1377840lql interfaceC1377840lql;
        super.onResume();
        EpTemplateWrapper epTemplateWrapper = A0().i;
        if (epTemplateWrapper != null && !Intrinsics.areEqual(z0().f3287t.getValue(), Boolean.FALSE) && (interfaceC1377840lql = z0().d) != null) {
            interfaceC1377840lql.LJJ(A0().bl1(epTemplateWrapper.getId()), B0().Op0() / 1000, Long.valueOf(epTemplateWrapper.getId()), epTemplateWrapper.getMeta());
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniCutSameComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniCutSameComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniCutSameComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniCutSameComponent.class, "infiniNextApi", "getInfiniNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniCutSameComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniCutSameComponent.class, "musicAudioApi", "getMusicAudioApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniCutSameComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniCutSameComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniCutSameComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl9);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public final void s0() {
        this.v = true;
        this.w = false;
        z0().k.setValue(Boolean.TRUE);
        if (z0().Zk1().LIZJ) {
            CreationReviewerExtKt.LJLILLLLZI(getCreationData()).setSvRecommendTemplateList(GsonProtectorUtils.toJson(GsonUtil.getGson(), A0().n));
            MvThemeCreationData mvThemeCreationData = getCreationData().getMvThemeCreationData();
            if (mvThemeCreationData != null) {
                mvThemeCreationData.commit();
            }
        }
        C0GX3 c0gx3 = this.x;
        if (c0gx3 != null) {
            InfiniCutSameComponent$initData$1 infiniCutSameComponent$initData$1 = this.q;
            if (infiniCutSameComponent$initData$1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mKeyDownListener");
                infiniCutSameComponent$initData$1 = null;
            }
            c0gx3.LJJIJIIJIL(infiniCutSameComponent$initData$1);
        }
        t0().zo0().LIZJ((C1378520lrr) this.r.getValue());
        t0().ii1().LIZJ((C0SA0) this.s.getValue());
        if (!B0().isPlaying()) {
            B0().rW(C1097530eYe.LIZIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28, types: [com.ss.android.ugc.aweme.tools.infini.cutsame.InfiniCutSameComponent$initData$1] */
    @Override // X.C0S9K
    public final void LJJLIIIJ() {
        C0GX3 c0gx3;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        AVMusic aVMusic;
        long j;
        long j2;
        long j3;
        float fFloatValue;
        float fFloatValue2;
        float f;
        boolean z;
        String strB6;
        EditRootScene editRootScene;
        InterfaceC716890RxU interfaceC716890RxULLLLIILLL;
        AVMusic aVMusic2;
        long j4;
        long j5;
        long j6;
        float fFloatValue3;
        float f2;
        boolean z2;
        show();
        if (z0().Zk1().LJIILL && !getCreationData().fromDraft()) {
            C427620Giz.LIZ();
        }
        Intent intent = new Intent();
        CameraComponentModel cameraComponentModel = new CameraComponentModel();
        ShortVideoContext shortVideoContext = new ShortVideoContext(cameraComponentModel);
        shortVideoContext.f12357Y = getCreationData().getEditReportModel();
        shortVideoContext.LJJJJZI(getCreationData().getEditContextModel().getCreationId());
        shortVideoContext.x2 = getCreationData().getEditContextModel().getShootMode();
        shortVideoContext.F5 = CreationReviewerExtKt.LJLILLLLZI(getCreationData());
        cameraComponentModel.I = shortVideoContext.F;
        intent.putExtra("key_short_video_context", shortVideoContext);
        intent.putExtra("key_choose_scene", 5);
        intent.putExtra("mv_enter_method", "change_content");
        intent.putExtra("key_album_support_live_photo", false);
        intent.putExtra("key_album_add_live_photo_tab", false);
        InfiniCutSameMobHelper infiniCutSameMobHelper = new InfiniCutSameMobHelper(getCreationData(), new ALambdaS860S0100000_29(this, 898));
        C1377880lqp c1377880lqpZ0 = z0();
        C1378090lrA c1378090lrA = new C1378090lrA();
        c1377880lqpZ0.getClass();
        c1377880lqpZ0.c = c1378090lrA;
        z0().d = infiniCutSameMobHelper;
        A0().l = infiniCutSameMobHelper;
        CutSameTemplateViewModel cutSameTemplateViewModelA0 = A0();
        C1097540eYf c1097540eYf = new C1097540eYf();
        cutSameTemplateViewModelA0.getClass();
        cutSameTemplateViewModelA0.b = c1097540eYf;
        u0().e = infiniCutSameMobHelper;
        CutSameMaterialViewModel cutSameMaterialViewModelU0 = u0();
        cutSameMaterialViewModelU0.getClass();
        cutSameMaterialViewModelU0.b = intent;
        A0().c = new C1378510lrq();
        A0().f5123m = new InfiniCutSameMonitorHelper(getCreationData());
        this.q = new C0GR3() { // from class: com.ss.android.ugc.aweme.tools.infini.cutsame.InfiniCutSameComponent$initData$1
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.setState(AFLambdaS387S0000000_29.get$arr$(272));
                    return true;
                }
                return false;
            }
        };
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        if (componentCallbacks2LJ instanceof C0GX3) {
            c0gx3 = (C0GX3) componentCallbacks2LJ;
        } else {
            c0gx3 = null;
        }
        this.x = c0gx3;
        if (!this.p) {
            this.p = true;
            CutSameTemplateViewModel cutSameTemplateViewModelA02 = A0();
            ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(this, 455);
            cutSameTemplateViewModelA02.getClass();
            cutSameTemplateViewModelA02.w = aLambdaS901S0100000_17;
            A0().R.observe(this, new C0K3U(new ALambdaS913S0100000_29(this, 745)));
            z0().r.observe(this, new AObjectS166S0100000_29(this, 222));
            z0().B.observe(this, new AObjectS166S0100000_29(this, 223));
            z0().f3287t.observe(this, new C0K3U(new ALambdaS913S0100000_29(this, 746)));
            z0().z.observe(this, new AObjectS156S0100000_18(this, 6));
            A0().P.observe(this, new AObjectS155S0100000_17(this, 50));
            A0().H.observe(this, new AObjectS166S0100000_29(this, 224));
            A0().f5121J.observe(this, new C0K3U(new ALambdaS913S0100000_29(this, 747)));
            A0().L.observe(this, new AObjectS166S0100000_29(this, 219));
            A0().S.observe(this, new AObjectS156S0100000_18(this, 5));
            A0().U.observe(this, new C0K3U(AFLambdaS387S0000000_29.get$arr$(273)));
            A0().W.observe(this, new C0K3U(new ALambdaS913S0100000_29(this, 743)));
            u0().p.observe(this, new AObjectS166S0100000_29(this, 220));
            ((InfiniNextApi) this.f.getValue(this, D[3])).e5().observe(this, new AObjectS166S0100000_29(this, 221));
            B0().L40().observe(this, new C0K3U(new ALambdaS913S0100000_29(this, 744)));
        }
        C1377880lqp c1377880lqpZ02 = z0();
        c1377880lqpZ02.g = true;
        c1377880lqpZ02.i.setValue(new Pair<>(Boolean.TRUE, 300L));
        t0().zo0().LIZIZ((C1378520lrr) this.r.getValue());
        t0().ii1().LIZIZ((C0SA0) this.s.getValue());
        if (CreationReviewerExtKt.LJLJI(getCreationData()) == 2 || CreationReviewerExtKt.LJLJI(getCreationData()) == -1 || CreationReviewerExtKt.LJLJI(getCreationData()) == 3) {
            C723090SHw c723090SHw = (C723090SHw) x0().dg0().getValue();
            Float f3 = (Float) x0().nZ0().getValue();
            Float f4 = (Float) x0().Zu0().getValue();
            if (c723090SHw != null) {
                infiniMusicPlayInfo = c723090SHw.LIZJ;
            } else {
                infiniMusicPlayInfo = null;
            }
            if (c723090SHw != null) {
                aVMusic = c723090SHw.LIZ;
            } else {
                aVMusic = null;
            }
            if (infiniMusicPlayInfo != null) {
                j = infiniMusicPlayInfo.LIZ;
                j2 = infiniMusicPlayInfo.LIZ + infiniMusicPlayInfo.LIZIZ;
                j3 = infiniMusicPlayInfo.LIZIZ;
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            float fFloatValue4 = 1.0f;
            if (f3 != null) {
                fFloatValue = f3.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            if (f4 != null) {
                fFloatValue2 = f4.floatValue();
            } else {
                fFloatValue2 = 1.0f;
            }
            if (infiniMusicPlayInfo != null) {
                f = infiniMusicPlayInfo.LIZ;
                z = infiniMusicPlayInfo.LIZJ;
            } else {
                f = 0.0f;
                z = false;
            }
            this.k = new C1378490lro(aVMusic, j, j2, j3, fFloatValue, fFloatValue2, f, z);
            if (A0().f == -1) {
                if (c723090SHw != null) {
                    aVMusic2 = c723090SHw.LIZ;
                } else {
                    aVMusic2 = null;
                }
                if (infiniMusicPlayInfo != null) {
                    j4 = infiniMusicPlayInfo.LIZ;
                    j5 = infiniMusicPlayInfo.LIZ + infiniMusicPlayInfo.LIZIZ;
                    j6 = infiniMusicPlayInfo.LIZIZ;
                } else {
                    j4 = 0;
                    j5 = 0;
                    j6 = 0;
                }
                if (f3 != null) {
                    fFloatValue3 = f3.floatValue();
                } else {
                    fFloatValue3 = 1.0f;
                }
                if (f4 != null) {
                    fFloatValue4 = f4.floatValue();
                }
                if (infiniMusicPlayInfo != null) {
                    f2 = infiniMusicPlayInfo.LIZ;
                    z2 = infiniMusicPlayInfo.LIZJ;
                } else {
                    f2 = 0.0f;
                    z2 = false;
                }
                this.l = new C1378490lro(aVMusic2, j4, j5, j6, fFloatValue3, fFloatValue4, f2, z2);
            }
            try {
                AbstractC2274651Dts abstractC2274651Dts = this.a;
                if ((abstractC2274651Dts instanceof EditRootScene) && (editRootScene = (EditRootScene) abstractC2274651Dts) != null && (interfaceC716890RxULLLLIILLL = editRootScene.LLLLIILLL()) != null) {
                    strB6 = interfaceC716890RxULLLLIILLL.b6();
                } else {
                    strB6 = null;
                }
                TextUtils.isEmpty(strB6);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cut1.inf70", "span", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniCutSameComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.e = C680170QfM.LIZ(diContainer, C0UCM.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.h = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.i = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
        this.f13261m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1008));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1009));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1007));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 899));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 552));
        this.f13262t = C680170QfM.LIZ(diContainer, CreationData.class);
        this.u = new C0S9C();
        this.y = "InfiniCutSameComponent";
        this.z = AFLambdaS327S0000000_29.get$arr$(644);
        this.A = AFLambdaS327S0000000_29.get$arr$(645);
        this.B = new C694510R5y<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0(final AVMusic aVMusic, final C1378490lro c1378490lro) {
        List arrayList;
        long j;
        boolean z;
        boolean z2;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        float[] musicWavePointArray;
        if (aVMusic == null) {
            if (getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                ToolsLogUtil.e(C0RK7.LIZIZ, "InfiniCutSameComponent should updateMusic but lifecycle is DESTROYED");
                return;
            } else {
                C501510Jes.LIZ(300L, new ALambdaS848S0100000_17(this, 553));
                x0().Rq0(null, true);
                return;
            }
        }
        if (aVMusic.getMusicWaveData() != null) {
            AVMusicWaveBean aVMusicWaveBeanLIZ = C0SH0.LIZ(aVMusic);
            if (aVMusicWaveBeanLIZ == null || (musicWavePointArray = aVMusicWaveBeanLIZ.getMusicWavePointArray()) == null || (arrayList = ArraysKt___ArraysKt.toList(musicWavePointArray)) == null) {
                arrayList = new ArrayList();
            }
            C0SH7 c0sh7X0 = x0();
            if (c1378490lro != null) {
                j = c1378490lro.LIZIZ;
            } else {
                j = 0;
            }
            long j2 = aVMusic.duration;
            if (c1378490lro != null) {
                z = c1378490lro.LJII;
            } else {
                z = false;
            }
            C723090SHw c723090SHw = (C723090SHw) x0().dg0().getValue();
            if (c723090SHw != null && (infiniMusicPlayInfo = c723090SHw.LIZJ) != null) {
                z2 = infiniMusicPlayInfo.LIZLLL;
            } else {
                z2 = false;
            }
            c0sh7X0.Rq0(new C723090SHw(aVMusic, arrayList, new InfiniMusicPlayInfo(j, j2, z, z2, 0)), true);
            return;
        }
        if (aVMusic.path != null) {
            C0SH0.LIZLLL(aVMusic.path, new C0SH3() { // from class: X.0lrn
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C0SH3
                public final void LIZ(AVMusicWaveBean aVMusicWaveBean) {
                    List arrayList2;
                    long j3;
                    boolean z3;
                    boolean z4;
                    InfiniMusicPlayInfo infiniMusicPlayInfo2;
                    float[] musicWavePointArray2;
                    if (aVMusicWaveBean == null || (musicWavePointArray2 = aVMusicWaveBean.getMusicWavePointArray()) == null || (arrayList2 = ArraysKt___ArraysKt.toList(musicWavePointArray2)) == null) {
                        arrayList2 = new ArrayList();
                    }
                    C0SH7 c0sh7X02 = this.LIZ.x0();
                    AVMusic aVMusic2 = aVMusic;
                    C1378490lro c1378490lro2 = c1378490lro;
                    if (c1378490lro2 != null) {
                        j3 = c1378490lro2.LIZIZ;
                    } else {
                        j3 = 0;
                    }
                    long j4 = aVMusic.duration;
                    if (c1378490lro2 != null) {
                        z3 = c1378490lro2.LJII;
                    } else {
                        z3 = false;
                    }
                    C723090SHw c723090SHw2 = (C723090SHw) this.LIZ.x0().dg0().getValue();
                    if (c723090SHw2 != null && (infiniMusicPlayInfo2 = c723090SHw2.LIZJ) != null) {
                        z4 = infiniMusicPlayInfo2.LIZLLL;
                    } else {
                        z4 = false;
                    }
                    c0sh7X02.Rq0(new C723090SHw(aVMusic2, arrayList2, new InfiniMusicPlayInfo(j3, j4, z3, z4, 0)), true);
                }
            });
        }
    }

    public final void F0(long j, boolean z) {
        C0U93 c0u93LIZLLL;
        AbstractC1373430lje abstractC1373430lje;
        boolean z2 = true;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.d.getValue(this, D[1]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            if (z) {
                abstractC1373430lje = C1373420ljd.LIZ;
            } else {
                abstractC1373430lje = C1373290ljQ.LIZ;
            }
            c0u93LIZLLL.LJFF(abstractC1373430lje, UIAreaManagerReason.CutSame);
        }
        if (!z) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiB0 = B0();
            float fLIZ = C0WQY.LIZ(56.0f);
            if (z0().Zk1().LIZJ || !C1356410lIC.LIZ(z0().Zk1())) {
                z2 = false;
            }
            infiniWindowsPreviewApiB0.rL(null, new C767190TwQ(false, fLIZ, C1378310lrW.LIZ(z0().Zk1().LJIILLIIL, z2, z0().Zk1().LJIILL), j, UIAreaManagerReason.CutSame, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262112), true, null);
            return;
        }
        B0().rL(null, new C767190TwQ(true, 0.0f, 0.0f, j, UIAreaManagerReason.CutSame, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262112), true, null);
    }

    public final void D0(float f, int i) {
        EditRootScene editRootScene;
        InterfaceC716890RxU interfaceC716890RxULLLLIILLL;
        float f2;
        AVMusic aVMusic;
        InterfaceC1377840lql interfaceC1377840lql;
        AVMusic aVMusic2;
        InterfaceC1378110lrC interfaceC1378110lrC = A0().c;
        if (interfaceC1378110lrC != null) {
            interfaceC1378110lrC.i("CutSameAccess", "start playing template model");
        }
        InterfaceC1097720eYx interfaceC1097720eYxBl1 = z0().bl1();
        C712100Rpl.LIZ(interfaceC1097720eYxBl1.getModel());
        InterfaceC1378110lrC interfaceC1378110lrC2 = A0().c;
        if (interfaceC1378110lrC2 != null) {
            interfaceC1378110lrC2.i("CutSameAccess", "start setWidthHeight");
        }
        interfaceC1097720eYxBl1.LJFF(f);
        InterfaceC1378110lrC interfaceC1378110lrC3 = A0().c;
        if (interfaceC1378110lrC3 != null) {
            interfaceC1378110lrC3.i("CutSameAccess", "start getSmartVideoType");
        }
        InterfaceC1378110lrC interfaceC1378110lrC4 = A0().c;
        if (interfaceC1378110lrC4 != null) {
            interfaceC1378110lrC4.i("CutSameAccess", "start prepare");
        }
        interfaceC1097720eYxBl1.prepare();
        InterfaceC1378110lrC interfaceC1378110lrC5 = A0().c;
        if (interfaceC1378110lrC5 != null) {
            interfaceC1378110lrC5.i("CutSameAccess", "before startPlay");
        }
        z0().u.setValue(Boolean.TRUE);
        z0().cl1(true, true);
        InterfaceC1097720eYx interfaceC1097720eYxBl12 = z0().bl1();
        int iLJLJI = CreationReviewerExtKt.LJLJI(getCreationData());
        if (iLJLJI != -1 && iLJLJI != 2) {
            if (iLJLJI == 3) {
                C0SH7 c0sh7X0 = x0();
                VEVolumeChangeOp vEVolumeChangeOpOfVoice = VEVolumeChangeOp.ofVoice(0.0f);
                Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice, "ofVoice(...)");
                c0sh7X0.eV0(vEVolumeChangeOpOfVoice);
                NLEModel model = interfaceC1097720eYxBl12.getModel();
                if (model != null) {
                    C712100Rpl.LIZIZ(model, 0.0f);
                }
                C1378490lro c1378490lro = this.k;
                if (c1378490lro != null) {
                    aVMusic2 = c1378490lro.LIZ;
                } else {
                    aVMusic2 = null;
                }
                interfaceC1097720eYxBl12.getDuration();
                E0(aVMusic2, this.k);
            }
        } else {
            float f3 = 1.0f;
            if (i == 0) {
                C0SH7 c0sh7X02 = x0();
                C1378490lro c1378490lro2 = this.k;
                if (c1378490lro2 != null) {
                    f2 = c1378490lro2.LJFF;
                } else {
                    f2 = 1.0f;
                }
                VEVolumeChangeOp vEVolumeChangeOpOfVoice2 = VEVolumeChangeOp.ofVoice(f2);
                Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice2, "ofVoice(...)");
                c0sh7X02.eV0(vEVolumeChangeOpOfVoice2);
                NLEModel model2 = interfaceC1097720eYxBl12.getModel();
                if (model2 != null) {
                    C1378490lro c1378490lro3 = this.k;
                    if (c1378490lro3 != null) {
                        f3 = c1378490lro3.LJFF;
                    }
                    C712100Rpl.LIZIZ(model2, f3);
                }
                InterfaceC1378110lrC interfaceC1378110lrC6 = A0().c;
                if (interfaceC1378110lrC6 != null) {
                    interfaceC1378110lrC6.i("CutSameAccess", "start changeVolumeImmediate");
                }
                if (this.k != null) {
                    InterfaceC1378110lrC interfaceC1378110lrC7 = A0().c;
                    if (interfaceC1378110lrC7 != null) {
                        interfaceC1378110lrC7.i("CutSameAccess", "start updateMusic");
                    }
                    C1378490lro c1378490lro4 = this.k;
                    if (c1378490lro4 != null) {
                        aVMusic = c1378490lro4.LIZ;
                    } else {
                        aVMusic = null;
                    }
                    interfaceC1097720eYxBl12.getDuration();
                    E0(aVMusic, this.k);
                }
            } else {
                InterfaceC1378110lrC interfaceC1378110lrC8 = A0().c;
                if (interfaceC1378110lrC8 != null) {
                    interfaceC1378110lrC8.i("CutSameAccess", "start set volume");
                }
                C0SH7 c0sh7X03 = x0();
                VEVolumeChangeOp vEVolumeChangeOpOfVoice3 = VEVolumeChangeOp.ofVoice(1.0f);
                Intrinsics.checkNotNullExpressionValue(vEVolumeChangeOpOfVoice3, "ofVoice(...)");
                c0sh7X03.eV0(vEVolumeChangeOpOfVoice3);
                NLEModel model3 = interfaceC1097720eYxBl12.getModel();
                if (model3 != null) {
                    C712100Rpl.LIZIZ(model3, 1.0f);
                }
                InterfaceC1378110lrC interfaceC1378110lrC9 = A0().c;
                if (interfaceC1378110lrC9 != null) {
                    interfaceC1378110lrC9.i("CutSameAccess", "start changeVolumeImmediate");
                }
                InterfaceC1378110lrC interfaceC1378110lrC10 = A0().c;
                if (interfaceC1378110lrC10 != null) {
                    interfaceC1378110lrC10.i("CutSameAccess", "start updateMusic");
                }
                interfaceC1097720eYxBl12.getDuration();
                E0(null, null);
                InterfaceC1378110lrC interfaceC1378110lrC11 = A0().c;
                if (interfaceC1378110lrC11 != null) {
                    interfaceC1378110lrC11.i("CutSameAccess", "start clearMusic");
                }
                AbstractC2274651Dts abstractC2274651Dts = this.a;
                if ((abstractC2274651Dts instanceof EditRootScene) && (editRootScene = (EditRootScene) abstractC2274651Dts) != null && (interfaceC716890RxULLLLIILLL = editRootScene.LLLLIILLL()) != null) {
                    interfaceC716890RxULLLLIILLL.LIZ();
                }
            }
        }
        z0().f = true;
        C0SH6 lyricStickerApi = ((InterfaceC730710Seg) this.j.getValue(this, D[7])).hf0().getLyricStickerApi();
        if (lyricStickerApi != null) {
            lyricStickerApi.is0();
        }
        EpTemplateWrapper epTemplateWrapper = A0().i;
        if (epTemplateWrapper != null && (interfaceC1377840lql = z0().d) != null) {
            interfaceC1377840lql.LJJ(A0().bl1(epTemplateWrapper.getId()), B0().Op0() / 1000, Long.valueOf(epTemplateWrapper.getId()), epTemplateWrapper.getMeta());
        }
        CreationReviewerExtKt.LJLIL(getCreationData()).put("mv_is_auto_export", ProfileManager.VERSION);
        StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) this.b.LJIILIIL(null, StaticImageVideoAutoMusicLoader.class);
        if (staticImageVideoAutoMusicLoader != null) {
            staticImageVideoAutoMusicLoader.LJIIJJI = true;
        }
    }
}
