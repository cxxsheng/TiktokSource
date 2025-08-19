package com.ss.android.ugc.aweme.playlet.pocket;

import X.C08B4;
import X.C0G0Z;
import X.C0VL0;
import X.C1230970i1s;
import X.C1298800jnH;
import X.C1681230tk6;
import X.C1693620u45;
import X.C1693640u47;
import X.C1693800u4N;
import X.C1694940u6D;
import X.C1695090u6S;
import X.C1695620u7J;
import X.C1696580u8r;
import X.C1696590u8s;
import X.C1696610u8u;
import X.C1696850u9I;
import X.C1696880u9L;
import X.C1698350uBi;
import X.C1698380uBl;
import X.C510650Jtc;
import X.C857520Xdj;
import X.InterfaceC1696860u9J;
import Y.AObjectS65S0110000_33;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class SeriesDetailFragment extends PocketDetailFragment<SeriesStructV2, SeriesFlowDataSet, SeriesViewModel> {
    public static final /* synthetic */ int U = 0;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public Boolean F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f11638J;
    public String K;
    public boolean L;
    public C1698350uBi M;
    public SeriesStructV2 N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11639O;
    public final Lazy P;
    public final Lazy Q;
    public DuxTextView R;
    public DuxTextView S;
    public View T;
    public String y;
    public String z;

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final int getBottomViewLayoutId() {
        return R.layout.__res_0x7f0d325a;
    }

    @Override // X.InterfaceC1696870u9K
    public final String getPocketLabel() {
        return "series_detail";
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/playlet/pocket/SeriesDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SeriesDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final InterfaceC1696860u9J<Aweme, SeriesFlowDataSet, SeriesViewModel> getPocketComponentFactory() {
        return new C1696850u9I();
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final boolean AV() {
        return Keva.getRepo("playlet_repo").getBoolean("series_show_top_bubble_flag", false);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final void GV() {
        Keva.getRepo("playlet_repo").storeBoolean("series_show_top_bubble_flag", true);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final boolean BV() {
        DuxTextView duxTextView;
        C1698350uBi c1698350uBi = this.M;
        if (c1698350uBi != null && c1698350uBi.o && (duxTextView = this.R) != null && !ViewExtensionsKt.isVisibile(duxTextView)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1696870u9K
    public final BaseDataFlowViewModel getViewModel() {
        C857520Xdj c857520Xdj = C857520Xdj.LIZ;
        FragmentActivity pocketActivity = getPocketActivity();
        c857520Xdj.getClass();
        return (BaseDataFlowViewModel) C857520Xdj.LJ(pocketActivity, null, true).get(SeriesViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1698350uBi c1698350uBi = this.M;
        if (c1698350uBi != null) {
            EventBusWrapper.unregister(c1698350uBi);
        }
        xV().bx(this);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final C1698380uBl vV() {
        return new C1698380uBl(getPocketActivity(), this.z, zV(), this.G);
    }

    public SeriesDetailFragment() {
        EventBusWrapper.register(this);
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 545));
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 612));
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final void EV() {
        String str = this.z;
        String str2 = this.y;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "playlet_detail");
        eventMapBuilder.appendParam("previous_page", str);
        eventMapBuilder.appendParam("playlet_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_playlet_head", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "playletClickHead", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (isVisible() && this.f11639O) {
            zV().Z = null;
            zV().b1 = false;
            zV().g1 = false;
            SeriesViewModel seriesViewModelZV = zV();
            seriesViewModelZV.V.setValue(seriesViewModelZV.T2.LIZ);
            zV().qU(null);
            this.f11639O = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final String wV() {
        MutableLiveData<SeriesStructV2> mutableLiveData;
        SeriesStructV2 value;
        SeriesViewModel seriesViewModelZV = zV();
        if (seriesViewModelZV != null && (mutableLiveData = seriesViewModelZV.W) != null && (value = mutableLiveData.getValue()) != null && C1694940u6D.LIZIZ(value)) {
            return "合集";
        }
        return "短剧";
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final void FV() {
        SeriesStatusStruct seriesStatusStruct;
        String uid;
        SeriesStructV2 seriesStructV2 = this.N;
        if (seriesStructV2 != null && (seriesStatusStruct = seriesStructV2.status) != null) {
            int i = seriesStatusStruct.status;
            if (i != 3 && i != 1) {
                if (i == 4) {
                    DmtToast.makeNegativeToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f1167bd).show();
                    return;
                }
                String str = this.y;
                User user = seriesStructV2.author;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                String str2 = this.z;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "playlet_detail");
                eventMapBuilderNewBuilder.appendParam("playlet_id", str);
                eventMapBuilderNewBuilder.appendParam("author_id", uid);
                eventMapBuilderNewBuilder.appendParam("previous_page", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("open_playlet_share_board", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "openPlayletDetailShareBoard", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                ShareService shareService = ShareProxyService.shareService();
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                SeriesStructV2 seriesStructV22 = this.N;
                List<Aweme> listNl1 = zV().nl1();
                String str3 = this.z;
                if (str3 == null) {
                    str3 = "";
                }
                shareService.sharePlaylet(fragmentActivityRequireActivity, seriesStructV22, listNl1, "playlet_detail", str3);
                return;
            }
            DmtToast.makeNegativeToast(AppMonitor.INSTANCE.getCurrentActivity(), R.string.__res_0x7f1167be).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final void initArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.y = arguments.getString("playlet_id");
            arguments.getString("uid");
            this.H = arguments.getString("enter_method");
            this.I = arguments.getString("tag_id");
            this.f11638J = arguments.getString("event_map_json");
            String string = arguments.getString("event_type");
            if (string == null) {
                string = "playlet_detail";
            }
            this.z = string;
            arguments.getString("mix_from_order");
            this.A = arguments.getString("search_result_id");
            this.B = arguments.getString("list_item_id");
            this.C = arguments.getString("search_id");
            this.D = arguments.getString("feed_aweme_id");
            arguments.getString("search_list_id");
            this.E = arguments.getString("enter_source");
            this.F = Boolean.valueOf(TextUtils.equals(arguments.getString("is_from_content_xtab"), ProfileManager.VERSION));
            this.G = arguments.getString("from_group_id");
            this.K = arguments.getString("log_params");
        }
        SeriesViewModel seriesViewModelZV = zV();
        seriesViewModelZV.V.setValue(this.y);
        seriesViewModelZV.w = "playlet_detail";
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1298800jnH.LIZIZ(this.y, "series_detail_page").LJFF();
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final void CV(long j) {
        C1695090u6S.LJFF(this.y, SystemClock.elapsedRealtime() - this.u, "playlet_detail", AwemeService.LJIJI().getAwemeById(this.D), this.z, null, this.E, null, this.G, 736);
        C08B4.LIZ(j, this.K, "");
    }

    @Override // X.InterfaceC1698630uCA
    public final void scrollStateIdle(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        String str = this.y;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlet_detail");
        eventMapBuilderNewBuilder.appendParam("page_type", "complete");
        eventMapBuilderNewBuilder.appendParam("playlet_id", str);
        eventMapBuilderNewBuilder.appendParam("direction", status);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_video_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "slidePlayletDetailList", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment
    public final void initBottomView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CheckableImageView checkableImageView;
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4r_res_0x7f0a0522);
            checkableImageView = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mrv);
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yn_res_0x7f0ab5a2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            checkableImageView = null;
            duxTextView = null;
        }
        this.M = new C1698350uBi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, checkableImageView, duxTextView, "inner_down", this.z, null, true, true, "playlet_detail", null, this.G, getActivity(), null, null, 26112);
        if (view != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s5z);
        } else {
            duxTextView2 = null;
        }
        this.R = duxTextView2;
        if (view != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j3m);
        } else {
            duxTextView3 = null;
        }
        this.S = duxTextView3;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b34);
        }
        this.T = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Subscribe
    public final void onUpdateChargeSeriesEvent(C0G0Z event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.y;
        if (str == null) {
            return;
        }
        if (Intrinsics.areEqual(str, event.LIZ) && event.LIZJ == 1) {
            zV().getClass();
        }
        if (TextUtils.equals(event.LIZIZ, "playlet_detail") && this.f9319t) {
            zV().Z = null;
            zV().qU(null);
        } else {
            if (!Intrinsics.areEqual(event.LIZ, this.y) || this.f11639O) {
                return;
            }
            this.f11639O = true;
        }
    }

    public final void HV(String str, boolean z) {
        zV().bm1();
        HashMap<String, Object> map = null;
        C1695620u7J.LIZIZ.LJIILIIL(null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "playlet_detail"), TuplesKt.to(Scene.SCENE_SERVICE, "load_multiple_series_video"), TuplesKt.to("charge_aid", str)));
        SeriesViewModel seriesViewModelZV = zV();
        if (str.length() > 0) {
            map = new HashMap<>();
            map.put("charge_aid", str);
            map.put("is_from_payment_success", Boolean.valueOf(z));
        }
        seriesViewModelZV.qU(map);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        NextLiveData<C1693640u47> nextLiveData;
        NextLiveData<C1693640u47> nextLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        C1298800jnH.LIZIZ(this.y, "series_detail_page").LJII();
        super.onViewCreated(view, bundle);
        xV().qd1(this);
        zV().W.observe(getPocketActivity(), new AObjectS65S0110000_33(this, 1));
        zV().f11644X.observe(getPocketActivity(), new C510650Jtc(new ALambdaS917S0100000_33(this, 560)));
        ((C1696590u8s) this.P.getValue()).a.observe(this, new C510650Jtc(new ALambdaS917S0100000_33(this, 557)));
        C1696610u8u c1696610u8u = (C1696610u8u) this.P.getValue();
        c1696610u8u.getClass();
        C1696580u8r c1696580u8rYk1 = c1696610u8u.Yk1();
        c1696610u8u.c.put("ent_content_pay_success", c1696580u8rYk1);
        EventCenter.registerJsEventSubscriber("ent_content_pay_success", c1696580u8rYk1);
        C1681230tk6 c1681230tk6 = (C1681230tk6) this.Q.getValue();
        if (c1681230tk6 != null && (nextLiveData2 = c1681230tk6.b) != null) {
            nextLiveData2.observe(this, new C510650Jtc(new ALambdaS917S0100000_33(this, 558)));
        }
        C1681230tk6 c1681230tk62 = (C1681230tk6) this.Q.getValue();
        if (c1681230tk62 != null && (nextLiveData = c1681230tk62.d) != null) {
            nextLiveData.observe(this, new C510650Jtc(new ALambdaS917S0100000_33(this, 559)));
        }
        C1693620u45 c1693620u45 = (C1693620u45) this.Q.getValue();
        if (c1693620u45 != null) {
            C1693800u4N c1693800u4NDl1 = c1693620u45.dl1();
            c1693620u45.f3651m.put("ent_bill_login_success", c1693800u4NDl1);
            EventCenter.registerJsEventSubscriber("ent_bill_login_success", c1693800u4NDl1);
        }
        C1693620u45 c1693620u452 = (C1693620u45) this.Q.getValue();
        if (c1693620u452 != null) {
            c1693620u452.gl1("ent_bill_pay_status_change");
        }
        C1693620u45 c1693620u453 = (C1693620u45) this.Q.getValue();
        if (c1693620u453 != null) {
            c1693620u453.fl1();
        }
        AccountProxyService.loginService().LJJJJJ(new C0VL0() { // from class: X.0u9H
            @Override // X.C0VL0
            public final void onStart() {
            }

            @Override // X.C0VL0
            public final void onComplete() {
                this.LIZ.HV("", false);
            }
        });
        zV().g2.observe(this, new C510650Jtc(new ALambdaS917S0100000_33(this, 556)));
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("awe_show_playlet_album_dialog");
        FpsRecyclerView fpsRecyclerView = this.j;
        if (fpsRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            fpsRecyclerView = null;
        }
        fpsMonitorCreate.startRecyclerView(fpsRecyclerView);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1298800jnH.LIZIZ(this.y, "series_detail_page").LJI();
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // X.InterfaceC1362450lRw
    public final void VN(View view, Aweme item, String label, Map<String, ? extends Object> map, Aweme aweme) {
        String str;
        SeriesStatusStruct seriesStatusStruct;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(label, "label");
        if (!Intrinsics.areEqual(label, "AnnieXSeriesPocket")) {
            C1695090u6S.LIZ(item, aweme, this.y, "playlet_detail", this.z, "", "", this.H, null);
        }
        SeriesStructV2 seriesStructV2 = item.seriesInfo;
        if (seriesStructV2 == null) {
            seriesStructV2 = this.N;
        }
        SeriesStatsStruct seriesStatsStruct = null;
        if (seriesStructV2 == null) {
            seriesStructV2 = new SeriesStructV2();
            seriesStructV2.seriesId = this.y;
            SeriesStructV2 seriesStructV22 = this.N;
            if (seriesStructV22 != null) {
                str = seriesStructV22.seriesName;
            } else {
                str = null;
            }
            seriesStructV2.seriesName = str;
            if (seriesStructV22 != null) {
                seriesStatusStruct = seriesStructV22.status;
            } else {
                seriesStatusStruct = null;
            }
            seriesStructV2.status = seriesStatusStruct;
            if (seriesStructV22 != null) {
                seriesStatsStruct = seriesStructV22.stats;
            }
            seriesStructV2.stats = seriesStatsStruct;
        }
        SeriesStructV2 seriesStructV23 = this.N;
        if (seriesStructV23 != null) {
            seriesStructV2.status = seriesStructV23.status;
        }
        PlayletVideoParam playletVideoParam = new PlayletVideoParam();
        playletVideoParam.setPlayletInfo(seriesStructV2);
        playletVideoParam.setPreviousPage("playlet_detail");
        playletVideoParam.setTwoPreviousPage(this.z);
        playletVideoParam.setSearchResultId(this.A);
        playletVideoParam.setListItemId(this.B);
        String aid = this.G;
        if (aid == null || !StringExtKt.isNotNullOrEmpty(aid)) {
            aid = item.getAid();
        }
        playletVideoParam.setSeriesFromGroupId(aid);
        String aid2 = this.G;
        if (aid2 == null || !StringExtKt.isNotNullOrEmpty(aid2)) {
            aid2 = item.getAid();
        }
        playletVideoParam.setSeriesFeedGroupId(aid2);
        playletVideoParam.setFeedGroupIdForPlayletVideo(item.getAid());
        playletVideoParam.setSearchId(this.C);
        playletVideoParam.setXTabPage(Intrinsics.areEqual(this.F, Boolean.TRUE));
        playletVideoParam.setEnterSource(this.E);
        Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C1230970i1s.LIZ(activity, PlayletVideoPlayActivity.class);
        IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(playletVideoParam);
        iPlayletActivityStartServiceActivity.startVideoPlayActivity(activity2, playletVideoParam, item.getAid());
        C1696880u9L.LIZ(item);
    }
}
