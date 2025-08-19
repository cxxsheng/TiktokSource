package com.ss.android.ugc.aweme.profile.edit.fragment.module;

import X.C0XNL;
import X.C107W;
import X.C1429405bt;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.pad_impl.profile.PadUIService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView;
import com.ss.android.ugc.aweme.profile.model.LandingSwitchEditInfo;
import com.ss.android.ugc.aweme.profile.model.LandingSwitchEditItem;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class TabLandingModule extends C107W {
    public DmtStatusView f;
    public PopupWindow g;
    public DuxBasicPanel h;
    public int i = -1;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(784));
    public final List<Pair<LandingSwitchEditItem, String>> k = new ArrayList();

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, TabLandingModule.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        LandingSwitchEditInfo landingSwitchEditInfo;
        List<LandingSwitchEditItem> landingItems;
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
        Integer switchLandingTabId = null;
        if (profileTabInfoStruct != null) {
            landingSwitchEditInfo = profileTabInfoStruct.getLandingSwitchEditInfo();
            if (landingSwitchEditInfo != null) {
                switchLandingTabId = landingSwitchEditInfo.getSwitchLandingTabId();
            }
        } else {
            landingSwitchEditInfo = null;
        }
        if (switchLandingTabId == null || (landingItems = landingSwitchEditInfo.getLandingItems()) == null || !(!landingItems.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.C107W
    public final void LJI(User user) {
        List<LandingSwitchEditItem> landingItems;
        Integer switchLandingTabId;
        Object next;
        String strTabName;
        LandingSwitchEditInfo landingSwitchEditInfo;
        LandingSwitchEditInfo landingSwitchEditInfo2;
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
        if (profileTabInfoStruct != null && (landingSwitchEditInfo2 = profileTabInfoStruct.getLandingSwitchEditInfo()) != null) {
            landingItems = landingSwitchEditInfo2.getLandingItems();
        } else {
            landingItems = null;
        }
        ProfileTabInfoStruct profileTabInfoStruct2 = user.getProfileTabInfoStruct();
        if (profileTabInfoStruct2 != null && (landingSwitchEditInfo = profileTabInfoStruct2.getLandingSwitchEditInfo()) != null) {
            switchLandingTabId = landingSwitchEditInfo.getSwitchLandingTabId();
        } else {
            switchLandingTabId = null;
        }
        int i = 0;
        if (landingItems != null) {
            int i2 = 0;
            for (Object obj : landingItems) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LandingSwitchEditItem landingSwitchEditItem = (LandingSwitchEditItem) obj;
                if (StringExtKt.isNotNullOrEmpty(landingSwitchEditItem.getName())) {
                    strTabName = landingSwitchEditItem.getName();
                } else {
                    Object value = this.j.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Iterator it = ((Set) value).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            int iTabType = ((IProfileTab) next).tabType();
                            Integer tabId = landingSwitchEditItem.getTabId();
                            if (tabId != null && iTabType == tabId.intValue()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    IProfileTab iProfileTab = (IProfileTab) next;
                    if (iProfileTab != null) {
                        strTabName = iProfileTab.tabName(user);
                    }
                    PandaLog.LIZIZ("TabLandingModule", "getTabName error");
                    i2 = i3;
                }
                if (strTabName != null) {
                    ((ArrayList) this.k).add(new Pair(landingSwitchEditItem, strTabName));
                } else {
                    PandaLog.LIZIZ("TabLandingModule", "getTabName error");
                }
                i2 = i3;
            }
        }
        Iterator it2 = ((ArrayList) this.k).iterator();
        int i4 = 0;
        while (true) {
            if (it2.hasNext()) {
                if (Intrinsics.areEqual(((LandingSwitchEditItem) ((Pair) it2.next()).getFirst()).getTabId(), switchLandingTabId)) {
                    break;
                } else {
                    i4++;
                }
            } else {
                i4 = -1;
                break;
            }
        }
        this.i = i4;
        if (((ArrayList) this.k).isEmpty()) {
            ProfileEditItemView profileEditItemViewLIZJ = LIZJ();
            if (profileEditItemViewLIZJ != null) {
                profileEditItemViewLIZJ.setVisibility(8);
            }
            PandaLog.LIZIZ("TabLandingModule", "loadData error, showTabs is Empty");
            return;
        }
        LIZJ().setLeftText("默认列表");
        ProfileEditItemView profileEditItemViewLIZJ2 = LIZJ();
        List<Pair<LandingSwitchEditItem, String>> list = this.k;
        int i5 = this.i;
        if (i5 != -1) {
            i = i5;
        }
        profileEditItemViewLIZJ2.setRightText((CharSequence) ((Pair) ((ArrayList) list).get(i)).getSecond());
    }

    public static void LJIIJJI(final TabLandingModule tabLandingModule, View view) {
        IPadUIService iPadUIServiceLJIJI;
        IPadUIService iPadUIServiceLJIJI2;
        boolean z;
        int iRoundToInt;
        tabLandingModule.getClass();
        TrackerAttributionWrapper.LIZLLL("edit_profile_default_tab_click", "com.ss.android.ugc.aweme.profile.edit.fragment.module.TabLandingModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.TabLandingModule", "mobModuleClick", "()V", "0");
        Context context = tabLandingModule.LIZJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String simpleName = null;
        final DuxSingleSelectionPanelView duxSingleSelectionPanelView = new DuxSingleSelectionPanelView(R.style.__res_0x7f1203c1, 18, context, null, Boolean.TRUE, false, true);
        duxSingleSelectionPanelView.showDividers(true);
        final ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) tabLandingModule.k).iterator();
        while (it.hasNext()) {
            arrayList.add(new DuxSelectionPanelView.SelectionItemData(null, (String) ((Pair) it.next()).getSecond(), null, 13));
        }
        int i = 0;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadUIService.class, false);
        if (serviceFromMap != null) {
            iPadUIServiceLJIJI = (IPadUIService) serviceFromMap;
        } else {
            iPadUIServiceLJIJI = PadUIService.LJIJI();
        }
        iPadUIServiceLJIJI.isPad();
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IPadUIService.class, false);
        if (serviceFromMap2 != null) {
            iPadUIServiceLJIJI2 = (IPadUIService) serviceFromMap2;
        } else {
            iPadUIServiceLJIJI2 = PadUIService.LJIJI();
        }
        if (iPadUIServiceLJIJI2 != null && iPadUIServiceLJIJI2.isPad()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else if (arrayList.size() <= 3) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        duxSingleSelectionPanelView.LJI();
        duxSingleSelectionPanelView.setItems(arrayList);
        duxSingleSelectionPanelView.setItemMargin(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, iRoundToInt);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxSingleSelectionPanelView, R.id.cgo);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        int i2 = tabLandingModule.i;
        if (i2 != -1) {
            i = i2;
        }
        duxSingleSelectionPanelView.select(i);
        duxSingleSelectionPanelView.registerItemSelectListener(new DuxSingleSelectionPanelView.OnItemSelectListener() { // from class: com.ss.android.ugc.aweme.profile.edit.fragment.module.TabLandingModule$onClick$content$1$1
            @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView.OnItemSelectListener
            public final void onItemSelected(DuxSelectionPanelItemView view2, final int i3) throws Throwable {
                View view3;
                Intrinsics.checkNotNullParameter(view2, "view");
                TabLandingModule tabLandingModule2 = this.LIZ;
                int i4 = tabLandingModule2.i;
                if (i4 == -1) {
                    i4 = 0;
                }
                if (i4 != i3) {
                    if (tabLandingModule2.g == null) {
                        View viewInflate = LayoutInflater.from(tabLandingModule2.LIZJ().getContext()).inflate(R.layout.__res_0x7f0d2a5b, (ViewGroup) null);
                        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uje);
                        tabLandingModule2.f = dmtStatusView;
                        if (dmtStatusView != null) {
                            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(tabLandingModule2.LIZJ().getContext()));
                        }
                        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
                        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                        tabLandingModule2.g = popupWindow;
                    }
                    DuxBasicPanel duxBasicPanel = tabLandingModule2.h;
                    if (duxBasicPanel != null && (view3 = duxBasicPanel.getView()) != null) {
                        PopupWindow popupWindow2 = tabLandingModule2.g;
                        if (popupWindow2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow2, view3, 17, 0, 0);
                        }
                        DmtStatusView dmtStatusView2 = tabLandingModule2.f;
                        if (dmtStatusView2 != null) {
                            dmtStatusView2.showLoading();
                        }
                    }
                    Integer bizId = ((LandingSwitchEditItem) ((Pair) ((ArrayList) this.LIZ.k).get(i3)).getFirst()).getBizId();
                    if (bizId != null) {
                        final TabLandingModule tabLandingModule3 = this.LIZ;
                        final List<DuxSelectionPanelView.SelectionItemData> list = arrayList;
                        DuxSingleSelectionPanelView duxSingleSelectionPanelView2 = duxSingleSelectionPanelView;
                        final int iIntValue = bizId.intValue();
                        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.profile.edit.fragment.module.TabLandingModule$onClick$content$1$1$onItemSelected$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                PopupWindow popupWindow3 = tabLandingModule3.g;
                                if (popupWindow3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow3);
                                }
                                String strLIZJ = list.get(i3).LIZJ();
                                if (strLIZJ != null) {
                                    tabLandingModule3.LIZJ().setRightText(strLIZJ);
                                }
                                LandingSwitchEditItem landingSwitchEditItem = (LandingSwitchEditItem) ((Pair) ((ArrayList) tabLandingModule3.k).get(i3)).getFirst();
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("tab_name", landingSwitchEditItem.getNameEn());
                                eventMapBuilderNewBuilder.appendParam("tab_id", landingSwitchEditItem.getTabId());
                                eventMapBuilderNewBuilder.appendParam("biz_id", landingSwitchEditItem.getBizId());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile_default_tab_select", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.TabLandingModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.TabLandingModule", "mobItemSelect", "(Lcom/ss/android/ugc/aweme/profile/model/LandingSwitchEditItem;)V", "0");
                                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                                Context context2 = tabLandingModule3.LIZJ().getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                DuxToastV2.makeShowSystemToast$default(duxToastV2, context2, "设置成功", null, null, 0, false, null, false, 252, null);
                                TabLandingModule tabLandingModule4 = tabLandingModule3;
                                tabLandingModule4.i = i3;
                                DuxBasicPanel duxBasicPanel2 = tabLandingModule4.h;
                                if (duxBasicPanel2 != null) {
                                    duxBasicPanel2.dismiss();
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        final ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(duxSingleSelectionPanelView2, tabLandingModule3, 71);
                        tabLandingModule3.getClass();
                        Single.create(new SingleOnSubscribe() { // from class: X.0Ga7
                            @Override // io.reactivex.SingleOnSubscribe
                            public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                try {
                                    emitter.onSuccess(SettingServiceImpl.LIZ().setSettings("landing_switch_biz_on", iIntValue));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.TabLandingModule$setTabLanding$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                    emitter.tryOnError(e);
                                }
                            }
                        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.0G9t
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(BaseResponse t2) {
                                Intrinsics.checkNotNullParameter(t2, "t");
                                function0.invoke();
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                PandaLog.LIZJ("TabLandingModule", "setTabLanding error", e);
                                aLambdaS563S0200000_38.invoke();
                            }
                        });
                        return;
                    }
                    return;
                }
                DuxBasicPanel duxBasicPanel2 = tabLandingModule2.h;
                if (duxBasicPanel2 == null) {
                    return;
                }
                duxBasicPanel2.dismiss();
            }
        });
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        Context context2 = tabLandingModule.LIZJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        builder.header(new C1429405bt(context2, new ACListenerS40S0100000_2(tabLandingModule, 3471)));
        builder.padCompatConfig(new DuxBasicPanel.PadCompatConfig(true, false, null, false, 14, null));
        builder.autoSwitchDayNight(true);
        builder.LJIILL = true;
        builder.useToneBg(true);
        builder.content(duxSingleSelectionPanelView);
        DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.04uq
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Dialog dialog;
                Window window;
                int i3;
                DuxBasicPanel duxBasicPanel = this.a.h;
                if (duxBasicPanel != null && (dialog = duxBasicPanel.getDialog()) != null && (window = dialog.getWindow()) != null) {
                    boolean z2 = !TiktokSkinHelper.isNightMode();
                    if (Build.VERSION.SDK_INT >= 26) {
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                        if (z2) {
                            i3 = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 16;
                        } else {
                            i3 = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-17);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i3);
                    }
                }
            }
        };
        builder.getClass();
        builder.LJIIZILJ = onShowListener;
        builder.adaptNavBarColor(true, null);
        DuxBasicPanel duxBasicPanelBuild = builder.build();
        tabLandingModule.h = duxBasicPanelBuild;
        duxBasicPanelBuild.show(tabLandingModule.LIZIZ().getParentFragmentManager(), "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(tabLandingModule.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.TabLandingModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_TabLandingModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
