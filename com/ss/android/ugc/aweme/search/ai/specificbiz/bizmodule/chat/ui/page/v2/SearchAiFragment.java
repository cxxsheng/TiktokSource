package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2;

import X.AbstractC1075090dyS;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1202980hIj;
import X.C1204250hKm;
import X.C1207550hQ6;
import X.C1208680hRv;
import X.C791720Uut;
import X.C895690YyC;
import X.C895700YyD;
import X.C895710YyE;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel.CopilotPanelRootModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.creationassistant.AiInputCreationAssistantModule;
import com.ss.android.ugc.aweme.search.ai.module.DispatchTouchEventFrameLayout;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiLaunchRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.gaokao.AiGaokaoRootModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.input.AiPageInputConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator.AiNavigatorRootModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator.AiNavigatorScene;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiContextCleanPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiFragmentsSwitchPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiInputHandleKeyboardDrawerConflictPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiInputHandleSevenSplitMaxHeightPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiInputParamPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiKeepLivePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiMobPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiSendQueryPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiSharePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiShowWelcomeHistoryPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiTTSPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AppBackgroundFocusClearPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shortcut.SearchAiDesktopWidgetUtil;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiQuickModule;
import com.ss.android.ugc.aweme.search.component.ui.input.module.SearchAiInputRootModule;
import com.ss.android.ugc.aweme.search.component.ui.input.voice.AiInputVoiceMaskModule;
import com.ss.android.ugc.aweme.search.component.ui.presenter.AiInputHandleVoiceInterruptPresenter;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiFragment extends AbstractC1075090dyS {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 551));

    @Override // X.AbstractC1075090dyS
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2eff;
    }

    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/chat/ui/page/v2/SearchAiFragment";
    }

    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchAiFragment";
    }

    @Override // X.AbstractC1075090dyS
    public final C895710YyE vV() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        return new C895700YyD(this, arguments);
    }

    @Override // X.AbstractC1075090dyS, X.InterfaceC1071550dsk
    public final List<QUIModule> subModules() {
        C1202560hI3 c1202560hI3Yk1;
        BaseAiQuickModule[] baseAiQuickModuleArr = new BaseAiQuickModule[6];
        baseAiQuickModuleArr[0] = new AiNavigatorRootModule(new C791720Uut(AiNavigatorScene.CHAT));
        baseAiQuickModuleArr[1] = new AiInputCreationAssistantModule();
        baseAiQuickModuleArr[2] = new CopilotPanelRootModule();
        baseAiQuickModuleArr[3] = new AiGaokaoRootModule();
        EnterMobParams enterMobParams = null;
        baseAiQuickModuleArr[4] = new AiInputVoiceMaskModule(null);
        C1208680hRv c1208680hRv = new C1208680hRv(new C1207550hQ6(), null);
        C1200530hEm c1200530hEm = (C1200530hEm) this.e.getValue();
        if (c1200530hEm != null && (c1202560hI3Yk1 = c1200530hEm.Yk1()) != null) {
            enterMobParams = c1202560hI3Yk1.LIZ;
        }
        baseAiQuickModuleArr[5] = new SearchAiInputRootModule(c1208680hRv, new AiPageInputConfig(enterMobParams));
        return CollectionsKt__CollectionsKt.mutableListOf(baseAiQuickModuleArr);
    }

    @Override // X.AbstractC1075090dyS, X.InterfaceC1071550dsk
    public final QIPresenter uN() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AppBackgroundFocusClearPresenter(this));
        qGroupPresenter2.add(new AiMobPresenter(this));
        qGroupPresenter2.add(new AiFragmentsSwitchPresenter(this));
        qGroupPresenter2.add(new QFragmentPresenter(this) { // from class: X.0hIg
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onBind(QModel qModel) {
                C1202560hI3 c1202560hI3Yk1;
                String enterFrom;
                EnterMobParams enterMobParams;
                C1200530hEm c1200530hEmLIZ = C895680YyB.LIZ(getQContext().activity());
                String enterFromSecond = null;
                if (c1200530hEmLIZ != null) {
                    c1202560hI3Yk1 = c1200530hEmLIZ.Yk1();
                } else {
                    c1202560hI3Yk1 = null;
                }
                if (c1202560hI3Yk1 != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                    enterFrom = enterMobParams.getEnterFrom();
                } else {
                    enterFrom = null;
                    if (c1202560hI3Yk1 != null) {
                    }
                    SearchAiDesktopWidgetUtil.LIZJ(enterFrom, enterFromSecond);
                }
                EnterMobParams enterMobParams2 = c1202560hI3Yk1.LIZ;
                if (enterMobParams2 != null) {
                    enterFromSecond = enterMobParams2.getEnterFromSecond();
                }
                SearchAiDesktopWidgetUtil.LIZJ(enterFrom, enterFromSecond);
            }
        });
        qGroupPresenter2.add(new AiContextCleanPresenter(this));
        qGroupPresenter2.add(new AiSharePresenter(this));
        qGroupPresenter2.add(new AiSendQueryPresenter(this));
        qGroupPresenter2.add(new AiInputParamPresenter(this));
        qGroupPresenter2.add(new C1202980hIj(this));
        qGroupPresenter2.add(new AiInputHandleSevenSplitMaxHeightPresenter(this));
        qGroupPresenter2.add(new AiShowWelcomeHistoryPresenter());
        qGroupPresenter2.add(new QFragmentPresenter(this) { // from class: X.0hIf
            public C1202930hIe a;
            public DispatchTouchEventFrameLayout b;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onUnBind() {
                super.onUnBind();
                DispatchTouchEventFrameLayout dispatchTouchEventFrameLayout = this.b;
                if (dispatchTouchEventFrameLayout != null) {
                    dispatchTouchEventFrameLayout.b.remove(this.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "fragment");
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.0hIe] */
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onBind(QModel qModel) {
                final C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
                this.a = new C08KW() { // from class: X.0hIe
                    @Override // X.C08KW
                    public void onDispatchTouchEvent(MotionEvent ev) {
                        View currentFocus;
                        C1202650hIC c1202650hIC2;
                        NextLiveData<Boolean> nextLiveData;
                        InterfaceC1202820hIT interfaceC1202820hIT;
                        InterfaceC1202820hIT interfaceC1202820hIT2;
                        Window window;
                        Intrinsics.checkNotNullParameter(ev, "ev");
                        if (ev.getAction() == 0) {
                            FragmentActivity activity = getFragment().getActivity();
                            if (activity != null && (window = activity.getWindow()) != null) {
                                currentFocus = window.getCurrentFocus();
                            } else {
                                currentFocus = null;
                            }
                            C1202650hIC c1202650hIC3 = c1202650hIC;
                            if ((c1202650hIC3 != null && (interfaceC1202820hIT2 = c1202650hIC3.a) != null && Intrinsics.areEqual(interfaceC1202820hIT2.LJJJLIIL(), Boolean.TRUE)) || ((c1202650hIC2 = c1202650hIC) != null && (nextLiveData = c1202650hIC2.g) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE))) {
                                C1202650hIC c1202650hIC4 = c1202650hIC;
                                if (c1202650hIC4 != null && (interfaceC1202820hIT = c1202650hIC4.a) != null) {
                                    interfaceC1202820hIT.LLIL(false);
                                    return;
                                }
                                return;
                            }
                            if (currentFocus == null) {
                                return;
                            }
                            currentFocus.clearFocus();
                            KeyboardUtils.dismissKeyboard(currentFocus);
                        }
                    }
                };
                DispatchTouchEventFrameLayout dispatchTouchEventFrameLayout = (DispatchTouchEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ib5);
                this.b = dispatchTouchEventFrameLayout;
                if (dispatchTouchEventFrameLayout != null) {
                    dispatchTouchEventFrameLayout.b.add(this.a);
                }
            }
        });
        qGroupPresenter2.add(new AiInputHandleVoiceInterruptPresenter(this, new ALambdaS857S0100000_26(this, 552)));
        qGroupPresenter2.add(new AiInputHandleKeyboardDrawerConflictPresenter(this));
        qGroupPresenter2.add(new AiKeepLivePresenter(this));
        qGroupPresenter2.add(new AiTTSPresenter(this));
        qGroupPresenter2.add(new QPresenter() { // from class: X.0hK7
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                final DrawerLayout drawerLayout = (DrawerLayout) getQuery().find(R.id.f_p_res_0x7f0a2cf4).viewNullable();
                if (drawerLayout == null) {
                    return;
                }
                View viewViewNullable = getQuery().find(R.id.ib7).viewNullable();
                if (viewViewNullable != null) {
                    ViewGroup.LayoutParams layoutParams = viewViewNullable.getLayoutParams();
                    layoutParams.width = (int) (ScreenUtils.getScreenWidth(getQContext().context()) * 0.8d);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewViewNullable, layoutParams);
                }
                drawerLayout.setDrawerLockMode(1);
                drawerLayout.addDrawerListener(new DrawerLayout.SimpleDrawerListener() { // from class: X.0hKc
                    @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                    public final void onDrawerClosed(View drawerView) {
                        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                        drawerLayout.setDrawerLockMode(1);
                    }

                    @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                    public final void onDrawerOpened(View drawerView) {
                        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                        drawerLayout.setDrawerLockMode(0);
                    }
                });
            }
        });
        return qGroupPresenter2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        C1204250hKm c1204250hKmLIZ;
        AiLaunchRecordInfo aiLaunchRecordInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity != null && (c1204250hKmLIZ = C895690YyC.LIZ(activity)) != null && (aiLaunchRecordInfo = c1204250hKmLIZ.a) != null) {
            aiLaunchRecordInfo.setTs_init_page(System.currentTimeMillis());
        }
    }

    @Override // X.AbstractC1075090dyS, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
