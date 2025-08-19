package com.ss.android.ugc.aweme.im.component;

import X.AbstractC21647719h2;
import X.C039G;
import X.C08D7;
import X.C08ES;
import X.C0M1D;
import X.C0O4K;
import X.C0VSS;
import X.C1276810jDo;
import X.C1277010jE8;
import X.C1690690tzM;
import X.C1867440yaR;
import X.C1BQH;
import X.C1BQP;
import X.C1BSL;
import X.C205075156g;
import X.C205139158s;
import X.C20640315iw;
import X.C2065907wM;
import X.C2209831BUc;
import X.C2247161Cqd;
import X.C2248081Cs7;
import X.C2248231CsM;
import X.C3157014e;
import X.C544910LIo;
import X.C544940LIr;
import X.C788130Up6;
import X.C800620VMb;
import X.C818850VxY;
import X.InterfaceC1016903rY;
import X.InterfaceC1277160jEN;
import X.InterfaceC1339640kr9;
import X.InterfaceC1671650tUe;
import X.InterfaceC1863300yTl;
import X.InterfaceC1866060yYD;
import X.InterfaceC21628319du;
import X.InterfaceC21634319es;
import X.InterfaceC2248101Cs9;
import X.InterfaceC2248181CsH;
import X.InterfaceC847303Cq;
import X.RunnableC2248091Cs8;
import Y.ACallableS428S0100000_41;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TabHost;
import androidx.activity.result.ActivityResultCaller;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultIMDouyinOnlyFlavorService;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeLongLinkServiceImpl;
import com.ss.android.ugc.aweme.experiment.AwemeNoticeIssueFixSetting;
import com.ss.android.ugc.aweme.experiment.HpBottomTabChangeDelayAddListener;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.experiment.NoticePreferenceSwitch;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.framework.services.dyext.config.FlavorConfig;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.experiment.InputIntercpetDurationAB;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.component.MPFMessageTabComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.SessionListOptimizeHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMemoryMonitor;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.openplatform.api.model.ThirdShareParams;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.constant.NoticeSmartPreloadTriggerSource;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeSmartPreloadExp;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishService;
import com.ss.android.ugc.aweme.tools.external.publish.ToolsPublishServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class MPFMessageTabComponent extends BaseComponent<ViewModel> implements InterfaceC847303Cq, InterfaceC21634319es {
    public static final /* synthetic */ Collection l;
    public boolean a;
    public Dialog b;
    public InterfaceC2248101Cs9 c;
    public boolean h;
    public String i;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 312));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 192));
    public final MPFMessageTabComponent$mLoginOrLogoutListener$1 f = new IAccountService.ILoginOrLogoutListener() { // from class: com.ss.android.ugc.aweme.im.component.MPFMessageTabComponent$mLoginOrLogoutListener$1
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "MPFMessageTabComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            if (z && i == 1) {
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.component.MPFMessageTabComponent$mLoginOrLogoutListener$1$onAccountResult$provider$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                };
                Lazy lazy = NoticeManager.LIZ;
                NoticeManager.LIZJ().pullUnReadNotifyCount(bDNetworkTagContextProviderAdapter, false, 5);
                NoticeManager.LJIIIZ(bDNetworkTagContextProviderAdapter, false, 5);
            }
        }
    };
    public final C2247161Cqd g = new InterfaceC1277160jEN() { // from class: X.1Cqd
        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterForeground() {
        }

        @Override // X.InterfaceC1277160jEN
        public final void onMainActivityResumed() {
        }

        @Override // X.InterfaceC1277160jEN
        public final void onAppEnterBackGround() {
            Dialog dialog = this.a.b;
            if (dialog != null) {
                Intrinsics.checkNotNull(dialog);
                if (dialog.isShowing()) {
                    Dialog dialog2 = this.a.b;
                    Intrinsics.checkNotNull(dialog2);
                    dialog2.dismiss();
                    this.a.b = null;
                    EventBus eventBus = EventBus.getDefault();
                    this.a.getActivity();
                    eventBus.post(new C0LHU(3));
                }
            }
        }
    };
    public final C2248081Cs7 j = new TabHost.OnTabChangeListener() { // from class: X.1Cs7
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.TabHost.OnTabChangeListener
        public final void onTabChanged(String str) {
            Fragment fragmentFl1 = this.a.LLFZ().fl1("NOTIFICATION");
            if ((fragmentFl1 instanceof InterfaceC1866060yYD) && fragmentFl1.isAdded()) {
                InterfaceC1866060yYD interfaceC1866060yYD = (InterfaceC1866060yYD) fragmentFl1;
                String str2 = this.a.i;
                if (str2 == null) {
                    str2 = "";
                }
                interfaceC1866060yYD.HA(str2);
            }
        }
    };
    public final RunnableC2248091Cs8 k = new Runnable() { // from class: X.1Cs8
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityResultCaller activityResultCallerYk1 = this.a.LLFZ().Yk1();
            if (activityResultCallerYk1 instanceof InterfaceC1866060yYD) {
                ((InterfaceC1866060yYD) activityResultCallerYk1).rP();
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(8);
        l = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeSuperOnViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(105, 0, State.ON_HANDLE_PAGE_RESUME, false, "handlePageResume"));
        arrayList.add(new C0O4K(106, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(107, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(108, 0, State.BOTTOM_TAB_CLICK, false, "bottomTabClick"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return l;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFMessageTabComponent";
    }

    public final AbstractC21647719h2 LLFZ() {
        return (AbstractC21647719h2) this.d.getValue();
    }

    @Override // X.InterfaceC847303Cq
    public final void nS0() {
        Task.callInBackground(new ACallableS428S0100000_41(this, 3));
    }

    @Subscribe
    public final void onHalfChatEvent(C08ES c08es) {
        if (c08es == null) {
            return;
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        InterfaceC21628319du interfaceC21628319du = (InterfaceC21628319du) C788130Up6.LJFF(InterfaceC21628319du.class, activity);
        if (interfaceC21628319du != null) {
            interfaceC21628319du.dismissAllBottomBubble("open_chat");
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public static void LLI(String str) {
        InterfaceC1863300yTl mobService = IMProxy.get().getMobService();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        linkedHashMap.put("enter_method", "click_message_tab");
        ((C20640315iw) mobService).LJIJJLI(str, linkedHashMap, true);
    }

    @Override // X.InterfaceC847303Cq
    public final void t00(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(getActivity(), "homepage_message", "click_message");
            return;
        }
        String stringExtra = intent.getStringExtra("third_app_name");
        String stringExtra2 = intent.getStringExtra("third_package_name");
        String stringExtra3 = intent.getStringExtra("third_client_key");
        int intExtra = intent.getIntExtra("third_share_type", 0);
        String stringExtra4 = intent.getStringExtra("third_link_id");
        int intExtra2 = intent.getIntExtra("third_invite_app_id", 0);
        if (TextUtils.isEmpty(stringExtra) || getActivity() == null) {
            return;
        }
        String stringExtra5 = intent.getStringExtra("third_share_param_json_string");
        ThirdShareParams.Companion.getClass();
        ThirdShareParams thirdShareParamsLIZ = C544940LIr.LIZ(stringExtra5);
        if (thirdShareParamsLIZ == null) {
            C544910LIo c544910LIo = new C544910LIo();
            c544910LIo.LIZ.setShareType(intExtra);
            c544910LIo.LIZ.setAppName(stringExtra);
            c544910LIo.LIZ.setPackageName(stringExtra2);
            c544910LIo.LIZ.setLinkId(stringExtra4);
            c544910LIo.LIZ.setClientKey(stringExtra3);
            c544910LIo.LIZ.setInviteAppId(Integer.valueOf(intExtra2));
            thirdShareParamsLIZ = c544910LIo.LIZ;
        }
        this.b = IOpenplatformService.LIZ.getInstance().LJIIZILJ(getActivity(), thirdShareParamsLIZ);
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if ((!C3157014e.LIZ() && StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(intent.getData()), (CharSequence) "//function_center", false, 2, (Object) null)) || intent.getBooleanExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUBLISH", false) || intent.getBooleanExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT", false) || intent.getBooleanExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_STORY_PUBLISH", false) || intent.getBooleanExtra("nearby_publish_jump_to_nearby_tab", false) || (stringExtra = intent.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB")) == null || stringExtra.length() == 0 || stringExtra.equals("RECOMMEND") || stringExtra.equals("FAMILIAR") || stringExtra.equals("FOLLOW") || stringExtra.equals("NEARBY") || stringExtra.equals("xtab") || stringExtra.equals("MALL") || stringExtra.equals("land_tab")) {
            return false;
        }
        if (Intrinsics.areEqual("NOTIFICATION", stringExtra)) {
            if (!AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(getActivity(), "homepage_message", "click_message");
                return true;
            }
            String stringExtra2 = intent.getStringExtra("third_app_name");
            String stringExtra3 = intent.getStringExtra("third_package_name");
            String stringExtra4 = intent.getStringExtra("third_client_key");
            int intExtra = intent.getIntExtra("third_share_type", 0);
            String stringExtra5 = intent.getStringExtra("third_link_id");
            int intExtra2 = intent.getIntExtra("third_invite_app_id", 0);
            String stringExtra6 = intent.getStringExtra("jump_to_message_sub_tab");
            if (!TextUtils.isEmpty(stringExtra6)) {
                ActivityResultCaller activityResultCallerYk1 = LLFZ().Yk1();
                if (activityResultCallerYk1 instanceof InterfaceC1866060yYD) {
                    Intrinsics.checkNotNull(stringExtra6);
                    ((InterfaceC1866060yYD) activityResultCallerYk1).lg(stringExtra6);
                }
            }
            if (!TextUtils.isEmpty(stringExtra2) && getActivity() != null) {
                String stringExtra7 = intent.getStringExtra("third_share_param_json_string");
                ThirdShareParams.Companion.getClass();
                ThirdShareParams thirdShareParamsLIZ = C544940LIr.LIZ(stringExtra7);
                if (thirdShareParamsLIZ == null) {
                    C544910LIo c544910LIo = new C544910LIo();
                    c544910LIo.LIZ.setShareType(intExtra);
                    c544910LIo.LIZ.setAppName(stringExtra2);
                    c544910LIo.LIZ.setPackageName(stringExtra3);
                    c544910LIo.LIZ.setLinkId(stringExtra5);
                    c544910LIo.LIZ.setClientKey(stringExtra4);
                    c544910LIo.LIZ.setInviteAppId(Integer.valueOf(intExtra2));
                    thirdShareParamsLIZ = c544910LIo.LIZ;
                }
                this.b = IOpenplatformService.LIZ.getInstance().LJIIZILJ(getActivity(), thirdShareParamsLIZ);
            }
        }
        InterfaceC2248101Cs9 interfaceC2248101Cs9 = this.c;
        if (interfaceC2248101Cs9 != null) {
            interfaceC2248101Cs9.NI0();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v129, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v130, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        String string;
        String str;
        String string2;
        String string3;
        Integer numValueOf;
        boolean z2;
        FragmentActivity activity;
        FragmentActivity activity2;
        Context context;
        Resources resources;
        Configuration configuration;
        InterfaceC1016903rY iBottomTabChangeInterceptAbility;
        InterfaceC1016903rY iBottomTabChangeInterceptAbility2;
        Fragment fragment;
        View view;
        ViewTreeObserver viewTreeObserver;
        InterfaceC2248101Cs9 messageTabDotHelper;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (C1867440yaR.LIZ()) {
                Fragment fragment2 = getFragment();
                Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsFragment");
                messageTabDotHelper = new MessageTabDotHelperNew((AbsFragment) fragment2);
            } else {
                Fragment fragment3 = getFragment();
                Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsFragment");
                messageTabDotHelper = new MessageTabDotHelper((AbsFragment) fragment3);
            }
            messageTabDotHelper.register();
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            Fragment fragment4 = getFragment();
            Intrinsics.checkNotNull(fragment4);
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC2248101Cs9.class, messageTabDotHelper, fragment4);
            this.c = messageTabDotHelper;
            return;
        }
        boolean z3 = false;
        if (i == 102) {
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity activity3 = getActivity();
            c788130Up62.getClass();
            C788130Up6.LJ(InterfaceC847303Cq.class, this, activity3);
            EventBusWrapper.register(this);
            if (!AwemeNoticeIssueFixSetting.LIZJ()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C2248231CsM.LIZ) {
                    C2248231CsM.LIZIZ = jCurrentTimeMillis;
                    C2248231CsM.LIZ = false;
                }
            }
            DefaultIMDouyinOnlyFlavorService.LJI().LJ((C1BQH) this.e.getValue(), LLFZ(), getActivity());
            return;
        }
        if (i == 103) {
            if (AwemeNoticeIssueFixSetting.LIZJ() && (fragment = getFragment()) != null && (view = fragment.getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.1CsF
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        View view2;
                        ViewTreeObserver viewTreeObserver2;
                        Fragment fragment5 = this.a.getFragment();
                        if (fragment5 != null && (view2 = fragment5.getView()) != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                        }
                        IMLog2.LJIIJ(IMModuleTag.UNREAD, "MPFMessageTabComponent_onViewCreated_OnPreDraw", null);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (C2248231CsM.LIZ) {
                            C2248231CsM.LIZIZ = jCurrentTimeMillis2;
                            C2248231CsM.LIZ = false;
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
            AccountProxyService.get().addLoginOrLogoutListener(this.f);
            HomepageComplexServiceImpl.LIZ().LJIILJJIL(this.g);
            if (NunkiOptAB.LIZ()) {
                ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 195);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    if (!C800620VMb.LIZ()) {
                        aLambdaS879S0100000_48.invoke();
                    } else {
                        C1277010jE8.LIZLLL(aLambdaS879S0100000_48, new ALambdaS209S1100000_33("enable_yellowpoint_mob_degrade", aLambdaS879S0100000_48, 24));
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("nunki is not working!!!hasInit:");
                    sb.append(nunki.LJII);
                    NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                    aLambdaS879S0100000_48.invoke();
                }
            } else {
                ALambdaS879S0100000_48 aLambdaS879S0100000_482 = new ALambdaS879S0100000_48(this, 196);
                long jLIZ = C2065907wM.LIZ("enable_yellowpoint_mob_degrade");
                if (jLIZ > 0) {
                    BizDegradeStrategy.LIZIZ(jLIZ, "enable_yellowpoint_mob_degrade", aLambdaS879S0100000_482);
                } else {
                    BizDegradeStrategy.LIZJ("enable_yellowpoint_mob_degrade", aLambdaS879S0100000_482);
                }
            }
            if (HpBottomTabChangeDelayAddListener.LIZ() && (iBottomTabChangeInterceptAbility2 = EzHomePage.getIBottomTabChangeInterceptAbility()) != null) {
                iBottomTabChangeInterceptAbility2.Qx(this.j);
                this.h = true;
                return;
            }
            return;
        }
        if (i == 104) {
            AccountProxyService.get().removeLoginOrLogoutListener(this.f);
            HomepageComplexServiceImpl.LIZ().LJFF().LIZ(this.g);
            InterfaceC2248101Cs9 interfaceC2248101Cs9 = this.c;
            if (interfaceC2248101Cs9 != null) {
                interfaceC2248101Cs9.unregister();
            }
            if (HpBottomTabChangeDelayAddListener.LIZ() && (iBottomTabChangeInterceptAbility = EzHomePage.getIBottomTabChangeInterceptAbility()) != null) {
                iBottomTabChangeInterceptAbility.Do(this.j);
                this.h = false;
                return;
            }
            return;
        }
        if (i == 105) {
            FlavorConfig flavorConfig = FlavorConfig.INSTANCE;
            flavorConfig.ensureFlavorSet();
            if (flavorConfig.getFlavor() == 1) {
                DowngradeLongLinkServiceImpl.LIZJ().LIZIZ();
                return;
            }
            return;
        }
        if (i == 106) {
            if (!AwemeNoticeIssueFixSetting.LIZJ()) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C2248231CsM.LIZ) {
                    C2248231CsM.LIZIZ = jCurrentTimeMillis2;
                    C2248231CsM.LIZ = false;
                }
            }
            InterfaceC2248101Cs9 interfaceC2248101Cs92 = this.c;
            if (interfaceC2248101Cs92 != null) {
                interfaceC2248101Cs92.LK();
            }
            if (NunkiOptAB.LIZ()) {
                ALambdaS879S0100000_48 aLambdaS879S0100000_483 = new ALambdaS879S0100000_48(this, 193);
                Nunki nunki2 = C818850VxY.LIZ;
                if (nunki2.LJIIIIZZ && nunki2.LJII) {
                    if (!C800620VMb.LIZ()) {
                        aLambdaS879S0100000_483.invoke();
                    } else {
                        C1277010jE8.LIZLLL(aLambdaS879S0100000_483, new ALambdaS209S1100000_33("enable_tab_redpoint_degrade", aLambdaS879S0100000_483, 23));
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("nunki is not working!!!hasInit:");
                    sb2.append(nunki2.LJII);
                    NunkiLog.LIZIZ(StringBuilderCache.release(sb2));
                    aLambdaS879S0100000_483.invoke();
                }
            } else {
                ALambdaS879S0100000_48 aLambdaS879S0100000_484 = new ALambdaS879S0100000_48(this, 194);
                long jLIZ2 = C2065907wM.LIZ("enable_tab_redpoint_degrade");
                if (jLIZ2 > 0) {
                    BizDegradeStrategy.LIZIZ(jLIZ2, "enable_tab_redpoint_degrade", aLambdaS879S0100000_484);
                } else {
                    BizDegradeStrategy.LIZJ("enable_tab_redpoint_degrade", aLambdaS879S0100000_484);
                }
            }
            FlavorConfig flavorConfig2 = FlavorConfig.INSTANCE;
            flavorConfig2.ensureFlavorSet();
            if (flavorConfig2.getFlavor() == 1) {
                DowngradeLongLinkServiceImpl.LIZJ().LIZIZ();
                return;
            }
            return;
        }
        if (i == 107) {
            EventBusWrapper.unregister(this);
            return;
        }
        if (i == 108) {
            if (bundle != null) {
                string = bundle.getString("bottomTabName");
            } else {
                string = null;
            }
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                str = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(topActivity, R.color.__res_0x7f0610b5))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                str = null;
            }
            IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
            Pair[] pairArr = new Pair[10];
            pairArr[0] = TuplesKt.to("bottomTabName", string);
            pairArr[1] = TuplesKt.to("curTabName", LLFZ().j);
            pairArr[2] = TuplesKt.to("isLogin", Boolean.valueOf(AccountProxyService.userService().isLogin()));
            pairArr[3] = TuplesKt.to("uid", AccountProxyService.userService().getCurUserId());
            if (bundle != null) {
                string2 = bundle.getString("enter_from");
            } else {
                string2 = null;
            }
            pairArr[4] = TuplesKt.to("enterFrom", string2);
            if (bundle != null) {
                string3 = bundle.getString("enter_type");
            } else {
                string3 = null;
            }
            pairArr[5] = TuplesKt.to("enterType", string3);
            pairArr[6] = TuplesKt.to("isNightMode", Boolean.valueOf(TiktokSkinHelper.isNightMode()));
            FragmentActivity activity4 = getActivity();
            if (activity4 != null && (resources = activity4.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                numValueOf = Integer.valueOf(configuration.uiMode);
            } else {
                numValueOf = null;
            }
            pairArr[7] = TuplesKt.to("resources.configuration.uiMode", numValueOf);
            pairArr[8] = TuplesKt.to("AppCompatDelegate.getDefaultNightMode", Integer.valueOf(AppCompatDelegate.getDefaultNightMode()));
            pairArr[9] = TuplesKt.to("im_session_list_bg", str);
            IMLog2.LJIIJ(iMModuleTag, "MPFMessageTabComponent_bottomTabClick", MapsKt__MapsKt.mapOf(pairArr));
            String str2 = "";
            if (Intrinsics.areEqual("NOTIFICATION", string)) {
                String string4 = bundle.getString("login_title");
                String str3 = LLFZ().j;
                long j = bundle.getLong("start_time");
                if (!TextUtils.equals("NOTIFICATION", str3) && AccountProxyService.userService().isLogin()) {
                    InterfaceC1863300yTl mobService = IMProxy.get().getMobService();
                    Intrinsics.checkNotNullExpressionValue(mobService, "<get-mobService>(...)");
                    mobService.getClass();
                    MessageListPerfMonitor.LIZ.LJIIIZ(j);
                    RedPointReporter redPointReporter = RedPointReporter.a;
                    redPointReporter.getClass();
                    RedPointReporter.c = false;
                    redPointReporter.LJII("enterMessageList");
                    ImMemoryMonitor.LIZJ = ImMemoryMonitor.LIZIZ();
                }
                final String string5 = bundle.getString("enter_from");
                if (string5 == null) {
                    string5 = "";
                }
                String string6 = bundle.getString("event_type");
                if (string6 == null) {
                    string6 = "";
                }
                Iterator<InterfaceC2248181CsH> it = C1276810jDo.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LJIIJJI();
                }
                ConcurrentHashMap<Integer, Long> concurrentHashMap = C205075156g.LIZ;
                if (NoticePreferenceSwitch.LIZ()) {
                    C205075156g.LIZ.put(4, Long.valueOf(SystemClock.elapsedRealtime()));
                }
                C788130Up6 c788130Up63 = C788130Up6.LIZ;
                FragmentActivity activity5 = getActivity();
                c788130Up63.getClass();
                InterfaceC21628319du interfaceC21628319du = (InterfaceC21628319du) C788130Up6.LJFF(InterfaceC21628319du.class, activity5);
                if (interfaceC21628319du != null) {
                    interfaceC21628319du.hideSomeMainPageViewAbility();
                }
                Fragment fragment5 = getFragment();
                if (fragment5 != null && (context = fragment5.getContext()) != null) {
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().initialize(context);
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                if (!AccountProxyService.userService().isLogin()) {
                    if (!NoDoubleClickUtils.isDoubleClick(C2209831BUc.LJII())) {
                        CallScope callScope2 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope2.getHasMatched()) {
                            callScope2.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope2.getCallResult();
                        Fragment fragment6 = getFragment();
                        if (fragment6 != null) {
                            FragmentActivity activity6 = fragment6.getActivity();
                            C0VSS c0vss = new C0VSS();
                            c0vss.LIZ.putString("login_title", string4);
                            AccountProxyService.showLogin(activity6, string6, "click_message", c0vss.LIZ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                IPerfService.Companion.getClass();
                IPerfService.Companion.LIZ().imTrigger(3);
                boolean zLJJJJJL = IMProxy.get().getExperimentService().LJJJJJL();
                InputIntercpetDurationAB.LJ = true;
                if (InputIntercpetDurationAB.LIZJ() && InputIntercpetDurationAB.LIZIZ() <= 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                InputIntercpetDurationAB.LJII = z2;
                if (TextUtils.equals("NOTIFICATION", str3)) {
                    if (NoDoubleClickUtils.LIZ(C2209831BUc.LJIIJ("NOTIFICATION"), 500L)) {
                        ActivityResultCaller activityResultCallerYk1 = LLFZ().Yk1();
                        if (activityResultCallerYk1 instanceof InterfaceC1866060yYD) {
                            ((InterfaceC1866060yYD) activityResultCallerYk1).Ow();
                            NoDoubleClickUtils.LIZ.clear();
                        }
                        View viewLJII = C2209831BUc.LJII();
                        if (viewLJII != null) {
                            TimonTransmit.android_view_View_removeCallbacks(viewLJII, this.k);
                        }
                    } else {
                        View viewLJII2 = C2209831BUc.LJII();
                        if (viewLJII2 != null) {
                            TimonTransmit.android_view_View_postDelayed(viewLJII2, this.k, 510L);
                        }
                    }
                } else {
                    if (!this.a && NPreCreateV2AB.LJ()) {
                        this.a = true;
                        Fragment fragment7 = getFragment();
                        if (fragment7 != null && (activity = fragment7.getActivity()) != null) {
                            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getPerformanceService().getClass();
                            if (PlatformAbility.LIZIZ.getPerfOpt().LJ()) {
                                SessionListOptimizeHelper.LJFF(1, activity);
                            }
                        }
                    }
                    if (zLJJJJJL) {
                        C08D7.LIZ(new Runnable() { // from class: X.1CsD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                MPFMessageTabComponent mPFMessageTabComponent = this.a;
                                String str4 = string5;
                                mPFMessageTabComponent.getClass();
                                MPFMessageTabComponent.LLI(str4);
                            }
                        });
                    }
                    IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).clickMsgTabFromOutside(getActivity());
                    if (NoticeSmartPreloadExp.LIZ()) {
                        C205139158s.LIZIZ.LJI().LIZIZ(NoticeSmartPreloadTriggerSource.SOURCE_ENTER_MESSAGE_TAB.getSource(), null, null, string5);
                    }
                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getConversationService().LJJIFFI();
                }
                if (!zLJJJJJL) {
                    C08D7.LIZ(new Runnable() { // from class: X.1CsC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MPFMessageTabComponent mPFMessageTabComponent = this.a;
                            String str4 = string5;
                            mPFMessageTabComponent.getClass();
                            MPFMessageTabComponent.LLI(str4);
                        }
                    });
                }
                if (!"NOTIFICATION".equals(LLFZ().Yk1())) {
                    C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                    if (iMPFPageAbility != null) {
                        iMPFPageAbility.Qc0();
                    }
                    FragmentActivity activity7 = getActivity();
                    if (activity7 != null) {
                        TabRouteConfig tabRouteConfigLIZ = (TabRouteConfig) bundle.getParcelable("hp_route_config");
                        if (tabRouteConfigLIZ == null) {
                            tabRouteConfigLIZ = C1BQP.LIZ();
                        }
                        tabRouteConfigLIZ.c.length();
                        C0M1D.LIZ(activity7).GW("NOTIFICATION", tabRouteConfigLIZ);
                    }
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                    if (getFragment() instanceof InterfaceC1339640kr9) {
                        ToolsPublishService toolsPublishServiceLIZIZ = ToolsPublishServiceImpl.LIZIZ();
                        Fragment fragment8 = getFragment();
                        if (fragment8 != null) {
                            activity2 = fragment8.getActivity();
                        } else {
                            activity2 = null;
                        }
                        toolsPublishServiceLIZIZ.hidePublishView(activity2);
                    }
                    InterfaceC1671650tUe mPFBottomBarAbility = EzHomePage.INSTANCE.getMPFBottomBarAbility(getFragment());
                    if (mPFBottomBarAbility != null) {
                        mPFBottomBarAbility.yv0("MPFMessageTabComponent_toNotifyPage", true);
                    }
                }
                InterfaceC2248101Cs9 interfaceC2248101Cs93 = this.c;
                if (interfaceC2248101Cs93 != null) {
                    interfaceC2248101Cs93.Lm0();
                }
                DefaultIMDouyinOnlyFlavorService.LJI().LJFF(str3, LLFZ(), getActivity());
                C08D7.LIZ(new Runnable() { // from class: X.0ya8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService().getClass();
                        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
                        c1854620yFl.LIZ.setEventName("message");
                        c1854620yFl.LIZ.setLabelName("click");
                        C1866710yZG.onEvent(c1854620yFl);
                        MobClickCombiner.onEvent(ApplicationHolder.getApplication(), "message", "click");
                    }
                });
                if (!IMProxy.get().getXPlanService().LIZIZ()) {
                    EventBusWrapper.post("sessionListFragment-onMain:game");
                }
            } else {
                InputIntercpetDurationAB.LJ = false;
                if (InputIntercpetDurationAB.LIZJ() && InputIntercpetDurationAB.LIZIZ() <= 32) {
                    z3 = true;
                }
                InputIntercpetDurationAB.LJII = z3;
                if (Intrinsics.areEqual(this.i, "NOTIFICATION")) {
                    Iterator<InterfaceC2248181CsH> it2 = C1276810jDo.LIZIZ.iterator();
                    while (it2.hasNext()) {
                        it2.next().LJJIJLIJ();
                    }
                }
            }
            ActivityResultCaller activityResultCallerFl1 = LLFZ().fl1("NOTIFICATION");
            if ((activityResultCallerFl1 instanceof InterfaceC1866060yYD) && !this.h) {
                InterfaceC1866060yYD interfaceC1866060yYD = (InterfaceC1866060yYD) activityResultCallerFl1;
                if (string != null) {
                    str2 = string;
                }
                interfaceC1866060yYD.HA(str2);
            }
            this.i = string;
        }
    }
}
