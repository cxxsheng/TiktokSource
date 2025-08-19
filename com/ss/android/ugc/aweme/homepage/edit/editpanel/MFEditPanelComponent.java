package com.ss.android.ugc.aweme.homepage.edit.editpanel;

import O.O;
import X.C039G;
import X.C0O4K;
import X.C1013750cNW;
import X.C1791160wbP;
import X.C1BP6;
import X.C1BPM;
import X.C1BPP;
import X.C1BPQ;
import X.C1BPT;
import X.C1BPV;
import X.C1BPZ;
import X.C788130Up6;
import X.C806920VeJ;
import X.InterfaceC1791130wbM;
import X.InterfaceC2209471BSs;
import Y.ACListenerS40S0100000_2;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.HpPinTopAdaptPadExp;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.MFEditPanelComponent;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment.EditPanelAdaptLargeFontExp;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class MFEditPanelComponent extends BaseComponent<ViewModel> implements C1BPT {
    public static final /* synthetic */ Collection h;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 275));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 756));
    public C1BPZ c;
    public DuxBasicPanel d;
    public C1BPV e;
    public WeakReference<IDuxToastOperation> f;
    public boolean g;

    static {
        ArrayList arrayList = new ArrayList(3);
        h = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFEditPanelComponent";
    }

    @Override // X.C1BPT
    public final void RZ0() {
        C806920VeJ.LIZIZ.LIZLLL("TabEdit", "[MFEditPanel] tryDismissEditPanel");
        DuxBasicPanel duxBasicPanel = this.d;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C1BPT.class, this, activity);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.1BPU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View view;
                    MFEditPanelComponent mFEditPanelComponent = this.a;
                    if (mFEditPanelComponent.g) {
                        C1BPX.LIZIZ.LJIIIIZZ("MFEditPanel", "onViewCreated call after onDestroyView");
                        return;
                    }
                    Fragment fragment = mFEditPanelComponent.getFragment();
                    C1BPZ c1bpz = null;
                    if (fragment != null && (view = fragment.getView()) != null) {
                        objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wd0);
                    } else {
                        objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    if (objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof C1BPZ) {
                        c1bpz = (C1BPZ) objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }
                    mFEditPanelComponent.c = c1bpz;
                    C1BPV c1bpv = new C1BPV(this.a.getActivity());
                    final MFEditPanelComponent mFEditPanelComponent2 = this.a;
                    c1bpv.LIZ = new C1BPY() { // from class: X.1BPO
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.C1BPY
                        public final void LJJIZ() {
                            String strLIZ;
                            BasicPanelDefaultHeader basicPanelDefaultHeader;
                            String strCurrentShowTab;
                            InterfaceC1009050cFw pinTopAbility;
                            ITopTabAbility topTabAbility;
                            View containerView;
                            String strLIZ2;
                            AbsFragment absFragment;
                            C1BP6 c1bp6 = C1BP6.LIZIZ;
                            if (c1bp6.LJFF()) {
                                final MFEditPanelComponent mFEditPanelComponent3 = mFEditPanelComponent2;
                                C1BPS c1bps = new C1BPS("long_press_toptab");
                                String curUserId = AccountProxyService.userService().getCurUserId();
                                if (curUserId == null) {
                                    curUserId = "0";
                                }
                                if (!Intrinsics.areEqual(C2208461BOv.LJ, curUserId)) {
                                    C1BTG.LIZIZ.LIZLLL("TabEdit", "[MFEditPanel] tryShowEditPanel render data is not current user");
                                    return;
                                }
                                Pair<Integer, String> pairLIZLLL = c1bp6.LIZLLL();
                                if (pairLIZLLL.getFirst().intValue() == 0) {
                                    Fragment fragment2 = mFEditPanelComponent3.getFragment();
                                    if ((fragment2 instanceof AbsFragment) && (absFragment = (AbsFragment) fragment2) != null && !absFragment.isViewValid()) {
                                        C1BTG.LIZIZ.LJIIIIZZ("TabEdit", "[MFEditPanel]can not perform this action after onSaveInstanceState");
                                        pairLIZLLL = TuplesKt.to(7, "can not perform this action after onSaveInstanceState.");
                                    } else {
                                        InterfaceC1676930tdA mFBarContainerAbility = EzHomePage.INSTANCE.getMFBarContainerAbility(mFEditPanelComponent3.getActivity());
                                        if (mFBarContainerAbility != null && mFBarContainerAbility.LY0() && !C853790XUo.LIZ()) {
                                            if (((DialogShowingManager) mFEditPanelComponent3.a.getValue()).isTopTabEditPanelShowing(true)) {
                                                C1BTG.LIZIZ.LJIIIIZZ("TabEdit", "[MFEditPanel]edit panel is showing");
                                                pairLIZLLL = TuplesKt.to(1, "edit panel is showing.");
                                            } else {
                                                C1BTG.LIZIZ.LIZLLL("TabEdit", "[MFEditPanel]success");
                                                pairLIZLLL = TuplesKt.to(0, "success");
                                            }
                                        } else {
                                            C1BTG.LIZIZ.LJIIIIZZ("TabEdit", "[MFEditPanel]title bar container not show");
                                            pairLIZLLL = TuplesKt.to(3, "title bar container not show.");
                                        }
                                    }
                                }
                                int iIntValue = pairLIZLLL.getFirst().intValue();
                                String second = pairLIZLLL.getSecond();
                                if (iIntValue != 0) {
                                    C16W2.LIZ(1, iIntValue, second);
                                    return;
                                }
                                final String str = c1bps.LIZ;
                                String str2 = "homepage_control";
                                if (!Intrinsics.areEqual(str, "homepage_control")) {
                                    str2 = "manual_edit";
                                }
                                C2208371BOm c2208371BOm = new C2208371BOm(new C781740Uen(str2, null, 2));
                                if (!c2208371BOm.LJ()) {
                                    C16W2.LIZ(1, 6, "data is invalid.");
                                    return;
                                }
                                final C1BPM c1bpm = new C1BPM(mFEditPanelComponent3.getActivity(), c2208371BOm);
                                String str3 = "拖动调整频道顺序";
                                String str4 = "";
                                if (EditPanelAdaptLargeFontExp.LIZ()) {
                                    C1461905h8 c1461905h8 = new C1461905h8(mFEditPanelComponent3.getActivity());
                                    C1BPP c1bppLIZ = C1BPQ.LIZ();
                                    if (c1bppLIZ == null || (strLIZ2 = c1bppLIZ.LIZ()) == null) {
                                        strLIZ2 = "";
                                    }
                                    if (!Intrinsics.areEqual(strLIZ2, "")) {
                                        str3 = strLIZ2;
                                    }
                                    c1461905h8.LJIIJ.setText(str3);
                                    c1461905h8.setForceSupportSwipeToClose(false);
                                    ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(mFEditPanelComponent3, 2325);
                                    ViewExtensionsKt.expandTouchArea(c1461905h8.LJIIIIZZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1461905h8.LJIIIIZZ, aCListenerS40S0100000_2);
                                    basicPanelDefaultHeader = c1461905h8;
                                } else {
                                    BasicPanelDefaultHeader basicPanelDefaultHeader2 = new BasicPanelDefaultHeader(mFEditPanelComponent3.getActivity(), null, null, false, false, 30, null);
                                    C1BPP c1bppLIZ2 = C1BPQ.LIZ();
                                    if (c1bppLIZ2 == null || (strLIZ = c1bppLIZ2.LIZ()) == null) {
                                        strLIZ = "";
                                    }
                                    if (!Intrinsics.areEqual(strLIZ, "")) {
                                        str3 = strLIZ;
                                    }
                                    BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader2, str3, null, null, 6, null);
                                    basicPanelDefaultHeader2.setForceSupportSwipeToClose(false);
                                    basicPanelDefaultHeader2.setOnCloseClickListener(new ACListenerS40S0100000_2(mFEditPanelComponent3, 2326));
                                    basicPanelDefaultHeader = basicPanelDefaultHeader2;
                                }
                                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                                builder.header(basicPanelDefaultHeader);
                                builder.content(c1bpm);
                                builder.adaptNavBarColor(true, null);
                                builder.useToneBg(true);
                                builder.backgroundDimEnable(true);
                                builder.LJIIJJI = new DialogInterface.OnDismissListener() { // from class: com.ss.android.ugc.aweme.homepage.edit.editpanel.MFEditPanelComponent$tryShowEditPanel$duxPanel$1
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        String strCurrentShowTab2;
                                        String str5;
                                        String strLIZJ;
                                        InterfaceC1791130wbM engine;
                                        ((DialogShowingManager) mFEditPanelComponent3.a.getValue()).setTopTabEditPanelShowing(false);
                                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                                        if (topTabAbility2 == null || (strCurrentShowTab2 = topTabAbility2.currentShowTab(true)) == null) {
                                            strCurrentShowTab2 = "";
                                        }
                                        String enterMethod = str;
                                        boolean hasEdit = c1bpm.getHasEdit();
                                        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab2);
                                        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                                        eventMapBuilderNewBuilder.appendParam("click_type", "close");
                                        if (hasEdit) {
                                            str5 = ProfileManager.VERSION;
                                        } else {
                                            str5 = "0";
                                        }
                                        eventMapBuilderNewBuilder.appendParam("is_edit_tab", str5);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("longpress_sort_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabMobHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabMobHelper", "mobLongPressSortPanelClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", ProfileManager.VERSION);
                                        C1BPM c1bpm2 = c1bpm;
                                        EditPanelAdapter editPanelAdapter = c1bpm2.b;
                                        editPanelAdapter.getClass();
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) editPanelAdapter.b));
                                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) editPanelAdapter.a);
                                        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
                                        arrayList.addAll(mutableList);
                                        c1bpm2.a.LIZ(arrayList);
                                        Pair<Boolean, Integer> pairLIZIZ = c1bpm2.a.LIZIZ(MultiTabChangeEvent.Reason.MAIN_TAB_CONFIG, null);
                                        boolean zBooleanValue = pairLIZIZ.getFirst().booleanValue();
                                        int iIntValue2 = pairLIZIZ.getSecond().intValue();
                                        if (!zBooleanValue) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(mFEditPanelComponent3.getActivity(), "调整失败!", 1));
                                        } else if (iIntValue2 == 0) {
                                            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
                                            if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
                                                C1791160wbP c1791160wbP = new C1791160wbP();
                                                c1791160wbP.LIZ = "edit_panel_sort_success";
                                                c1791160wbP.LIZJ = true;
                                                c1791160wbP.LJFF = true;
                                                PzComponent pzComponentHd = engine.hd(c1791160wbP.LIZ());
                                                engine.LIZLLL(pzComponentHd, new ALambdaS493S0200000_20(engine, pzComponentHd, 59));
                                            }
                                            Drawable drawable = ContextCompat.getDrawable(mFEditPanelComponent3.getActivity(), R.drawable.__res_0x7f082b8f);
                                            if (drawable != null) {
                                                MFEditPanelComponent mFEditPanelComponent4 = mFEditPanelComponent3;
                                                C1BPP c1bppLIZ3 = C1BPQ.LIZ();
                                                if (c1bppLIZ3 == null || (strLIZJ = c1bppLIZ3.LIZJ()) == null) {
                                                    strLIZJ = "";
                                                }
                                                DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mFEditPanelComponent4.getActivity(), R.color.__res_0x7f060096));
                                                WeakReference<IDuxToastOperation> weakReference = mFEditPanelComponent4.f;
                                                if (weakReference != null) {
                                                    IDuxToastOperation iDuxToastOperation = weakReference.get();
                                                    if (iDuxToastOperation != null) {
                                                        iDuxToastOperation.dismiss();
                                                    }
                                                    mFEditPanelComponent4.f = null;
                                                }
                                                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                                                FragmentActivity activity = mFEditPanelComponent4.getActivity();
                                                if (Intrinsics.areEqual(strLIZJ, "")) {
                                                    strLIZJ = "调整成功";
                                                }
                                                mFEditPanelComponent4.f = new WeakReference<>(duxToastV2.LJFF(activity, new DuxToastContent.DuxToastTextAndTopImageContent(strLIZJ, drawable), null, new DuxToastCenterLocation(0, 0), 1000, false, false, false));
                                            }
                                            C1013750cNW.LIZIZ(strCurrentShowTab2, "success_edit");
                                        }
                                        C1BP6.LIZIZ.LJ();
                                        mFEditPanelComponent3.d = null;
                                    }
                                };
                                builder.LJJIII = true;
                                DuxBasicPanel duxBasicPanelBuild = builder.build();
                                mFEditPanelComponent3.d = duxBasicPanelBuild;
                                try {
                                    WeakReference<IDuxToastOperation> weakReference = mFEditPanelComponent3.f;
                                    if (weakReference != null) {
                                        IDuxToastOperation iDuxToastOperation = weakReference.get();
                                        if (iDuxToastOperation != null) {
                                            iDuxToastOperation.dismiss();
                                        }
                                        mFEditPanelComponent3.f = null;
                                    }
                                    duxBasicPanelBuild.show(mFEditPanelComponent3.getActivity().getSupportFragmentManager(), "");
                                    if (Intrinsics.areEqual(c1bps.LIZ, "long_press_toptab") && C084300De.LIZ && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (containerView = topTabAbility.getContainerView()) != null) {
                                        containerView.performHapticFeedback(0);
                                    }
                                    C2266561Dgp.LJFF();
                                    if (HpPinTopAdaptPadExp.LIZ() && (pinTopAbility = EzHomePage.getPinTopAbility()) != null) {
                                        pinTopAbility.Kj();
                                    }
                                    ((DialogShowingManager) mFEditPanelComponent3.a.getValue()).setTopTabEditPanelShowing(true);
                                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                                    if (topTabAbility2 != null && (strCurrentShowTab = topTabAbility2.currentShowTab(true)) != null) {
                                        str4 = strCurrentShowTab;
                                    }
                                    C1013750cNW.LIZJ(str4, str);
                                    c1bp6.LIZ();
                                    C16W2.LIZ(0, 0, "show panel success.");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.edi9.mfe", "trsedpan", "java/lang/Exception", ProfileManager.VERSION);
                                    C16W2.LIZ(1, 8, O.C("catch exception: ", e.getMessage()));
                                }
                            }
                        }
                    };
                    C1BPZ c1bpz2 = mFEditPanelComponent2.c;
                    if (c1bpz2 != null) {
                        c1bpz2.setOnDispatchTouchEventListener(c1bpv);
                    }
                    this.a.e = c1bpv;
                    TabChangeServiceImpl.LIZJ().LIZ(this.a.getActivity()).x7((InterfaceC2209471BSs) this.a.b.getValue());
                }
            }, "top_tab");
            return;
        }
        if (i == 102) {
            C1BPZ c1bpz = this.c;
            if (c1bpz != null) {
                c1bpz.setOnDispatchTouchEventListener(null);
            }
            C1BPV c1bpv = this.e;
            if (c1bpv != null) {
                c1bpv.LIZ = null;
            }
            this.e = null;
            InterfaceC2209471BSs interfaceC2209471BSs = (InterfaceC2209471BSs) this.b.getValue();
            if (interfaceC2209471BSs != null) {
                TabChangeServiceImpl.LIZJ().LIZ(getActivity()).Wh(interfaceC2209471BSs);
            }
            this.g = true;
            return;
        }
        if (i == 103) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C1BPT.class, this);
        }
    }
}
