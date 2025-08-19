package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.AbstractC1143580fkv;
import X.AbstractC21647719h2;
import X.C039G;
import X.C03HC;
import X.C0O4K;
import X.C1056630dUg;
import X.C1125980fIX;
import X.C1138900fdN;
import X.C1139270fdy;
import X.C1143510fko;
import X.C1143590fkw;
import X.C1143700fl7;
import X.C1143790flG;
import X.C1144030fle;
import X.C1BTA;
import X.C509430Jre;
import X.C509450Jrg;
import X.C565630M0g;
import X.C779860Ubl;
import X.C782350Ufm;
import X.CallableC1143550fks;
import X.InterfaceC1106330emq;
import X.ViewOnClickListenerC1143500fkn;
import Y.ACallableS412S0100000_25;
import Y.AConsumerS112S0100000_25;
import Y.AObjectS163S0100000_25;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeActivitySettingsManager;
import com.ss.android.ugc.aweme.experiment.LuckyBagEntranceSyncExperiment;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.entrance.IconFrame;
import com.ss.android.ugc.aweme.goldbooster.entrance.MoneyGrowthEntranceManager;
import com.ss.android.ugc.aweme.goldbooster.entrance.TipsFrame;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService;
import com.ss.android.ugc.aweme.goldbooster_api.activity.IActivitySettingsManager;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.shortcut.ShortcutsTask;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS376S0000000_19;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class MPFTaskPageComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection n;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(302));
    public C1143790flG b;
    public ViewOnClickListenerC1143500fkn c;
    public FrameLayout d;
    public final TransmitHandler e;
    public int[] f;
    public Disposable g;
    public AbstractC21647719h2 h;
    public final Lazy i;
    public final Lazy j;
    public AObjectS163S0100000_25 k;
    public volatile Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C1138900fdN f10324m;

    static {
        ArrayList arrayList = new ArrayList(5);
        n = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_CONFIGURATION_CHANGED, false, "onConfigurationChanged"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(105, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return n;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFTaskPageComponent";
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0fdN] */
    public MPFTaskPageComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MPFTaskPageComponent_<init>_mHandler");
        this.e = transmitHandler;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(304));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(303));
        this.f10324m = new JsEventSubscriber(this) { // from class: X.0fdN
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                IActivitySettingsManager iActivitySettingsManagerLIZIZ;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "task_page_close")) {
                    XReadableMap params = jsEvent.getParams();
                    String strOptString = null;
                    if (params != null) {
                        strOptString = XCollectionsKt.optString(params, "page_type", "");
                    }
                    if (Intrinsics.areEqual(strOptString, "halfScreenPage") && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("taskPageEduEntranceFrame", 1).getBoolean("has_shown", false) && (iActivitySettingsManagerLIZIZ = DowngradeActivitySettingsManager.LIZIZ()) != null) {
                        iActivitySettingsManagerLIZIZ.getSettings();
                    }
                }
            }
        };
    }

    public final boolean LLFZ() {
        boolean z;
        if (this.l == null) {
            C1BTA c1bta = C1BTA.LIZIZ;
            boolean zLJIIJ = c1bta.LJIIJ("homepage_lucky_bag", "homepage_bottom");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCanShowLuckyBagView is called, isLuckyBagExist = ");
            sb.append(zLJIIJ);
            ALog.i("MPFTaskPageComponent", StringBuilderCache.release(sb));
            if (zLJIIJ) {
                z = true;
                C1143510fko.LIZ.LIZ(null, true);
                ((IHomeEntranceMobService) this.a.getValue()).mobEntranceBottomEvent("home_page_lucky_bag");
            } else {
                boolean zLJIIJ2 = c1bta.LJIIJ("homepage_publish", "homepage_bottom");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isCanShowLuckyBagView is called, isPublishTabExist = ");
                sb2.append(zLJIIJ2);
                ALog.i("MPFTaskPageComponent", StringBuilderCache.release(sb2));
                if (zLJIIJ2) {
                    C1143510fko.LIZ.LIZ("camera_in_bottom", false);
                    ((IHomeEntranceMobService) this.a.getValue()).mobEntranceBottomEvent("home_page_camera");
                }
                z = false;
            }
            this.l = Boolean.valueOf(z);
        }
        Boolean bool = this.l;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean LLI() {
        ITaskPage taskPage;
        String stringExtra;
        Intent intent = getActivity().getIntent();
        if (intent == null || (taskPage = GoldBoosterDowngradeImpl.LIZ().getTaskPage()) == null) {
            return false;
        }
        boolean zIsTaskTabVisible = taskPage.isTaskTabVisible();
        if (intent.getBooleanExtra("is_show_money_growth", false)) {
            if (intent.hasExtra("enter_from")) {
                stringExtra = intent.getStringExtra("enter_from");
            } else {
                stringExtra = "luckycat_tab";
            }
            if (!zIsTaskTabVisible) {
                C1139270fdy.LJIIIZ(UGAllLinksManager.INSTANCE.LIZLLL(C1139270fdy.LJ()));
                taskPage.showMoneyGrowthFragment(stringExtra, null);
            }
            intent.putExtra("is_show_money_growth", false);
            return true;
        }
        if (zIsTaskTabVisible) {
            intent.putExtra("is_show_money_growth", false);
        }
        return false;
    }

    @Subscribe
    public final void onNewIntent(C1056630dUg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNewIntent by eventbus, ");
        sb.append("dylite_video_task");
        sb.append('=');
        sb.append(event.LIZ.getStringExtra("dylite_video_task"));
        ALog.i("MPFTaskPageComponent", StringBuilderCache.release(sb));
        Intent intent = event.LIZ;
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
            if (!activity.isFinishing() && intent.getBooleanExtra("open_lucky_cat_tab", false) && iGoldBoosterServiceLIZ.checkTaskPageNotNull()) {
                C1139270fdy.LJIIIZ(UGAllLinksManager.INSTANCE.LIZLLL(C1139270fdy.LJ()));
                String stringExtra = intent.getStringExtra("enter_from");
                if (!TextUtils.isEmpty(stringExtra)) {
                    iGoldBoosterServiceLIZ.showMoneyGrowthFragment(stringExtra, null);
                } else {
                    iGoldBoosterServiceLIZ.showMoneyGrowthFragment("new_intent", null);
                }
            } else if (!LLI()) {
                iGoldBoosterServiceLIZ.tryHideMoneyGrowthFragment();
            }
        }
        String stringExtra2 = event.LIZ.getStringExtra("dylite_video_task");
        if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
            InterfaceC1106330emq interfaceC1106330emq = (InterfaceC1106330emq) GoldPendantService.INSTANCE.query(InterfaceC1106330emq.class);
            if (interfaceC1106330emq != null) {
                interfaceC1106330emq.LLJLL(stringExtra2);
                return;
            }
            return;
        }
        ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
        if (iLuckybirdServiceLIZ == null) {
            return;
        }
        iLuckybirdServiceLIZ.LJ();
        C1125980fIX.LIZ.LJI(stringExtra2);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i2;
        IHomeBottomTabAbility bottomTabAbility;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        View view;
        View view2;
        View view3;
        ViewStub viewStub;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            EventCenter.registerJsEventSubscriber("task_page_close", this.f10324m);
            return;
        }
        FrameLayout frameLayout = null;
        if (i == 102) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewCreated: activity=");
            sb.append(getActivity());
            sb.append(", fragment=");
            sb.append(getFragment());
            ALog.i("MPFTaskPageComponent", StringBuilderCache.release(sb));
            Task.callInBackground(new ACallableS412S0100000_25(this, 12));
            Fragment fragment = getFragment();
            if (fragment != null && (view3 = fragment.getView()) != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.j39)) != null) {
                viewStub.inflate();
            }
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (view2 = fragment2.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j36);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            this.b = new C1143790flG(getActivity());
            ALog.i("gold_entrance", "MPFTaskPageComponent onViewCreated");
            if (!C1143510fko.LIZIZ) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("lucky_bag_tech_mpf_init", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagTechMobHelper", "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagTechMobHelper", "sendMPFInitMob", "()V", "0");
                if (!C1143510fko.LIZIZ) {
                    C1143510fko.LIZIZ = true;
                }
            }
            boolean zLLFZ = LLFZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doInitEntrance, isShow is ");
            sb2.append(zLLFZ);
            ALog.i("gold_entrance", StringBuilderCache.release(sb2));
            Fragment fragment3 = getFragment();
            if (fragment3 != null && (view = fragment3.getView()) != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ozm);
            }
            this.d = frameLayout;
            if (frameLayout != null) {
                if (zLLFZ) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                frameLayout.setVisibility(i2);
                Fragment fragment4 = getFragment();
                Intrinsics.checkNotNull(fragment4);
                this.c = new ViewOnClickListenerC1143500fkn(fragment4, frameLayout, this.b);
                if (frameLayout.getVisibility() == 0 && ((Boolean) LuckyBagEntranceSyncExperiment.LIZ.getValue()).booleanValue() && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.b) != null) {
                    mutableLiveData.observe(getActivity(), new C509450Jrg(new ALambdaS885S0100000_1(frameLayout, 179)));
                }
                if (!GoldBoosterDowngradeImpl.LIZ().enableColdStartLuckyBagEntranceOpt()) {
                    final ViewOnClickListenerC1143500fkn viewOnClickListenerC1143500fkn = this.c;
                    if (viewOnClickListenerC1143500fkn != null) {
                        C779860Ubl.LIZJ("gold_entrance", "start Init");
                        viewOnClickListenerC1143500fkn.c.add(new C1143590fkw(viewOnClickListenerC1143500fkn));
                        viewOnClickListenerC1143500fkn.c.add(new IconFrame(viewOnClickListenerC1143500fkn));
                        viewOnClickListenerC1143500fkn.c.add(new TipsFrame());
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0fku
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewOnClickListenerC1143500fkn viewOnClickListenerC1143500fkn2 = viewOnClickListenerC1143500fkn;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewOnClickListenerC1143500fkn2.a);
                                C779860Ubl.LIZJ("gold_entrance", "performCreateView");
                                Iterator<AbstractC1143580fkv<?>> it = viewOnClickListenerC1143500fkn2.c.iterator();
                                while (it.hasNext()) {
                                    AbstractC1143580fkv<?> next = it.next();
                                    Context context = viewOnClickListenerC1143500fkn2.a.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    FrameLayout parent = viewOnClickListenerC1143500fkn2.a;
                                    next.getClass();
                                    Intrinsics.checkNotNullParameter(parent, "parent");
                                    next.LIZJ = context;
                                    next.LIZIZ = parent;
                                    View viewLIZ = next.LIZ(context, parent);
                                    Intrinsics.checkNotNullParameter(viewLIZ, "<set-?>");
                                    next.LIZ = viewLIZ;
                                    View viewLIZJ = next.LIZJ();
                                    if (viewOnClickListenerC1143500fkn2.a.indexOfChild(viewLIZJ) < 0) {
                                        viewOnClickListenerC1143500fkn2.a.addView(viewLIZJ);
                                    }
                                    viewLIZJ.bringToFront();
                                }
                            }
                        });
                        if (!C1143510fko.LIZLLL) {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("lucky_bag_tech_create_view", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagTechMobHelper", "com.ss.android.ugc.aweme.goldbooster.entrance.LuckyBagTechMobHelper", "sendLuckViewCreatedMob", "()V", "0");
                            if (!C1143510fko.LIZLLL) {
                                C1143510fko.LIZLLL = true;
                            }
                        }
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.goldbooster.entrance.EntranceFrameManager$init$2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LiveData liveData = (LiveData) viewOnClickListenerC1143500fkn.i.getValue();
                                ViewOnClickListenerC1143500fkn viewOnClickListenerC1143500fkn2 = viewOnClickListenerC1143500fkn;
                                liveData.observe(viewOnClickListenerC1143500fkn2.d, new C509430Jre(new ALambdaS909S0100000_25(viewOnClickListenerC1143500fkn2, 102)));
                                C1BTA c1bta = C1BTA.LIZIZ;
                                ViewOnClickListenerC1143500fkn viewOnClickListenerC1143500fkn3 = viewOnClickListenerC1143500fkn;
                                c1bta.LJI(viewOnClickListenerC1143500fkn3.d, new AObjectS163S0100000_25(viewOnClickListenerC1143500fkn3, 9));
                            }
                        });
                        viewOnClickListenerC1143500fkn.h.getClass();
                        Observable<TipsData> observableDistinctUntilChanged = C1143700fl7.c.distinctUntilChanged();
                        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "distinctUntilChanged(...)");
                        Disposable disposableSubscribe = observableDistinctUntilChanged.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(viewOnClickListenerC1143500fkn, 99), 51), new AConsumerS112S0100000_25((Function1) new ALambdaS376S0000000_19(0), 51));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        viewOnClickListenerC1143500fkn.b.add(disposableSubscribe);
                        viewOnClickListenerC1143500fkn.h.getClass();
                        Observable<IconData> observableDistinctUntilChanged2 = C1143700fl7.d.distinctUntilChanged();
                        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged2, "distinctUntilChanged(...)");
                        Disposable disposableSubscribe2 = observableDistinctUntilChanged2.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(viewOnClickListenerC1143500fkn, 100), 51), new AConsumerS112S0100000_25((Function1) new ALambdaS376S0000000_19(1), 51));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                        viewOnClickListenerC1143500fkn.b.add(disposableSubscribe2);
                        viewOnClickListenerC1143500fkn.h.getClass();
                        Observable<LottieData> observableDistinctUntilChanged3 = C1143700fl7.e.distinctUntilChanged();
                        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged3, "distinctUntilChanged(...)");
                        Disposable disposableSubscribe3 = observableDistinctUntilChanged3.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(viewOnClickListenerC1143500fkn, 101), 51), new AConsumerS112S0100000_25((Function1) new ALambdaS376S0000000_19(2), 51));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
                        viewOnClickListenerC1143500fkn.b.add(disposableSubscribe3);
                    }
                    if (C1144030fle.LIZJ.isOpenOptLuckyBag()) {
                        Task.callInBackground(CallableC1143550fks.a);
                    } else {
                        MoneyGrowthEntranceManager.LJ();
                    }
                }
            }
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.addRequest(new ShortcutsTask());
            transaction.commit();
            LLI();
            if (this.k == null) {
                this.k = new AObjectS163S0100000_25(this, 10);
            }
            AObjectS163S0100000_25 aObjectS163S0100000_25 = this.k;
            if (aObjectS163S0100000_25 != null) {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.observe(getActivity(), aObjectS163S0100000_25, false);
            }
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            this.h = C565630M0g.LIZ(activity);
            IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ != null) {
                ALog.i("MPFTaskPageComponent", "handleTaskPageVisibleChange() subscribe(visible)");
                this.g = iGoldBoosterServiceLIZ.luckyCatFragmentChange().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS897S0100000_13(this, 183), 73));
                return;
            }
            return;
        }
        if (i == 103) {
            if (this.b != null) {
                ALog.i("TaskPageImpl", "onConfigurationChanged");
                return;
            }
            return;
        }
        if (i == 104) {
            ViewOnClickListenerC1143500fkn viewOnClickListenerC1143500fkn2 = this.c;
            if (viewOnClickListenerC1143500fkn2 != null) {
                Iterator<AbstractC1143580fkv<?>> it = viewOnClickListenerC1143500fkn2.c.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL();
                }
                Iterator<Disposable> it2 = viewOnClickListenerC1143500fkn2.b.iterator();
                while (it2.hasNext()) {
                    it2.next().dispose();
                }
            }
            EventBusWrapper.unregister(this);
            EventCenter.unregisterJsEventSubscriber("task_page_close", this.f10324m);
            AObjectS163S0100000_25 aObjectS163S0100000_252 = this.k;
            if (aObjectS163S0100000_252 != null) {
                Lazy<SplashPublicLifecycleVM> lazy2 = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.removeObserver(aObjectS163S0100000_252);
            }
            this.k = null;
            return;
        }
        if (i == 105) {
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.g = null;
        }
    }
}
