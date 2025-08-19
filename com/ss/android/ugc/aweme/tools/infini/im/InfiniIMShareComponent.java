package com.ss.android.ugc.aweme.tools.infini.im;

import X.C0GOD;
import X.C0SG4;
import X.C0TA3;
import X.C0TD2;
import X.C0TSE;
import X.C0U93;
import X.C1373290ljQ;
import X.C1776250wDM;
import X.C1G59;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C760410TlU;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC704170Rcy;
import X.InterfaceC729650Scy;
import X.InterfaceC740260Su5;
import X.InterfaceC748750TIo;
import X.InterfaceC756270Teo;
import X.InterfaceC756950Tfu;
import X.InterfaceC760370TlQ;
import X.InterfaceC760380TlR;
import X.InterfaceC762920TpX;
import X.InterfaceC767530Twy;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.im.ui.NewSharePanelDialog;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniIMShareComponent extends LogicComponent<InterfaceC756270Teo> implements InterfaceC756270Teo, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final ObjectContainer a;
    public final Lazy b;
    public final String c;
    public final InfiniIMShareComponent d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13387m;
    public final C680160QfL n;
    public final C680160QfL o;
    public String p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13388t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final MutableLiveData<Boolean> w;
    public final MutableLiveData<CreationData> x;

    @Override // X.InterfaceC756270Teo
    public final MutableLiveData Gc() {
        return this.x;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InfiniWindowsPreviewApi A0() {
        return (InfiniWindowsPreviewApi) this.i.getValue(this, y[4]);
    }

    public final InfiniSaveDraftApi B0() {
        return (InfiniSaveDraftApi) this.h.getValue(this, y[3]);
    }

    public final InterfaceC760370TlQ D0() {
        return (InterfaceC760370TlQ) this.u.getValue(this, y[15]);
    }

    public final InterfaceC767530Twy E0() {
        return (InterfaceC767530Twy) this.k.getValue(this, y[6]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, y[0]);
    }

    public final CopyOnWriteArrayList<String> s0() {
        return (CopyOnWriteArrayList) this.b.getValue();
    }

    public final InterfaceC760380TlR t0() {
        return (InterfaceC760380TlR) this.s.getValue(this, y[13]);
    }

    public final C0GOD u0() {
        return (C0GOD) this.n.getValue(this, y[9]);
    }

    public final C0SG4 x0() {
        return (C0SG4) this.q.getValue(this, y[11]);
    }

    public final InterfaceC756950Tfu z0() {
        return (InterfaceC756950Tfu) this.l.getValue(this, y[7]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(C0TSE.class)) {
            whenReadyOrThrowInternal(this.a, C0TSE.class, new ALambdaS901S0100000_17(this, 476));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniIMShareComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniIMShareComponent.class, "quickSaveApi", "getQuickSaveApi()Lcom/ss/android/ugc/aweme/tools/infini/quicksave/InfiniQuickSaveApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniIMShareComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniIMShareComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniIMShareComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniIMShareComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniIMShareComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniIMShareComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniIMShareComponent.class, "handleDataApi", "getHandleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/mob/InfiniHandleDataApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniIMShareComponent.class, "exitStateDialogApi", "getExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniIMShareComponent.class, "bottomBarComponent", "getBottomBarComponent()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniIMShareComponent.class, "infiniDataDiffService", "getInfiniDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InfiniIMShareComponent.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InfiniIMShareComponent.class, "effectUGCDataApi", "getEffectUGCDataApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/effectugc/InfiniEffectUGCDataApi;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InfiniIMShareComponent.class, "reuseSurfaceApiComponent", "getReuseSurfaceApiComponent()Lcom/bytedance/ui_component/ReuseSurfaceApiComponent;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InfiniIMShareComponent.class, "simplePublishApi", "getSimplePublishApi()Lcom/ss/android/ugc/aweme/tools/infini/simplepublish/SimplePublishApi;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InfiniIMShareComponent.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl17);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17};
    }

    public InfiniIMShareComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(471));
        this.c = "InfiniIMShareComponent";
        this.d = this;
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC762920TpX.class);
        this.g = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.h = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.i = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC729650Scy.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f13387m = C680170QfM.LIZ(diContainer, InterfaceC748750TIo.class);
        this.n = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0SG4.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC760380TlR.class);
        this.f13388t = C680170QfM.LIZIZ(diContainer, InterfaceC704170Rcy.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC760370TlQ.class);
        this.v = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.w = new MutableLiveData<>();
        this.x = new MutableLiveData<>();
    }

    @Override // X.InterfaceC756270Teo
    public final void S6(boolean z) {
        String str;
        int iDp2px;
        MutableLiveData mutableLiveDataXf;
        C0U93 c0u93LIZLLL;
        C0U93 c0u93LIZLLL2;
        if (z) {
            str = "click_download_icon";
        } else {
            str = "click_share_icon";
        }
        this.p = str;
        if (!CreationReviewerExtKt.LLLLZLLIL(getCreationData()) && !CreationReviewerExtKt.LLLZ(getCreationData())) {
            iDp2px = UnitUtils.dp2px(95.0d);
        } else {
            iDp2px = UnitUtils.dp2px(5.0d);
        }
        boolean z2 = false;
        IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
        Intrinsics.checkNotNullExpressionValue(shareService, "<get-shareService>(...)");
        ALambdaS955S0100000_18 aLambdaS955S0100000_18 = new ALambdaS955S0100000_18(this, 40);
        if (C0TA3.LIZ() && CreationReviewerExtKt.x0(getCreationData())) {
            C760410TlU c760410TlU = NewSharePanelDialog.Companion;
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity activity = (FragmentActivity) activityLJ;
            CreationData creationData = getCreationData();
            InterfaceC762920TpX interfaceC762920TpX = (InterfaceC762920TpX) this.f.getValue(this, y[1]);
            c760410TlU.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            NewSharePanelDialog newSharePanelDialog = new NewSharePanelDialog();
            newSharePanelDialog.setCreationData(creationData);
            newSharePanelDialog.setQuickSaveApi(interfaceC762920TpX);
            newSharePanelDialog.setOnEventCallback(aLambdaS955S0100000_18);
            newSharePanelDialog.show(activity.getSupportFragmentManager(), "NewSharePanelDialog");
            A0().rV("InfiniIMShareApi", true);
            InterfaceC767530Twy interfaceC767530TwyE0 = E0();
            if (interfaceC767530TwyE0 != null && (c0u93LIZLLL2 = C768780Tyz.LIZLLL(interfaceC767530TwyE0)) != null) {
                c0u93LIZLLL2.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.ShareDialog);
                return;
            }
            return;
        }
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LJJJZ();
        builder.LJJJLL();
        C680150QfK c680150QfK = this.j;
        KProperty<?>[] kPropertyArr = y;
        if (((InterfaceC729650Scy) c680150QfK.getValue(this, kPropertyArr[5])).uk0() && !z) {
            z2 = true;
        }
        builder.LJJLIIIIJ(z2);
        builder.LJJLI(((InterfaceC729650Scy) this.j.getValue(this, kPropertyArr[5])).CJ());
        Boolean bool = Boolean.TRUE;
        builder.LJJL(bool);
        builder.needShieldPublishPrivateCell(bool);
        builder.LJJLIIIJ(z);
        InterfaceC762920TpX interfaceC762920TpX2 = (InterfaceC762920TpX) this.f.getValue(this, kPropertyArr[1]);
        if (interfaceC762920TpX2 != null) {
            mutableLiveDataXf = interfaceC762920TpX2.Xf();
        } else {
            mutableLiveDataXf = null;
        }
        builder.LJJLIL(mutableLiveDataXf);
        builder.LJJJJLL();
        builder.LJJJJL();
        builder.LJIIIZ(iDp2px);
        builder.LJIIIIZZ("edit_share_btn");
        builder.LJII("camera");
        builder.LJI(this.w);
        builder.LJJLIIIJJIZ(this.p);
        builder.LJJLIIIJILLIZJL(aLambdaS955S0100000_18);
        try {
            shareService.LJIIIIZZ(C2274291DtI.LJ(this), new LongPressDialogConfig(builder));
            A0().rV("InfiniIMShareApi", true);
            InterfaceC767530Twy interfaceC767530TwyE02 = E0();
            if (interfaceC767530TwyE02 == null || (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530TwyE02)) == null) {
                return;
            }
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.ShareDialog);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.inf43", "opimlonpre9di", "java/lang/Exception", ProfileManager.VERSION);
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), "打开面板失败");
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StoryEditBottomBarScene >>> showLongPressDialog error : ");
            sb.append(e.getMessage());
            C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
        }
    }
}
