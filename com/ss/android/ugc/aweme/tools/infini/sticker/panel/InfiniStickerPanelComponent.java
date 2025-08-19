package com.ss.android.ugc.aweme.tools.infini.sticker.panel;

import X.AbstractC2274651Dts;
import X.C0SAC;
import X.C0SPL;
import X.C0T61;
import X.C0U93;
import X.C1372940lir;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1380300luj;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C759160TjT;
import X.C768780Tyz;
import X.InterfaceC1375510ln0;
import X.InterfaceC1882870yzK;
import X.InterfaceC429680GmJ;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC738070SqY;
import X.InterfaceC741680SwN;
import X.InterfaceC767530Twy;
import Y.AObjectS166S0100000_29;
import android.content.Intent;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.infoSticker.CustomStickerUtils;
import com.ss.android.ugc.aweme.infoSticker.customsticker.model.CustomStickerInfo;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.sticker.UploadStickerResponse;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes24.dex */
public final class InfiniStickerPanelComponent extends UIStateComponent<C0SPL, C0SAC, C1372940lir> implements C0SPL, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final boolean d;
    public final Function0<C0SAC> e;
    public final Function0<C1372940lir> f;
    public final C692300Qyv<Boolean> g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final Lazy j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13475m;
    public final C680160QfL n;
    public final Lazy o;
    public final CompositeDisposable p;
    public InterfaceC741680SwN q;
    public final Lazy r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final String f13476t;

    public static final class TemperatureException extends Exception {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0SAC> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f13476t;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1372940lir> getSceneActions() {
        return this.f;
    }

    @Override // X.C0SPL
    public final C689040Qtf o0() {
        return this.g;
    }

    @Override // X.C0SPL
    public final boolean LJIIIIZZ() {
        return t0().getView().isShown();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.s.getValue(this, u[6]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        this.q = null;
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.l.getValue(this, u[3]);
    }

    public final InfiniStickerPanelScene t0() {
        return (InfiniStickerPanelScene) this.j.getValue();
    }

    public final EditStickerAdaptApi u0() {
        return (EditStickerAdaptApi) this.h.getValue(this, u[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        ((InterfaceC429780GmT) this.f13475m.getValue(this, u[4])).ii1().LIZIZ(new InterfaceC429680GmJ() { // from class: X.0SAA
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429680GmJ
            public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
                Boolean boolValueOf;
                if (i == 10004) {
                    if (i2 == -1 && intent != null && intent.hasExtra("custom_sticker") && intent.hasExtra("custom_sticker_image_info")) {
                        Effect effect = (Effect) intent.getParcelableExtra("custom_sticker");
                        CustomStickerInfo customStickerInfo = (CustomStickerInfo) intent.getParcelableExtra("custom_sticker_image_info");
                        if (effect != null && customStickerInfo != null) {
                            this.a.x0();
                            final InfiniStickerPanelComponent infiniStickerPanelComponent = this.a;
                            infiniStickerPanelComponent.getClass();
                            InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = infiniStickerPanelComponent.u0().jy().LJIIIIZZ();
                            if (interfaceC738070SqYLJIIIIZZ != null) {
                                boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
                            } else {
                                boolValueOf = null;
                            }
                            if (!C759160TjT.LIZLLL(boolValueOf)) {
                                infiniStickerPanelComponent.z0();
                            }
                            String strLIZJ = C01ZR.LIZJ(customStickerInfo.LIZ());
                            StickerMobParams stickerMobParams = new StickerMobParams("", "", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, false, null, null);
                            stickerMobParams.setTabName("热门");
                            stickerMobParams.setSelectFrom("custom");
                            stickerMobParams.setStickerType("custom");
                            stickerMobParams.setPanelPosition(1);
                            String creationId = infiniStickerPanelComponent.getCreationData().getEditContextModel().getCreationId();
                            String str = "";
                            if (creationId == null) {
                                creationId = "";
                            }
                            stickerMobParams.setCreationId(creationId);
                            String shootWay = infiniStickerPanelComponent.getCreationData().getEditReportModel().getShootWay();
                            if (shootWay == null) {
                                shootWay = "";
                            }
                            stickerMobParams.setShootWay(shootWay);
                            String str2 = customStickerInfo.a;
                            if (str2 != null) {
                                str = str2;
                            }
                            stickerMobParams.setPropId(str);
                            stickerMobParams.setCutout(customStickerInfo.e);
                            stickerMobParams.setMultiContent(MobUtilsKt.LJJJJZ(infiniStickerPanelComponent.getCreationData()));
                            stickerMobParams.setContentType(CreationReviewerExtKt.LJJIL(infiniStickerPanelComponent.getCreationData()));
                            stickerMobParams.setContentSource(CreationReviewerExtKt.LJJIJLIJ(infiniStickerPanelComponent.getCreationData()));
                            infiniStickerPanelComponent.e4(effect, strLIZJ, stickerMobParams);
                            infiniStickerPanelComponent.x0();
                            new InfoStickerRepositoryImpl().LJI(customStickerInfo.b, customStickerInfo.c, customStickerInfo.d, new InterfaceC1382770lyi() { // from class: X.0SAB
                                @Override // X.InterfaceC1382770lyi
                                public final void onFail() {
                                }

                                @Override // X.InterfaceC1382770lyi
                                public final void LIZ(UploadStickerResponse sticker) {
                                    Intrinsics.checkNotNullParameter(sticker, "sticker");
                                    InfiniStickerPanelComponent infiniStickerPanelComponent2 = infiniStickerPanelComponent;
                                    infiniStickerPanelComponent2.getClass();
                                    infiniStickerPanelComponent2.setState(AFLambdaS373S0000000_17.get$arr$(241));
                                }
                            });
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                if (i == 10009 && i2 == -1) {
                    this.a.z0();
                    this.a.x0();
                    InfiniStickerPanelComponent infiniStickerPanelComponent2 = this.a;
                    infiniStickerPanelComponent2.getClass();
                    infiniStickerPanelComponent2.setState(AFLambdaS373S0000000_17.get$arr$(241));
                    return true;
                }
                return false;
            }
        });
        s0().Yh().observe(this, new AObjectS166S0100000_29(this, 226));
    }

    public final void z0() {
        s0().r5().getEditor().LJIJJ.invoke().LJIIJ().M0(0 * 1000, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniStickerPanelComponent.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniStickerPanelComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniStickerPanelComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniStickerPanelComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniStickerPanelComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniStickerPanelComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniStickerPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl7);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public final void x0() {
        C0U93 c0u93LIZLLL;
        this.g.LJFF(Boolean.FALSE);
        try {
            if (this.a.isAdded(t0()) & this.a.isShowing(t0())) {
                this.a.hide(t0());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.inf90", "histipan", "java/lang/Exception", ProfileManager.VERSION);
        }
        s0().rV("sticker_panel", false);
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.n.getValue(this, u[5]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.StickerPanel);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void whenAddCustomSticker(C1380300luj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        x0();
    }

    @Override // X.C0SPL
    public final void LJJLIIJ(String str, boolean z) throws Resources.NotFoundException {
        Boolean boolValueOf;
        C0U93 c0u93LIZLLL;
        if (!z) {
            t0().onStickerViewVisibleEvent(TuplesKt.to(Boolean.valueOf(z), str));
            return;
        }
        if (!this.a.isAdded(t0())) {
            this.a.add(this.c, t0(), "InfiniStickerPanelScene");
        }
        if (!this.a.isShowing(t0())) {
            this.a.show(t0());
        }
        this.g.LJFF(Boolean.TRUE);
        s0().rV("sticker_panel", true);
        this.q = s0().r5();
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.n.getValue(this, u[5]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.StickerPanel);
        }
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = u0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC738070SqYLJIIIIZZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf)) {
            u0().LJJIJLIJ();
        }
        t0().onStickerViewVisibleEvent(TuplesKt.to(Boolean.valueOf(z), str));
    }

    @Override // X.C0SPL
    public final void UY(Effect effect, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(effect, "effect");
        InfiniStickerPanelScene infiniStickerPanelSceneT0 = t0();
        infiniStickerPanelSceneT0.getClass();
        String shootWay = infiniStickerPanelSceneT0.getCreationData().getEditReportModel().getShootWay();
        String strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(infiniStickerPanelSceneT0.getCreationData());
        String strLJJIL = CreationReviewerExtKt.LJJIL(infiniStickerPanelSceneT0.getCreationData());
        String creationId = infiniStickerPanelSceneT0.getCreationData().getEditContextModel().getCreationId();
        String enterMethod = infiniStickerPanelSceneT0.getCreationData().getEditReportModel().getEnterMethod();
        String strLJJIJ = VideoPublishEditModelExtKt.LJJIJ(infiniStickerPanelSceneT0.getCreationData());
        String str2 = "";
        if (shootWay == null) {
            str = "";
        } else {
            str = shootWay;
        }
        if (creationId != null) {
            str2 = creationId;
        }
        CustomStickerMobHelper.LIZLLL(str, strLJJIJLIJ, strLJJIL, str2, "sticker_panel_hot", C0T61.LIZJ(infiniStickerPanelSceneT0.getCreationData()));
        CustomStickerUtils.LIZ(infiniStickerPanelSceneT0.getActivity(), effect, z, new ShortVideoCommonParams(shootWay, strLJJIJLIJ, strLJJIL, creationId, strLJJIJ, enterMethod, null, null, null, null, null, null, null, Boolean.valueOf(C0T61.LIZJ(infiniStickerPanelSceneT0.getCreationData()).isSocialCamera()), 8128), new ALambdaS860S0100000_29(infiniStickerPanelSceneT0, 1046));
    }

    public final void e4(Effect effect, String str, StickerMobParams stickerMobParams) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        InfiniStickerPanelScene infiniStickerPanelSceneT0 = t0();
        infiniStickerPanelSceneT0.getClass();
        AVServiceImpl.LIZ().setLastStickerId(effect.getEffectId(), effect.getResourceId(), 33);
        InterfaceC1375510ln0 interfaceC1375510ln0 = infiniStickerPanelSceneT0.h;
        if (interfaceC1375510ln0 != null) {
            interfaceC1375510ln0.b2(effect, str, stickerMobParams);
        }
    }

    public InfiniStickerPanelComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.e1_;
        this.d = z;
        this.e = AFLambdaS315S0000000_17.get$arr$(320);
        this.f = new ALambdaS860S0100000_29(this, 1033);
        this.g = new C692300Qyv<>(Boolean.FALSE);
        this.h = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1031));
        this.k = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.l = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f13475m = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(708));
        this.p = new CompositeDisposable();
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(709));
        this.s = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f13476t = "InfiniStickerPanelComponent";
    }
}
