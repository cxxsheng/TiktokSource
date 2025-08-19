package com.ss.android.ugc.aweme.tools.infini.moment.bottom;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0T60;
import X.C0TJ4;
import X.C0TSK;
import X.C0TSM;
import X.C0TSN;
import X.C1258004pL;
import X.C2268221DjV;
import X.C405860Foz;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC429700GmL;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import android.app.Activity;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.mob.NewMomentMob;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.newmoment.NewMomentKV;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.gamora.editor.next.task.TaskNavigator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniMomentEditBottomBarComponent extends UISlotComponent<InterfaceC383470Ety, InfiniMomentEditBottomBarScene, C405860Foz, C1258004pL> implements InterfaceC680210QfQ, InterfaceC762870TpS {

    /* renamed from: m, reason: collision with root package name */
    public static final C0TSN f13414m;
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final Lazy e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final Function0<C405860Foz> i;
    public final Function0<C1258004pL> j;
    public final C0TSK k;
    public final C679470QeE l;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.l;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C405860Foz> getDefaultStates() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1258004pL> getSceneActions() {
        return this.j;
    }

    public final Activity getActivity() {
        return (Activity) this.c.getValue(this, n[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, n[5]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC429780GmT) this.b.getValue(this, n[0])).zo0().LIZIZ(this.k);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC429780GmT) this.b.getValue(this, n[0])).zo0().LIZJ(this.k);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0TSN] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMomentEditBottomBarComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMomentEditBottomBarComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMomentEditBottomBarComponent.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniMomentEditBottomBarComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniMomentEditBottomBarComponent.class, "editRatioApi", "getEditRatioApi()Lcom/ss/android/ugc/gamora/editor/ratio/EditRatioApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniMomentEditBottomBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        f13414m = new Object() { // from class: X.0TSN
        };
    }

    public final void u0() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        NewMomentEnterEditParam momentModel = getCreationData().getMomentModel();
        Float fValueOf = null;
        if (momentModel != null) {
            fValueOf = Float.valueOf(momentModel.getMomentRatio());
        }
        int i = 1;
        if (Intrinsics.areEqual(fValueOf, 1.0f)) {
            Keva keva = NewMomentKV.LIZ;
            Intrinsics.checkNotNullParameter(Ratio.RATIO_1_TO_1, "ratio");
            NewMomentKV.LIZ.storeInt("now_camera_last_ratio", 1);
        } else if (Intrinsics.areEqual(fValueOf, 0.75f)) {
            Keva keva2 = NewMomentKV.LIZ;
            Ratio ratio = Ratio.RATIO_3_TO_4;
            Intrinsics.checkNotNullParameter(ratio, "ratio");
            Keva keva3 = NewMomentKV.LIZ;
            if (ratio != Ratio.RATIO_1_TO_1) {
                i = 0;
            }
            keva3.storeInt("now_camera_last_ratio", i);
        }
        Activity activity = getActivity();
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            if (!((IFamiliarToolsServiceProxy) this.e.getValue()).LIZ()) {
                IFamiliarToolsServiceProxy.DefaultImpls.showInviteDialog$default((IFamiliarToolsServiceProxy) this.e.getValue(), supportFragmentManager, "direct_shoot_now_tab", null, true, new InfiniMomentEditBottomBarComponent$onPublish$1(this), null, 36, null);
            } else if (((IFamiliarToolsServiceProxy) this.e.getValue()).LJ()) {
                IFamiliarToolsServiceProxy.DefaultImpls.showInviteDialog$default((IFamiliarToolsServiceProxy) this.e.getValue(), supportFragmentManager, "direct_shoot_now_tab", null, true, new InfiniMomentEditBottomBarComponent$onPublish$2(this), null, 36, null);
            } else {
                s0(new ALambdaS955S0100000_18(this, 41));
            }
        }
    }

    public final void s0(Function2<? super CreationData, ? super String, Unit> function2) {
        Integer numValueOf;
        NewMomentEnterEditParam momentModel = getCreationData().getMomentModel();
        if (momentModel == null) {
            return;
        }
        getCreationData().getEditContextModel().setEnableOptimizedRatioMask(1);
        TaskNavigator taskNavigator = new TaskNavigator(new C0TJ4() { // from class: X.0TSL
            @Override // X.C0TJ4
            public final void LIZ() {
            }

            @Override // X.C0TJ4
            public final void LIZIZ() {
            }

            @Override // X.C0TJ4
            public final void LIZJ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }
        }, "moment");
        InfiniPackData infiniPackData = getCreationData().getEditorData().getPackData().get(0);
        InfiniPackSyntheticData syntheticData = infiniPackData.getSyntheticData();
        C680160QfL c680160QfL = this.g;
        KProperty<?>[] kPropertyArr = n;
        C0TSM c0tsm = (C0TSM) c680160QfL.getValue(this, kPropertyArr[4]);
        Integer numValueOf2 = null;
        if (c0tsm != null) {
            numValueOf = Integer.valueOf(c0tsm.w3());
        } else {
            numValueOf = null;
        }
        syntheticData.setMaskLayerTop(numValueOf);
        InfiniPackSyntheticData syntheticData2 = infiniPackData.getSyntheticData();
        C0TSM c0tsm2 = (C0TSM) this.g.getValue(this, kPropertyArr[4]);
        if (c0tsm2 != null) {
            numValueOf2 = Integer.valueOf(c0tsm2.getMaskHeight());
        }
        syntheticData2.setMaskLayerBottom(numValueOf2);
        if (momentModel.getMomentRatio() == 1.0f) {
            infiniPackData.getSyntheticData().set1To1Mode(true);
            infiniPackData.getSyntheticData().setCanvasHeightOnSurface(infiniPackData.getSyntheticData().getCanvasWidthOnSurface());
        } else {
            infiniPackData.getSyntheticData().set4To3Mode(true);
            infiniPackData.getSyntheticData().setCanvasHeightOnSurface((int) (infiniPackData.getSyntheticData().getCanvasWidthOnSurface() / momentModel.getMomentRatio()));
        }
        InfiniNextApi infiniNextApi = (InfiniNextApi) this.d.getValue(this, kPropertyArr[2]);
        if (infiniNextApi != null) {
            infiniNextApi.JX(taskNavigator, false, false, new ALambdaS241S0300000_18(infiniPackData, (InfiniPackData) momentModel, (NewMomentEnterEditParam) function2, (Function2<? super CreationData, ? super String, Unit>) 109));
        }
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
            show();
            return true;
        }
        show();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0TSK] */
    public InfiniMomentEditBottomBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.c = C680170QfM.LIZ(diContainer, Activity.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniNextApi.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(642));
        this.f = C680170QfM.LIZ(diContainer, InfiniSaveDraftApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0TSM.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = AFLambdaS305S0000000_9.get$arr$(801);
        this.j = new ALambdaS849S0100000_18(this, 731);
        this.k = new InterfaceC429700GmL() { // from class: X.0TSK
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429700GmL
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return false;
                }
                InfiniMomentEditBottomBarComponent infiniMomentEditBottomBarComponent = this.a;
                infiniMomentEditBottomBarComponent.getActivity().finish();
                infiniMomentEditBottomBarComponent.getActivity().overridePendingTransition(0, 0);
                return true;
            }
        };
        this.l = new C679470QeE(AreaType.UNKNOWN, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }

    public final void t0(CreationData creationData, String str, String str2) {
        String string;
        FilterBean filterBean;
        boolean zNewMomentSaveLocalWithFrame = C2268221DjV.LIZ().LJJIJ().newMomentSaveLocalWithFrame();
        NewMomentMob.LIZ(creationData, str2);
        C0T60 c0t60LJJIJ = C2268221DjV.LIZ().LJJIJ();
        Activity activity = getActivity();
        NewMomentEnterEditParam momentModel = creationData.getMomentModel();
        if (momentModel != null && (filterBean = momentModel.getFilterBean()) != null) {
            string = Integer.valueOf(filterBean.getId()).toString();
        } else {
            string = null;
        }
        c0t60LJJIJ.LIZ(activity, string, str, null, Intrinsics.areEqual(str2, "auto"), zNewMomentSaveLocalWithFrame);
    }
}
