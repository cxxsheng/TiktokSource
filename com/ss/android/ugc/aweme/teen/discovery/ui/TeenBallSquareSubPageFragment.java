package com.ss.android.ugc.aweme.teen.discovery.ui;

import X.C0XWV;
import X.C1017930cUG;
import X.C1298460jmj;
import X.C1304050jvk;
import X.C1307240k0t;
import X.C1307250k0u;
import X.C1316404yl;
import X.C853520XTn;
import X.InterfaceC1017920cUF;
import X.InterfaceC1306350jzS;
import X.InterfaceC1512505pI;
import Y.ACListenerS39S0200000_26;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS18S0100000_28;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumRecentEvent;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenAlbumCard;
import com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout;
import com.ss.android.ugc.aweme.teen.base.ui.TeenWrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.discovery.adapter.DiscoverAdapter;
import com.ss.android.ugc.aweme.teen.discovery.api.AlbumFeedApi;
import com.ss.android.ugc.aweme.teen.discovery.model.AlbumProfileResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenBallSquareSubPageFragment extends TeenAmeBaseFragment implements InterfaceC1017920cUF, InterfaceC1512505pI, InterfaceC1306350jzS {
    public static final /* synthetic */ int A = 0;
    public RecyclerView h;
    public DiscoverAdapter j;
    public TeenWrapStaggeredGridLayoutManager k;
    public C1307250k0u l;
    public DmtStatusView q;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12961t;
    public boolean u;
    public String v;
    public String w;
    public String x;
    public String y;
    public Map<Integer, View> g = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final int f12960m = (int) (UiExtKt.LJIILIIL() * 0.5625f);
    public final int n = C853520XTn.LIZJ();
    public final int o = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a92);
    public final int p = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a90);
    public final C0XWV r = new C0XWV();
    public final C1307240k0t s = new C1307240k0t(this);
    public String z = "click_index";

    @Override // X.InterfaceC1306350jzS
    public final boolean VI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/discovery/ui/TeenBallSquareSubPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenBallSquareSubPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1306350jzS
    public final boolean qk() {
        return true;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    @Override // X.InterfaceC1306350jzS
    public final FragmentActivity getActivityContext() {
        return getActivity();
    }

    @Override // X.InterfaceC1306350jzS
    public final String getEnterMethod() {
        return zV();
    }

    @Override // X.InterfaceC1306350jzS
    public final RecyclerView getRecyclerView() {
        return (RecyclerView) _$_findCachedViewById(R.id.af_);
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        C1307250k0u c1307250k0u = this.l;
        if (c1307250k0u != null) {
            return c1307250k0u.f;
        }
        return false;
    }

    @Override // X.InterfaceC1306350jzS
    public final boolean isPageVisible() {
        if (isResumed() && isVisible()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (C1304050jvk.LIZLLL) {
            C1304050jvk.LIZLLL = false;
            this.z = "back";
            BV();
        }
    }

    public final void BV() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = this.v;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resourceId");
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_index_id", str);
        eventMapBuilderNewBuilder.appendParam("album_index_name", this.w);
        eventMapBuilderNewBuilder.appendParam("channel_id", this.x);
        eventMapBuilderNewBuilder.appendParam("channel_title", this.y);
        eventMapBuilderNewBuilder.appendParam("if_background", this.f12961t ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("if_description", this.u ? 1 : 0);
        if (zV().length() > 0) {
            this.z = zV();
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", this.z);
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_album_index_detail_show", mapBuilder);
    }

    @Override // X.InterfaceC1306350jzS
    public final Map<String, String> LLIIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = this.v;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resourceId");
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_index_id", str);
        eventMapBuilderNewBuilder.appendParam("album_index_name", this.w);
        eventMapBuilderNewBuilder.appendParam("channel_id", this.x);
        eventMapBuilderNewBuilder.appendParam("channel_title", this.y);
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_index_detail");
        eventMapBuilderNewBuilder.appendParam("event_page", "album_index_detail");
        eventMapBuilderNewBuilder.appendParam("previous_page", "album_index_detail");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        if (hasMore()) {
            DiscoverAdapter discoverAdapter = this.j;
            String resourceId = null;
            if (discoverAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter = null;
            }
            discoverAdapter.showLoadMoreLoading();
            DiscoverAdapter discoverAdapter2 = this.j;
            if (discoverAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter2 = null;
            }
            discoverAdapter2.setShowFooter(true);
            final C1307250k0u c1307250k0u = this.l;
            if (c1307250k0u != null) {
                String str = this.v;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resourceId");
                } else {
                    resourceId = str;
                }
                Intrinsics.checkNotNullParameter(resourceId, "resourceId");
                Boolean value = c1307250k0u.b.getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(value, bool)) {
                    c1307250k0u.b.setValue(bool);
                    AlbumFeedApi.LIZ().getAlbumProfile(resourceId, c1307250k0u.g, 20, c1307250k0u.h).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<AlbumProfileResponse>() { // from class: X.0k0v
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
                            c1307250k0u.b.setValue(Boolean.FALSE);
                            C1307250k0u c1307250k0u2 = c1307250k0u;
                            c1307250k0u2.i = 0;
                            c1307250k0u2.d.setValue(-2);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(AlbumProfileResponse albumProfileResponse) {
                            ArrayList<TeenAlbumInfo> albums;
                            AlbumProfileResponse albumResponse = albumProfileResponse;
                            Intrinsics.checkNotNullParameter(albumResponse, "albumResponse");
                            c1307250k0u.b.setValue(Boolean.FALSE);
                            if (albumResponse.getStatusCode() != 0) {
                                c1307250k0u.d.setValue(-2);
                                return;
                            }
                            if (albumResponse.getAlbums().isEmpty()) {
                                c1307250k0u.d.setValue(-1);
                                return;
                            }
                            c1307250k0u.i = albumResponse.getAlbums().size();
                            AlbumProfileResponse value2 = c1307250k0u.e.getValue();
                            if (value2 != null && (albums = value2.getAlbums()) != null) {
                                albums.addAll(albumResponse.getAlbums());
                            }
                            c1307250k0u.g = albumResponse.getCursor();
                            c1307250k0u.h = albumResponse.getNextPageToken();
                            C1307250k0u c1307250k0u2 = c1307250k0u;
                            boolean z = true;
                            if (albumResponse.getHasMore() != 1) {
                                z = false;
                            }
                            c1307250k0u2.f = z;
                            c1307250k0u.d.setValue(0);
                        }
                    });
                }
            }
        }
    }

    public final String zV() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("enter_from")) != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1309148525) {
                if (iHashCode != -285180908) {
                    if (iHashCode != 3277) {
                        if (iHashCode == 954925063 && string.equals("message")) {
                            return "click_message";
                        }
                        return "";
                    }
                    if (string.equals("h5")) {
                        return "click_h5";
                    }
                    return "";
                }
                if (string.equals("sys_push_message")) {
                    return "click_push";
                }
                return "";
            }
            if (string.equals("explore")) {
                return "click_explore_recom_card";
            }
            return "";
        }
        return "";
    }

    public final void bindView() {
        Drawable drawableLJIIIZ;
        UiExtKt.LIZLLL(_$_findCachedViewById(R.id.z_p_res_0x7f0aaade), new ALambdaS912S0100000_28(this, 458));
        if (this.f12961t) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.z3e);
            UiExtKt.LJJIFFI(view_$_findCachedViewById, this.f12961t);
            UiExtKt.LIZLLL(view_$_findCachedViewById, new ALambdaS912S0100000_28(this, 459));
            UiExtKt.LJ(_$_findCachedViewById(R.id.z29), AFLambdaS386S0000000_28.get$arr$(170));
            _$_findCachedViewById(R.id.z_p_res_0x7f0aaade).setAlpha(0.0f);
        } else {
            _$_findCachedViewById(R.id.z3e).setVisibility(8);
            UiExtKt.LJ(_$_findCachedViewById(R.id.z29), new ALambdaS912S0100000_28(this, 460));
            _$_findCachedViewById(R.id.z_p_res_0x7f0aaade).setAlpha(1.0f);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.z28);
        if (this.f12961t) {
            drawableLJIIIZ = UiExtKt.LJIIIZ(R.drawable.__res_0x7f085d5f);
        } else if (TiktokSkinHelper.isNightMode()) {
            drawableLJIIIZ = UiExtKt.LJIIIZ(R.drawable.__res_0x7f085d5e);
        } else {
            drawableLJIIIZ = UiExtKt.LJIIIZ(R.drawable.__res_0x7f085d5d);
        }
        view_$_findCachedViewById2.setBackground(drawableLJIIIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z28), new ACListenerS40S0100000_2(this, 4143));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1304050jvk.LIZLLL = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveRecentWatchEvent(TeenAlbumRecentEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DiscoverAdapter discoverAdapter = this.j;
        if (discoverAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter = null;
        }
        discoverAdapter.LLLLZLL(event.getInfo());
    }

    public final void CV(int i) {
        Ref.FloatRef floatRef = new Ref.FloatRef();
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        floatRef2.element = 1.0f;
        if (i >= 0) {
            floatRef.element -= i;
        } else {
            floatRef.element = 0.0f;
            floatRef2.element = ((-i) + r0) / this.f12960m;
        }
        SmartImageView smartImageView = (SmartImageView) _$_findCachedViewById(R.id.z3d);
        UiExtKt.LIZLLL(smartImageView, new ALambdaS227S0300000_4(smartImageView, floatRef, floatRef2, 35));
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

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (!z) {
            DiscoverAdapter discoverAdapter = this.j;
            DiscoverAdapter discoverAdapter2 = null;
            if (discoverAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter = null;
            }
            discoverAdapter.o = null;
            DiscoverAdapter discoverAdapter3 = this.j;
            if (discoverAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter3 = null;
            }
            discoverAdapter3.setShowFooter(true);
            DiscoverAdapter discoverAdapter4 = this.j;
            if (discoverAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                discoverAdapter2 = discoverAdapter4;
            }
            discoverAdapter2.LLLLLLLLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public final void xV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z = !TiktokSkinHelper.isNightMode();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_p_res_0x7f0aaade);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            immersionBarWith.statusBarView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            immersionBarWith.statusBarDarkFont(z);
            immersionBarWith.init();
        }
    }

    public final void AV(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new GeneralCard(2, null, null, new TeenAlbumCard((TeenAlbumInfo) it.next(), null, null, false), null, null, null, null, null, null, null));
        }
        DiscoverAdapter discoverAdapter = this.j;
        if (discoverAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter = null;
        }
        discoverAdapter.LLLLZI(arrayList2, null, i);
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DmtStatusView dmtStatusView;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<AlbumProfileResponse> mutableLiveData3;
        MutableLiveData<Float> mutableLiveData4;
        MutableLiveData<Float> mutableLiveData5;
        MutableLiveData<Integer> mutableLiveData6;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("resource_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.v = string;
            this.w = arguments.getString(MiPushMessage.KEY_TITLE);
            this.x = arguments.getString("channel_id");
            this.y = arguments.getString("channel_title");
        }
        C1307250k0u c1307250k0u = (C1307250k0u) ViewModelProviders.of(this).get(C1307250k0u.class);
        this.l = c1307250k0u;
        if (c1307250k0u != null) {
            String str = this.v;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resourceId");
                str = null;
            }
            c1307250k0u.Yk1(str);
        }
        C1307250k0u c1307250k0u2 = this.l;
        if (c1307250k0u2 != null && (mutableLiveData6 = c1307250k0u2.l) != null) {
            mutableLiveData6.observe(this, new C1316404yl(new ALambdaS912S0100000_28(this, 463)));
        }
        C1307250k0u c1307250k0u3 = this.l;
        if (c1307250k0u3 != null && (mutableLiveData5 = c1307250k0u3.j) != null) {
            mutableLiveData5.observe(this, new C1316404yl(new ALambdaS912S0100000_28(this, 464)));
        }
        C1307250k0u c1307250k0u4 = this.l;
        if (c1307250k0u4 != null && (mutableLiveData4 = c1307250k0u4.k) != null) {
            mutableLiveData4.observe(this, new C1316404yl(new ALambdaS912S0100000_28(this, 465)));
        }
        C1307250k0u c1307250k0u5 = this.l;
        if (c1307250k0u5 != null && (mutableLiveData3 = c1307250k0u5.e) != null) {
            mutableLiveData3.observe(this, new C1316404yl(new Function1<AlbumProfileResponse, Unit>() { // from class: com.ss.android.ugc.aweme.teen.discovery.ui.TeenBallSquareSubPageFragment$initViewModel$4
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:40:0x016d  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x0229  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.teen.discovery.model.AlbumProfileResponse r26) {
                    /*
                        Method dump skipped, instructions count: 573
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.discovery.ui.TeenBallSquareSubPageFragment$initViewModel$4.invoke(java.lang.Object):java.lang.Object");
                }
            }));
        }
        C1307250k0u c1307250k0u6 = this.l;
        if (c1307250k0u6 != null && (mutableLiveData2 = c1307250k0u6.c) != null) {
            mutableLiveData2.observe(this, new C1316404yl(new ALambdaS912S0100000_28(this, 466)));
        }
        C1307250k0u c1307250k0u7 = this.l;
        if (c1307250k0u7 != null && (mutableLiveData = c1307250k0u7.d) != null) {
            mutableLiveData.observe(this, new C1316404yl(new ALambdaS912S0100000_28(this, 467)));
        }
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.af_);
        this.k = new TeenWrapStaggeredGridLayoutManager(2);
        this.j = new DiscoverAdapter(getActivity(), this);
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            TeenWrapStaggeredGridLayoutManager teenWrapStaggeredGridLayoutManager = this.k;
            if (teenWrapStaggeredGridLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayoutManager");
                teenWrapStaggeredGridLayoutManager = null;
            }
            recyclerView.setLayoutManager(teenWrapStaggeredGridLayoutManager);
        }
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 != null) {
            DiscoverAdapter discoverAdapter = this.j;
            if (discoverAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                discoverAdapter = null;
            }
            recyclerView2.setAdapter(discoverAdapter);
        }
        RecyclerView recyclerView3 = this.h;
        if (recyclerView3 != null) {
            recyclerView3.setOnFlingListener(new C1017930cUG(recyclerView3, this));
        }
        RecyclerView recyclerView4 = this.h;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new ASListenerS18S0100000_28(this, 11));
        }
        DiscoverAdapter discoverAdapter2 = this.j;
        if (discoverAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            discoverAdapter2 = null;
        }
        discoverAdapter2.o = this;
        View view2 = getView();
        if (view2 != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f76);
        } else {
            dmtStatusView = null;
        }
        this.q = dmtStatusView;
        if (dmtStatusView != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
            builder.LIZLLL(R.drawable.__res_0x7f0840bf);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f118841);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f118843, new ACListenerS39S0200000_26(this, dmtStatusView, 30));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
            DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
            dmtDefaultView.setStatus(dmtDefaultStatusBuild);
            View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d3604, (ViewGroup) null);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
            builderCreateDefaultBuilder.setEmptyView(viewInflate);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.onColorModeChange(1);
        }
        DmtStatusView dmtStatusView2 = this.q;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        bindView();
        ((DmtTextView) _$_findCachedViewById(R.id.z2__res_0x7f0aa9b2)).setAlpha(0.0f);
        C1307240k0t c1307240k0t = this.s;
        DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) c1307240k0t.a._$_findCachedViewById(R.id.z3b);
        dampScrollableLayout.setOnScrollListener(c1307240k0t);
        dampScrollableLayout.getHelper().LIZ = c1307240k0t;
        dampScrollableLayout.setDisallowScrollXThenY(false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3605, viewGroup, false);
    }
}
