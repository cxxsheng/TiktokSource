package com.ss.android.ugc.aweme.topic;

import X.AbstractC1329820kbJ;
import X.AbstractC900410ZDw;
import X.C0ZDU;
import X.C0ZE4;
import X.C1220130hkO;
import X.C1297204vf;
import X.C1323980kRt;
import X.C1329840kbL;
import X.C1329850kbM;
import X.C1329860kbN;
import X.C1329870kbO;
import X.C1329890kbQ;
import X.C1330430kcI;
import X.C876030YIc;
import X.C878160YQh;
import X.C900420ZDx;
import X.InterfaceC1323930kRo;
import X.InterfaceC1324000kRv;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.lego.lazy.LazyViewPager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.topic.container.TopicDetailHeaderFragment;
import com.ss.android.ugc.aweme.topic.ui.TopicDetailScrollableLayout;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import com.ss.android.ugc.aweme.widget.SearchAccessibleTabTextView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TopicDetailFragment extends AbstractC900410ZDw implements InterfaceC1323930kRo, ViewPager.OnPageChangeListener {
    public static final /* synthetic */ int w = 0;
    public int f;
    public boolean h;
    public TopicDetailScrollableLayout j;
    public DmtTabLayout k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public LazyViewPager f13633m;
    public ViewGroup n;
    public ImageView o;
    public TextView p;
    public ImageView q;
    public LinearLayout r;
    public int v;
    public long e = -1;
    public boolean g = true;
    public final List<C1329850kbM> s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final List<AbstractC1329820kbJ> f13634t = new ArrayList();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1173));

    @Override // X.AbstractC900410ZDw
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d31fa;
    }

    @Override // X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/topic/TopicDetailFragment";
    }

    @Override // X.AbstractC900410ZDw, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TopicDetailFragment";
    }

    @Override // X.AbstractC900410ZDw
    public final String o2() {
        return "challenge";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        return false;
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.e = System.currentTimeMillis();
        C878160YQh.LIZ.LIZ(null);
    }

    public final void vV() {
        int i;
        int i2;
        boolean z = !TiktokSkinHelper.isNightMode();
        ImageView imageView = this.o;
        if (imageView != null) {
            if (z) {
                i2 = R.drawable.__res_0x7f085f46;
            } else {
                i2 = R.drawable.__res_0x7f085f45;
            }
            imageView.setImageResource(i2);
        }
        Context context = getContext();
        if (context != null) {
            TextView textView = this.p;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187));
            }
            ImageView imageView2 = this.q;
            if (imageView2 != null) {
                if (z) {
                    i = R.drawable.__res_0x7f083089;
                } else {
                    i = R.drawable.__res_0x7f083088;
                }
                imageView2.setBackgroundResource(i);
            }
            LinearLayout linearLayout = this.r;
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput));
            }
        }
    }

    public final void wV() {
        ImageView imageView = this.o;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f085f45);
        }
        Context context = getContext();
        if (context != null) {
            TextView textView = this.p;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060096));
            }
            ImageView imageView2 = this.q;
            if (imageView2 != null) {
                imageView2.setBackgroundResource(R.drawable.__res_0x7f083088);
            }
            if (this.h) {
                LinearLayout linearLayout = this.r;
                if (linearLayout != null) {
                    linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060078));
                    return;
                }
                return;
            }
            LinearLayout linearLayout2 = this.r;
            if (linearLayout2 == null) {
                return;
            }
            linearLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        Challenge value;
        String str;
        String str2;
        String enterFrom;
        String structureEnterMethod;
        NextLiveData<ChallengeDetailParam> nextLiveDataZk1;
        ChallengeDetailParam value2;
        NextLiveData<ChallengeDetailParam> nextLiveDataZk12;
        ChallengeDetailParam value3;
        String challengeName;
        NextLiveData<Challenge> nextLiveDataYk1;
        super.onPause();
        if (this.e != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
            TopicDetailViewModel topicDetailViewModelLIZ = C900420ZDx.LIZ(getActivity());
            if (topicDetailViewModelLIZ != null && (nextLiveDataYk1 = topicDetailViewModelLIZ.Yk1()) != null) {
                value = nextLiveDataYk1.getValue();
            } else {
                value = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
            TopicDetailViewModel topicDetailViewModelLIZ2 = C900420ZDx.LIZ(getActivity());
            String str3 = "";
            if (topicDetailViewModelLIZ2 == null || (str = topicDetailViewModelLIZ2.f) == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("challenge_session_id", str);
            eventMapBuilderNewBuilder.appendParam("previous_page", uV().getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("tag_id", uV().getCid());
            JSONObject jSONObject = new JSONObject();
            TopicDetailViewModel topicDetailViewModelLIZ3 = C900420ZDx.LIZ(getActivity());
            if (topicDetailViewModelLIZ3 == null || (str2 = topicDetailViewModelLIZ3.f) == null) {
                str2 = "";
            }
            jSONObject.put("search_id", str2);
            if (value != null && (challengeName = value.getChallengeName()) != null) {
                str3 = challengeName;
            }
            jSONObject.put("search_keyword", str3);
            eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.topic.TopicDetailFragment", "com.ss.android.ugc.aweme.topic.TopicDetailFragment", "mobStayTime", "()V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "challenge");
            TopicDetailViewModel topicDetailViewModelLIZ4 = C900420ZDx.LIZ(getActivity());
            if (topicDetailViewModelLIZ4 != null && (nextLiveDataZk12 = topicDetailViewModelLIZ4.Zk1()) != null && (value3 = nextLiveDataZk12.getValue()) != null) {
                enterFrom = value3.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder2.appendParam("previous_page", enterFrom);
            eventMapBuilderNewBuilder2.appendParam("function_modules", MiPushMessage.KEY_TOPIC);
            TopicDetailViewModel topicDetailViewModelLIZ5 = C900420ZDx.LIZ(getActivity());
            if (topicDetailViewModelLIZ5 != null && (nextLiveDataZk1 = topicDetailViewModelLIZ5.Zk1()) != null && (value2 = nextLiveDataZk1.getValue()) != null) {
                structureEnterMethod = value2.getStructureEnterMethod();
            } else {
                structureEnterMethod = null;
            }
            eventMapBuilderNewBuilder2.appendParam("enter_method", structureEnterMethod);
            eventMapBuilderNewBuilder2.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("structure_stay_time", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.topic.TopicDetailFragment", "com.ss.android.ugc.aweme.topic.TopicDetailFragment", "mobStayTime", "()V", "0");
            this.e = -1L;
        }
    }

    @Override // X.AbstractC900410ZDw
    public final void initArguments(Bundle bundle) {
        super.initArguments(bundle);
        ChallengeDetailParam challengeDetailParamUV = uV();
        challengeDetailParamUV.getCid();
        challengeDetailParamUV.getShowTabIndex();
        challengeDetailParamUV.getProcessId();
        C876030YIc.LJ = hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) throws Resources.NotFoundException {
        LazyViewPager lazyViewPager;
        String str;
        boolean z;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TopicDetailScrollableLayout topicDetailScrollableLayout;
        C1323980kRt helper;
        this.f = i;
        LazyViewPager lazyViewPager2 = this.f13633m;
        if ((lazyViewPager2 == null || lazyViewPager2.getCurrentItem() != this.f) && (lazyViewPager = this.f13633m) != null) {
            lazyViewPager.setCurrentItem(this.f);
        }
        TopicDetailViewModel topicDetailViewModelLIZ = C900420ZDx.LIZ(getActivity());
        if (topicDetailViewModelLIZ != null) {
            topicDetailViewModelLIZ.d = (C1329850kbM) ((ArrayList) this.s).get(i);
        }
        AmeBaseFragment ameBaseFragment = ((C1329850kbM) ((ArrayList) this.s).get(i)).LIZ;
        if ((ameBaseFragment instanceof InterfaceC1324000kRv) && (topicDetailScrollableLayout = this.j) != null && (helper = topicDetailScrollableLayout.getHelper()) != null) {
            helper.LIZIZ = (InterfaceC1324000kRv) ameBaseFragment;
        }
        if (Intrinsics.areEqual(((C1329850kbM) ((ArrayList) this.s).get(i)).LIZIZ.LIZ(), "similar") && (view = ameBaseFragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wp_)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.color.BGPrimary);
        }
        Iterator it = ((ArrayList) this.s).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AmeBaseFragment ameBaseFragment2 = ((C1329850kbM) next).LIZ;
            if (i2 == this.f) {
                z = true;
            } else {
                z = false;
            }
            ameBaseFragment2.setUserVisibleHintCompat(z);
            i2 = i3;
        }
        if (!this.g) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
            eventMapBuilderNewBuilder.appendParam("to_tab", ((C1329850kbM) ((ArrayList) this.s).get(i)).LIZIZ.LIZ());
            TopicDetailViewModel topicDetailViewModelLIZ2 = C900420ZDx.LIZ(getActivity());
            if (topicDetailViewModelLIZ2 == null || (str = topicDetailViewModelLIZ2.f) == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("challenge_session_id", str);
            eventMapBuilderNewBuilder.appendParam("previous_page", uV().getEnterFrom());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_switch_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.topic.TopicDetailFragment", "com.ss.android.ugc.aweme.topic.TopicDetailFragment", "onPageSelected", "(I)V", "0");
        }
        if (this.g) {
            this.g = false;
        }
    }

    @Override // X.AbstractC900410ZDw
    public final void initView(View view) throws Resources.NotFoundException {
        PagerAdapter adapter;
        PagerAdapter adapter2;
        NextLiveData<Challenge> nextLiveDataYk1;
        NextLiveData<Boolean> nextLiveDataAl1;
        ViewTreeObserver viewTreeObserver;
        FragmentManager supportFragmentManager;
        NextLiveData<Boolean> nextLiveDataAl12;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kll);
        this.k = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        this.f13633m = (LazyViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        this.j = (TopicDetailScrollableLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._02z_res_0x7f0ab007);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iy8);
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ka__res_0x7f0a4648);
        this.r = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i6e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._02l_res_0x7f0aaff9);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && C0ZDU.LIZ == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), R.color.BGPrimary));
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wd4);
        this.n = viewGroup;
        int iLIZIZ = C1220130hkO.LIZIZ(getContext());
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = iLIZIZ;
        }
        LinearLayout linearLayout = this.r;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS42S0100000_4(this, 576));
        }
        ImageView imageView = this.o;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4339));
        }
        vV();
        TopicDetailViewModel topicDetailViewModelLIZ = C900420ZDx.LIZ(getActivity());
        if (topicDetailViewModelLIZ != null && (nextLiveDataAl12 = topicDetailViewModelLIZ.al1()) != null) {
            nextLiveDataAl12.observe(this, new AObjectS165S0100000_28(this, 238));
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("challenge_detail_fragment_header_container");
            if (fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = new TopicDetailHeaderFragment();
            }
            fragmentFindFragmentByTag.setUserVisibleHint(true);
            fragmentTransactionBeginTransaction.replace(R.id.kll, fragmentFindFragmentByTag, "challenge_detail_fragment_header_container");
            fragmentTransactionBeginTransaction.commit();
        }
        DmtTabLayout dmtTabLayout = this.k;
        if (dmtTabLayout != null) {
            dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d309c);
        }
        DmtTabLayout dmtTabLayout2 = this.k;
        if (dmtTabLayout2 != null) {
            dmtTabLayout2.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0h8y
                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabReselected(DmtTabLayout.Tab tab) {
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabSelected(DmtTabLayout.Tab tab) {
                    View customView;
                    if (tab != null) {
                        customView = tab.getCustomView();
                    } else {
                        customView = null;
                    }
                    Context context = this.a.getContext();
                    if (context != null && (customView instanceof SearchAccessibleTabTextView)) {
                        ((TextView) customView).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                    }
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabUnselected(DmtTabLayout.Tab tab) {
                    View customView;
                    if (tab != null) {
                        customView = tab.getCustomView();
                    } else {
                        customView = null;
                    }
                    Context context = this.a.getContext();
                    if (context != null && (customView instanceof SearchAccessibleTabTextView)) {
                        ((TextView) customView).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                    }
                }
            });
        }
        DmtTabLayout dmtTabLayout3 = this.k;
        if (dmtTabLayout3 != null) {
            dmtTabLayout3.setupWithViewPager(this.f13633m);
        }
        DmtTabLayout dmtTabLayout4 = this.k;
        if (dmtTabLayout4 != null) {
            dmtTabLayout4.setTabMode(0);
        }
        Context context = getContext();
        if (context != null) {
            DmtTabLayout dmtTabLayout5 = this.k;
            if (dmtTabLayout5 != null) {
                dmtTabLayout5.LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            }
            DmtTabLayout dmtTabLayout6 = this.k;
            if (dmtTabLayout6 != null) {
                dmtTabLayout6.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            }
        }
        DmtTabLayout dmtTabLayout7 = this.k;
        if (dmtTabLayout7 != null) {
            dmtTabLayout7.setAutoFillWhenScrollable(true);
        }
        DmtTabLayout dmtTabLayout8 = this.k;
        if (dmtTabLayout8 != null) {
            dmtTabLayout8.setBackgroundResource(R.color.BGPrimary);
        }
        TopicDetailScrollableLayout topicDetailScrollableLayout = this.j;
        if (topicDetailScrollableLayout != null) {
            topicDetailScrollableLayout.setOnScrollListener(this);
        }
        TopicDetailScrollableLayout topicDetailScrollableLayout2 = this.j;
        if (topicDetailScrollableLayout2 != null && (viewTreeObserver = topicDetailScrollableLayout2.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0kS1
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    TopicDetailScrollableLayout topicDetailScrollableLayout3 = this.a.j;
                    if (topicDetailScrollableLayout3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(topicDetailScrollableLayout3, R.id.kll)) != null) {
                        int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getMeasuredHeight();
                        topicDetailScrollableLayout3.r = measuredHeight;
                        topicDetailScrollableLayout3.setMaxScrollHeight(measuredHeight - topicDetailScrollableLayout3.y);
                    }
                }
            });
        }
        TopicDetailViewModel topicDetailViewModelLIZ2 = C900420ZDx.LIZ(getActivity());
        if (topicDetailViewModelLIZ2 != null && (nextLiveDataAl1 = topicDetailViewModelLIZ2.al1()) != null) {
            nextLiveDataAl1.observe(this, new AObjectS165S0100000_28(this, 239));
        }
        LazyViewPager lazyViewPager = this.f13633m;
        if (lazyViewPager != null) {
            lazyViewPager.setOffscreenPageLimit(4);
        }
        LazyViewPager lazyViewPager2 = this.f13633m;
        if (lazyViewPager2 != null) {
            lazyViewPager2.addOnPageChangeListener(this);
        }
        LazyViewPager lazyViewPager3 = this.f13633m;
        if (lazyViewPager3 != null) {
            final List<C1329850kbM> list = this.s;
            final FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            lazyViewPager3.setAdapter(new LazyFragmentPagerAdapter(childFragmentManager, list) { // from class: X.0kbK
                public final List<C1329850kbM> a;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return this.a.size();
                }

                @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
                public final long getItemId(int i) {
                    return this.a.get(i).hashCode();
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getItemPosition(Object fragment) {
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    if (fragment instanceof C053C) {
                        return -2;
                    }
                    return -1;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final CharSequence getPageTitle(int i) {
                    String strLIZJ = this.a.get(i).LIZIZ.LIZJ();
                    if (strLIZJ == null) {
                        return "";
                    }
                    return strLIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(childFragmentManager);
                    Intrinsics.checkNotNullParameter(list, "mPageModel");
                    Intrinsics.checkNotNullParameter(childFragmentManager, "fm");
                    this.a = list;
                }

                @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
                public final Fragment getItem(ViewGroup viewGroup2, int i) {
                    return this.a.get(i).LIZ;
                }
            });
        }
        ViewGroup viewGroup2 = (ViewGroup) view;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            ((ArrayList) this.f13634t).add(new C1329840kbL(viewGroup2, activity2));
            ((ArrayList) this.f13634t).add(new C1329890kbQ(viewGroup2, activity2));
            ((ArrayList) this.f13634t).add(new C1330430kcI(viewGroup2, activity2));
            Iterator it = ((ArrayList) this.f13634t).iterator();
            while (it.hasNext()) {
                getLifecycle().addObserver((AbstractC1329820kbJ) it.next());
            }
            TopicDetailViewModel topicDetailViewModelLIZ3 = C900420ZDx.LIZ(getActivity());
            if (topicDetailViewModelLIZ3 != null && (nextLiveDataYk1 = topicDetailViewModelLIZ3.Yk1()) != null) {
                nextLiveDataYk1.observe(this, new AObjectS165S0100000_28(this, 237));
            }
        }
        List<C1329850kbM> list2 = this.s;
        ArrayList arrayList = new ArrayList();
        for (C1329870kbO c1329870kbO : C1329860kbN.LIZIZ) {
            String strLIZ = c1329870kbO.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            arrayList.add(new C1329850kbM(C0ZE4.LIZ(null, strLIZ), c1329870kbO));
        }
        ((ArrayList) list2).addAll(arrayList);
        LazyViewPager lazyViewPager4 = this.f13633m;
        if (lazyViewPager4 != null && (adapter2 = lazyViewPager4.getAdapter()) != null) {
            adapter2.notifyDataSetChanged();
        }
        LazyViewPager lazyViewPager5 = this.f13633m;
        if (lazyViewPager5 != null && (adapter = lazyViewPager5.getAdapter()) != null && adapter.getCount() > 0) {
            LazyViewPager lazyViewPager6 = this.f13633m;
            if (lazyViewPager6 != null) {
                lazyViewPager6.setCurrentItem(this.f, true);
            }
            onPageSelected(this.f);
        }
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (i >= this.v) {
            ViewGroup viewGroup = this.n;
            if (viewGroup != null) {
                viewGroup.setBackgroundResource(R.color.BGPrimary);
            }
            C1297204vf.LIZ(activity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.BGPrimary));
        } else {
            ViewGroup viewGroup2 = this.n;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundResource(R.color.transparent);
            }
            C1297204vf.LIZ(activity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.transparent));
        }
        if (this.h) {
            if (i >= this.v) {
                vV();
            } else {
                wV();
            }
        }
    }
}
