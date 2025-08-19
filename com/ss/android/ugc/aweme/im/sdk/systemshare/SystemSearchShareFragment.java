package com.ss.android.ugc.aweme.im.sdk.systemshare;

import X.AbstractC1842950xww;
import X.C0BMO;
import X.C0LHJ;
import X.C1273204rn;
import X.C1363380lTR;
import X.C1373505Ja;
import X.C1672440tVv;
import X.C1750840vYN;
import X.C1750850vYO;
import X.C1839840xrv;
import X.C2256591DDy;
import X.C396430FZm;
import X.InterfaceC1843230xxO;
import X.InterfaceC1843430xxi;
import X.InterfaceC1843450xxk;
import X.InterfaceC2256521DDr;
import X.InterfaceC398250Fci;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAlbumSendLimitExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImVideoLimitSettings;
import com.ss.android.ugc.aweme.im.sdk.group.PreloadGroupListManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.view.SearchShareHeadView;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.sdk.share.model.LocalVideoSharePackage;
import com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareFragment;
import com.ss.android.ugc.aweme.im.service.experiment.IMSystemShareCountSettings;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class SystemSearchShareFragment extends C0LHJ implements InterfaceC398250Fci, InterfaceC2256521DDr {
    public View c;
    public SearchShareHeadView d;
    public RecyclerView e;
    public DmtStatusView f;
    public IUserActiveViewModel g;
    public SharePackage h;
    public List<? extends SharePackage> j;
    public InterfaceC1843430xxi k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10871m;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 755));
    public final C0BMO o = new C0BMO();
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 756));
    public final int q = 24;
    public boolean r;

    @Override // X.InterfaceC2256481DDn
    public final void executePadAdaptOperation() {
    }

    @Override // X.C0LHJ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/systemshare/SystemSearchShareFragment";
    }

    @Override // X.C0LHJ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SystemSearchShareFragment";
    }

    @Override // X.InterfaceC2256521DDr
    public final boolean isNeedTopBar() {
        return true;
    }

    @Override // X.InterfaceC398250Fci
    public final C0BMO getFactory() {
        return this.o;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
    }

    @Override // X.InterfaceC2256481DDn
    public final C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    public final AbstractC1842950xww<IMContact> getMAdapter() {
        return (AbstractC1842950xww) this.n.getValue();
    }

    public final SearchShareListViewModel getMMemberListViewModel() {
        return (SearchShareListViewModel) this.p.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (getMMemberListViewModel().ml1()) {
            return;
        }
        getMMemberListViewModel().refresh();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C1373505Ja.LIZ.clear();
        getMMemberListViewModel().onCleared();
        IUserActiveViewModel iUserActiveViewModel = this.g;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        if (getMMemberListViewModel().n == 24) {
            PreloadGroupListManager.LIZ("SystemSearchShareFragment", false);
            EventBusWrapper.post(new C1839840xrv());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onStart();
        SearchShareHeadView searchShareHeadView = this.d;
        ViewGroup.LayoutParams layoutParams = null;
        if (searchShareHeadView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
            searchShareHeadView = null;
        }
        searchShareHeadView.setSoftInputMode(16);
        SearchShareHeadView searchShareHeadView2 = this.d;
        if (searchShareHeadView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
            searchShareHeadView2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchShareHeadView2, R.id.ka__res_0x7f0a4648);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            SearchShareFragment.Companion.getClass();
            int i = SearchShareFragment.DP_4;
            marginLayoutParams.setMarginStart(i);
            marginLayoutParams.setMarginEnd(i);
            marginLayoutParams.leftMargin = i;
            marginLayoutParams.rightMargin = i;
        }
    }

    public final void showEmptyView() {
        DmtStatusView dmtStatusView = null;
        if (getMMemberListViewModel().ml1()) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.title(R.string.__res_0x7f114903);
            builder.desc(R.string.__res_0x7f114900);
            dmtDefaultView.setStatus(builder.build());
            DmtStatusView dmtStatusView2 = this.f;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            DmtStatusView.Builder builder2 = new DmtStatusView.Builder(getContext());
            builder2.setEmptyView(dmtDefaultView);
            dmtStatusView2.setBuilder(builder2);
        } else {
            DmtStatusView dmtStatusView3 = this.f;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView3 = null;
            }
            DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getContext());
            DmtDefaultView dmtDefaultView2 = new DmtDefaultView(getContext(), null);
            DmtDefaultStatus.Builder builder4 = new DmtDefaultStatus.Builder(getContext());
            builder4.title(R.string.__res_0x7f114b8f);
            builder4.desc(R.string.__res_0x7f114b8e);
            dmtDefaultView2.setStatus(builder4.build());
            builder3.setEmptyView(dmtDefaultView2);
            dmtStatusView3.setBuilder(builder3);
        }
        DmtStatusView dmtStatusView4 = this.f;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView4 = null;
        }
        dmtStatusView4.reset();
        DmtStatusView dmtStatusView5 = this.f;
        if (dmtStatusView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView5 = null;
        }
        dmtStatusView5.showEmpty();
        DmtStatusView dmtStatusView6 = this.f;
        if (dmtStatusView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView6;
        }
        dmtStatusView.setVisibility(0);
    }

    @Override // X.InterfaceC2256511DDq
    public final int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1672440tVv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        IUserActiveViewModel iUserActiveViewModel = this.g;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
    }

    @Override // X.C0LHJ
    public final void wV(InterfaceC1843430xxi action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.k = action;
        AbstractC1842950xww<IMContact> mAdapter = getMAdapter();
        Intrinsics.checkNotNull(mAdapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareListAdapter");
        SystemSearchShareListAdapter systemSearchShareListAdapter = (SystemSearchShareListAdapter) mAdapter;
        systemSearchShareListAdapter.getClass();
        systemSearchShareListAdapter.Q = action;
    }

    @Override // X.C0LHJ
    public final void vV(List<Pair<String, Boolean>> list) {
        SharePackage sharePackageLIZIZ;
        String strY1;
        List<Pair<String, Boolean>> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "list");
        ArrayList arrayList = (ArrayList) list2;
        int size = arrayList.size();
        Lazy lazy = IMSystemShareCountSettings.LIZ;
        if (size > ((Number) lazy.getValue()).intValue()) {
            this.r = true;
            list2 = arrayList.subList(0, ((Number) lazy.getValue()).intValue());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (((Boolean) pair.getSecond()).booleanValue()) {
                C1750840vYN c1750840vYN = LocalVideoSharePackage.a;
                String videoPath = (String) pair.getFirst();
                Intrinsics.checkNotNullParameter(videoPath, "videoPath");
                c1750840vYN.getClass();
                sharePackageLIZIZ = C1750840vYN.LIZIZ(videoPath, "system_share", "system_share", "system_share", null, null, null, null);
            } else {
                C1750850vYO c1750850vYO = ImageSharePackage.a;
                String imagePath = (String) pair.getFirst();
                Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                c1750850vYO.getClass();
                sharePackageLIZIZ = C1750850vYO.LIZIZ(imagePath, "system_share", "system_share", "system_share", null, null, null, null);
            }
            sharePackageLIZIZ.getExtras().putBoolean("is_from_system_share_v1", true);
            Pair[] pairArr = new Pair[3];
            InterfaceC1843430xxi interfaceC1843430xxi = this.k;
            if (interfaceC1843430xxi == null || (strY1 = interfaceC1843430xxi.Y1()) == null) {
                strY1 = "";
            }
            pairArr[0] = TuplesKt.to("local_share_id", strY1);
            pairArr[1] = TuplesKt.to("content_source", "upload");
            pairArr[2] = TuplesKt.to("is_open_platform", ProfileManager.VERSION);
            IImShareServiceKt.appendSendMsgResponseParams(sharePackageLIZIZ, MapsKt__MapsKt.mapOf(pairArr));
            arrayList2.add(sharePackageLIZIZ);
        }
        this.j = arrayList2;
        this.h = (SharePackage) CollectionsKt___CollectionsKt.first((List) arrayList2);
        getMMemberListViewModel().x = this.j;
    }

    @Override // X.C0LHJ
    public final boolean uV(long j, long j2) {
        if (!ImAlbumSendLimitExp.LIZ() && j > ImVideoLimitSettings.LIZ().LIZ()) {
            this.l = true;
            return false;
        }
        if (j2 <= ImVideoLimitSettings.LIZ().LIZIZ()) {
            return true;
        }
        this.f10871m = true;
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w98);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (SearchShareHeadView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wqu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        InterfaceC1843430xxi interfaceC1843430xxi = this.k;
        if (interfaceC1843430xxi != null) {
            interfaceC1843430xxi.LJZL();
        }
        SearchShareHeadView searchShareHeadView = this.d;
        RecyclerView recyclerView = null;
        if (searchShareHeadView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
            searchShareHeadView = null;
        }
        searchShareHeadView.setVisibility(0);
        SearchShareHeadView searchShareHeadView2 = this.d;
        if (searchShareHeadView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
            searchShareHeadView2 = null;
        }
        searchShareHeadView2.setListViewModel(getMMemberListViewModel());
        SearchShareHeadView searchShareHeadView3 = this.d;
        if (searchShareHeadView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
            searchShareHeadView3 = null;
        }
        searchShareHeadView3.setOnSearchEtFocusChangeListener(new InterfaceC1843230xxO() { // from class: X.0xxh
            @Override // X.InterfaceC1843230xxO
            public final void onFocusChange(View v, boolean z) {
                InterfaceC1843430xxi interfaceC1843430xxi2;
                Intrinsics.checkNotNullParameter(v, "v");
                if (z && (interfaceC1843430xxi2 = this.LIZ.k) != null) {
                    interfaceC1843430xxi2.D0();
                }
            }
        });
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSystemShareRelation");
        } else {
            recyclerView = recyclerView2;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(getMAdapter());
        final Context context = recyclerView.getContext();
        recyclerView.addOnScrollListener(new C1363380lTR(context) { // from class: X.0xxf
            @Override // X.C1363380lTR, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                super.onScrollStateChanged(recyclerView3, i);
                if (i == 1) {
                    SearchShareHeadView searchShareHeadView4 = this.b.d;
                    if (searchShareHeadView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
                        searchShareHeadView4 = null;
                    }
                    searchShareHeadView4.LIZ();
                }
            }
        });
        getMAdapter().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0xxe
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                SearchShareHeadView searchShareHeadView4 = this.LIZ.d;
                SearchShareHeadView searchShareHeadView5 = null;
                if (searchShareHeadView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
                    searchShareHeadView4 = null;
                }
                final EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchShareHeadView4, R.id.w8m);
                if (editText == null) {
                    return;
                }
                final boolean zIsFocused = editText.isFocused();
                SearchShareHeadView searchShareHeadView6 = this.LIZ.d;
                if (searchShareHeadView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
                } else {
                    searchShareHeadView5 = searchShareHeadView6;
                }
                TimonTransmit.android_view_View_postDelayed(searchShareHeadView5, new Runnable() { // from class: X.0xxj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (zIsFocused) {
                            editText.requestFocus();
                        }
                    }
                }, 100L);
            }
        });
        AbstractC1842950xww<IMContact> mAdapter = getMAdapter();
        Intrinsics.checkNotNull(mAdapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareListAdapter");
        SystemSearchShareListAdapter systemSearchShareListAdapter = (SystemSearchShareListAdapter) mAdapter;
        InterfaceC1843450xxk interfaceC1843450xxk = new InterfaceC1843450xxk() { // from class: X.0M8L
            @Override // X.InterfaceC1843450xxk
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1843450xxk
            public final boolean LIZ() {
                SystemSearchShareFragment systemSearchShareFragment = this.LIZ;
                if (systemSearchShareFragment.l) {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b90, Long.valueOf(ImVideoLimitSettings.LIZ().LIZ() / 60000)));
                    return false;
                }
                if (systemSearchShareFragment.f10871m) {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b91, Long.valueOf(ImVideoLimitSettings.LIZ().LIZIZ() / 1048576)));
                    return false;
                }
                if (systemSearchShareFragment.r) {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b88, Integer.valueOf(((Number) IMSystemShareCountSettings.LIZ.getValue()).intValue())));
                }
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), this.LIZ.getString(R.string.__res_0x7f113b3b));
                return true;
            }
        };
        systemSearchShareListAdapter.getClass();
        systemSearchShareListAdapter.R = interfaceC1843450xxk;
        if (this.g == null) {
            Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
            FragmentActivity activity = getActivity();
            UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.SHARE_PULL;
            imUserActiveServiceImplLIZ.getClass();
            this.g = ImUserActiveServiceImpl.LJIILIIL(activity, userActiveFetchScene, true, true);
        }
        getMMemberListViewModel().g.observe(this, new AObjectS173S0100000_36(this, 65));
        getMMemberListViewModel().j.observe(this, new AObjectS173S0100000_36(this, 66));
        getMMemberListViewModel().h.observe(this, new AObjectS173S0100000_36(this, 67));
        getMMemberListViewModel().nl1(0);
        if (getMMemberListViewModel().n == 24) {
            PreloadGroupListManager.LIZ("SystemSearchShareFragment", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d184c, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
