package com.ss.android.ugc.aweme.closefriends.moment;

import X.C037Y;
import X.C059V;
import X.C1072340du1;
import X.C1214150hak;
import X.C1401250mSW;
import X.C1401330mSe;
import X.C1401370mSi;
import X.C1402150mTy;
import X.C1402160mTz;
import X.C1402170mU0;
import X.C1402430mUQ;
import X.C1402620mUj;
import X.C1404970mYW;
import X.C1405340mZ7;
import X.C1CHT;
import X.C2236408il;
import X.C508020JpN;
import X.C551480LdH;
import X.C8389039k;
import X.InterfaceC1402650mUm;
import X.InterfaceC1402950mVG;
import X.InterfaceC1403840mWh;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS112S0100000_25;
import Y.AObjectS166S0100000_29;
import Y.AObjectS64S0110000_29;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.Transition;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.experiment.AggregationPreLoadOptimizeExperiment;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendsMobParams;
import com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment;
import com.ss.android.ugc.aweme.closefriends.moment.adapter.MomentListAdapter;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes24.dex */
public final class MomentListFragment extends Fragment implements InterfaceC1402950mVG, LazyFragmentPagerAdapter.Laziable, SceneInterface {
    public static final /* synthetic */ int C = 0;
    public Disposable c;
    public boolean d;
    public String e;
    public View f;
    public View g;
    public RecyclerView h;
    public InterfaceC1403840mWh k;
    public C1401370mSi l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f8919m;
    public View n;
    public View o;
    public boolean p;
    public CloseFriendsMobParams q;
    public String s;
    public InterfaceC1402650mUm w;
    public C1402430mUQ x;
    public View y;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, BalanceExecutionNormalLow.ID));
    public final int r = 3;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8920t = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 280));
    public final int u = ((Number) AggregationPreLoadOptimizeExperiment.LIZ.getValue()).intValue();
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 128));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(86));
    public final C1402620mUj A = new C059V() { // from class: X.0mUj
        @Override // X.C059V
        public final void LIZ(C1402430mUQ item) {
            List list;
            MutableLiveData<Integer> mutableLiveDataLJIILIIL;
            MutableLiveData mutableLiveDataLJIJI;
            MutableLiveData<String> mutableLiveDataLJIILLIIL;
            Intrinsics.checkNotNullParameter(item, "item");
            MomentListFragment momentListFragment = this.LIZ;
            momentListFragment.getClass();
            String strLIZJ = item.LIZJ();
            InterfaceC1403840mWh interfaceC1403840mWh = momentListFragment.k;
            if (interfaceC1403840mWh != null && (mutableLiveDataLJIILLIIL = interfaceC1403840mWh.LJIILLIIL()) != null) {
                mutableLiveDataLJIILLIIL.setValue(strLIZJ);
            }
            InterfaceC1403840mWh interfaceC1403840mWh2 = momentListFragment.k;
            if (interfaceC1403840mWh2 != null && (mutableLiveDataLJIJI = interfaceC1403840mWh2.LJIJI()) != null) {
                list = (List) mutableLiveDataLJIJI.getValue();
            } else {
                list = null;
            }
            InterfaceC1403840mWh interfaceC1403840mWh3 = momentListFragment.k;
            if (interfaceC1403840mWh3 != null && (mutableLiveDataLJIILIIL = interfaceC1403840mWh3.LJIILIIL()) != null) {
                mutableLiveDataLJIILIIL.setValue(Integer.valueOf(C1401250mSW.LIZJ(strLIZJ, list)));
            }
            momentListFragment.x = item;
            InterfaceC1402650mUm interfaceC1402650mUm = momentListFragment.w;
            if (interfaceC1402650mUm != null) {
                interfaceC1402650mUm.LIZ(item);
            }
            EventBusWrapper.post(new Object() { // from class: X.0mUo
            });
        }
    };
    public final AObjectS64S0110000_29 B = new AObjectS64S0110000_29(this, 0);

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/closefriends/moment/MomentListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MomentListFragment";
    }

    @Override // X.InterfaceC1402950mVG
    public final C1402430mUQ T5() {
        return this.x;
    }

    @Override // X.InterfaceC1402950mVG
    public final boolean F4() {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            return recyclerView.canScrollVertically(-1);
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void postponeEnterTransition() {
        if (!CloseFriendsSettings.LIZ().getMomentListAnimationEnable()) {
            return;
        }
        super.postponeEnterTransition();
    }

    @Override // androidx.fragment.app.Fragment
    public final void startPostponedEnterTransition() {
        if (!CloseFriendsSettings.LIZ().getMomentListAnimationEnable()) {
            return;
        }
        super.startPostponedEnterTransition();
    }

    public final MomentListAdapter uV() {
        return (MomentListAdapter) this.j.getValue();
    }

    public final MomentMemoryManager vV() {
        return (MomentMemoryManager) this.z.getValue();
    }

    public final boolean wV() {
        if (!Intrinsics.areEqual(this.e, "") && !Intrinsics.areEqual(this.e, AccountProxyService.userService().getCurUserId())) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Disposable disposable;
        MutableLiveData mutableLiveDataLJIJI;
        super.onDestroyView();
        InterfaceC1403840mWh interfaceC1403840mWh = this.k;
        if (interfaceC1403840mWh != null && (mutableLiveDataLJIJI = interfaceC1403840mWh.LJIJI()) != null) {
            mutableLiveDataLJIJI.removeObserver(this.B);
        }
        Disposable disposable2 = this.c;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.c) != null) {
            disposable.dispose();
        }
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        C1402160mTz c1402160mTzLIZ;
        MutableLiveData<C1402170mU0> mutableLiveData;
        super.onResume();
        if (C8389039k.LIZ() && this.d && (c1402160mTzLIZ = C1402150mTy.LIZ(getActivity())) != null && (mutableLiveData = c1402160mTzLIZ.a) != null) {
            mutableLiveData.setValue(new C1402170mU0(0, "aggregateFeedPage", true, false));
        }
        this.d = false;
    }

    public final void xV() {
        if (isVisible()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "moment_feed_page");
            eventMapBuilderNewBuilder.appendParam("is_empty", 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_empty_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment", "com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment", "sendEmptyMob", "(Ljava/lang/String;)V", "0");
        }
    }

    @Override // X.InterfaceC1402950mVG
    public final View so() {
        String value;
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        MutableLiveData<String> mutableLiveDataLJIILLIIL;
        InterfaceC1403840mWh interfaceC1403840mWh = this.k;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (interfaceC1403840mWh != null && (mutableLiveDataLJIILLIIL = interfaceC1403840mWh.LJIILLIIL()) != null) {
            value = mutableLiveDataLJIILLIIL.getValue();
        } else {
            value = null;
        }
        int iLIZJ = C1401250mSW.LIZJ(value, uV().d);
        uV().getClass();
        if (iLIZJ < 0) {
            iLIZJ = 0;
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (!(layoutManager instanceof LinearLayoutManager) || layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(iLIZJ)) == null || ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.jsl)) != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById))) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.l_6_res_0x7f0a5309);
    }

    @Override // X.InterfaceC1402950mVG
    public final void Oh(float f) {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.setAlpha(f);
        }
    }

    @Override // X.InterfaceC1402950mVG
    public final void Vk(float f) {
        View view = this.g;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        Serializable serializable;
        CloseFriendsMobParams closeFriendsMobParams;
        boolean zIsFromMomentTab;
        FragmentActivity fragmentActivity;
        C1405340mZ7 c1405340mZ7;
        super.onCreate(bundle);
        this.d = true;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("selected_aweme_id");
        } else {
            string = null;
        }
        this.s = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("mob_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof CloseFriendsMobParams) {
            closeFriendsMobParams = (CloseFriendsMobParams) serializable;
        } else {
            closeFriendsMobParams = null;
        }
        this.q = closeFriendsMobParams;
        if (closeFriendsMobParams != null) {
            zIsFromMomentTab = closeFriendsMobParams.isFromMomentTab();
        } else {
            zIsFromMomentTab = false;
        }
        this.e = "";
        if (zIsFromMomentTab) {
            CloseFriendsMobParams closeFriendsMobParams2 = this.q;
            if (closeFriendsMobParams2 != null) {
                closeFriendsMobParams2.getHomepageOwnerId();
            }
        } else {
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                arguments3.getString("close_friend_uid");
            }
        }
        CloseFriendsMobParams closeFriendsMobParams3 = this.q;
        if (closeFriendsMobParams3 != null) {
            closeFriendsMobParams3.getEnterFrom();
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (c1405340mZ7 = (C1405340mZ7) C551480LdH.LIZJ(fragmentActivity, "MomentActivityExtHelper")) != null) {
            this.k = c1405340mZ7.LIZJ.a;
        }
        this.l = C1401330mSe.LIZ(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData mutableLiveDataLJIIZILJ;
        MutableLiveData mutableLiveDataLJIJI;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FpsMonitorFactory.Companion.create("close_friend_list_fragment").startRecyclerView(this.h);
        postponeEnterTransition();
        int iLIZJ = C1401250mSW.LIZJ(this.s, uV().d);
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            int itemCount = iLIZJ + 1;
            if (itemCount < 0) {
                itemCount = 0;
            } else if (itemCount >= uV().getItemCount()) {
                itemCount = uV().getItemCount() - 1;
            }
            linearLayoutManager.scrollToPositionWithOffset(itemCount, ((Number) this.v.getValue()).intValue());
        }
        Object parent = view.getParent();
        if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
            OneShotPreDrawListener.Companion.add(view2, new ALambdaS554S0200000_29(view2, this, 20));
        }
        InterfaceC1403840mWh interfaceC1403840mWh = this.k;
        if (interfaceC1403840mWh != null && (mutableLiveDataLJIJI = interfaceC1403840mWh.LJIJI()) != null) {
            mutableLiveDataLJIJI.observeForever(this.B);
        }
        InterfaceC1403840mWh interfaceC1403840mWh2 = this.k;
        if (interfaceC1403840mWh2 != null && (mutableLiveDataLJIIZILJ = interfaceC1403840mWh2.LJIIZILJ()) != null) {
            mutableLiveDataLJIIZILJ.observe(getViewLifecycleOwner(), new AObjectS166S0100000_29(this, 58));
        }
        if (Intrinsics.areEqual(this.e, "") || Intrinsics.areEqual(this.e, AccountProxyService.userService().getCurUserId())) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).closeFriendsExternalService().getMomentComponentService().LIZ();
            MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
            PublishSubject publishSubject = MomentPublishManager.LJFF;
            final AFLambdaS387S0000000_29 aFLambdaS387S0000000_29 = AFLambdaS387S0000000_29.get$arr$(43);
            this.c = publishSubject.filter(new Predicate(aFLambdaS387S0000000_29) { // from class: X.0mUl
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS387S0000000_29, "function");
                    this.a = aFLambdaS387S0000000_29;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS913S0100000_29(this, NitaOptAB.OPEN_ALL), 33), new AConsumerS112S0100000_25((Function1) AFLambdaS365S0000000_12.get$arr$(185), 33));
        }
        C1401370mSi c1401370mSi = this.l;
        if (c1401370mSi != null && (mutableLiveData = c1401370mSi.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C508020JpN(new ALambdaS913S0100000_29(this, 126)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        DmtStatusView dmtStatusView;
        View view;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBus.getDefault().register(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1005, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gkn);
        } else {
            dmtStatusView = null;
        }
        this.f8919m = dmtStatusView;
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d100a, this.f8919m, false);
        if (wV() && (view = this.n) != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0_8_res_0x7f0ab1a0);
            if (textView != null) {
                BrandService brandService = BrandService.INSTANCE;
                brandService.getClass();
                textView.setText(brandService.getString(R.string.__res_0x7f112d41, BrandService.LIZIZ));
            }
            Context context = view.getContext();
            String str = "";
            if (context == null || (string = context.getString(R.string.__res_0x7f112d3d)) == null) {
                string = "";
            }
            Context context2 = view.getContext();
            if (context2 == null || (string2 = context2.getString(R.string.__res_0x7f112d3e)) == null) {
                string2 = "";
            }
            zV(string, string2, R.id.lp1, R.drawable.__res_0x7f081d90, new View.OnClickListener() { // from class: X.04nR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1246204nR.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1246204nR viewOnClickListenerC1246204nR, View view2) {
                    String simpleName;
                    viewOnClickListenerC1246204nR.getClass();
                    EventBus.getDefault().post(new C05C3(true, false, false));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1246204nR.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.MomentListFragment$initEmptyView$1$1", "com_ss_android_ugc_aweme_closefriends_moment_MomentListFragment$initEmptyView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            BrandService brandService2 = BrandService.INSTANCE;
            brandService2.getClass();
            String string6 = brandService2.getString(R.string.__res_0x7f112d76, BrandService.LIZIZ);
            Context context3 = view.getContext();
            if (context3 == null || (string3 = context3.getString(R.string.__res_0x7f112d71)) == null) {
                string3 = "";
            }
            zV(string6, string3, R.id.lp0, R.drawable.__res_0x7f081d8f, new View.OnClickListener() { // from class: X.04nS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1246304nS.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1246304nS viewOnClickListenerC1246304nS, View view2) {
                    String simpleName;
                    viewOnClickListenerC1246304nS.getClass();
                    EventBus.getDefault().post(new C05C3(false, true, false));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1246304nS.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.MomentListFragment$initEmptyView$1$2", "com_ss_android_ugc_aweme_closefriends_moment_MomentListFragment$initEmptyView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            int i = 8;
            if (C037Y.LIZ()) {
                Context context4 = view.getContext();
                if (context4 == null || (string4 = context4.getString(R.string.__res_0x7f112d3f)) == null) {
                    string4 = "";
                }
                String strLIZ = C1404970mYW.LIZ(string4);
                Context context5 = view.getContext();
                if (context5 != null && (string5 = context5.getString(R.string.__res_0x7f112d40)) != null) {
                    str = string5;
                }
                zV(strLIZ, str, R.id.lp2, R.drawable.__res_0x7f081d91, new View.OnClickListener() { // from class: X.04nT
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC1246404nT.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1246404nT viewOnClickListenerC1246404nT, View view2) {
                        String simpleName;
                        viewOnClickListenerC1246404nT.getClass();
                        EventBus.getDefault().post(new C05C3(false, false, true));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ2 = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1246404nT.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ2);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.MomentListFragment$initEmptyView$1$3", "com_ss_android_ugc_aweme_closefriends_moment_MomentListFragment$initEmptyView$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lp2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    if (!MomentService.INSTANCE.LJJII().LIZ(UGFileUtilsKt.getContext())) {
                        i = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lp2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d100c, this.f8919m, false);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS57S0100000_20(this, 70));
        }
        DmtStatusView dmtStatusView2 = this.f8919m;
        if (dmtStatusView2 != null) {
            DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
            builder.useDefaultLoadingView();
            builder.setEmptyView(this.n);
            builder.setErrorView(this.o);
            dmtStatusView2.setBuilder(builder);
        }
        this.f = viewGroup;
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.list);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x7j);
        if (textView2 != null) {
            BrandService brandService3 = BrandService.INSTANCE;
            brandService3.getClass();
            textView2.setText(brandService3.getString(R.string.__res_0x7f112d9c, BrandService.LIZIZ));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c_w);
        if (textView3 != null) {
            BrandService brandService4 = BrandService.INSTANCE;
            brandService4.getClass();
            textView3.setText(brandService4.getString(R.string.__res_0x7f112d58, BrandService.LIZIZ));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h8h);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            BrandService brandService5 = BrandService.INSTANCE;
            brandService5.getClass();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setContentDescription(brandService5.getString(R.string.__res_0x7f112d9c, BrandService.LIZIZ));
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
            C1072340du1.LJ(recyclerView, ((Number) this.f8920t.getValue()).intValue());
            final Context context6 = recyclerView.getContext();
            final int i2 = this.r;
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context6, i2) { // from class: com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment$setupRecyclerView$1$1
                @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                    try {
                        super.onLayoutChildren(recycler, state);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.MomentListFragment$setupRecyclerView$1$1", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            };
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0mUk
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i3) {
                    int itemViewType = this.LIZ.uV().getItemViewType(i3);
                    if (itemViewType == 0) {
                        return 1;
                    }
                    if (itemViewType != 1) {
                        if (itemViewType != 2) {
                            return -1;
                        }
                        return this.LIZ.r;
                    }
                    return this.LIZ.r;
                }
            });
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.addOnScrollListener(new ASListenerS19S0100000_29(this, 1));
            recyclerView.setAdapter(uV());
        }
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rh__res_0x7f0a73e8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ((Number) this.f8920t.getValue()).intValue());
        View view2 = this.g;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        if (CloseFriendsSettings.LIZ().getMomentListAnimationEnable()) {
            Transition transitionLIZJ = new C1CHT(requireContext()).LIZJ(R.transition.__res_0x7f16005a);
            transitionLIZJ.setDuration(250L);
            setSharedElementEnterTransition(transitionLIZJ);
            Transition transitionLIZJ2 = new C1CHT(requireContext()).LIZJ(R.transition.__res_0x7f160059);
            transitionLIZJ2.setDuration(250L);
            setEnterTransition(transitionLIZJ2);
            Transition transitionLIZJ3 = new C1CHT(requireContext()).LIZJ(R.transition.__res_0x7f160059);
            transitionLIZJ3.setDuration(250L);
            setExitTransition(transitionLIZJ3);
            setEnterSharedElementCallback(new C2236408il(this.f, (int) MomentUtilsInnerKt.LJ(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        if (bundle == null) {
            postponeEnterTransition();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4mq_res_0x7f0ac6a9);
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, R.id._3oc_res_0x7f0ac09f);
        }
        C1214150hak.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        View view3 = this.y;
        if (view3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view3, new ALambdaS896S0100000_12(this, 167));
        }
        View view4 = this.y;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "moment_aggregation_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_memory_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "mobCloseFriendsMemoryBtnShow", "(Ljava/lang/String;)V", "0");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void zV(String str, String str2, int i, int i2, View.OnClickListener onClickListener) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.n;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.mxp);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0_8_res_0x7f0ab1a0);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0_1_res_0x7f0ab199);
            if (imageView != null) {
                imageView.setImageResource(i2);
            }
            if (textView != null) {
                textView.setText(str);
            }
            if (textView2 != null) {
                textView2.setText(str2);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, onClickListener);
            }
        }
    }
}
