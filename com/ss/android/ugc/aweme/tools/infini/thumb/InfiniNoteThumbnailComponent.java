package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.AbstractC769320Tzr;
import X.C0SM6;
import X.C1373490ljk;
import X.C1380940lvl;
import X.C1381040lvv;
import X.C2268221DjV;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C764510Ts6;
import X.C769330Tzs;
import X.InterfaceC1882870yzK;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC740260Su5;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import X.InterfaceC762920TpX;
import X.InterfaceC767530Twy;
import X.InterfaceC769300Tzp;
import Y.AObjectS156S0100000_18;
import Y.AObjectS288S0100000_18;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniNoteThumbnailComponent extends UISlotComponent<InterfaceC769300Tzp, C1380940lvl, C1381040lvv, C764510Ts6> implements InterfaceC680210QfQ, InterfaceC762870TpS, InterfaceC769300Tzp, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final ObjectContainer a;
    public final boolean b;
    public final C680150QfK c;
    public int d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC741680SwN f13539m;
    public boolean n;
    public float o;
    public AbstractC769320Tzr p;
    public final Lazy q;
    public final String r;
    public final AObjectS156S0100000_18 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS156S0100000_18 f13540t;
    public final AObjectS156S0100000_18 u;
    public boolean v;
    public boolean w;
    public final C679470QeE x;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.x;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.r;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1381040lvv> getDefaultStates() {
        return new ALambdaS849S0100000_18(this, 774);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C764510Ts6> getSceneActions() {
        return new ALambdaS849S0100000_18(this, 780);
    }

    @Override // X.InterfaceC769300Tzp
    public final void Ne() {
        setState(AFLambdaS375S0000000_18.get$arr$(279));
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, y[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ThumbnailChangeCountDownTimerManager.LIZ = null;
        ThumbnailChangeCountDownTimerManager.LIZJ = null;
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, y[2]);
    }

    public final InterfaceC767530Twy t0() {
        return (InterfaceC767530Twy) this.i.getValue(this, y[5]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.e.getValue(this, y[1]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        super.hide();
        s0().Ec().removeObserver(this.s);
        s0().uX().removeObserver(this.f13540t);
        s0().WL().removeObserver(this.u);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (this.n) {
            s0().j70(s0().r5(), false, true, s0().isPlaying(), false, false, null, InfiniWindowsPreviewApi.PackFrom.THUMB_ALBUM_START);
            this.n = false;
        }
        VideoEditPageMobHelper.LIZ = C2268221DjV.LIZ().LJJIIJ().LJJJI(null, getCreationData());
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        super.show();
        s0().Ec().observe(this, this.s);
        s0().uX().observe(this, this.f13540t);
        s0().WL().observe(this, this.u);
        setState(new ALambdaS902S0100000_18(s0().r5(), 781));
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()) {
            CountDownTimer countDownTimer = ThumbnailChangeCountDownTimerManager.LIZ;
            ThumbnailChangeCountDownTimerManager.LIZJ = new CountDownTimer.CountDownTimerListener() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailComponent.onCreate.1
                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onStart() {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onTick(long j) {
                }

                @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                public final void onFinish() {
                    InfiniNoteThumbnailComponent.this.setState(AFLambdaS375S0000000_18.get$arr$(277));
                }
            };
        }
        ((InterfaceC429780GmT) this.k.getValue(this, y[7])).h80().LIZIZ((InterfaceC429660GmH) this.q.getValue());
        if (this.b) {
            show();
            InterfaceC767530Twy interfaceC767530TwyT0 = t0();
            if (interfaceC767530TwyT0 != null) {
                interfaceC767530TwyT0.SE0(new C1373490ljk(this, this, true));
            }
        }
        s0().Yh().observe(this, new AObjectS288S0100000_18(this, 142));
        if (this.a.LIZLLL(InterfaceC762920TpX.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC762920TpX.class, new ALambdaS902S0100000_18(this, 775));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniNoteThumbnailComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniNoteThumbnailComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniNoteThumbnailComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniNoteThumbnailComponent.class, "musicBeatApi", "getMusicBeatApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniNoteThumbnailComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniNoteThumbnailComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniNoteThumbnailComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniNoteThumbnailComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniNoteThumbnailComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // X.InterfaceC769300Tzp
    public final void Lb(AbstractC769320Tzr progressScene) {
        Intrinsics.checkNotNullParameter(progressScene, "progressScene");
        this.p = progressScene;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            if (!this.b) {
                show();
                return true;
            }
            return true;
        }
        show();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniNoteThumbnailComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = z;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = MobUtilsKt.LJJJJZ(getCreationData());
        this.e = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, C0SM6.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.j = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.p = C769330Tzs.LIZ;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 776));
        this.r = "InfiniNoteThumbnailComponent";
        this.s = new AObjectS156S0100000_18(this, 16);
        this.f13540t = new AObjectS156S0100000_18(this, 15);
        this.u = new AObjectS156S0100000_18(this, 17);
        this.x = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
