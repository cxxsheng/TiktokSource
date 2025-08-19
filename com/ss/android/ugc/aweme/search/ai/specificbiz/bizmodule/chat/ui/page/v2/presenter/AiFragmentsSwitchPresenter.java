package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter;

import X.AbstractC1075090dyS;
import X.C0KIM;
import X.C1197220h9R;
import X.C1200420hEb;
import X.C1200530hEm;
import X.C1202540hI1;
import X.C1202560hI3;
import X.C1202580hI5;
import X.C1202610hI8;
import X.C1203130hIy;
import X.C1203310hJG;
import X.C1203740hJx;
import X.C1203820hK5;
import X.C1203850hK8;
import X.C1203900hKD;
import X.C1CHT;
import X.C856803Gh;
import X.C893550Yuk;
import X.C895680YyB;
import X.C897720Z3n;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.KeyEventDispatcher;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiSchemaConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.ConversationFragment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer.AiDeleteAllPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer.AiDrawerContainerPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiInputTopHistoryModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiContextViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.PageSwitchAction;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider;
import com.ss.android.ugc.aweme.search.dynamic.business.mix.MixCardLayoutProvider;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiFragmentsSwitchPresenter extends QFragmentPresenter {
    public C1203740hJx a;
    public C1200530hEm b;
    public AiContextViewModel c;
    public C1203130hIy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiFragmentsSwitchPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final C1203820hK5 LLJJL(C1202560hI3 c1202560hI3) {
        String strLIZ;
        C1202580hI5 c1202580hI5;
        boolean z;
        C1202540hI1 c1202540hI1;
        C1203310hJG c1203310hJG;
        C1202540hI1 c1202540hI12;
        C1203310hJG c1203310hJG2;
        C1203740hJx c1203740hJx = this.a;
        if (c1203740hJx != null && (c1203310hJG2 = c1203740hJx.b) != null) {
            strLIZ = C1200420hEb.LIZ(c1203310hJG2.LIZ.LIZ.getGroupId());
            if (strLIZ.length() <= 0) {
                strLIZ = null;
            }
        } else {
            strLIZ = null;
        }
        if (c1202560hI3 != null && (c1202540hI12 = c1202560hI3.LIZIZ) != null) {
            c1202580hI5 = c1202540hI12.LJFF;
        } else {
            c1202580hI5 = null;
        }
        C1203740hJx c1203740hJx2 = this.a;
        if ((c1203740hJx2 != null && (c1203310hJG = c1203740hJx2.b) != null && !c1203310hJG.LIZJ(this.c, null) && strLIZ == null) || (c1202560hI3 != null && (c1202540hI1 = c1202560hI3.LIZIZ) != null && !c1202540hI1.LIZ())) {
            z = true;
        } else {
            z = false;
        }
        return new C1203820hK5(strLIZ, null, c1202580hI5, true, z, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C1202560hI3 c1202560hI3Yk1;
        MutableLiveData<C1202560hI3> mutableLiveData;
        NextLiveData<C1203850hK8> nextLiveData;
        Lifecycle lifecycle;
        final FragmentActivity activity;
        MutableLiveData<C1202560hI3> mutableLiveData2;
        C1203310hJG c1203310hJG;
        C1202560hI3 c1202560hI3Yk12;
        C1202610hI8 c1202610hI8;
        Integer numValueOf;
        this.c = C1197220h9R.LIZ(getQContext().activity());
        this.a = C893550Yuk.LIZ(getQContext().activity());
        this.b = C895680YyB.LIZ(getQContext().activity());
        C0KIM.LIZ(getQContext().activity());
        this.d = C897720Z3n.LIZ(getQContext().activity());
        C1203740hJx c1203740hJx = this.a;
        if (c1203740hJx != null) {
            C1200530hEm c1200530hEm = this.b;
            if (c1200530hEm != null && (c1202560hI3Yk12 = c1200530hEm.Yk1()) != null && (c1202610hI8 = c1202560hI3Yk12.LIZJ) != null && (numValueOf = Integer.valueOf(c1202610hI8.LIZLLL)) != null && numValueOf.intValue() == 2) {
                c1203310hJG = new C1203310hJG(c1202560hI3Yk12);
            } else {
                c1203310hJG = null;
            }
            c1203740hJx.b = c1203310hJG;
        }
        C1200530hEm c1200530hEm2 = this.b;
        if (c1200530hEm2 != null) {
            c1202560hI3Yk1 = c1200530hEm2.Yk1();
        } else {
            c1202560hI3Yk1 = null;
        }
        AiPageStateV2 aiPageStateV2LLJL = LLJL(c1202560hI3Yk1, this.c);
        C1203740hJx c1203740hJx2 = this.a;
        if (c1203740hJx2 != null) {
            c1203740hJx2.Zk1(aiPageStateV2LLJL);
        }
        C1203740hJx c1203740hJx3 = this.a;
        if (c1203740hJx3 != null) {
            c1203740hJx3.bl1(LLJJL(c1202560hI3Yk1));
        }
        LLJLILLLLZIIL(aiPageStateV2LLJL, true, false, null);
        C1200530hEm c1200530hEm3 = this.b;
        if (c1200530hEm3 != null && (mutableLiveData2 = c1200530hEm3.a) != null) {
            mutableLiveData2.observe(getFragment(), new C856803Gh(new ALambdaS499S0200000_26(c1200530hEm3, this, 48)));
        }
        DrawerLayout drawerLayout = (DrawerLayout) getQuery().find(R.id.f_p_res_0x7f0a2cf4).viewNullable();
        if (drawerLayout != null) {
            drawerLayout.addDrawerListener(new DrawerLayout.SimpleDrawerListener() { // from class: X.0hK6
                @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerClosed(View drawerView) {
                    FragmentManager childFragmentManager;
                    Fragment fragmentFindFragmentByTag;
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    C1203740hJx c1203740hJx4 = this.LIZ.a;
                    if (c1203740hJx4 != null) {
                        c1203740hJx4.j.setValue(Boolean.FALSE);
                    }
                    Fragment fragment = this.LIZ.getQContext().getFragment();
                    if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null && (fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("Drawer")) != null) {
                        fragmentFindFragmentByTag.setUserVisibleHint(false);
                        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction.hide(fragmentFindFragmentByTag);
                        fragmentTransactionBeginTransaction.commit();
                    }
                }
            });
        }
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            FragmentActivity owner = getQContext().activity();
            final ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 580);
            Intrinsics.checkNotNullParameter(owner, "owner");
            activity.getOnBackPressedDispatcher().addCallback(owner, new OnBackPressedCallback() { // from class: X.0FT8
                @Override // androidx.activity.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    if (!aLambdaS857S0100000_26.invoke().booleanValue()) {
                        setEnabled(false);
                        activity.getOnBackPressedDispatcher().onBackPressed();
                        setEnabled(true);
                    }
                    try {
                        C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.ui.ActivityBackPressedExtKt$backPressedCallback$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_ui_ActivityBackPressedExtKt$backPressedCallback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true);
                }
            });
        }
        Fragment fragment2 = getQContext().getFragment();
        if (fragment2 != null && (lifecycle = fragment2.getLifecycle()) != null) {
            lifecycle.addObserver(new C1203900hKD(this));
        }
        C1203740hJx c1203740hJx4 = this.a;
        if (c1203740hJx4 != null && (nextLiveData = c1203740hJx4.c) != null) {
            nextLiveData.observe(getFragment(), new C856803Gh(new ALambdaS910S0100000_26(this, 309)));
        }
        C1200530hEm c1200530hEm4 = this.b;
        if (c1200530hEm4 != null && (mutableLiveData = c1200530hEm4.a) != null) {
            mutableLiveData.observe(getFragment(), new C856803Gh(new ALambdaS910S0100000_26(this, 310)));
        }
    }

    public final AiPageStateV2 LLJL(C1202560hI3 c1202560hI3, AiContextViewModel aiContextViewModel) {
        C1202540hI1 c1202540hI1;
        C1203310hJG c1203310hJG;
        C1203740hJx c1203740hJx = this.a;
        if ((c1203740hJx != null && (c1203310hJG = c1203740hJx.b) != null && !c1203310hJG.LIZJ(aiContextViewModel, null)) || ((c1202560hI3 != null && (c1202540hI1 = c1202560hI3.LIZIZ) != null && !c1202540hI1.LIZ()) || aiContextViewModel == null || !aiContextViewModel.cl1(null))) {
            return AiPageStateV2.CONVERSATION;
        }
        return AiPageStateV2.WELCOME;
    }

    public final void LLJLIL(AiPageStateV2 aiPageStateV2, Integer num) {
        FragmentManager childFragmentManager;
        String strName;
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            if (aiPageStateV2 != null && (strName = aiPageStateV2.name()) != null) {
                List<Fragment> fragments = childFragmentManager.getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                for (Fragment fragment2 : fragments) {
                    if (Intrinsics.areEqual(fragment2.getTag(), strName)) {
                        if (num != null) {
                            num.intValue();
                            Transition transitionLIZJ = new C1CHT(getQContext().context()).LIZJ(num.intValue());
                            fragment2.setReturnTransition(transitionLIZJ);
                            if (transitionLIZJ != null) {
                                transitionLIZJ.addListener(new TransitionListenerAdapter() { // from class: X.0hKl
                                });
                            }
                        }
                    } else {
                        fragment2.setUserVisibleHint(true);
                    }
                }
            }
            childFragmentManager.popBackStack();
        }
    }

    public final void LLJLLL(PageSwitchAction pageSwitchAction, C1203740hJx c1203740hJx) {
        FragmentManager childFragmentManager;
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            if (pageSwitchAction == PageSwitchAction.BACK) {
                DrawerLayout drawerLayout = (DrawerLayout) getQuery().find(R.id.f_p_res_0x7f0a2cf4).viewNullable();
                if (drawerLayout != null) {
                    drawerLayout.closeDrawer(8388613);
                    return;
                }
                return;
            }
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("Drawer");
            if (fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = new AbstractC1075090dyS() { // from class: X.0YzI
                    @Override // X.AbstractC1075090dyS
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d020e;
                    }

                    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/chat/ui/page/v2/drawer/AiDrawerFragment";
                    }

                    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "AiDrawerFragment";
                    }

                    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
                    public final ChainLifecycleOwner SR() {
                        ChainLifecycleOwner chainLifecycleOwner;
                        ActivityResultCaller parentFragment = getParentFragment();
                        if ((parentFragment instanceof ChainLifecycleOwner) && (chainLifecycleOwner = (ChainLifecycleOwner) parentFragment) != null) {
                            return chainLifecycleOwner;
                        }
                        KeyEventDispatcher.Component activity = getActivity();
                        if (!(activity instanceof ChainLifecycleOwner)) {
                            return null;
                        }
                        return (ChainLifecycleOwner) activity;
                    }

                    @Override // X.AbstractC1075090dyS, X.InterfaceC1071550dsk
                    public final QIPresenter uN() {
                        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
                        qGroupPresenter2.add(new AiDrawerContainerPresenter());
                        qGroupPresenter2.add(new AiDeleteAllPresenter());
                        return qGroupPresenter2;
                    }

                    @Override // X.AbstractC1075090dyS
                    public final C895710YyE vV() {
                        Bundle arguments = getArguments();
                        if (arguments == null) {
                            arguments = new Bundle();
                        }
                        return new C895700YyD(this, arguments);
                    }
                };
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.ib7, fragmentFindFragmentByTag, "Drawer");
                fragmentTransactionBeginTransaction.show(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commit();
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction2.show(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction2.commit();
            }
            fragmentFindFragmentByTag.setUserVisibleHint(true);
            DrawerLayout drawerLayout2 = (DrawerLayout) getQuery().find(R.id.f_p_res_0x7f0a2cf4).viewNullable();
            if (drawerLayout2 != null) {
                drawerLayout2.openDrawer(8388613);
            }
            if (c1203740hJx == null) {
                return;
            }
            c1203740hJx.j.setValue(Boolean.TRUE);
        }
    }

    public final void LLJLILLLLZIIL(AiPageStateV2 aiPageStateV2, boolean z, boolean z2, Integer num) {
        FragmentManager childFragmentManager;
        Fragment conversationFragment;
        Transition transitionLIZJ;
        Fragment fragment = getQContext().getFragment();
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            if (aiPageStateV2 == AiPageStateV2.WELCOME) {
                conversationFragment = new AbstractC1075090dyS() { // from class: X.0Yy9
                    @Override // X.AbstractC1075090dyS
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0226;
                    }

                    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/chat/ui/page/v2/WelcomeFragment";
                    }

                    @Override // X.AbstractC1075090dyS, com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "WelcomeFragment";
                    }

                    @Override // X.AbstractC1075090dyS, X.InterfaceC1071550dsk
                    public final QIPresenter uN() {
                        return null;
                    }

                    @Override // X.AbstractC1075090dyS, X.InterfaceC1071550dsk
                    public final List<QUIModule> subModules() {
                        return CollectionsKt__CollectionsKt.mutableListOf(new AiInputTopHistoryModule());
                    }

                    @Override // com.bytedance.ies.ugc.aweme.category.component.fragment.ChainLifecycleFragment, com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
                    public final ChainLifecycleOwner SR() {
                        ChainLifecycleOwner chainLifecycleOwner;
                        ActivityResultCaller parentFragment = getParentFragment();
                        if ((parentFragment instanceof ChainLifecycleOwner) && (chainLifecycleOwner = (ChainLifecycleOwner) parentFragment) != null) {
                            return chainLifecycleOwner;
                        }
                        KeyEventDispatcher.Component activity = getActivity();
                        if (!(activity instanceof ChainLifecycleOwner)) {
                            return null;
                        }
                        return (ChainLifecycleOwner) activity;
                    }

                    @Override // X.AbstractC1075090dyS
                    public final C895710YyE vV() {
                        Bundle arguments = getArguments();
                        if (arguments == null) {
                            arguments = new Bundle();
                        }
                        return new C895700YyD(this, arguments);
                    }

                    @Override // X.AbstractC1075090dyS, androidx.fragment.app.Fragment
                    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                        C1204250hKm c1204250hKmLIZ;
                        C1202560hI3 c1202560hI3Yk1;
                        C1200530hEm c1200530hEmLIZ;
                        Context context;
                        String str;
                        C1204250hKm c1204250hKmLIZ2;
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
                        FragmentActivity activity = getActivity();
                        if (activity != null && (c1204250hKmLIZ2 = C895690YyC.LIZ(activity)) != null) {
                            c1204250hKmLIZ2.Zk1();
                        }
                        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id._g_res_0x7f0a0607);
                        if (viewGroup2 != null && (context = getContext()) != null) {
                            Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf("JsHandleAbility", "CardStatusChangeAbility");
                            GenericDynamicDataProvider genericDynamicDataProvider = new GenericDynamicDataProvider() { // from class: X.0YyA
                                @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicDataProvider, X.InterfaceC893620Yur
                                public final Map<String, Object> LIZJ(DynamicCardContext cardContext, C893960YvP dynamicData) {
                                    Intrinsics.checkNotNullParameter(cardContext, "cardContext");
                                    Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
                                    Map<String, Object> mapLIZJ = super.LIZJ(cardContext, dynamicData);
                                    mapLIZJ.put("is_new_framework_v2", Integer.valueOf(C942103fU.LIZ ? 1 : 0));
                                    return mapLIZJ;
                                }
                            };
                            C893570Yum c893570YumLIZ = C893660Yuv.LIZ("general", ThreadStrategyForRendering.PART_ON_LAYOUT);
                            c893570YumLIZ.LJIIIIZZ = true;
                            c893570YumLIZ.LJIILIIL = true;
                            DynamicDocument dynamicDocument = new DynamicDocument(context, new C893390YuU("ai_chat", "general", null, AFLambdaS379S0000000_21.get$arr$(57), genericDynamicDataProvider, setMutableSetOf, null, c893570YumLIZ, false, this, null, null, null, false, null, null, false, null, 2096452));
                            dynamicDocument.h = new C893470Yuc(dynamicDocument);
                            dynamicDocument.g = new MixCardLayoutProvider(context, dynamicDocument, false);
                            C893560Yul c893560YulLIZ = dynamicDocument.i.LIZ();
                            Intrinsics.checkNotNull(c893560YulLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.business.vh.GenericDynamicCard");
                            DynamicCardData dynamicCardData = new DynamicCardData();
                            String strLIZ = ((C1204020hKP) SearchAiSchemaConfig.LIZIZ.getValue()).LIZ();
                            if (strLIZ == null) {
                                strLIZ = "";
                            }
                            if (!C229400np.LIZ) {
                                str = "0";
                            } else {
                                str = ProfileManager.VERSION;
                            }
                            if (strLIZ.length() > 0) {
                                C1440650nU4 c1440650nU4 = new C1440650nU4(strLIZ);
                                c1440650nU4.LIZLLL("isHasLocalHistoryStorage", "0");
                                c1440650nU4.LIZLLL("AIGCHomePageOnboarding", str);
                                c1440650nU4.LIZIZ("isRemoveRecommend", 1);
                                strLIZ = c1440650nU4.LJ();
                                Intrinsics.checkNotNullExpressionValue(strLIZ, "build(...)");
                            }
                            dynamicCardData.setSchema(strLIZ);
                            ItemMobParam.LJLIL.getClass();
                            c893560YulLIZ.t2(new C893960YvP(dynamicCardData, null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("itemMobParam", new ItemMobParam()), TuplesKt.to("logData", new JSONObject())), null, 109), 0);
                            viewGroup2.addView(c893560YulLIZ.itemView, new ViewGroup.MarginLayoutParams(-1, -2));
                        }
                        FragmentActivity activity2 = getActivity();
                        if (activity2 != null && (c1204250hKmLIZ = C895690YyC.LIZ(activity2)) != null) {
                            FragmentActivity activity3 = getActivity();
                            if (activity3 != null && (c1200530hEmLIZ = C895680YyB.LIZ(activity3)) != null) {
                                c1202560hI3Yk1 = c1200530hEmLIZ.Yk1();
                            } else {
                                c1202560hI3Yk1 = null;
                            }
                            c1204250hKmLIZ.Yk1(c1202560hI3Yk1);
                        }
                        Intrinsics.checkNotNull(viewOnCreateView);
                        return viewOnCreateView;
                    }
                };
            } else {
                conversationFragment = new ConversationFragment();
            }
            if (num != null) {
                transitionLIZJ = new C1CHT(getQContext().context()).LIZJ(num.intValue());
            } else {
                transitionLIZJ = null;
            }
            conversationFragment.setEnterTransition(transitionLIZJ);
            if (z) {
                fragmentTransactionBeginTransaction.replace(R.id.ib4, conversationFragment, aiPageStateV2.name());
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.ib4, conversationFragment, aiPageStateV2.name());
                List<Fragment> fragments = childFragmentManager.getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                for (Fragment fragment2 : fragments) {
                    if (!Intrinsics.areEqual(fragment2.getTag(), "Drawer")) {
                        fragment2.setUserVisibleHint(false);
                        fragmentTransactionBeginTransaction.hide(fragment2);
                    }
                }
            }
            fragmentTransactionBeginTransaction.show(conversationFragment);
            conversationFragment.setUserVisibleHint(true);
            if (z2) {
                fragmentTransactionBeginTransaction.addToBackStack(null);
            }
            fragmentTransactionBeginTransaction.commit();
        }
    }
}
