package com.ss.android.ugc.aweme.teen.discovery.ui;

import X.AbstractC1307110k0g;
import X.AbstractC1307960k23;
import X.C1298460jmj;
import X.C1304540jwX;
import X.C1305420jxx;
import X.C1305620jyH;
import X.C1306880k0J;
import X.C1306940k0P;
import X.C1306980k0T;
import X.C1307940k21;
import X.InterfaceC1214170ham;
import X.InterfaceC1307010k0W;
import X.InterfaceC21315518Na;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.discovery.api.ChannelListApi;
import com.ss.android.ugc.aweme.teen.discovery.helper.TeenDiscoveryUtilKt;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import com.ss.android.ugc.aweme.teen.discovery.model.ChannelListResponse;
import com.ss.android.ugc.aweme.teen.discovery.ui.DiscoverOtherFragment;
import com.ss.android.ugc.aweme.teen.discovery.ui.DiscoverRecommendFragment;
import com.ss.android.ugc.aweme.teen.discovery.ui.TeenDiscoveryFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.BottomTabController;
import com.ss.android.ugc.aweme.teen.homepage.api.OnTabSelectedChange;
import com.ss.android.ugc.aweme.teen.homepage.api.event.DiscoveryIconClickEvent;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenDiscoveryFragment extends TeenAmeBaseFragment implements OnTabSelectedChange, InterfaceC21315518Na {
    public static int F;
    public Channel A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1306980k0T f12962m;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final String f12963t;
    public DiscoveryChannelDialog u;
    public final AObjectS165S0100000_28 v;
    public final Lazy w;
    public final C1306880k0J x;
    public final RenamedArrayMap<Integer, Long> y;
    public DmtTabLayout.Tab z;
    public Map<Integer, View> g = new LinkedHashMap();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 791));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 793));
    public boolean k = true;
    public final Map<Channel, TeenAmeBaseFragment> n = new LinkedHashMap();
    public List<Channel> o = new ArrayList();
    public String p = "";
    public String q = "";
    public int r = -1;

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/discovery/ui/TeenDiscoveryFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenDiscoveryFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.x);
        BottomTabController.INSTANCE.unregisterObservers(this);
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        DmtTabLayout.Tab tab = this.z;
        if (tab != null) {
            zV(tab, false);
            this.y.remove(Integer.valueOf(tab.getPosition()));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        MutableLiveData<C1305420jxx> mutableLiveData;
        super.onDestroyView();
        ComplianceServiceProvider.businessService().removeTeenPersonalRecommendStatusListener(this);
        C1304540jwX c1304540jwX = (C1304540jwX) this.j.getValue();
        if (c1304540jwX != null && (mutableLiveData = c1304540jwX.d) != null) {
            mutableLiveData.removeObserver(this.v);
        }
        this.f12962m = null;
        ((LinkedHashMap) this.g).clear();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        DmtTabLayout.Tab tab = this.z;
        if (tab != null) {
            if (this.r == -1) {
                AV(tab, null);
            }
            this.y.put(Integer.valueOf(tab.getPosition()), Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0k0J] */
    public TeenDiscoveryFragment() {
        String string = UiExtKt.LJI().getString(R.string.__res_0x7f118801);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.s = string;
        String string2 = UiExtKt.LJI().getString(R.string.__res_0x7f118800);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.f12963t = string2;
        this.v = new AObjectS165S0100000_28(this, 156);
        this.w = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 792));
        BottomTabController.INSTANCE.getCurrentTabID();
        this.x = new AbstractC1307960k23() { // from class: X.0k0J
            @Override // X.AbstractC1307960k23
            public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
                Context context;
                Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
                Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
                if (oldUserSelf.getAge() != newUserSelf.getAge() && newUserSelf.getAge() >= 0 && (context = this.LIZ.getContext()) != null) {
                    TeenDiscoveryFragment teenDiscoveryFragment = this.LIZ;
                    TeenDiscoveryUtilKt.LIZJ(newUserSelf.getAge(), context, (DmtTextView) teenDiscoveryFragment._$_findCachedViewById(R.id.f7z), (ImageView) teenDiscoveryFragment._$_findCachedViewById(R.id.f70));
                    if (!teenDiscoveryFragment.d) {
                        teenDiscoveryFragment.l = true;
                    } else {
                        teenDiscoveryFragment.BV(newUserSelf.getAge(), true);
                    }
                }
            }
        };
        this.y = new RenamedArrayMap<>();
        this.D = true;
        this.E = "";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1305620jyH.LIZIZ.addTeenAccountChangeListener(this.x);
        BottomTabController.INSTANCE.registerObservers(this);
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, X.InterfaceC1305120jxT
    public final void S2(boolean z) {
        super.S2(z);
        if (z && this.l && !isHidden()) {
            BV(C1305620jyH.LIZIZ.getAge(), true);
            this.l = false;
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void goAndRefreshRecommendChannel(DiscoveryIconClickEvent event) throws Resources.NotFoundException {
        InterfaceC1307010k0W interfaceC1307010k0W;
        Intrinsics.checkNotNullParameter(event, "event");
        ((ViewPager) _$_findCachedViewById(R.id.f75)).setCurrentItem(0);
        Object obj = ((LinkedHashMap) this.n).get(this.A);
        if ((obj instanceof InterfaceC1307010k0W) && (interfaceC1307010k0W = (InterfaceC1307010k0W) obj) != null) {
            interfaceC1307010k0W.TA(this.o.get(0));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        DmtTabLayout.Tab tab = this.z;
        if (tab != null) {
            if (z) {
                zV(tab, true);
            } else {
                AV(tab, "click_buttom_tab");
                this.y.put(Integer.valueOf(tab.getPosition()), Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }
        if (this.l && !z) {
            BV(C1305620jyH.LIZIZ.getAge(), true);
            this.l = false;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.f75);
        if (viewPager != null) {
            outState.putInt("current_channel_index", viewPager.getCurrentItem());
        }
        outState.putBoolean("is_from_recreated", true);
    }

    @Override // X.InterfaceC21315518Na
    public final void LJJLL(final boolean z) {
        View view_$_findCachedViewById;
        if (isViewValid()) {
            final int i = 0;
            for (Object obj : this.o) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final Channel channel = (Channel) obj;
                if ((Intrinsics.areEqual(channel.getChannelName(), this.s) || Intrinsics.areEqual(channel.getChannelName(), this.f12963t)) && (view_$_findCachedViewById = _$_findCachedViewById(R.id.f74)) != null) {
                    TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0k0Q
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DmtTabLayout.Tab tabAt;
                            DmtTabLayout.Tab tabAt2;
                            if (z) {
                                DmtTabLayout dmtTabLayout = (DmtTabLayout) this._$_findCachedViewById(R.id.f74);
                                if (dmtTabLayout != null && (tabAt2 = dmtTabLayout.getTabAt(i)) != null) {
                                    tabAt2.LIZJ(this.s);
                                }
                                channel.setChannelName(this.s);
                                return;
                            }
                            DmtTabLayout dmtTabLayout2 = (DmtTabLayout) this._$_findCachedViewById(R.id.f74);
                            if (dmtTabLayout2 != null && (tabAt = dmtTabLayout2.getTabAt(i)) != null) {
                                tabAt.LIZJ(this.f12963t);
                            }
                            channel.setChannelName(this.f12963t);
                        }
                    });
                }
                i = i2;
            }
        }
    }

    public final void BV(int i, final boolean z) {
        ChannelListApi.IChannelListApi iChannelListApi;
        ((DmtStatusView) _$_findCachedViewById(R.id.f73)).showLoading();
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            ((DmtStatusView) _$_findCachedViewById(R.id.f73)).showError(false);
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11891f)).show();
            return;
        }
        final C1306940k0P c1306940k0P = (C1306940k0P) this.h.getValue();
        c1306940k0P.a.setValue(Boolean.TRUE);
        if (c1306940k0P.f) {
            Object value = ChannelListApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            iChannelListApi = (ChannelListApi.IChannelListApi) value;
        } else {
            Object value2 = ChannelListApi.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            iChannelListApi = (ChannelListApi.IChannelListApi) value2;
        }
        c1306940k0P.f = false;
        iChannelListApi.getChannelListV2(i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<ChannelListResponse>() { // from class: X.0k0O
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                c1306940k0P.a.setValue(Boolean.FALSE);
                c1306940k0P.g.setValue(TuplesKt.to(Boolean.valueOf(z), new ArrayList()));
                c1306940k0P.c.setValue(-2);
            }

            @Override // io.reactivex.Observer
            public final void onNext(ChannelListResponse channelListResponse) {
                ChannelListResponse t2 = channelListResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                c1306940k0P.a.setValue(Boolean.FALSE);
                if (t2.getChannelList().isEmpty()) {
                    c1306940k0P.c.setValue(-1);
                } else {
                    c1306940k0P.c.setValue(0);
                    c1306940k0P.g.setValue(TuplesKt.to(Boolean.valueOf(z), CollectionsKt___CollectionsKt.toMutableList((Collection) t2.getChannelList())));
                }
            }
        });
    }

    public final void AV(DmtTabLayout.Tab tab, String str) {
        if (isHidden()) {
            return;
        }
        int position = tab.getPosition();
        String channelName = this.o.get(position).getChannelName();
        String channelId = this.o.get(position).getChannelId();
        HashMap map = new HashMap();
        String str2 = "";
        if (channelId == null) {
            channelId = "";
        }
        map.put("channel_id", channelId);
        map.put("rank", String.valueOf(position));
        if (channelName == null) {
            channelName = "";
        }
        map.put("channel_title", channelName);
        if (str == null) {
            str = ((C1306940k0P) this.h.getValue()).e;
        }
        map.put("enter_method", str);
        int i = this.r;
        if (i != -1 && i == tab.getPosition() && this.q.length() > 0) {
            map.put("enter_method", this.q);
        }
        C1306940k0P c1306940k0P = (C1306940k0P) this.h.getValue();
        String str3 = (String) map.get("enter_method");
        if (str3 != null) {
            str2 = str3;
        }
        c1306940k0P.getClass();
        c1306940k0P.e = str2;
        C1298460jmj.LIZ.onEvent("teen_explore_channel_show", map);
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.OnTabSelectedChange
    public final void onTabSelectedChange(String previousTabID, String currentTabID) {
        String normalEnterMethod;
        String normalEnterMethod2;
        Intrinsics.checkNotNullParameter(previousTabID, "previousTabID");
        Intrinsics.checkNotNullParameter(currentTabID, "currentTabID");
        BottomTabController.INSTANCE.setNormalEnterMethod("click_buttom_tab");
        int i = 0;
        for (Object obj : this.o) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            BottomTabController bottomTabController = BottomTabController.INSTANCE;
            if (Intrinsics.areEqual(bottomTabController.getTargetChannelId(), ((Channel) obj).getChannelId())) {
                Object obj2 = ((LinkedHashMap) this.n).get(this.o.get(i));
                if (!(obj2 instanceof DiscoverOtherFragment) || obj2 == null) {
                    Object obj3 = ((LinkedHashMap) this.n).get(this.o.get(i));
                    if (!(obj3 instanceof DiscoverRecommendFragment) || obj3 == null) {
                    }
                }
                bottomTabController.setChangeTabWithoutJumpOtherChannel(false);
                break;
            }
            i = i2;
        }
        BottomTabController.INSTANCE.setChangeTabWithoutJumpOtherChannel(true);
        for (ActivityResultCaller activityResultCaller : ((LinkedHashMap) this.n).values()) {
            if ((activityResultCaller instanceof DiscoverRecommendFragment) && (normalEnterMethod2 = BottomTabController.INSTANCE.getNormalEnterMethod()) != null) {
                DiscoverRecommendFragment discoverRecommendFragment = (DiscoverRecommendFragment) activityResultCaller;
                discoverRecommendFragment.getClass();
                discoverRecommendFragment.u = normalEnterMethod2;
            }
            if ((activityResultCaller instanceof DiscoverOtherFragment) && (normalEnterMethod = BottomTabController.INSTANCE.getNormalEnterMethod()) != null) {
                DiscoverOtherFragment discoverOtherFragment = (DiscoverOtherFragment) activityResultCaller;
                discoverOtherFragment.getClass();
                discoverOtherFragment.r = normalEnterMethod;
            }
            if (activityResultCaller instanceof OnTabSelectedChange) {
                ((OnTabSelectedChange) activityResultCaller).onTabSelectedChange(previousTabID, currentTabID);
            }
        }
        this.r = -1;
    }

    public final void zV(DmtTabLayout.Tab tab, boolean z) {
        if ((!isHidden() || z) && this.y.containsKey(Integer.valueOf(tab.getPosition()))) {
            Long l = this.y.get(Integer.valueOf(tab.getPosition()));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Intrinsics.checkNotNull(l);
            long jLongValue = jElapsedRealtime - l.longValue();
            if (jLongValue <= 0) {
                return;
            }
            this.y.remove(Integer.valueOf(tab.getPosition()));
            int position = tab.getPosition();
            String channelName = this.o.get(position).getChannelName();
            String channelId = this.o.get(position).getChannelId();
            HashMap map = new HashMap();
            if (channelId == null) {
                channelId = "";
            }
            map.put("channel_id", channelId);
            map.put("rank", String.valueOf(position));
            if (channelName == null) {
                channelName = "";
            }
            map.put("channel_title", channelName);
            map.put("duration", String.valueOf(jLongValue));
            C1298460jmj.LIZ.onEvent("teen_explore_channel_duration", map);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, final Bundle bundle) {
        MutableLiveData<C1305420jxx> mutableLiveData;
        LiveData<String> repeatClickTab;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.f73);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f118841);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f118843, new ACListenerS40S0100000_2(this, 4138));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        Context context = dmtStatusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder2.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840be));
        builder2.LIZ.LJIIZILJ = true;
        builder2.title(R.string.__res_0x7f11883d);
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild2, "build(...)");
        DmtDefaultView dmtDefaultView2 = new DmtDefaultView(dmtStatusView.getContext(), null);
        dmtDefaultView2.setStatus(dmtDefaultStatusBuild2);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        builderCreateDefaultBuilder.setEmptyView(dmtDefaultView2);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.onColorModeChange(1);
        dmtStatusView.setUseScreenHeight((int) UIUtils.dip2Px(dmtStatusView.getContext(), 52.0f));
        if (_$_findCachedViewById(R.id.f74) != null) {
            TeenDiscoveryUtilKt.LIZ(_$_findCachedViewById(R.id.ooa), _$_findCachedViewById(R.id.v_h));
            C1307940k21.LIZIZ((SmartAvatarImageView) _$_findCachedViewById(R.id.bck), this, AFLambdaS386S0000000_28.get$arr$(171));
            TeenDiscoveryUtilKt.LIZJ(C1305620jyH.LIZIZ.getAge(), getContext(), (DmtTextView) _$_findCachedViewById(R.id.f7z), (ImageView) _$_findCachedViewById(R.id.f70));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.f71), new ACListenerS40S0100000_2(this, 4139));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.f72), new ACListenerS40S0100000_2(this, 4141));
            DmtTabLayout dmtTabLayout = (DmtTabLayout) _$_findCachedViewById(R.id.f74);
            dmtTabLayout.setSkipUpdateTabMaxWidth(true);
            dmtTabLayout.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0k0N
                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabReselected(DmtTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabUnselected(DmtTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    this.a.zV(tab, false);
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabSelected(DmtTabLayout.Tab tab) {
                    String normalEnterMethod;
                    String str;
                    String normalEnterMethod2;
                    String normalEnterMethod3;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Collection<ActivityResultCaller> collectionValues = ((LinkedHashMap) this.a.n).values();
                    TeenDiscoveryFragment teenDiscoveryFragment = this.a;
                    for (ActivityResultCaller activityResultCaller : collectionValues) {
                        if ((activityResultCaller instanceof DiscoverRecommendFragment) && (normalEnterMethod3 = BottomTabController.INSTANCE.getNormalEnterMethod()) != null) {
                            DiscoverRecommendFragment discoverRecommendFragment = (DiscoverRecommendFragment) activityResultCaller;
                            discoverRecommendFragment.getClass();
                            discoverRecommendFragment.u = normalEnterMethod3;
                        }
                        if ((activityResultCaller instanceof DiscoverOtherFragment) && (normalEnterMethod2 = BottomTabController.INSTANCE.getNormalEnterMethod()) != null) {
                            DiscoverOtherFragment discoverOtherFragment = (DiscoverOtherFragment) activityResultCaller;
                            discoverOtherFragment.getClass();
                            discoverOtherFragment.r = normalEnterMethod2;
                        }
                        if (activityResultCaller instanceof InterfaceC1307000k0V) {
                            Channel channel = teenDiscoveryFragment.A;
                            if (channel != null) {
                                ((InterfaceC1307000k0V) activityResultCaller).d8(channel, teenDiscoveryFragment.o.get(tab.getPosition()));
                            } else {
                                ((InterfaceC1307000k0V) activityResultCaller).d8(null, teenDiscoveryFragment.o.get(tab.getPosition()));
                            }
                        }
                    }
                    int position = tab.getPosition();
                    TeenDiscoveryFragment.F = position;
                    TeenDiscoveryFragment teenDiscoveryFragment2 = this.a;
                    teenDiscoveryFragment2.z = tab;
                    teenDiscoveryFragment2.A = teenDiscoveryFragment2.o.get(position);
                    this.a.y.put(Integer.valueOf(TeenDiscoveryFragment.F), Long.valueOf(SystemClock.elapsedRealtime()));
                    TeenDiscoveryFragment teenDiscoveryFragment3 = this.a;
                    if (teenDiscoveryFragment3.C) {
                        normalEnterMethod = BottomTabController.INSTANCE.getNormalEnterMethod();
                    } else if (teenDiscoveryFragment3.B) {
                        normalEnterMethod = "slide";
                    } else {
                        normalEnterMethod = "click_buttom_tab";
                    }
                    TeenDiscoveryFragment teenDiscoveryFragment4 = this.a;
                    int i = teenDiscoveryFragment4.r;
                    if (i == -1 || i != TeenDiscoveryFragment.F) {
                        teenDiscoveryFragment4.AV(tab, normalEnterMethod);
                    }
                    TeenDiscoveryFragment teenDiscoveryFragment5 = this.a;
                    teenDiscoveryFragment5.r = -1;
                    String str2 = "";
                    if (!Intrinsics.areEqual(teenDiscoveryFragment5.E, teenDiscoveryFragment5.o.get(TeenDiscoveryFragment.F).getChannelId()) && this.a.E.length() > 0) {
                        TeenDiscoveryFragment teenDiscoveryFragment6 = this.a;
                        if (teenDiscoveryFragment6.D) {
                            teenDiscoveryFragment6.D = false;
                            str = "column_jump";
                        } else if (teenDiscoveryFragment6.C) {
                            str = "click";
                        } else if (!teenDiscoveryFragment6.B) {
                            str = "";
                        } else {
                            str = "swipe";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("channel_id", this.a.o.get(TeenDiscoveryFragment.F).getChannelId());
                        eventMapBuilderNewBuilder.appendParam("channel_title", this.a.o.get(TeenDiscoveryFragment.F).getChannelName());
                        eventMapBuilderNewBuilder.appendParam("enter_method", str);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                        Intrinsics.checkNotNull(mapBuilder);
                        c1298460jmj.onEvent("teen_explore_tab_switch", mapBuilder);
                    }
                    TeenDiscoveryFragment teenDiscoveryFragment7 = this.a;
                    String channelId = teenDiscoveryFragment7.o.get(TeenDiscoveryFragment.F).getChannelId();
                    if (channelId != null) {
                        str2 = channelId;
                    }
                    teenDiscoveryFragment7.E = str2;
                }
            });
            dmtTabLayout.setAutoFillWhenScrollable(true);
            UiExtKt.LJ(dmtTabLayout, AFLambdaS386S0000000_28.get$arr$(172));
            dmtTabLayout.setTabPaddingStart(UnitUtils.dp2px(10));
            dmtTabLayout.setSelectedTabIndicatorColor(UiExtKt.LJII(R.color.__res_0x7f060156));
            dmtTabLayout.setSelectedTabIndicatorHeight(UnitUtils.dp2px(3));
            dmtTabLayout.setSelectedTabIndicatorRadius(UnitUtils.dp2px(2));
            dmtTabLayout.setSelectedTabHorizontalPadding(UnitUtils.dp2px(22));
            dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d3614);
            dmtTabLayout.setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.f75));
            dmtTabLayout.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0k0L
                @Override // X.InterfaceC1214170ham
                public final void LIZ(DmtTabLayout.Tab tab) {
                    TeenDiscoveryFragment teenDiscoveryFragment = this.a;
                    teenDiscoveryFragment.B = false;
                    teenDiscoveryFragment.C = true;
                    BottomTabController.INSTANCE.setNormalEnterMethod("click_channel_title");
                    tab.LIZIZ();
                }
            });
            ((ViewPager) _$_findCachedViewById(R.id.f75)).addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0k0M
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i == 1) {
                        TeenDiscoveryFragment teenDiscoveryFragment = this.a;
                        teenDiscoveryFragment.B = true;
                        teenDiscoveryFragment.C = false;
                        BottomTabController.INSTANCE.setNormalEnterMethod("slide");
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3si_res_0x7f0ac149), new ACListenerS50S0100000_13(this, 245));
        }
        ((C1306940k0P) this.h.getValue()).h.observe(this, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0k0S
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00fd  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0144  */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r18) throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 762
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1306970k0S.onChanged(java.lang.Object):void");
            }
        });
        ((AbstractC1307110k0g) this.h.getValue()).c.observe(this, new AObjectS165S0100000_28(this, BalanceExecutionNormalLow.ID));
        MainPageDataViewModel mainPageDataViewModel = (MainPageDataViewModel) this.w.getValue();
        if (mainPageDataViewModel != null && (repeatClickTab = mainPageDataViewModel.getRepeatClickTab()) != null) {
            repeatClickTab.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 162));
        }
        BV(C1305620jyH.LIZIZ.getAge(), false);
        ComplianceServiceProvider.businessService().addTeenPersonalRecommendStatusListener(this);
        C1304540jwX c1304540jwX = (C1304540jwX) this.j.getValue();
        if (c1304540jwX != null && (mutableLiveData = c1304540jwX.d) != null) {
            mutableLiveData.observeForever(this.v);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3609, viewGroup, false);
    }
}
