package com.ss.android.ugc.aweme.tools.infini.smartbeauty;

import X.AbstractC2274651Dts;
import X.AbstractC769320Tzr;
import X.C0GU1;
import X.C0SM6;
import X.C0U8H;
import X.C0U93;
import X.C0UCM;
import X.C1374280ll1;
import X.C1374290ll2;
import X.C1374300ll3;
import X.C1374310ll4;
import X.C1374340ll7;
import X.C1374920lm3;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C425660Gfp;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C768780Tyz;
import X.C769310Tzq;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import X.InterfaceC768280TyB;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import Y.AObjectS289S0100000_29;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtra;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniSmartBeautyData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.beauty.utils.BeautyGsonUtils;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.tools.infini.smartbeauty.InfiniSmartBeautyUIComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class InfiniSmartBeautyUIComponent extends UISlotComponent<InterfaceC768280TyB, C1374310ll4, C1374300ll3, C1374290ll2> implements InterfaceC768280TyB, InterfaceC680210QfQ, InterfaceC1882870yzK {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13464t;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C0GU1 f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680160QfL j;
    public List<ComposerInfo> k;
    public CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public InfiniProgressBarApi f13465m;
    public AbstractC769320Tzr n;
    public C769310Tzq o;
    public boolean p;
    public C1374340ll7 q;
    public boolean r;
    public final String s;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.s;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374290ll2> getSceneActions() {
        return new ALambdaS860S0100000_29(this, 1030);
    }

    public final InfiniWindowsPreviewApi A0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, f13464t[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, f13464t[6]);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374300ll3> getDefaultStates() {
        return AFLambdaS327S0000000_29.get$arr$(707);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.l;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.k = null;
    }

    public final void B0() {
        InfiniProgressBarApi infiniProgressBarApi;
        if (this.p) {
            C769310Tzq c769310Tzq = this.o;
            if (c769310Tzq != null && (infiniProgressBarApi = this.f13465m) != null) {
                infiniProgressBarApi.Lb(c769310Tzq);
            }
            this.p = false;
        }
    }

    @Override // X.InterfaceC768280TyB
    public final boolean Lh0() {
        return A0().r5().getData().getSmartBeautyData().isSmartBeauty();
    }

    @Override // X.InterfaceC768280TyB
    public final void Ay() {
        C1G59.LIZLLL(C1776250wDM.LIZIZ, "InfiniSmartBeauty", "cancelAllApplyTask");
        CompositeDisposable compositeDisposable = this.l;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.k = null;
        A0().rV("smart beauty", false);
        B0();
        setState(AFLambdaS387S0000000_29.get$arr$(346));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        C1G59.LIZLLL(C1776250wDM.LIZIZ, "InfiniSmartBeauty", "onPause");
        if (EditorPerfOptSwitch.LIZ().getPublishCancelSmartBeautyOpt()) {
            if (this.r) {
                u0();
                return;
            }
            return;
        }
        u0();
    }

    public final void u0() {
        CompositeDisposable compositeDisposable = this.l;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        setState(AFLambdaS387S0000000_29.get$arr$(347));
        if (TextUtils.isEmpty(A0().r5().getData().getSmartBeautyData().getColorID())) {
            A0().r5().getData().getSmartBeautyData().setSmartBeauty(false);
            C0UCM c0ucm = (C0UCM) this.d.getValue(this, f13464t[3]);
            if (c0ucm != null) {
                c0ucm.WA(OptimizeEditToolbarLocalPosition.SMART_BEAUTY, 3);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSmartBeautyUIComponent.class, "infiniFilterApi", "getInfiniFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSmartBeautyUIComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSmartBeautyUIComponent.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniSmartBeautyUIComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniSmartBeautyUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniSmartBeautyUIComponent.class, "musicBeatLogicApi", "getMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniSmartBeautyUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniSmartBeautyUIComponent.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniSmartBeautyUIComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        f13464t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        MutableLiveData mutableLiveDataMe1;
        C0U93 c0u93LIZIZ;
        C1374920lm3 c1374920lm3LIZJ;
        C692300Qyv c692300QyvY6;
        super.onCreate();
        A0().Yh().observe(this, new C1374280ll1(new ALambdaS913S0100000_29(this, 1001)));
        A0().Ec().observe(this, new AObjectS289S0100000_29(this, 79));
        if (this.a.LIZLLL(InfiniMusicPanelComponentApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniMusicPanelComponentApi.class, new ALambdaS913S0100000_29(this, 997));
        }
        if (this.a.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.a, EditSlideSlipBottomStickerApi.class, new ALambdaS913S0100000_29(this, 998));
        }
        if (this.a.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.a, C0U8H.class, new ALambdaS913S0100000_29(this, 999));
        }
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = f13464t;
        UnifyEditorApi unifyEditorApi = (UnifyEditorApi) c680160QfL.getValue(this, kPropertyArr[2]);
        if (unifyEditorApi != null && (c692300QyvY6 = unifyEditorApi.Y6()) != null) {
            c692300QyvY6.observe(this, new AObjectS289S0100000_29(this, 81));
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.e.getValue(this, kPropertyArr[4]);
        if (interfaceC767530Twy != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530Twy)) != null && (c1374920lm3LIZJ = c0u93LIZIZ.LIZJ()) != null) {
            c1374920lm3LIZJ.observe(this, new C1374280ll1(new ALambdaS913S0100000_29(this, 1004)));
        }
        if (EditorPerfOptSwitch.LIZ().getEditProgressBarComponentLazyLoadOpt()) {
            if (this.a.LIZLLL(InfiniProgressBarApi.class)) {
                whenReadyOrThrowInternal(this.a, InfiniProgressBarApi.class, new ALambdaS913S0100000_29(this, 1000));
            }
        } else {
            InfiniProgressBarApi infiniProgressBarApi = (InfiniProgressBarApi) this.a.LJIILIIL(null, InfiniProgressBarApi.class);
            this.f13465m = infiniProgressBarApi;
            if (infiniProgressBarApi == null || (mutableLiveDataMe1 = infiniProgressBarApi.me1()) == null) {
                return;
            }
            mutableLiveDataMe1.observe(this, new C1374280ll1(new ALambdaS913S0100000_29(this, 1006)));
        }
    }

    public static List z0(Effect effect) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items;
        boolean z;
        Gson gsonLIZ = BeautyGsonUtils.LIZ();
        boolean z2 = true;
        if (!StringsKt__StringsKt.isBlank(effect.getComposerParams())) {
            try {
                items = (List) gsonLIZ.fromJson(effect.getComposerParams(), new TypeToken<ArrayList<ComposerBeautyExtraBeautify.ItemsBean>>() { // from class: X.0llO
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sma32.inf56", "gefcom6parli", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIIZZ(C1776250wDM.LIZIZ, "InfiniSmartBeauty transform beauty info error", e);
            }
        } else {
            items = null;
        }
        if (items != null && !items.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String extra = effect.getExtra();
            if (extra != null && !StringsKt__StringsKt.isBlank(extra)) {
                z2 = false;
            }
            if (!z2) {
                try {
                    items = ((ComposerBeautyExtraBeautify) gsonLIZ.fromJson(((ComposerBeautyExtra) gsonLIZ.fromJson(effect.getExtra(), ComposerBeautyExtra.class)).getBeautify(), ComposerBeautyExtraBeautify.class)).getItems();
                    return items;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.sma32.inf56", "gefcom6parli", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJIIIIZZ(C1776250wDM.LIZIZ, "InfiniSmartBeauty transform beauty info error,", e2);
                }
            }
        }
        return items;
    }

    @Override // X.InterfaceC768280TyB
    public final void Ko0(boolean z) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSmartBeautyEnabled ");
        sb.append(z);
        C1G59.LIZLLL(c1776250wDM, "InfiniSmartBeauty", StringBuilderCache.release(sb));
        show();
        if (z) {
            C1374340ll7 c1374340ll7 = new C1374340ll7(0);
            this.q = c1374340ll7;
            c1374340ll7.LIZ = System.currentTimeMillis();
            setState(AFLambdaS387S0000000_29.get$arr$(352));
            return;
        }
        setState(AFLambdaS387S0000000_29.get$arr$(353));
        hide();
    }

    public final void s0(boolean z) {
        Integer numValueOf;
        String effectId;
        ComposerInfo composerInfo;
        ComposerInfo composerInfo2;
        if (!z) {
            this.r = true;
        }
        if (Intrinsics.areEqual("edit_aifilter", "edit_aifilter")) {
            List<ComposerInfo> list = this.k;
            if (list != null && !list.isEmpty() && !z) {
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" EDIT_SMART_COLOR_PANEL_KEY apply, colorBeautyComposer: ");
                List<ComposerInfo> list2 = this.k;
                String effectId2 = null;
                if (list2 != null) {
                    numValueOf = Integer.valueOf(((ArrayList) list2).size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1G59.LIZLLL(c1776250wDM, "InfiniSmartBeauty", StringBuilderCache.release(sb));
                InterfaceC741680SwN interfaceC741680SwNR5 = A0().r5();
                FilterParams filterParamsLJJJJZI = interfaceC741680SwNR5.getEditor().LJIIIZ().LJJJJZI();
                List<ComposerInfo> list3 = this.k;
                Intrinsics.checkNotNull(list3);
                t0(list3, filterParamsLJJJJZI, interfaceC741680SwNR5);
                interfaceC741680SwNR5.getData().getSmartBeautyData().setColor(true);
                InfiniSmartBeautyData smartBeautyData = interfaceC741680SwNR5.getData().getSmartBeautyData();
                List<ComposerInfo> list4 = this.k;
                if (list4 != null && (composerInfo2 = (ComposerInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) != null) {
                    effectId = composerInfo2.getEffectId();
                } else {
                    effectId = null;
                }
                smartBeautyData.setColorID(effectId);
                setState(AFLambdaS387S0000000_29.get$arr$(344));
                A0().rV("smart beauty", false);
                B0();
                C1374340ll7 c1374340ll7 = this.q;
                if (c1374340ll7 != null) {
                    c1374340ll7.LJFF = 1;
                    List<ComposerInfo> list5 = this.k;
                    if (list5 != null && (composerInfo = (ComposerInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list5)) != null) {
                        effectId2 = composerInfo.getEffectId();
                    }
                    c1374340ll7.LIZIZ = effectId2;
                    c1374340ll7.LIZJ = "color";
                    CreativeMonitorExperiment.LJII("tool_edit_smart_beauty_apply_perf", new ALambdaS502S0200000_29(this, c1374340ll7, 168));
                    return;
                }
                return;
            }
            CompositeDisposable compositeDisposable = this.l;
            if (compositeDisposable == null) {
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0G3V
                public final /* synthetic */ String LIZIZ = "edit_aifilter";

                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<List<Effect>> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    final InfiniSmartBeautyUIComponent infiniSmartBeautyUIComponent = this.LIZ;
                    C0GU1 c0gu1 = infiniSmartBeautyUIComponent.f;
                    final String str = this.LIZIZ;
                    final long j = jCurrentTimeMillis;
                    c0gu1.LJJJIL(new IFetchEffectChannelListener() { // from class: X.0G3W
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            C1374340ll7 c1374340ll72;
                            int errorCode;
                            if (Intrinsics.areEqual(str, "edit_aifilter") && (c1374340ll72 = infiniSmartBeautyUIComponent.q) != null) {
                                c1374340ll72.LJ = "panel";
                                if (exceptionResult != null) {
                                    errorCode = exceptionResult.getErrorCode();
                                } else {
                                    errorCode = 0;
                                }
                                c1374340ll72.LJI = errorCode;
                                c1374340ll72.LJFF = 1;
                            }
                            it.onError(new Throwable(String.valueOf(exceptionResult)));
                            it.onComplete();
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                            Integer numValueOf2;
                            C1374340ll7 c1374340ll72;
                            C1374340ll7 c1374340ll73;
                            List<Effect> allCategoryEffects;
                            List<Effect> allCategoryEffects2;
                            EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("response : ");
                            if (effectChannelResponse2 != null && (allCategoryEffects2 = effectChannelResponse2.getAllCategoryEffects()) != null) {
                                numValueOf2 = Integer.valueOf(allCategoryEffects2.size());
                            } else {
                                numValueOf2 = null;
                            }
                            sb2.append(numValueOf2);
                            C1G59.LJII(c1776250wDM2, "InfiniSmartBeauty", StringBuilderCache.release(sb2));
                            ArrayList arrayList = new ArrayList();
                            if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                                for (Effect effect : allCategoryEffects) {
                                    if (C0G3X.LIZ(effect)) {
                                        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) effect.getChildEffects());
                                        if (objFirstOrNull != null) {
                                            arrayList.add(objFirstOrNull);
                                        }
                                    } else {
                                        arrayList.add(effect);
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                if (Intrinsics.areEqual(str, "edit_aifilter") && (c1374340ll73 = infiniSmartBeautyUIComponent.q) != null) {
                                    c1374340ll73.LJIIIIZZ = System.currentTimeMillis() - j;
                                }
                                it.onNext(arrayList);
                            } else {
                                if (Intrinsics.areEqual(str, "edit_aifilter") && (c1374340ll72 = infiniSmartBeautyUIComponent.q) != null) {
                                    c1374340ll72.LJ = "panel";
                                    c1374340ll72.LJI = -1;
                                    c1374340ll72.LJFF = 1;
                                }
                                it.onError(new Throwable("getFilterByPanel data empty"));
                            }
                            it.onComplete();
                        }
                    }, str, false, false);
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            compositeDisposable.add(observableCreate.flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS893S0100000_9(this, 993), 21)).timeout(5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS98S0110000_29(z, this, 8), 137), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 996), 137)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSmartBeautyUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, UnifyEditorApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.f = C2268221DjV.LIZ().LJJZZI().getEffectPlatform();
        this.g = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.j = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.s = "InfiniSmartBeautyUIComponent";
    }

    public static List x0(Effect effect, List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ComposerBeautyExtraBeautify.ItemsBean itemsBean = (ComposerBeautyExtraBeautify.ItemsBean) it.next();
                int iMax = Math.max(Math.min(itemsBean.getMax(), itemsBean.getValue()), itemsBean.getMin());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(effect.getUnzipPath());
                sb.append(':');
                sb.append(itemsBean.getTag());
                sb.append(':');
                sb.append(iMax / 100.0f);
                String strRelease = StringBuilderCache.release(sb);
                String extra = effect.getExtra();
                if (extra == null) {
                    extra = "";
                }
                arrayList.add(new ComposerInfo(strRelease, extra, effect.getEffectId(), null, 8));
            }
        }
        return arrayList;
    }

    public final void t0(List<ComposerInfo> list, FilterParams filterParams, InterfaceC741680SwN interfaceC741680SwN) {
        for (ComposerInfo composerInfo : list) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) composerInfo.a, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2) {
                filterParams.LIZJ((String) listSplit$default.get(0), Float.valueOf(Float.parseFloat((String) listSplit$default.get(2))), (String) listSplit$default.get(1));
                filterParams.LIZIZ((String) listSplit$default.get(0), composerInfo.getExtra());
            }
        }
        interfaceC741680SwN.getEditor().LJIIIZ().LLILLIZIL();
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.j.getValue(this, f13464t[8]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.SMART_BEAUTY, "apply_color_composer", new ALambdaS860S0100000_29(this, 1028), null, C425660Gfp.LIZ(getCreationData()));
        }
    }
}
