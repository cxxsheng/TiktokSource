package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.AbstractC769320Tzr;
import X.C0SM6;
import X.C0U8H;
import X.C0U93;
import X.C0UC9;
import X.C0UCF;
import X.C0UCH;
import X.C1098190eZi;
import X.C1373250ljM;
import X.C1373260ljN;
import X.C1373390lja;
import X.C1373400ljb;
import X.C1373490ljk;
import X.C1381050lvw;
import X.C2268221DjV;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C741260Svh;
import X.C764470Ts2;
import X.C764590TsE;
import X.C768780Tyz;
import X.C769330Tzs;
import X.C772590UCg;
import X.InterfaceC1882870yzK;
import X.InterfaceC418920GNz;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC730580SeT;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import X.InterfaceC764540Ts9;
import X.InterfaceC767530Twy;
import X.InterfaceC771620U8n;
import Y.AObjectS156S0100000_18;
import Y.AObjectS288S0100000_18;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEnterMethod;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniVideoTransNoteData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaGroupName;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.tools.infini.thumb.FixQuickSwitchEditThumbsHide;
import com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS38S0301000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniThumbsComponent extends UIStateComponent<C0UCH, C1381050lvw, C764470Ts2> implements C0UCH, InterfaceC680210QfQ, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] V;
    public float A;
    public AbstractC769320Tzr B;
    public C772590UCg C;
    public final Lazy D;
    public final Lazy E;
    public final String F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13541J;
    public final Function0<C1381050lvw> K;
    public final Function0<C764470Ts2> L;
    public final Lazy M;
    public final AObjectS156S0100000_18 N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS156S0100000_18 f13542O;
    public final AObjectS156S0100000_18 P;
    public final Lazy Q;
    public final C679470QeE R;
    public boolean S;
    public boolean T;
    public InterfaceC741680SwN U;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final boolean d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13543m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13544t;
    public final C680150QfK u;
    public final C680160QfL v;
    public final Lazy w;
    public boolean x;
    public int y;
    public boolean z;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.R;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1381050lvw> getDefaultStates() {
        return this.K;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.F;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C764470Ts2> getSceneActions() {
        return this.L;
    }

    @Override // X.C0UCH
    public final void Ne() {
        D0().Ne();
    }

    @Override // X.C0UCH
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public final C692300Qyv<Triple<Integer, Integer, InterfaceC741680SwN>> Ie0() {
        return (C692300Qyv) this.I.getValue();
    }

    public final InfiniWindowsPreviewApi B0() {
        return (InfiniWindowsPreviewApi) this.g.getValue(this, V[2]);
    }

    public final InfiniThumbsScene D0() {
        return (InfiniThumbsScene) this.M.getValue();
    }

    @Override // X.C0UCH
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public final C692300Qyv<Boolean> QY0() {
        return (C692300Qyv) this.f13541J.getValue();
    }

    @Override // X.C0UCH
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public final C692300Qyv<Boolean> LIZLLL() {
        return (C692300Qyv) this.G.getValue();
    }

    public final InterfaceC767530Twy I0() {
        return (InterfaceC767530Twy) this.k.getValue(this, V[6]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, V[1]);
    }

    public final EditSlideSlipBottomStickerApi s0() {
        return (EditSlideSlipBottomStickerApi) this.l.getValue(this, V[7]);
    }

    public final InfiniGesturesApi t0() {
        return (InfiniGesturesApi) this.i.getValue(this, V[4]);
    }

    public final C0U8H u0() {
        return (C0U8H) this.f13543m.getValue(this, V[8]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.e.getValue(this, V[0]);
    }

    public final InterfaceC730580SeT x0() {
        return (InterfaceC730580SeT) this.s.getValue(this, V[14]);
    }

    @Override // X.C0UCH
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public final C692300Qyv<Pair<InterfaceC741680SwN, Integer>> hr0() {
        return (C692300Qyv) this.H.getValue();
    }

    @Override // X.C0UCH
    public final boolean isShowing() {
        return !((Boolean) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent.isShowing.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LIZJ);
            }
        }).getValue()).booleanValue();
    }

    @Override // X.C0UCH
    public final boolean jA0() {
        return ((Boolean) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent$isFoldAnimEnable$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381050lvw) obj).LJIILLIIL);
            }
        }).getValue()).booleanValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC429780GmT) this.u.getValue(this, V[16])).h80().LIZJ((InterfaceC429660GmH) this.D.getValue());
        ThumbnailChangeCountDownTimerManager.LIZ = null;
        ThumbnailChangeCountDownTimerManager.LIZJ = null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (this.x) {
            B0().j70(B0().r5(), false, true, B0().isPlaying(), false, false, null, InfiniWindowsPreviewApi.PackFrom.THUMB_ALBUM_START);
            this.x = false;
        }
        VideoEditPageMobHelper.LIZ = C2268221DjV.LIZ().LJJIIJ().LJJJI(null, getCreationData());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        if (QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()) {
            CountDownTimer countDownTimer = ThumbnailChangeCountDownTimerManager.LIZ;
            ThumbnailChangeCountDownTimerManager.LIZJ = new CountDownTimer.CountDownTimerListener() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent.onCreate.1
                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onStart() {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onTick(long j) {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onFinish() {
                    InfiniThumbsComponent.this.setState(AFLambdaS375S0000000_18.get$arr$(280));
                }
            };
        }
        ((InterfaceC429780GmT) this.u.getValue(this, V[16])).h80().LIZIZ((InterfaceC429660GmH) this.D.getValue());
        if (this.d) {
            show();
            InterfaceC767530Twy interfaceC767530TwyI0 = I0();
            if (interfaceC767530TwyI0 != null) {
                Boolean value = LIZLLL().getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                interfaceC767530TwyI0.SE0(new C1373490ljk(this, this, value.booleanValue()));
            }
        }
        B0().Yh().observe(this, new AObjectS288S0100000_18(this, 143));
        InterfaceC767530Twy interfaceC767530TwyI02 = I0();
        if (interfaceC767530TwyI02 != null) {
            interfaceC767530TwyI02.K01(new InterfaceC418920GNz() { // from class: X.0Twx
                @Override // X.InterfaceC418920GNz
                public final String name() {
                    return "InfiniThumbsComponent.UIAreaManagerInterceptor";
                }

                @Override // X.InterfaceC418920GNz
                public final String LIZIZ() {
                    return C418860GNt.LIZ(this);
                }

                @Override // X.InterfaceC418920GNz
                public final void LIZ(List<C1373490ljk> elements, AbstractC1373430lje action, UIAreaManagerReason reason, UIAreaGroupName from) {
                    Intrinsics.checkNotNullParameter(elements, "elements");
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Intrinsics.checkNotNullParameter(from, "from");
                }

                @Override // X.InterfaceC418920GNz
                public final List<C1373490ljk> LIZJ(List<C1373490ljk> elements, AbstractC1373430lje action, UIAreaManagerReason reason, UIAreaGroupName from) {
                    Intrinsics.checkNotNullParameter(elements, "elements");
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Intrinsics.checkNotNullParameter(from, "from");
                    if ((!((Boolean) FixQuickSwitchEditThumbsHide.LIZ.getValue()).booleanValue() || !QuickSwitchEditMultiMaterial.LIZ()) && !this.LIZ.LIZLLL().getValue().booleanValue() && (action instanceof C1373420ljd) && reason != UIAreaManagerReason.FirstActive) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : elements) {
                            if (!(((C1373490ljk) obj).LIZ instanceof C0UCH)) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                    return elements;
                }
            });
        }
    }

    public final void show() throws Resources.NotFoundException {
        if (!this.a.isAdded(D0())) {
            this.a.add(this.c, D0(), "InfiniThumbsScene");
        } else if (!this.a.isShowing(D0())) {
            this.a.show(D0());
        }
        B0().Ec().observe(this, this.N);
        B0().uX().observe(this, this.f13542O);
        B0().WL().observe(this, this.P);
        setState(new ALambdaS902S0100000_18(B0().r5(), 790));
        t0().NG((C741260Svh) this.Q.getValue());
        D0().Ne();
        QY0().LJFF(Boolean.TRUE);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniThumbsComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniThumbsComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniThumbsComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniThumbsComponent.class, "musicBeatApi", "getMusicBeatApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniThumbsComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniThumbsComponent.class, "progressBarApi", "getProgressBarApi()Lcom/ss/android/ugc/aweme/tools/infini/progressbar/InfiniProgressBarApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniThumbsComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniThumbsComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniThumbsComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniThumbsComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniThumbsComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniThumbsComponent.class, "genericTemplateApi", "getGenericTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/panel/GenericTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniThumbsComponent.class, "musicBeatLogicApi", "getMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniThumbsComponent.class, "genericTemplateEntranceApi", "getGenericTemplateEntranceApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/entrance/GenericTemplateEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniThumbsComponent.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/core/mode/ModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InfiniThumbsComponent.class, "selectFrameDownloadApi", "getSelectFrameDownloadApi()Lcom/ss/android/ugc/aweme/tools/infini/selectframe/download/SelectFrameVideoDownloadComponentApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InfiniThumbsComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(InfiniThumbsComponent.class, "userGuideComponent", "getUserGuideComponent()Lcom/ss/android/ugc/aweme/tools/infini/guide/InfiniUserGuideApi;", 0);
        Reflection.property1(propertyReference1Impl18);
        V = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18};
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00c8  */
    @Override // X.C0UCH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean ZF0() {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent.ZF0():boolean");
    }

    @Override // X.C0UCH
    public final void Qg1(boolean z) {
        setState(new ALambdaS28S0010000_18(z, 15));
    }

    @Override // X.C0UCH
    public final void my0(boolean z, C772590UCg c772590UCg) {
        this.C = c772590UCg;
        setState(new ALambdaS28S0010000_18(z, 16));
    }

    @Override // X.C0UCH
    public final void qs0(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setGestureEnable]: enable = ");
        sb.append(z);
        sb.append(" from = ");
        sb.append(from);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        this.z = z;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (action instanceof C1373400ljb) {
            mZ("click_btn", false, true);
        } else if (reason == UIAreaManagerReason.FirstActive) {
            if (!this.d) {
                show();
            }
            if (LIZLLL().getValue().booleanValue()) {
                return true;
            }
        } else {
            show();
            if (LIZLLL().getValue().booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (action instanceof C1373260ljN) {
            mZ("click_btn", true, true);
            return false;
        }
        if (this.a.isAdded(D0()) && this.a.isShowing(D0())) {
            this.a.hide(D0());
        }
        B0().Ec().removeObserver(this.N);
        B0().uX().removeObserver(this.f13542O);
        B0().WL().removeObserver(this.P);
        t0().wd1((C741260Svh) this.Q.getValue());
        QY0().LJFF(Boolean.FALSE);
        return true;
    }

    public final void N0(InfiniVideoTransNoteData infiniVideoTransNoteData, InfiniSelectFrameEnterMethod infiniSelectFrameEnterMethod, int i) {
        InterfaceC764540Ts9 interfaceC764540Ts9 = (InterfaceC764540Ts9) this.f13544t.getValue(this, V[15]);
        if (interfaceC764540Ts9 != null) {
            interfaceC764540Ts9.xD().add(new ALambdaS38S0301000_18(this, i, infiniVideoTransNoteData, infiniSelectFrameEnterMethod, 2));
            interfaceC764540Ts9.q7();
        }
    }

    public InfiniThumbsComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.e2h;
        this.d = z;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.h = C680170QfM.LIZ(diContainer, C0SM6.class);
        this.i = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.j = C680170QfM.LIZIZ(diContainer, InfiniProgressBarApi.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.l = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.f13543m = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.p = C680170QfM.LIZIZ(diContainer, C0UC9.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.r = C680170QfM.LIZIZ(diContainer, C0UCF.class);
        this.s = new C680160QfL(diContainer.LJIILJJIL(InterfaceC730580SeT.class));
        this.f13544t = C680170QfM.LIZIZ(diContainer, InterfaceC764540Ts9.class);
        this.u = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.v = C680170QfM.LIZIZ(diContainer, InterfaceC771620U8n.class);
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(668));
        this.y = MobUtilsKt.LJJJJZ(getCreationData());
        this.z = true;
        this.B = C769330Tzs.LIZ;
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 787));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(666));
        this.F = "InfiniThumbsComponent";
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 791));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(791));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(792));
        this.f13541J = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(667));
        this.K = new ALambdaS849S0100000_18(this, 781);
        this.L = new ALambdaS849S0100000_18(this, 790);
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 788));
        this.N = new AObjectS156S0100000_18(this, 19);
        this.f13542O = new AObjectS156S0100000_18(this, 18);
        this.P = new AObjectS156S0100000_18(this, 20);
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 783));
        this.R = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }

    @Override // X.C0UCH
    public final void mZ(String enterMethod, boolean z, boolean z2) {
        C0U93 c0u93LIZIZ;
        C0U93 c0u93LIZIZ2;
        C0U93 c0u93LIZIZ3;
        List<C1373490ljk> listLIZIZ;
        InterfaceC767530Twy interfaceC767530TwyI0;
        C0U93 c0u93LIZIZ4;
        InterfaceC767530Twy interfaceC767530TwyI02;
        C0U93 c0u93LIZIZ5;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (!z2) {
            setState(AFLambdaS375S0000000_18.get$arr$(286));
        }
        if (!z) {
            InterfaceC767530Twy interfaceC767530TwyI03 = I0();
            if (interfaceC767530TwyI03 != null && (c0u93LIZIZ3 = C768780Tyz.LIZIZ(interfaceC767530TwyI03)) != null && (listLIZIZ = c0u93LIZIZ3.LIZIZ()) != null) {
                Iterator it = ((ArrayList) C764590TsE.LIZ(listLIZIZ)).iterator();
                while (it.hasNext()) {
                    C1373490ljk c1373490ljk = (C1373490ljk) it.next();
                    if (QuickSwitchEditDefaultOpenThumbs.LIZ() && QuickSwitchEditMultiMaterial.LIZ()) {
                        if (!Intrinsics.areEqual(c1373490ljk.LIZ.getClass(), InfiniThumbsComponent.class) && c1373490ljk.LIZJ && (interfaceC767530TwyI02 = I0()) != null && (c0u93LIZIZ5 = C768780Tyz.LIZIZ(interfaceC767530TwyI02)) != null) {
                            c0u93LIZIZ5.LJFF(new C1373260ljN(c1373490ljk.LIZ.getClass()), UIAreaManagerReason.Thumbs);
                        }
                    } else if (c1373490ljk.LIZJ && (interfaceC767530TwyI0 = I0()) != null && (c0u93LIZIZ4 = C768780Tyz.LIZIZ(interfaceC767530TwyI0)) != null) {
                        c0u93LIZIZ4.LJFF(new C1373260ljN(c1373490ljk.LIZ.getClass()), UIAreaManagerReason.Thumbs);
                    }
                }
            }
            InterfaceC767530Twy interfaceC767530TwyI04 = I0();
            if (interfaceC767530TwyI04 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyI04)) != null) {
                c0u93LIZIZ2.LJFF(new C1373390lja(C0UCH.class), UIAreaManagerReason.Thumbs);
            }
            C0U8H c0u8hU0 = u0();
            if (c0u8hU0 != null) {
                c0u8hU0.LLLLII(EditSlideSlipBottomStickerApi.HidePointEntranceReason.THUMBNAIL_PANEL_SHOW);
            }
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApiS0 = s0();
            if (editSlideSlipBottomStickerApiS0 != null) {
                editSlideSlipBottomStickerApiS0.LLLLII(EditSlideSlipBottomStickerApi.HidePointEntranceReason.THUMBNAIL_PANEL_SHOW);
            }
            CreationData creationData = getCreationData();
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            CreativeMonitorExperiment.LJII("enter_thumbnail_bar", new ALambdaS135S1100000_9(creationData, enterMethod, 75));
        } else {
            InterfaceC767530Twy interfaceC767530TwyI05 = I0();
            if (interfaceC767530TwyI05 != null && (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyI05)) != null) {
                c0u93LIZIZ.LJFF(new C1373250ljM(C0UCH.class), UIAreaManagerReason.Thumbs);
            }
            C0U8H c0u8hU02 = u0();
            if (c0u8hU02 != null) {
                c0u8hU02.v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason.THUMBNAIL_PANEL_SHOW);
            }
            C0U8H c0u8hU03 = u0();
            if (c0u8hU03 != null) {
                c0u8hU03.R2();
            }
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApiS02 = s0();
            if (editSlideSlipBottomStickerApiS02 != null) {
                editSlideSlipBottomStickerApiS02.v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason.THUMBNAIL_PANEL_SHOW);
            }
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApiS03 = s0();
            if (editSlideSlipBottomStickerApiS03 != null) {
                editSlideSlipBottomStickerApiS03.R2();
            }
            CreationData creationData2 = getCreationData();
            Intrinsics.checkNotNullParameter(creationData2, "creationData");
            CreativeMonitorExperiment.LJII("exit_thumbnail_bar", new ALambdaS135S1100000_9(creationData2, enterMethod, 76));
        }
        setState(new ALambdaS28S0010000_18(z, 14));
        LIZLLL().LJFF(Boolean.valueOf(!z));
        if (z && vd0().LJJIJLIJ().size() > 1) {
            InfiniProgressBarApi infiniProgressBarApi = (InfiniProgressBarApi) this.j.getValue(this, V[5]);
            if (infiniProgressBarApi != null) {
                infiniProgressBarApi.show();
            }
        } else {
            InfiniProgressBarApi infiniProgressBarApi2 = (InfiniProgressBarApi) this.j.getValue(this, V[5]);
            if (infiniProgressBarApi2 != null) {
                infiniProgressBarApi2.hide();
            }
        }
        if (getState().LIZLLL) {
            Qg1(false);
        }
        if (!z2) {
            setState(AFLambdaS375S0000000_18.get$arr$(287));
        }
    }
}
